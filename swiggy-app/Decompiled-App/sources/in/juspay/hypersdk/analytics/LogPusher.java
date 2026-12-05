package in.juspay.hypersdk.analytics;

import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.appsflyer.AppsFlyerProperties;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.juspay.airborne.network.JuspayHttpsResponse;
import in.juspay.airborne.services.Workspace;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hyper.core.JuspayCoreLib;
import in.juspay.hyper.core.JuspayLogger;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.security.EncryptionHelper;
import in.juspay.hypersdk.security.JOSEUtils;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.hypersdk.utils.network.HyperNetUtils;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimerTask;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class LogPusher {
    private static final String TAG = "LogPusher";

    @NonNull
    private final JSONArray logChannelsConfig;

    @NonNull
    private final LogConfig logConfig;

    @NonNull
    private final Workspace workspace;
    private int logFlushTimerTaskErrorCounter = 0;
    private int setHeaderParametersErrorCounter = 0;
    private boolean isSandboxEnv = false;
    private boolean stopPushingLogs = false;

    @NonNull
    private final Map<String, LogChannel> channels = new HashMap();

    public static class IterableJSONArray implements Iterable<JSONObject> {
        JSONArray original;

        public IterableJSONArray(JSONArray jSONArray) {
            this.original = jSONArray;
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<JSONObject> iterator() {
            return new Iterator<JSONObject>() { // from class: in.juspay.hypersdk.analytics.LogPusher.IterableJSONArray.1
                int curr = 0;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.curr < IterableJSONArray.this.original.length();
                }

                @Override // java.util.Iterator
                public JSONObject next() {
                    try {
                        JSONArray jSONArray = IterableJSONArray.this.original;
                        int i2 = this.curr;
                        this.curr = i2 + 1;
                        return jSONArray.optJSONObject(i2);
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        return null;
                    }
                }

                @Override // java.util.Iterator
                public void remove() {
                }
            };
        }
    }

    public class LogPushTimerTask extends TimerTask {
        private static final String TAG = "LogPushTimerTask";

        @NonNull
        private final Map<String, LogChannel> channels;
        private int getLogsToPushErrorCounter;
        private boolean isExceptionTracked;

        @NonNull
        private final LogConfig logConfig;

        @NonNull
        private final AtomicInteger logPushIteration;
        private int logPushTimerTaskErrorCounter;

        @NonNull
        private final Workspace workspace;

        private LogPushTimerTask(@NonNull Workspace workspace, @NonNull LogConfig logConfig, Map<String, LogChannel> map) {
            this.isExceptionTracked = false;
            this.logPushIteration = new AtomicInteger(1);
            this.getLogsToPushErrorCounter = 0;
            this.logPushTimerTaskErrorCounter = 0;
            this.workspace = workspace;
            this.logConfig = logConfig;
            this.channels = map;
        }

        private void acknowledgeLogsPushed(int i2, LogChannel logChannel) {
            while (i2 > 0) {
                try {
                    logChannel.pollLogsQueue();
                    i2--;
                } catch (Exception e2) {
                    this.logPushTimerTaskErrorCounter++;
                    if (this.logPushTimerTaskErrorCounter <= 2) {
                        SdkTracker.trackAndLogBootException(TAG, "action", "system", Labels.System.LOG_PUSHER, "Exception in removal of logs from persisted Queue file", e2);
                        return;
                    } else {
                        JuspayLogger.e(TAG, "Exception in removal of logs from persisted Queue file", e2);
                        return;
                    }
                }
            }
        }

        private JSONArray getLogsToPush(LogChannel logChannel) {
            JSONArray jSONArray = new JSONArray();
            Iterator<byte[]> it = logChannel.getLogsQueue().iterator();
            while (true) {
                if ((logChannel.getBatchCount() != -1 && jSONArray.length() >= logChannel.getBatchCount()) || !it.hasNext()) {
                    break;
                }
                try {
                    jSONArray.put(new JSONObject(new String(it.next())));
                } catch (JSONException e2) {
                    it.remove();
                    int i2 = this.getLogsToPushErrorCounter + 1;
                    this.getLogsToPushErrorCounter = i2;
                    if (i2 <= 2) {
                        SdkTracker.trackAndLogBootException(TAG, "action", "system", Labels.System.LOG_PUSHER, "Bad JSON while reading the Persisted Queue for Logs", e2);
                    } else {
                        JuspayLogger.e(TAG, "Bad JSON while reading the Persisted Queue for Logs", e2);
                    }
                }
            }
            return jSONArray;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$pushAllLogs$0() {
            for (Map.Entry<String, LogChannel> entry : this.channels.entrySet()) {
                pushAllLogsUtil(entry.getValue(), entry.getKey());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$1() {
            LogConfig logConfig = this.logConfig;
            if (logConfig.shouldPush && LogUtils.isMinMemoryAvailable(logConfig).booleanValue()) {
                int andIncrement = this.logPushIteration.getAndIncrement();
                for (Map.Entry<String, LogChannel> entry : this.channels.entrySet()) {
                    LogChannel value = entry.getValue();
                    String key = entry.getKey();
                    if (andIncrement % value.getPriority() == 0) {
                        pushAllLogsUtil(value, key);
                    }
                }
            }
        }

        private void pushAllLogsUtil(LogChannel logChannel, String str) {
            Workspace workspace;
            int fromSharedPreference = LogUtils.getFromSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_READING_FILE, str), this.workspace);
            int fromSharedPreference2 = LogUtils.getFromSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_WRITING_FILE, str), this.workspace);
            if (JuspayCoreLib.getApplicationContext() != null && (fromSharedPreference2 - fromSharedPreference) + 1 > this.logConfig.maxFilesAllowed) {
                while (true) {
                    int i2 = (fromSharedPreference2 - fromSharedPreference) + 1;
                    int i3 = this.logConfig.numFilesToLeaveIfMaxFilesExceeded;
                    workspace = this.workspace;
                    if (i2 <= i3) {
                        break;
                    }
                    File fileOpenInCache = workspace.openInCache(LogConstants.PERSISTENT_LOGS_FILE + str + fromSharedPreference + ".dat");
                    if (fileOpenInCache != null) {
                        try {
                            fileOpenInCache.delete();
                        } catch (Exception unused) {
                        }
                    }
                    fromSharedPreference++;
                }
                workspace.writeToSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_READING_FILE, str), String.valueOf(fromSharedPreference));
            }
            while (!logChannel.getLogsQueue().isEmpty()) {
                try {
                    JSONArray logsToPush = getLogsToPush(logChannel);
                    if (logsToPush.length() > 0) {
                        int iPushLogsToServer = LogPusher.this.pushLogsToServer(logsToPush, logChannel);
                        if (iPushLogsToServer == 200 || (logChannel.getRetryAttempts() != -1 && logChannel.getCurrentBatchRetryAttempts() >= logChannel.getRetryAttempts())) {
                            logChannel.setCurrentBatchRetryAttempts(0);
                            acknowledgeLogsPushed(logsToPush.length(), logChannel);
                        }
                        SdkTracker.trackBootAction("system", "error", Labels.System.LOG_PUSHER, "error_response", "" + iPushLogsToServer);
                        logChannel.setCurrentBatchRetryAttempts(logChannel.getCurrentBatchRetryAttempts() + 1);
                        return;
                    }
                } catch (Exception e2) {
                    if (!this.isExceptionTracked) {
                        SdkTracker.trackAndLogBootException(TAG, "action", "system", Labels.System.LOG_PUSHER, "Error while creating the payload to post", e2);
                    }
                    this.isExceptionTracked = true;
                }
            }
            int fromSharedPreference3 = LogUtils.getFromSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_WRITING_FILE, str), this.workspace);
            if (JuspayCoreLib.getApplicationContext() != null) {
                for (int fromSharedPreference4 = LogUtils.getFromSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_READING_FILE, str), this.workspace); fromSharedPreference4 <= fromSharedPreference3; fromSharedPreference4++) {
                    this.workspace.openInCache(LogConstants.PERSISTENT_LOGS_FILE + str + fromSharedPreference4 + ".dat").delete();
                }
            }
            this.workspace.writeToSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_READING_FILE, str), String.valueOf(0));
            this.workspace.writeToSharedPreference(w.k(LogConstants.PERSISTENT_LOGS_WRITING_FILE, str), String.valueOf(0));
        }

        public void pushAllLogs() {
            ExecutorManager.runOnLogsPool(new c(this, 1));
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ExecutorManager.runOnLogsPool(new c(this, 0));
        }
    }

    public LogPusher(@NonNull Workspace workspace, @NonNull LogConfig logConfig) {
        this.workspace = workspace;
        this.logConfig = logConfig;
        this.logChannelsConfig = logConfig.logChannelsConfig;
    }

    private boolean addChannel(String str, int i2, long j2, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, Map<String, String> map, int i3, String str4, String str5) {
        boolean zContainsKey = this.channels.containsKey(str);
        LogChannel logChannelMakeChannel = makeChannel(str, i2, j2, str2, str3, jSONObject, jSONObject2, map, i3, str4, str5);
        this.channels.put(str, logChannelMakeChannel);
        if (!zContainsKey) {
            String fromSharedPreference = this.workspace.getFromSharedPreference(LogConstants.LOG_CHANNEL_NAMES, "");
            this.workspace.writeToSharedPreference(LogConstants.LOG_CHANNEL_NAMES, l.v(l.y(fromSharedPreference), fromSharedPreference.length() != 0 ? "," : "", str));
        }
        this.workspace.writeToSharedPreference(w.k("LOG_CHANNEL_INFO_", str), logChannelMakeChannel.toString());
        return true;
    }

    private String getEndPoint(LogChannel logChannel) {
        return this.isSandboxEnv ? logChannel.getEndpointSBX() : logChannel.getEndPointProd();
    }

    private JSONArray getLogChannels(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = new JSONArray();
        if (jSONObject.has("channels")) {
            jSONArray2 = jSONObject.optJSONArray("channels");
        }
        if ((jSONArray2 == null || jSONArray2.length() == 0) && jSONObject.has(AppsFlyerProperties.CHANNEL)) {
            if (jSONArray2 == null) {
                jSONArray2 = new JSONArray();
            }
            jSONArray2.put(jSONObject.optString(AppsFlyerProperties.CHANNEL, "default"));
        }
        if (jSONArray2 != null && jSONArray2.length() != 0) {
            return jSONArray2;
        }
        if (this.logConfig.defaultChannels != null) {
            JSONArray jSONArray3 = this.logConfig.defaultChannels;
            jSONArray = new JSONArray(jSONArray3 == null ? jSONArray3.toString() : JSONArrayInstrumentation.toString(jSONArray3));
        } else {
            jSONArray = new JSONArray();
        }
        jSONArray.put("default");
        return jSONArray;
    }

    private RSAPublicKey getLogEncryptionKey(LogChannel logChannel) {
        try {
            return JOSEUtils.JWKtoRSAPublicKey(this.isSandboxEnv ? logChannel.getKeySBX() : logChannel.getKeyProd());
        } catch (Exception unused) {
            return null;
        }
    }

    private static String getLogEncryptionLevel(LogChannel logChannel) {
        return logChannel.getEncryptionLevel();
    }

    private List<String> getSNRanges(JSONArray jSONArray) {
        TreeSet treeSet = new TreeSet();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                int i3 = jSONArray.getJSONObject(i2).getInt("sn");
                if (treeSet.contains(Integer.valueOf(i3))) {
                    JuspayLogger.w(TAG, "Duplicate SN in logs: " + i3);
                }
                treeSet.add(Integer.valueOf(i3));
            } catch (JSONException e2) {
                kotlinx.io.a.n(e2);
                return null;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!treeSet.isEmpty()) {
            int iIntValue = ((Integer) treeSet.first()).intValue();
            Iterator it = treeSet.tailSet(Integer.valueOf(((Integer) treeSet.first()).intValue() + 1)).iterator();
            int i4 = iIntValue;
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (iIntValue + 1 != iIntValue2) {
                    arrayList.add(i4 + "-" + iIntValue);
                    i4 = iIntValue2;
                }
                iIntValue = iIntValue2;
            }
            arrayList.add(i4 + "-" + iIntValue);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:44:0x013d A[Catch: Exception -> 0x014d, TRY_LEAVE, TryCatch #1 {Exception -> 0x014d, blocks: (B:3:0x0008, B:4:0x000c, B:6:0x0012, B:42:0x0134, B:44:0x013d), top: B:53:0x0008 }] */
    public /* synthetic */ void lambda$addLogLines$2(Iterable iterable) {
        Iterator it;
        Exception exc;
        int i2;
        String string;
        int i3;
        try {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObject = (JSONObject) it2.next();
                try {
                    if (!shouldDropLog(jSONObject)) {
                        JSONArray logChannels = getLogChannels(jSONObject);
                        int i4 = 0;
                        while (i4 < logChannels.length()) {
                            String string2 = logChannels.getString(i4);
                            if (this.channels.containsKey(string2)) {
                                LogChannel channelObject = getChannelObject(string2);
                                int fromSharedPreference = LogUtils.getFromSharedPreference(LogConstants.PERSISTENT_LOGS_WRITING_FILE + string2, this.workspace);
                                if (fromSharedPreference == -1) {
                                    fromSharedPreference = 0;
                                }
                                if (channelObject != null) {
                                    String str = jSONObject + LogConstants.LOG_DELIMITER;
                                    Charset charset = StandardCharsets.UTF_8;
                                    byte[] bytes = str.getBytes(charset);
                                    long length = this.workspace.openInCache(LogConstants.PERSISTENT_LOGS_FILE + string2 + fromSharedPreference + ".dat").length();
                                    if (jSONObject == null) {
                                        try {
                                            string = jSONObject.toString();
                                        } catch (Exception e2) {
                                            exc = e2;
                                            it = it2;
                                            i2 = this.logFlushTimerTaskErrorCounter + 1;
                                            this.logFlushTimerTaskErrorCounter = i2;
                                            if (i2 <= 2) {
                                                SdkTracker.trackAndLogBootException(TAG, "action", "system", Labels.System.LOG_PUSHER, "Exception while flushing the logs to persisted queue file", exc);
                                            }
                                            it2 = it;
                                        }
                                    } else {
                                        string = JSONObjectInstrumentation.toString(jSONObject);
                                    }
                                    channelObject.addToLogsQueue(string.getBytes(charset));
                                    it = it2;
                                    long length2 = length + ((long) bytes.length);
                                    try {
                                        LogConfig logConfig = this.logConfig;
                                        if (length2 <= logConfig.maxLogFileSize) {
                                            FileOutputStream fileOutputStream = new FileOutputStream(this.workspace.openInCache(LogConstants.PERSISTENT_LOGS_FILE + string2 + fromSharedPreference + ".dat"), true);
                                            fileOutputStream.write(bytes);
                                            fileOutputStream.close();
                                        } else {
                                            i3 = i4;
                                            if (bytes.length <= logConfig.maxLogLineSize) {
                                                this.workspace.writeToSharedPreference(LogConstants.PERSISTENT_LOGS_WRITING_FILE + string2, String.valueOf(fromSharedPreference));
                                                FileOutputStream fileOutputStream2 = new FileOutputStream(this.workspace.openInCache(LogConstants.PERSISTENT_LOGS_FILE + string2 + fromSharedPreference + ".dat"), true);
                                                fileOutputStream2.write(bytes);
                                                fileOutputStream2.close();
                                            }
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        exc = e;
                                        i2 = this.logFlushTimerTaskErrorCounter + 1;
                                        this.logFlushTimerTaskErrorCounter = i2;
                                        if (i2 <= 2) {
                                            SdkTracker.trackAndLogBootException(TAG, "action", "system", Labels.System.LOG_PUSHER, "Exception while flushing the logs to persisted queue file", exc);
                                        }
                                        it2 = it;
                                    }
                                } else {
                                    it = it2;
                                }
                                i3 = i4;
                            } else {
                                it = it2;
                                i3 = i4;
                            }
                            i4 = i3 + 1;
                            it2 = it;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    it = it2;
                }
            }
        } catch (Exception e5) {
            int i5 = this.logFlushTimerTaskErrorCounter + 1;
            this.logFlushTimerTaskErrorCounter = i5;
            if (i5 <= 2) {
                SdkTracker.trackAndLogBootException(TAG, "action", "system", Labels.System.LOG_PUSHER, "Exception while flushing the logs to persisted queue file", e5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addLogsFromSessioniser$1(Queue queue) {
        try {
            if (this.logConfig.shouldPush) {
                Iterator it = queue.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = (JSONObject) it.next();
                    if (!shouldDropLog(jSONObject)) {
                        JSONArray logChannels = getLogChannels(jSONObject);
                        for (int i2 = 0; i2 < logChannels.length(); i2++) {
                            String string = logChannels.getString(i2);
                            if (this.channels.containsKey(string)) {
                                LogChannel channelObject = getChannelObject(string);
                                byte[] bytes = (jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).getBytes(StandardCharsets.UTF_8);
                                if (bytes.length <= this.logConfig.maxLogLineSize) {
                                    channelObject.addToLogsQueue(bytes);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addLogsToPersistedQueue$0(JSONObject jSONObject) {
        if (this.logConfig.shouldPush) {
            try {
                if (JuspayCoreLib.getApplicationContext() != null) {
                    File file = new File(JuspayCoreLib.getApplicationContext().getCacheDir(), LogConstants.CRASH_LOGS_FILE);
                    StringBuilder sb = new StringBuilder();
                    sb.append(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
                    sb.append(LogConstants.LOG_DELIMITER);
                    byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
                    if (bytes.length < this.logConfig.maxLogLineSize) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                        fileOutputStream.write(bytes);
                        fileOutputStream.close();
                    }
                }
            } catch (Exception e2) {
                JuspayLogger.e(TAG, "addLogsToPersistedQueue failed", e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeaders$3(String str, JSONObject jSONObject) {
        LogChannel channelObject = getChannelObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                channelObject.getHeaders().put(next, jSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLogHeaderValues$4(String str, JSONObject jSONObject) {
        LogChannel channelObject = getChannelObject(str);
        try {
            for (Map.Entry<String, String> entry : (!"default".equals(str) ? channelObject.getHeaders() : LogUtils.toMap(this.logConfig.logHeaders)).entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                int iIndexOf = value.indexOf(36);
                int iIndexOf2 = value.indexOf(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
                int iLastIndexOf = value.lastIndexOf(125);
                if (iIndexOf != -1 && iIndexOf2 != -1 && iLastIndexOf != -1 && iIndexOf2 - iIndexOf == 1 && iIndexOf2 < iLastIndexOf) {
                    String strSubstring = value.substring(iIndexOf2 + 1, iLastIndexOf);
                    String str2 = "${" + strSubstring + "}";
                    if (jSONObject.has(strSubstring)) {
                        value = value.replace(str2, jSONObject.optString(strSubstring));
                    }
                }
                channelObject.getHeaders().put(key, value);
            }
        } catch (Exception unused) {
            int i2 = this.setHeaderParametersErrorCounter + 1;
            this.setHeaderParametersErrorCounter = i2;
            if (i2 <= 2) {
                SdkTracker.trackBootAction(LogSubCategory.LifeCycle.HYPER_SDK, "warning", Labels.System.LOG_PUSHER, "sdk_config", "Unable log header properties in log headers");
            }
        }
    }

    private LogChannel makeChannel(String str, int i2, long j2, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, Map<String, String> map, int i3, String str4, String str5) {
        return new LogChannel(i2, j2, str, str2, str3, jSONObject, jSONObject2, map, i3, str4, str5);
    }

    private void pushAllFiles(int i2, int i3, LogChannel logChannel) {
        while (i2 <= i3) {
            File fileOpenInCache = this.workspace.openInCache(LogConstants.PERSISTENT_LOGS_FILE + logChannel.getChannelName() + i2 + ".dat");
            if (fileOpenInCache != null) {
                if (fileOpenInCache.exists() && LogUtils.isFileEligibleToPush(fileOpenInCache, this.logConfig)) {
                    pushFileContentToServer(fileOpenInCache, logChannel);
                } else {
                    fileOpenInCache.delete();
                }
            }
            i2++;
        }
        if (JuspayCoreLib.getApplicationContext() != null) {
            LogChannel channelObject = getChannelObject("default");
            File fileOpenInCache2 = this.workspace.openInCache(LogConstants.CRASH_LOGS_FILE);
            if (fileOpenInCache2.exists() && LogUtils.isFileEligibleToPush(fileOpenInCache2, this.logConfig)) {
                pushFileContentToServer(fileOpenInCache2, channelObject);
            } else {
                fileOpenInCache2.delete();
            }
        }
    }

    private void pushFileContentToServer(File file, LogChannel logChannel) {
        if (file != null) {
            Queue<JSONObject> logsFromFile = LogUtils.getLogsFromFile(file);
            try {
                JSONArray jSONArray = new JSONArray();
                boolean z = true;
                while (logsFromFile.size() > 0) {
                    while (true) {
                        if ((logChannel.getBatchCount() != -1 && jSONArray.length() >= logChannel.getBatchCount()) || logsFromFile.size() <= 0) {
                            break;
                        } else {
                            jSONArray.put(logsFromFile.poll());
                        }
                    }
                    if (pushLogsToServer(jSONArray, logChannel) != 200) {
                        z = false;
                    }
                    jSONArray = new JSONArray();
                }
                if (z) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int pushLogsToServer(JSONArray jSONArray, LogChannel logChannel) throws JSONException {
        JuspayHttpsResponse juspayHttpsResponse;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", jSONArray);
        byte[] bytes = JSONObjectInstrumentation.toString(jSONObject).getBytes(StandardCharsets.UTF_8);
        String logEncryptionLevel = getLogEncryptionLevel(logChannel);
        RSAPublicKey logEncryptionKey = getLogEncryptionKey(logChannel);
        HyperNetUtils hyperNetUtils = new HyperNetUtils(JuspayCoreLib.getApplicationContext(), 10000, 10000);
        Map<String, String> headers = logChannel.getHeaders();
        if (JuspayCoreLib.isAppDebuggable()) {
            List<String> sNRanges = getSNRanges(jSONArray);
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = sNRanges.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) ",");
                }
            }
            headers.put("x-jp-sn-ranges", sb.toString());
        }
        headers.put("x-logscount", String.valueOf(jSONArray.length()));
        headers.put(AppsFlyerProperties.CHANNEL, logChannel.getChannelName());
        if ("encryption".equals(logEncryptionLevel) && logEncryptionKey != null) {
            juspayHttpsResponse = new JuspayHttpsResponse(hyperNetUtils.doPost(new URL(getEndPoint(logChannel)), EncryptionHelper.gzipThenEncrypt(bytes, logEncryptionKey), "application/x-godel-gzip-pubkey-encrypted", headers, new JSONObject(), null));
        } else if ("gzip".equals(logEncryptionLevel)) {
            byte[] bArrGzipContent = Utils.gzipContent(bytes);
            headers.put("Content-Encoding", "gzip");
            juspayHttpsResponse = new JuspayHttpsResponse(hyperNetUtils.doPost(new URL(getEndPoint(logChannel)), bArrGzipContent, Constants.Network.ContentType.GZIP, headers, new JSONObject(), null));
        } else {
            juspayHttpsResponse = new JuspayHttpsResponse(hyperNetUtils.doPost(new URL(getEndPoint(logChannel)), bytes, "application/json", headers, new JSONObject(), null));
        }
        return juspayHttpsResponse.responseCode;
    }

    public boolean addChannelFromJS(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return addChannel(str2, jSONObject.optInt("retryAttempts", this.logConfig.maxRetryPerBatch), jSONObject.optLong("batchCount", this.logConfig.maxLogsPerPush), jSONObject.optString("logsUrlKey", this.logConfig.prodLogUrl), jSONObject.optString("logsUrlKeySandbox", this.logConfig.sandboxLogUrl), jSONObject.has("publicKey") ? jSONObject.getJSONObject("publicKey") : this.logConfig.publicKey, jSONObject.has("publicKeySandbox") ? jSONObject.getJSONObject("publicKeySandbox") : this.logConfig.publicKeySandbox, jSONObject.has("channelHeaders") ? LogUtils.toMap(jSONObject.getJSONObject("channelHeaders")) : new HashMap<>(), jSONObject.optInt(HexAttribute.HEX_ATTR_THREAD_PRI, this.logConfig.defaultPriority), jSONObject.optString(PaymentConstants.ENV, "all"), jSONObject.optString("encryptionLevel", this.logConfig.encryptionLevel));
        } catch (JSONException unused) {
            return false;
        }
    }

    public void addLogLines(JSONArray jSONArray) {
        if (this.stopPushingLogs || !this.logConfig.shouldPush) {
            return;
        }
        addLogLines(new IterableJSONArray(jSONArray));
    }

    public void addLogsFromSessioniser(Queue<JSONObject> queue) {
        ExecutorManager.runOnLogsPool(new com.moengage.campaigns.core.internal.ulink.d(11, this, queue));
    }

    public void addLogsToPersistedQueue(JSONObject jSONObject) {
        ExecutorManager.runOnLogsPool(new com.moengage.campaigns.core.internal.ulink.d(10, this, jSONObject));
    }

    public LogPushTimerTask createPusherTask() {
        return new LogPushTimerTask(this.workspace, this.logConfig, this.channels);
    }

    public String[] getChannelNames() {
        return (String[]) this.channels.keySet().toArray(new String[0]);
    }

    public LogChannel getChannelObject(String str) {
        boolean zContainsKey = this.channels.containsKey(str);
        Map<String, LogChannel> map = this.channels;
        return zContainsKey ? map.get(str) : map.get("default");
    }

    public void loadSavedChannels() {
        int i2;
        LogChannel logChannelMakeChannel;
        if (this.logConfig.shouldPush) {
            int i3 = 0;
            if (this.logChannelsConfig != null) {
                for (int i4 = 0; i4 < this.logChannelsConfig.length(); i4++) {
                    try {
                        JSONObject jSONObject = this.logChannelsConfig.getJSONObject(i4);
                        addChannelFromJS(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), jSONObject.getString(AppsFlyerProperties.CHANNEL));
                    } catch (JSONException unused) {
                    }
                }
            }
            String[] strArrSplit = this.workspace.getFromSharedPreference(LogConstants.LOG_CHANNEL_NAMES, "").split(",");
            this.workspace.writeToSharedPreference(LogConstants.LOG_CHANNEL_NAMES, "");
            LogConfig logConfig = this.logConfig;
            int i5 = logConfig.maxRetryPerBatch;
            long j2 = logConfig.maxLogsPerPush;
            String str = logConfig.prodLogUrl;
            String str2 = logConfig.sandboxLogUrl;
            JSONObject jSONObject2 = logConfig.publicKey;
            JSONObject jSONObject3 = logConfig.publicKeySandbox;
            HashMap map = new HashMap();
            LogConfig logConfig2 = this.logConfig;
            addChannel("default", i5, j2, str, str2, jSONObject2, jSONObject3, map, logConfig2.defaultPriority, "all", logConfig2.encryptionLevel);
            LogChannel channelObject = getChannelObject("default");
            int length = strArrSplit.length;
            while (i3 < length) {
                int i6 = length;
                String str3 = strArrSplit[i3];
                String fromSharedPreference = this.workspace.getFromSharedPreference("LOG_CHANNEL_INFO_" + str3, "");
                if (!this.channels.containsKey(str3)) {
                    this.workspace.removeFromSharedPreference("LOG_CHANNEL_INFO_" + str3);
                }
                if (fromSharedPreference.length() != 0) {
                    try {
                        JSONObject jSONObject4 = new JSONObject(fromSharedPreference);
                        try {
                            str3 = str3;
                            i2 = i6;
                            try {
                                logChannelMakeChannel = makeChannel(str3, jSONObject4.optInt("retryAttempts", this.logConfig.maxRetryPerBatch), jSONObject4.optLong("batchCount", this.logConfig.maxLogsPerPush), jSONObject4.optString("logsUrlKey", this.logConfig.prodLogUrl), jSONObject4.optString("logsUrlKeySandbox", this.logConfig.sandboxLogUrl), jSONObject4.getJSONObject("publicKey"), jSONObject4.getJSONObject("publicKeySandbox"), LogUtils.toMap(new JSONObject(jSONObject4.getString("headers"))), jSONObject4.optInt(HexAttribute.HEX_ATTR_THREAD_PRI, this.logConfig.defaultPriority), jSONObject4.optString(PaymentConstants.ENV, "all"), jSONObject4.optString("encryptionLevel", this.logConfig.encryptionLevel));
                            } catch (JSONException unused2) {
                                logChannelMakeChannel = null;
                            }
                        } catch (JSONException unused3) {
                            str3 = str3;
                            i2 = i6;
                        }
                    } catch (JSONException unused4) {
                    }
                } else {
                    i2 = i6;
                    logChannelMakeChannel = null;
                }
                if (logChannelMakeChannel == null) {
                    LogConfig logConfig3 = this.logConfig;
                    logChannelMakeChannel = makeChannel(str3, logConfig3.maxRetryPerBatch, logConfig3.maxLogsPerPush, logConfig3.prodLogUrl, logConfig3.sandboxLogUrl, channelObject.getKeyProd(), channelObject.getKeySBX(), channelObject.getHeaders(), 1, "all", this.logConfig.encryptionLevel);
                }
                pushOldChannelLogs(logChannelMakeChannel);
                i3++;
                length = i2;
            }
            LogConfig logConfig4 = this.logConfig;
            pushOldChannelLogs(makeChannel("", logConfig4.maxRetryPerBatch, logConfig4.maxLogsPerPush, logConfig4.prodLogUrl, logConfig4.sandboxLogUrl, channelObject.getKeyProd(), channelObject.getKeySBX(), channelObject.getHeaders(), 1, "all", this.logConfig.encryptionLevel));
        }
    }

    public void pushOldChannelLogs(LogChannel logChannel) {
        int fromSharedPreference = LogUtils.getFromSharedPreference(LogConstants.PERSISTENT_LOGS_READING_FILE + logChannel.getChannelName(), this.workspace);
        int i2 = 0;
        if (fromSharedPreference == -1) {
            this.workspace.writeToSharedPreference(LogConstants.PERSISTENT_LOGS_READING_FILE + logChannel.getChannelName(), String.valueOf(0));
            fromSharedPreference = 0;
        }
        int fromSharedPreference2 = LogUtils.getFromSharedPreference(LogConstants.PERSISTENT_LOGS_WRITING_FILE + logChannel.getChannelName(), this.workspace);
        if (fromSharedPreference2 == -1) {
            this.workspace.writeToSharedPreference(LogConstants.PERSISTENT_LOGS_WRITING_FILE + logChannel.getChannelName(), String.valueOf(0));
        } else {
            i2 = fromSharedPreference2;
        }
        pushAllFiles(fromSharedPreference, i2, logChannel);
    }

    public void setEndPointSandbox(Boolean bool) {
        this.isSandboxEnv = bool.booleanValue();
    }

    public void setHeaders(JSONObject jSONObject, String str) {
        ExecutorManager.runOnLogsPool(new b(this, str, jSONObject, 0));
    }

    public void setLogHeaderValues(JSONObject jSONObject, String str) {
        ExecutorManager.runOnLogsPool(new b(this, str, jSONObject, 1));
    }

    public void setLogHeaderValuesForChannels(JSONObject jSONObject) {
        if (this.logChannelsConfig != null) {
            for (int i2 = 0; i2 < this.logChannelsConfig.length(); i2++) {
                try {
                    setLogHeaderValues(jSONObject, this.logChannelsConfig.getJSONObject(i2).getString(AppsFlyerProperties.CHANNEL));
                } catch (JSONException unused) {
                }
            }
        }
        setLogHeaderValues(jSONObject, "default");
    }

    public void setPushState(boolean z) {
        this.stopPushingLogs = !z;
    }

    public boolean shouldDropLog(JSONObject jSONObject) {
        try {
            if (jSONObject.has(AppsFlyerProperties.CHANNEL)) {
                return !this.channels.containsKey(jSONObject.getString(AppsFlyerProperties.CHANNEL));
            }
            return false;
        } catch (JSONException unused) {
            return false;
        }
    }

    public void addLogLines(Iterable<JSONObject> iterable) {
        if (this.stopPushingLogs) {
            return;
        }
        ExecutorManager.runOnLogsPool(new com.moengage.campaigns.core.internal.ulink.d(12, this, iterable));
    }
}
