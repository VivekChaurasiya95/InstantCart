package in.juspay.airborne.services;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import defpackage.w;
import in.juspay.airborne.utils.OTAUtils;
import in.juspay.hyperutil.FileUtilCallback;
import in.juspay.hyperutil.HyperFileUtil;
import in.juspay.hyperutil.TrackerCallback;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.io.a;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class FileProviderService {
    private static final String LOG_TAG = "FileProviderService";
    final HyperFileUtil hyperFileUtil;

    @NonNull
    private final OTAServices otaServices;

    @NonNull
    private final Map<String, String> fileCache = new HashMap();

    @NonNull
    private final List<String> fileCacheWhiteList = new ArrayList();
    private final boolean shouldCheckInternalAssets = true;

    public enum Mode {
        NEW,
        RE_OPEN
    }

    public FileProviderService(@NonNull final OTAServices oTAServices) {
        this.otaServices = oTAServices;
        this.hyperFileUtil = new HyperFileUtil(oTAServices.getCleanUpValue(), new FileUtilCallback() { // from class: in.juspay.airborne.services.FileProviderService.1
            @Override // in.juspay.hyperutil.FileUtilCallback
            public boolean copyFile(@NotNull File file, @NotNull File file2) {
                return FileProviderService.this.copyFile(file, file2);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            public boolean deleteFile(@NotNull File file) {
                return FileProviderService.this.deleteFile(file);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            @NotNull
            public InputStream getAssetFileAsInputStream(@NotNull String str) throws IOException {
                return FileProviderService.this.openAsset(str);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            @NonNull
            public byte[] getFileInAssets(@NotNull String str) throws RuntimeException {
                return FileProviderService.this.getAssetFileAsByte(str);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            @NonNull
            public File getFileInInternalStorage(@NotNull String str) {
                return FileProviderService.this.getFileFromInternalStorageInternal(str);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            @NonNull
            public JSONObject getMetadata(@NotNull String str) throws JSONException {
                return oTAServices.getRemoteAssetService().getMetadata(str);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            @NonNull
            public byte[] readFileFromInternalStorage(@NotNull String str) throws RuntimeException, FileNotFoundException {
                return FileProviderService.this.getInternalStorageFileAsByte(str);
            }

            @Override // in.juspay.hyperutil.FileUtilCallback
            public void resetMetadata(@NonNull String str) {
                try {
                    oTAServices.getRemoteAssetService().resetMetadata(str);
                } catch (JSONException e2) {
                    oTAServices.getTrackerCallback().trackException("action", "system", "file_provider_service", w.k("Couldn't reset metadata for file name ", str), e2);
                }
            }
        }, new TrackerCallback() { // from class: in.juspay.airborne.services.FileProviderService.2
            @Override // in.juspay.hyperutil.TrackerCallback
            public void track(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull JSONObject jSONObject) {
                oTAServices.getTrackerCallback().track(str, str2, str3, str4, str5, jSONObject);
            }

            @Override // in.juspay.hyperutil.TrackerCallback
            public void trackAndLogException(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull Throwable th) {
                oTAServices.getTrackerCallback().trackAndLogException(str, str2, str3, str4, str5, th);
            }

            @Override // in.juspay.hyperutil.TrackerCallback
            public void trackException(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Throwable th) {
                oTAServices.getTrackerCallback().trackException(str, str2, str3, str4, th);
            }
        });
    }

    private void cacheFile(String str, String str2) {
        this.fileCache.put(str, str2);
        LogInstrumentation.d(LOG_TAG, "Caching file: " + str);
    }

    private void deleteAndRemoveMetadata(String str) {
        try {
            getFileFromInternalStorageInternal(str).delete();
            this.otaServices.getRemoteAssetService().resetMetadata(str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deleteFile(File file) {
        try {
            return file.isDirectory() ? OTAUtils.deleteRecursive(file) : file.delete();
        } catch (Exception e2) {
            this.otaServices.getTrackerCallback().trackException("action", "system", "file_provider_service", "Error while deleting file " + file.getAbsolutePath(), e2);
            return false;
        }
    }

    private void deleteFileFromCache(String str) {
        if (isFileCached(str)) {
            this.fileCache.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File getFileFromInternalStorageInternal(String str) {
        LogInstrumentation.d(LOG_TAG, "Getting file from internal storage. Filename: " + str);
        File fileOpen = this.otaServices.getWorkspace().open(str);
        File parentFile = fileOpen.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        return fileOpen;
    }

    private boolean isFileCached(String str) {
        return this.fileCache.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InputStream openAsset(String str) throws IOException {
        return this.otaServices.getWorkspace().openAsset(str);
    }

    private void readFromInputStream(ByteArrayOutputStream byteArrayOutputStream, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        }
    }

    public void addToFileCacheWhiteList(String str) {
        this.fileCacheWhiteList.add(str);
    }

    public boolean copyFile(File file, File file2) {
        try {
            LogInstrumentation.d(LOG_TAG, "copyFile: " + file.getAbsolutePath() + "   " + file2.getAbsolutePath());
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    return true;
                } catch (Exception e2) {
                    this.otaServices.getTrackerCallback().trackException("action", "system", "file_provider_service", "Files.copy failed: " + file.getName(), e2);
                }
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                fileInputStream.close();
                throw th4;
            }
        } catch (FileNotFoundException e3) {
            this.otaServices.getTrackerCallback().trackException("action", "system", "file_provider_service", "File not found: " + file.getName(), e3);
            return false;
        } catch (Exception e4) {
            this.otaServices.getTrackerCallback().trackException("action", "system", "file_provider_service", "Exception: " + file.getName(), e4);
            return false;
        }
    }

    public boolean deleteFileFromInternalStorage(String str) {
        if (!this.otaServices.getFromAirborne()) {
            return this.hyperFileUtil.deleteFileFromInternalStorage(str);
        }
        in.juspay.airborne.TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        RemoteAssetService remoteAssetService = this.otaServices.getRemoteAssetService();
        File fileFromInternalStorageInternal = getFileFromInternalStorageInternal(str);
        if (!fileFromInternalStorageInternal.exists()) {
            LogInstrumentation.e(LOG_TAG, str + " not found");
            return false;
        }
        LogInstrumentation.d(LOG_TAG, "Deleting " + str + " from internal storage");
        try {
            trackerCallback.track("action", "system", "warning", "file_provider_service", "file_deleted", new JSONObject().put("Deleted file", str));
            remoteAssetService.resetMetadata(str);
        } catch (Exception e2) {
            trackerCallback.trackException("action", "system", "file_provider_service", "Error while resetting etag", e2);
        }
        return deleteFile(fileFromInternalStorageInternal);
    }

    public byte[] getAssetFileAsByte(String str) {
        byte[] byteArray;
        try {
            BufferedInputStream assetFileAsStream = getAssetFileAsStream(str);
            try {
                if (assetFileAsStream == null) {
                    byteArray = new byte[0];
                    if (assetFileAsStream == null) {
                        return byteArray;
                    }
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = assetFileAsStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                assetFileAsStream.close();
                return byteArray;
            } catch (Throwable th) {
                if (assetFileAsStream != null) {
                    try {
                        assetFileAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof IOException) {
                throw e2;
            }
            return new byte[0];
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public BufferedInputStream getAssetFileAsStream(String str) {
        in.juspay.airborne.TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        try {
            return new BufferedInputStream(openAsset(str));
        } catch (IOException e2) {
            trackerCallback.trackException("action", "system", "file_provider_service", w.k("Could not read ", str), e2);
            a.n(e2);
            return null;
        } catch (Exception e3) {
            trackerCallback.trackException("action", "system", "file_provider_service", w.k("Exception: Could not read ", str), e3);
            return null;
        }
    }

    public File getFileFromInternalStorage(String str) {
        LogInstrumentation.d(LOG_TAG, "Getting file from internal storage. Filename: " + str);
        return !this.otaServices.getFromAirborne() ? this.hyperFileUtil.getFileFromInternalStorage(str) : getFileFromInternalStorageInternal(str);
    }

    public HyperFileUtil getHyperFileUtil() {
        return this.hyperFileUtil;
    }

    public byte[] getInternalStorageFileAsByte(String str) throws RuntimeException, FileNotFoundException {
        in.juspay.airborne.TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        RemoteAssetService remoteAssetService = this.otaServices.getRemoteAssetService();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                FileInputStream fileInputStream = new FileInputStream(getFileFromInternalStorageInternal(str));
                try {
                    readFromInputStream(byteArrayOutputStream, fileInputStream);
                    fileInputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (FileNotFoundException e2) {
            LogInstrumentation.d(LOG_TAG, "File not found " + str);
            try {
                remoteAssetService.resetMetadata(str);
                throw e2;
            } catch (JSONException unused) {
                trackerCallback.trackException("action", "system", "file_provider_service", w.k("Couldn't reset ", str), e2);
                throw e2;
            }
        } catch (IOException e3) {
            trackerCallback.trackException("action", "system", "file_provider_service", w.k("Could not read ", str), e3);
            deleteFileFromInternalStorage(str);
            a.n(e3);
            return null;
        } catch (Exception e4) {
            trackerCallback.trackException("action", "system", "file_provider_service", w.k("Exception: Could not read ", str), e4);
            deleteFileFromInternalStorage(str);
            a.n(e4);
            return null;
        }
    }

    public boolean isFilePresent(@NonNull Context context, String str) {
        if (!this.otaServices.getFromAirborne()) {
            return this.hyperFileUtil.isFilePresent(str);
        }
        if (this.otaServices.getWorkspace().open(str).exists()) {
            return true;
        }
        try {
            InputStream inputStreamOpenAsset = openAsset(str);
            if (inputStreamOpenAsset != null) {
                inputStreamOpenAsset.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public Set<String> listAllFilesRecursively(String str, File file) {
        File[] fileArrListFiles;
        HashSet hashSet = new HashSet();
        if (file != null && file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    StringBuilder sbY = l.y(str);
                    sbY.append(file2.getName());
                    sbY.append(RemoteSettings.FORWARD_SLASH_STRING);
                    hashSet.addAll(listAllFilesRecursively(sbY.toString(), file2));
                } else if (this.otaServices.getFromAirborne()) {
                    StringBuilder sbY2 = l.y(str);
                    sbY2.append(file2.getName());
                    hashSet.add(sbY2.toString());
                } else {
                    StringBuilder sbY3 = l.y(str);
                    sbY3.append(this.hyperFileUtil.encodeFileName(file2.getName()));
                    hashSet.add(sbY3.toString());
                }
            }
        }
        return hashSet;
    }

    public String[] listFilesRecursive(String str) {
        return (String[]) listAllFilesRecursively("", this.otaServices.getWorkspace().open(str)).toArray(new String[0]);
    }

    public TempWriter newTempWriter(String str) {
        try {
            return new TempWriter(str, Mode.NEW, this.otaServices);
        } catch (Exception e2) {
            a.n(e2);
            return null;
        }
    }

    public TempWriter reOpenTempWriter(String str) throws FileNotFoundException {
        return new TempWriter(str, Mode.RE_OPEN, this.otaServices);
    }

    public String readFromAssets(String str) {
        try {
            BufferedInputStream fromAssetsAsStream = readFromAssetsAsStream(str);
            if (fromAssetsAsStream == null) {
                if (fromAssetsAsStream != null) {
                    fromAssetsAsStream.close();
                }
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fromAssetsAsStream.read(bArr);
                    if (i2 == -1) {
                        String string = byteArrayOutputStream.toString("UTF-8");
                        fromAssetsAsStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    fromAssetsAsStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public BufferedInputStream readFromAssetsAsStream(String str) {
        in.juspay.airborne.TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        try {
            return getAssetFileAsStream(str);
        } catch (Exception e2) {
            trackerCallback.trackException("action", "system", "file_provider_service", w.k("Exception trying to read file from assets: ", str), e2);
            return null;
        }
    }

    public String readFromCache(String str) {
        if (!isFileCached(str)) {
            return null;
        }
        String str2 = this.fileCache.get(str);
        LogInstrumentation.d(LOG_TAG, "Returning cached value of the file: " + str);
        LogInstrumentation.d(LOG_TAG, "Cached: " + str2);
        return str2;
    }

    public String readFromFile(String str, boolean z) {
        String string;
        String str2 = null;
        String fromCache = z ? readFromCache(str) : null;
        if (fromCache == null) {
            try {
                BufferedInputStream fromFileAsStream = readFromFileAsStream(str);
                if (fromFileAsStream == null) {
                    string = null;
                } else {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i2 = fromFileAsStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                        }
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            fromFileAsStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (fromFileAsStream != null) {
                    fromFileAsStream.close();
                }
                str2 = string;
            } catch (Exception unused) {
            }
        } else {
            str2 = fromCache;
        }
        if (this.fileCacheWhiteList.contains(str) && str2 != null) {
            cacheFile(str, str2);
        }
        return str2 == null ? "" : str2;
    }

    @NonNull
    public BufferedInputStream readFromFileAsStream(@NonNull String str) {
        BufferedInputStream fromAssetsAsStream;
        if (this.otaServices.getFromAirborne()) {
            BufferedInputStream fromInternalStorageAsStream = readFromInternalStorageAsStream(str);
            fromAssetsAsStream = fromInternalStorageAsStream == null ? readFromAssetsAsStream(str) : fromInternalStorageAsStream;
        } else {
            fromAssetsAsStream = this.hyperFileUtil.readFileForHyperSDKAsStream(str);
        }
        return fromAssetsAsStream != null ? fromAssetsAsStream : new BufferedInputStream(new ByteArrayInputStream(new byte[0]));
    }

    public String readFromInternalStorage(String str) {
        try {
            BufferedInputStream fromInternalStorageAsStream = readFromInternalStorageAsStream(str);
            if (fromInternalStorageAsStream == null) {
                if (fromInternalStorageAsStream != null) {
                    fromInternalStorageAsStream.close();
                }
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fromInternalStorageAsStream.read(bArr);
                    if (i2 == -1) {
                        String string = byteArrayOutputStream.toString("UTF-8");
                        fromInternalStorageAsStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    fromInternalStorageAsStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public BufferedInputStream readFromInternalStorageAsStream(String str) {
        if (this.otaServices.getUseBundledAssets()) {
            return null;
        }
        if (!this.otaServices.getFromAirborne()) {
            return this.hyperFileUtil.readFileFromInternalStorageAsStream(str);
        }
        try {
            File fileFromInternalStorageInternal = getFileFromInternalStorageInternal(str);
            if (!fileFromInternalStorageInternal.exists()) {
                return null;
            }
            this.otaServices.getTrackerCallback().track("action", "system", "debug", "file_provider_service", "readFromInternalStorageAsStream", new JSONObject().put("Returning the file stream for file ", str));
            if (!str.endsWith(AbstractFileStore.FILE_SUFFIX)) {
                return new BufferedInputStream(new FileInputStream(fileFromInternalStorageInternal));
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(fileFromInternalStorageInternal);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            fileInputStream.close();
                            try {
                                new JSONObject(new String(byteArray));
                                return new BufferedInputStream(new ByteArrayInputStream(byteArray));
                            } catch (JSONException unused) {
                                deleteAndRemoveMetadata(str);
                                return null;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                        return null;
                    }
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
                return null;
            }
        } catch (Exception e2) {
            this.otaServices.getTrackerCallback().trackException("action", "system", "file_provider_service", "read from internal storage failed", e2);
            return null;
        }
    }

    public boolean updateCertificate(@NonNull Context context, String str, byte[] bArr) {
        return writeToFile(context, str, bArr, true);
    }

    public boolean updateFile(@NonNull Context context, String str, byte[] bArr) {
        return writeToFile(context, str, bArr, false);
    }

    public String writeFileToDisk(@NonNull Context context, String str, String str2) {
        try {
            File file = new File(context.getExternalFilesDirs(Environment.DIRECTORY_DOWNLOADS)[0].getAbsolutePath());
            file.mkdirs();
            File file2 = new File(file, str2);
            file2.createNewFile();
            if (!file2.exists()) {
                LogInstrumentation.d(LOG_TAG, "Exception in creating the file");
                return "{\"error\":\"true\",\"data\":\"unknown_error::Exception in creating the file\"}";
            }
            FileWriter fileWriter = new FileWriter(file2);
            fileWriter.write(str);
            fileWriter.flush();
            fileWriter.close();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            jSONObject.put("data", file);
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (Exception e2) {
            LogInstrumentation.d(LOG_TAG, "Exception in downloading the file :" + e2);
            return w.D("{\"error\":\"true\",\"data\":\"", "unknown_error::" + e2, "\"}");
        }
    }

    public boolean writeToFile(File file, byte[] bArr, boolean z) {
        in.juspay.airborne.TrackerCallback trackerCallback = this.otaServices.getTrackerCallback();
        try {
            String name = file.getName();
            if (!z && !this.otaServices.getFromAirborne()) {
                HyperFileUtil.DecodeFileResponse decodeFileResponseDecodeFileContent = this.hyperFileUtil.decodeFileContent(file.getName(), bArr);
                name = decodeFileResponseDecodeFileContent.getFileName();
                bArr = decodeFileResponseDecodeFileContent.getContent();
            }
            File file2 = new File(file.getParentFile(), "temp_" + name);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr);
                    boolean zRenameTo = file2.renameTo(new File(file.getParentFile(), name));
                    fileOutputStream.close();
                    return zRenameTo;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                trackerCallback.trackException("action", "system", "file_provider_service", "Exception writing decrypted js file " + name, e2);
                return false;
            }
        } catch (FileNotFoundException e3) {
            trackerCallback.trackException("action", "system", "file_provider_service", "File not found: " + file.getName(), e3);
            return false;
        } catch (IOException e4) {
            trackerCallback.trackException("action", "system", "file_provider_service", "IOException: " + file.getName(), e4);
            return false;
        } catch (Exception e5) {
            trackerCallback.trackException("action", "system", "file_provider_service", "Exception: " + file.getName(), e5);
            return false;
        }
    }

    public String[] listFilesRecursive(File file) {
        return (String[]) listAllFilesRecursively("", file).toArray(new String[0]);
    }

    @NonNull
    public String readFromFile(@NonNull String str) {
        return readFromFile(str, true);
    }

    private boolean writeToFile(@NonNull Context context, String str, byte[] bArr, boolean z) {
        deleteFileFromCache(str);
        return writeToFile(getFileFromInternalStorageInternal(str), bArr, z);
    }
}
