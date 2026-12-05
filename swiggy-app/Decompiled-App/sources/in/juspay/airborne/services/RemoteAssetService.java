package in.juspay.airborne.services;

import android.content.Context;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.juspay.airborne.TrackerCallback;
import in.juspay.airborne.network.OTANetUtils;
import in.juspay.airborne.utils.OTAUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class RemoteAssetService {
    private static final String LOG_TAG = "RemoteAssetService";
    private static final JSONArray fileDownloadTimes = new JSONArray();
    private JSONObject assetMetadata;

    @NonNull
    private final OTAServices otaServices;

    public interface DownloadCallback {
        void onDownload(boolean z, String str, String str2);
    }

    public RemoteAssetService(@NonNull OTAServices oTAServices) {
        this.otaServices = oTAServices;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c A[Catch: Exception -> 0x006e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:7:0x002d, B:9:0x0033, B:10:0x004c), top: B:17:0x002d }] */
    private String decideAndUpdateInternalStorage(@NonNull Context context, byte[] bArr, String str, String str2) {
        String strMd5 = OTAUtils.md5(bArr);
        if (strMd5 == null) {
            strMd5 = "";
        }
        LogInstrumentation.d(LOG_TAG, "hashInDisk: " + str);
        LogInstrumentation.d(LOG_TAG, "newHash: ".concat(strMd5));
        TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        boolean zUpdateFile = false;
        if (str != null) {
            try {
                if (str.equals(strMd5)) {
                    trackerCallback.track("action", "system", "info", "remote_asset_service", "remote_asset_service_compare_hash", new JSONObject().put("Remote hash is same as disk hash. Not updating asset", str2));
                } else {
                    trackerCallback.track("action", "system", "info", "remote_asset_service", "remote_asset_service_compare_hash", new JSONObject().put("Remote hash differs from disk hash. Updating asset", str2));
                    zUpdateFile = this.otaServices.getFileProviderService().updateFile(context, str2, bArr);
                }
            } catch (Exception unused) {
            }
        } else {
            trackerCallback.track("action", "system", "info", "remote_asset_service", "remote_asset_service_compare_hash", new JSONObject().put("Remote hash differs from disk hash. Updating asset", str2));
            zUpdateFile = this.otaServices.getFileProviderService().updateFile(context, str2, bArr);
        }
        if (zUpdateFile) {
            return strMd5;
        }
        return null;
    }

    private byte[] download(String str, String str2, @NonNull Context context) {
        HashMap map = new HashMap();
        map.put("ts", String.valueOf(System.currentTimeMillis()));
        map.put("If-None-Match", str);
        map.put("Accept-Encoding", "gzip");
        LogInstrumentation.d(LOG_TAG, "START fetching content from: " + str2);
        try {
            String clientId = this.otaServices.getClientId();
            if (clientId == null) {
                clientId = "";
            }
            return new OTANetUtils(context, clientId, this.otaServices.getCleanUpValue()).fetchIfModified(str2, map);
        } catch (Exception e2) {
            this.otaServices.getTrackerCallback().trackAndLogException(LOG_TAG, "action", "system", "remote_asset_service", "Error While Downloading File", e2);
            return null;
        }
    }

    private long getAssetTtl() {
        return Long.parseLong(this.otaServices.getWorkspace().getFromSharedPreference("REMOTE_ASSET_TTL_MILLISECONDS", String.valueOf(3600000L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getContent(@NonNull Context context, String str, String str2, long j2) throws Exception {
        String string;
        String strMd5;
        FileProviderService fileProviderService = this.otaServices.getFileProviderService();
        TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        int iLastIndexOf = str.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING);
        if (str2 == null) {
            str2 = str.substring(iLastIndexOf + 1);
        }
        JSONObject metadata = !this.otaServices.getFromAirborne() ? fileProviderService.hyperFileUtil.getMetadata(str2) : getMetadata(str2);
        if (metadata.getString("lastChecked") != null) {
            string = metadata.getString("hashInDisk");
            strMd5 = metadata.getString("zipHashInDisk");
        } else {
            string = "";
            strMd5 = "";
        }
        byte[] bArrDownload = download(strMd5, str, context);
        if (bArrDownload != null) {
            strMd5 = OTAUtils.md5(bArrDownload);
        }
        if (!this.otaServices.getFromAirborne()) {
            bArrDownload = fileProviderService.hyperFileUtil.verifyFileForHyperSDK(bArrDownload, str2);
        }
        if (bArrDownload == null) {
            trackerCallback.track("action", "system", "info", "remote_asset_service", "remote_asset_service_etag_match", new JSONObject().put("ETAG matched for file", str2).put("Not downloading from", str));
            return false;
        }
        LogInstrumentation.d(LOG_TAG, "DONE fetching content from: ".concat(str));
        LogInstrumentation.d(LOG_TAG, "Text: ".concat(new String(bArrDownload)));
        String strDecideAndUpdateInternalStorage = decideAndUpdateInternalStorage(context, bArrDownload, string, str2);
        if (strDecideAndUpdateInternalStorage != null) {
            metadata.put("lastChecked", System.currentTimeMillis());
            metadata.put("hashInDisk", strDecideAndUpdateInternalStorage);
            metadata.put("zipHashInDisk", strMd5);
            setMetadata(fileProviderService.hyperFileUtil.getFileNameForMetadata(str2), metadata);
        }
        return true;
    }

    private synchronized void setMetadata(String str, JSONObject jSONObject) throws JSONException {
        try {
            if (this.assetMetadata == null) {
                getMetadata(str);
            }
            this.assetMetadata.put(str, jSONObject);
            Workspace workspace = this.otaServices.getWorkspace();
            JSONObject jSONObject2 = this.assetMetadata;
            workspace.writeToSharedPreference("asset_metadata.json", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
        } catch (Throwable th) {
            throw th;
        }
    }

    private String unzipAndUpdateInternalStorage(@NonNull Context context, byte[] bArr) throws IOException {
        String strMd5 = OTAUtils.md5(bArr);
        if (strMd5 == null) {
            strMd5 = "";
        }
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return strMd5;
                }
                String name = nextEntry.getName();
                if (!nextEntry.isDirectory()) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i2 = zipInputStream.read();
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(i2);
                        } catch (Throwable th) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    this.otaServices.getFileProviderService().updateCertificate(context, name, byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th3) {
                try {
                    zipInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCertificates(@NonNull Context context, String str, long j2) throws JSONException, IOException {
        String string;
        String strMd5;
        TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        FileProviderService fileProviderService = this.otaServices.getFileProviderService();
        JSONObject metadata = getMetadata(str);
        boolean z = true;
        String strSubstring = str.substring(str.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING) + 1);
        if (metadata.getString("lastChecked") != null) {
            string = metadata.getString("hashInDisk");
            strMd5 = metadata.getString("zipHashInDisk");
        } else {
            string = "";
            strMd5 = string;
        }
        byte[] bArrDownload = download(strMd5, str, context);
        if (bArrDownload != null) {
            strMd5 = OTAUtils.md5(bArrDownload);
        } else {
            z = false;
        }
        boolean z2 = z;
        if (!this.otaServices.getFromAirborne()) {
            bArrDownload = fileProviderService.hyperFileUtil.verifyFileForHyperSDK(bArrDownload, strSubstring);
        }
        byte[] bArr = bArrDownload;
        LogInstrumentation.d(LOG_TAG, "DONE fetching content from: ".concat(str));
        LogInstrumentation.d(LOG_TAG, "hashInDisk: " + string);
        LogInstrumentation.d(LOG_TAG, "newHash: ");
        String str2 = strMd5;
        trackerCallback.track("action", "system", "info", "remote_asset_service", "remote_asset_service_update_hash", new JSONObject().put("Hash of file in disk", strSubstring).put("new hash", ""));
        if (bArr == null) {
            if (z2) {
                return;
            }
            trackerCallback.track("action", "system", "info", "remote_asset_service", "remote_asset_service_etag_match", new JSONObject().put("ETAG matched for", strSubstring).put("Not downloading from", str));
        } else {
            String strUnzipAndUpdateInternalStorage = unzipAndUpdateInternalStorage(context, bArr);
            metadata.put("lastChecked", System.currentTimeMillis());
            metadata.put("hashInDisk", strUnzipAndUpdateInternalStorage);
            metadata.put("zipHashInDisk", str2);
            setMetadata(str, metadata);
        }
    }

    public JSONArray getFileDownloadTimes() {
        return fileDownloadTimes;
    }

    public synchronized JSONObject getMetadata(String str) throws JSONException {
        try {
            TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
            try {
                this.assetMetadata = new JSONObject(this.otaServices.getWorkspace().getFromSharedPreference("asset_metadata.json", "{}"));
                LogInstrumentation.d(LOG_TAG, "assetMetadata: " + this.assetMetadata);
                if (!this.assetMetadata.has(str)) {
                    this.assetMetadata.put(str, new JSONObject());
                    ((JSONObject) this.assetMetadata.get(str)).put("lastChecked", 0);
                    ((JSONObject) this.assetMetadata.get(str)).put("hashInDisk", "");
                    ((JSONObject) this.assetMetadata.get(str)).put("zipHashInDisk", "");
                }
            } catch (JSONException e2) {
                trackerCallback.trackAndLogException(LOG_TAG, "action", "system", "remote_asset_service", "Exception trying to read from KeyStore: asset_metadata.json", e2);
                throw new RuntimeException("Unexpected internal error.", e2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (JSONObject) this.assetMetadata.get(str);
    }

    public void renewFile(@NonNull Context context, String str, long j2, String str2, long j3, DownloadCallback downloadCallback) {
        LogInstrumentation.d(LOG_TAG, "Looking to renew file: " + str);
        AsyncTaskInstrumentation.executeOnExecutor(new AssetDownloadTask(context, str, str2, j2, this, j3, downloadCallback), AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public synchronized void resetMetadata(String str) throws JSONException {
        try {
            if (this.assetMetadata == null) {
                getMetadata(str);
            }
            this.assetMetadata.remove(str);
            Workspace workspace = this.otaServices.getWorkspace();
            JSONObject jSONObject = this.assetMetadata;
            workspace.writeToSharedPreference("asset_metadata.json", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        } catch (Throwable th) {
            throw th;
        }
    }

    public void renewFile(@NonNull Context context, String str, long j2, DownloadCallback downloadCallback) {
        renewFile(context, str, getAssetTtl(), null, j2, downloadCallback);
    }

    public void renewFile(@NonNull Context context, String str, String str2, long j2, DownloadCallback downloadCallback) {
        renewFile(context, str, getAssetTtl(), str2, j2, downloadCallback);
    }

    @Instrumented
    public static class AssetDownloadTask extends AsyncTask implements TraceFieldInterface {
        public Trace _nr_trace;
        private final WeakReference<Context> contextWeakReference;
        private final DownloadCallback downloadCallback;
        private final String fileName;
        private final String location;
        private final RemoteAssetService remoteAssetService;
        private final long renewFileStartTime;
        private final long ttlInMilliSeconds;

        public AssetDownloadTask(@NonNull Context context, String str, String str2, long j2, RemoteAssetService remoteAssetService, long j3, DownloadCallback downloadCallback) {
            this.location = str;
            this.fileName = str2;
            this.ttlInMilliSeconds = j2;
            this.remoteAssetService = remoteAssetService;
            this.contextWeakReference = new WeakReference<>(context);
            this.renewFileStartTime = j3;
            this.downloadCallback = downloadCallback;
        }

        @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
        public void _nr_setTrace(Trace trace) {
            try {
                this._nr_trace = trace;
            } catch (Exception unused) {
            }
        }

        public Boolean doInBackground(Void... voidArr) {
            Context context = this.contextWeakReference.get();
            if (context != null) {
                try {
                    boolean zContains = this.location.contains("certificates");
                    RemoteAssetService remoteAssetService = this.remoteAssetService;
                    if (!zContains) {
                        return Boolean.valueOf(remoteAssetService.getContent(context, this.location, this.fileName, this.ttlInMilliSeconds));
                    }
                    remoteAssetService.updateCertificates(context, this.location, this.ttlInMilliSeconds);
                } catch (Exception e2) {
                    this.remoteAssetService.otaServices.getTrackerCallback().trackAndLogException(RemoteAssetService.LOG_TAG, "action", "system", "remote_asset_service", "Could not renew file " + this.location + ComposeSessionReplayConstants.Formats.COLON_SPACE + e2.getMessage(), e2);
                }
            }
            return Boolean.FALSE;
        }

        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - this.renewFileStartTime;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("startTime", this.renewFileStartTime);
                jSONObject.put("endTime", jCurrentTimeMillis);
                jSONObject.put("totalTime", j2);
                jSONObject.put(HexAttribute.HEX_ATTR_FILENAME, this.fileName);
            } catch (JSONException unused) {
            }
            RemoteAssetService.fileDownloadTimes.put(jSONObject);
            DownloadCallback downloadCallback = this.downloadCallback;
            if (downloadCallback != null) {
                downloadCallback.onDownload(bool.booleanValue(), this.location, this.remoteAssetService.otaServices.getFileProviderService().hyperFileUtil.appendSdkNameAndVersion(this.fileName));
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "RemoteAssetService$AssetDownloadTask#onPostExecute", null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod(null, "RemoteAssetService$AssetDownloadTask#onPostExecute", null);
            }
            onPostExecute((Boolean) obj);
            TraceMachine.exitMethod();
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "RemoteAssetService$AssetDownloadTask#doInBackground", null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod(null, "RemoteAssetService$AssetDownloadTask#doInBackground", null);
            }
            Boolean boolDoInBackground = doInBackground((Void[]) objArr);
            TraceMachine.exitMethod();
            return boolDoInBackground;
        }
    }

    private boolean getContent(@NonNull Context context, String str, long j2) throws Exception {
        return getContent(context, str, null, j2);
    }

    public boolean getContent(@NonNull Context context, String str) throws Exception {
        return getContent(context, str, getAssetTtl());
    }
}
