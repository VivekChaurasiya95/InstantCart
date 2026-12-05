package in.juspay.hyperutil;

import android.os.Build;
import android.util.Base64;
import androidx.camera.camera2.internal.l;
import com.facebook.appevents.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.agentdata.HexAttribute;
import dalvik.system.ZipPathValidator;
import defpackage.w;
import in.swiggy.android.widget.list.unserviceable.restaurant.di.b;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001>B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001dH\u0002J\u000e\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0003J\u000e\u0010'\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010(\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010)\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010*\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020\u0003J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u000e\u0010.\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u0010\u00100\u001a\u0004\u0018\u0001012\u0006\u0010\u0013\u001a\u00020\u0003J\u0012\u00102\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0012\u00103\u001a\u0004\u0018\u0001012\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u0010\u00105\u001a\u0004\u0018\u0001012\u0006\u0010\u0013\u001a\u00020\u0003J \u00106\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J$\u0010:\u001a\u0004\u0018\u00010\u001d2\b\u0010;\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u001dH\u0002J\u001a\u0010=\u001a\u0004\u0018\u00010\u001d2\b\u0010;\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u0003R\u000e\u0010\t\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006?"}, d2 = {"Lin/juspay/hyperutil/HyperFileUtil;", "", "sdkNameAndVersion", "", "fileUtilCallback", "Lin/juspay/hyperutil/FileUtilCallback;", "trackerCallback", "Lin/juspay/hyperutil/TrackerCallback;", "(Ljava/lang/String;Lin/juspay/hyperutil/FileUtilCallback;Lin/juspay/hyperutil/TrackerCallback;)V", "LOG_TAG", "getFileUtilCallback", "()Lin/juspay/hyperutil/FileUtilCallback;", "getSdkNameAndVersion", "()Ljava/lang/String;", "getTrackerCallback", "()Lin/juspay/hyperutil/TrackerCallback;", "appendSdkNameAndVersion", "file", "asDecryptedJSA", HexAttribute.HEX_ATTR_FILENAME, "asEncryptedJSA", "copyFile", "", "sourceDir", "Ljava/io/File;", "destDir", "decodeFileContent", "Lin/juspay/hyperutil/HyperFileUtil$DecodeFileResponse;", FirebaseAnalytics.Param.CONTENT, "", "decodeFileName", "decryptContent", "decryptContentAsStream", "Ljava/io/InputStream;", "stream", "decryptJsa", "data", "deleteFileFromInternalStorage", "filePath", "encodeFileName", "getFileFromInternalStorage", "getFileNameForMetadata", "getMetadata", "Lorg/json/JSONObject;", "getUnzippedFileName", "getZippedFileName", "isFilePresent", "readFileForHyperSDK", "readFileForHyperSDKAsStream", "Ljava/io/BufferedInputStream;", "readFileFromAssets", "readFileFromAssetsAsStream", "readFileFromInternalStorage", "readFileFromInternalStorageAsStream", "replaceExtension", Constants.MessagePayloadKeys.FROM, "to", "stripSdkNameAndVersion", "unzipAndVerify", "newText", "remoteAssetPublicKey", "verifyFileForHyperSDK", "DecodeFileResponse", "hyper-util_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HyperFileUtil {

    @NotNull
    private final String LOG_TAG;

    @NotNull
    private final FileUtilCallback fileUtilCallback;

    @NotNull
    private final String sdkNameAndVersion;

    @NotNull
    private final TrackerCallback trackerCallback;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/juspay/hyperutil/HyperFileUtil$DecodeFileResponse;", "", HexAttribute.HEX_ATTR_FILENAME, "", FirebaseAnalytics.Param.CONTENT, "", "(Ljava/lang/String;[B)V", "getContent", "()[B", "getFileName", "()Ljava/lang/String;", "hyper-util_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DecodeFileResponse {

        @NotNull
        private final byte[] content;

        @NotNull
        private final String fileName;

        public DecodeFileResponse(@NotNull String str, @NotNull byte[] bArr) {
            str.getClass();
            bArr.getClass();
            this.fileName = str;
            this.content = bArr;
        }

        @NotNull
        public final byte[] getContent() {
            return this.content;
        }

        @NotNull
        public final String getFileName() {
            return this.fileName;
        }
    }

    public HyperFileUtil(@NotNull String str, @NotNull FileUtilCallback fileUtilCallback, @NotNull TrackerCallback trackerCallback) {
        str.getClass();
        fileUtilCallback.getClass();
        trackerCallback.getClass();
        this.sdkNameAndVersion = str;
        this.fileUtilCallback = fileUtilCallback;
        this.trackerCallback = trackerCallback;
        this.LOG_TAG = "HyperFileUtil";
    }

    private final String asDecryptedJSA(String fileName) {
        return replaceExtension(fileName, ".jsa", ".jsajs");
    }

    private final String asEncryptedJSA(String fileName) {
        return replaceExtension(fileName, ".jsajs", ".jsa");
    }

    private final String decodeFileName(String fileName) {
        return appendSdkNameAndVersion(getUnzippedFileName(fileName));
    }

    private final byte[] decryptContent(String fileName, byte[] content) {
        return x.p(fileName, ".jsa", false) ? decryptJsa(content) : content;
    }

    private final InputStream decryptContentAsStream(String fileName, InputStream stream) throws IOException {
        if (!x.p(fileName, ".jsa", false)) {
            return stream;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(decryptJsa(b.I(stream)));
            stream.close();
            return byteArrayInputStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.j(stream, th);
                throw th2;
            }
        }
    }

    private final byte[] decryptJsa(byte[] data) {
        byte[] bArrDecryptThenGunzip = OTAEncryptionHelper.decryptThenGunzip(data, "v1");
        bArrDecryptThenGunzip.getClass();
        return bArrDecryptThenGunzip;
    }

    private final String getUnzippedFileName(String fileName) {
        return x.p(fileName, ".zip", false) ? x.t(fileName, ".zip", ".jsa", false) : fileName;
    }

    private final String getZippedFileName(String fileName) {
        return x.p(fileName, ".jsa", false) ? x.t(fileName, ".jsa", ".zip", false) : fileName;
    }

    private final String readFileFromAssets(String fileName) throws IOException {
        BufferedInputStream fileFromAssetsAsStream = readFileFromAssetsAsStream(fileName);
        if (fileFromAssetsAsStream == null) {
            return null;
        }
        try {
            String str = new String(b.I(fileFromAssetsAsStream), Charsets.UTF_8);
            fileFromAssetsAsStream.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.j(fileFromAssetsAsStream, th);
                throw th2;
            }
        }
    }

    private final BufferedInputStream readFileFromAssetsAsStream(String fileName) {
        try {
            return new BufferedInputStream(decryptContentAsStream(fileName, this.fileUtilCallback.getAssetFileAsInputStream(fileName)));
        } catch (Exception e2) {
            this.trackerCallback.trackException("action", "system", "file_provider_service", w.k("Exception trying to read file from assets: ", fileName), e2);
            return null;
        }
    }

    private final String replaceExtension(String fileName, String from, String to) {
        return x.p(fileName, from, false) ? x.t(fileName, from, to, false) : fileName;
    }

    private final String stripSdkNameAndVersion(String fileName) {
        try {
            return x.t(fileName, "_" + this.sdkNameAndVersion, "", false);
        } catch (Exception unused) {
            return fileName;
        }
    }

    private final byte[] unzipAndVerify(byte[] newText, String fileName, byte[] remoteAssetPublicKey) {
        if (newText == null || !StringsKt.K(fileName, ".zip", false)) {
            return newText;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(newText);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(byteArrayInputStream);
                try {
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    if (Build.VERSION.SDK_INT >= 34) {
                        ZipPathValidator.clearCallback();
                    }
                    try {
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                        while (true) {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            ref$ObjectRef.f87429a = nextEntry;
                            if (nextEntry == null) {
                                try {
                                    break;
                                } catch (ClassNotFoundException e2) {
                                    this.trackerCallback.trackAndLogException(this.LOG_TAG, "action", "system", "remote_asset_service", "Exception while Reading Public Key", e2);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                } catch (InvalidKeyException e3) {
                                    this.trackerCallback.trackAndLogException(this.LOG_TAG, "action", "system", "remote_asset_service", "Key Used was Invalid", e3);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                } catch (NoSuchAlgorithmException e4) {
                                    this.trackerCallback.trackAndLogException(this.LOG_TAG, "action", "system", "remote_asset_service", "DSA Algorithm not found", e4);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                } catch (SignatureException e5) {
                                    this.trackerCallback.trackAndLogException(this.LOG_TAG, "action", "system", "remote_asset_service", "Exception while matching Signature for file", e5);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                }
                            }
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i2 = zipInputStream.read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                                zipInputStream.closeEntry();
                                ZipEntry zipEntry = (ZipEntry) ref$ObjectRef.f87429a;
                                String name = zipEntry != null ? zipEntry.getName() : null;
                                if (name == null) {
                                    name = "";
                                }
                                if (StringsKt.K(name, "signature", false)) {
                                    ref$ObjectRef3.f87429a = Base64.decode(byteArrayOutputStream.toByteArray(), 2);
                                } else if (StringsKt.K(name, ".jsa", false) || (StringsKt.K(fileName, "certificate", false) && StringsKt.K(name, ".zip", false))) {
                                    ref$ObjectRef2.f87429a = byteArrayOutputStream.toByteArray();
                                }
                                byteArrayOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    c.j(byteArrayOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(remoteAssetPublicKey));
                        try {
                            Object object = objectInputStream.readObject();
                            object.getClass();
                            Signature signature = Signature.getInstance("DSA");
                            signature.initVerify((PublicKey) object);
                            signature.update((byte[]) ref$ObjectRef2.f87429a);
                            boolean zVerify = signature.verify((byte[]) ref$ObjectRef3.f87429a);
                            TrackerCallback trackerCallback = this.trackerCallback;
                            if (!zVerify) {
                                JSONObject jSONObjectPut = new JSONObject().put("signature verification failed for", fileName);
                                jSONObjectPut.getClass();
                                trackerCallback.track("action", "system", "info", "remote_asset_service", "signature_not_verified", jSONObjectPut);
                                c.j(objectInputStream, null);
                                zipInputStream.close();
                                byteArrayInputStream.close();
                                return null;
                            }
                            JSONObject jSONObjectPut2 = new JSONObject().put("signature verified for", fileName);
                            jSONObjectPut2.getClass();
                            trackerCallback.track("action", "system", "info", "remote_asset_service", "signature_verified", jSONObjectPut2);
                            byte[] bArr2 = (byte[]) ref$ObjectRef2.f87429a;
                            c.j(objectInputStream, null);
                            zipInputStream.close();
                            byteArrayInputStream.close();
                            return bArr2;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                c.j(objectInputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (Exception e6) {
                        this.trackerCallback.trackAndLogException(this.LOG_TAG, "action", "system", "remote_asset_service", "Exception while verifying Signature", e6);
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        c.j(zipInputStream, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    c.j(byteArrayInputStream, th7);
                    throw th8;
                }
            }
        } catch (IOException e7) {
            this.trackerCallback.trackAndLogException(this.LOG_TAG, "action", "system", "remote_asset_service", "IOException while verifying Signature", e7);
            return null;
        }
    }

    @NotNull
    public final String appendSdkNameAndVersion(@NotNull String file) {
        file.getClass();
        int iV = StringsKt.V(file, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
        if (iV <= 0 || iV >= file.length() - 1) {
            return file + '_' + this.sdkNameAndVersion;
        }
        String strSubstring = file.substring(0, iV);
        String strSubstring2 = file.substring(iV);
        StringBuilder sb = new StringBuilder();
        sb.append(strSubstring);
        sb.append('_');
        return l.v(sb, this.sdkNameAndVersion, strSubstring2);
    }

    public final boolean copyFile(@NotNull File sourceDir, @NotNull String destDir, @NotNull String fileName) {
        sourceDir.getClass();
        destDir.getClass();
        fileName.getClass();
        String strAsDecryptedJSA = asDecryptedJSA(decodeFileName(fileName));
        return this.fileUtilCallback.copyFile(new File(sourceDir, strAsDecryptedJSA), this.fileUtilCallback.getFileInInternalStorage(destDir + IOUtils.DIR_SEPARATOR_UNIX + strAsDecryptedJSA));
    }

    @NotNull
    public final DecodeFileResponse decodeFileContent(@NotNull String fileName, @NotNull byte[] content) throws Exception {
        fileName.getClass();
        content.getClass();
        String strDecodeFileName = decodeFileName(fileName);
        if (StringsKt.K(strDecodeFileName, ".jsa", false)) {
            strDecodeFileName = asDecryptedJSA(strDecodeFileName);
            content = OTAEncryptionHelper.decryptThenGunzip(content, "v1");
            content.getClass();
        }
        return new DecodeFileResponse(strDecodeFileName, content);
    }

    public final boolean deleteFileFromInternalStorage(@NotNull String filePath) {
        filePath.getClass();
        String strAsDecryptedJSA = asDecryptedJSA(decodeFileName(filePath));
        if (!this.fileUtilCallback.getFileInInternalStorage(strAsDecryptedJSA).exists()) {
            return false;
        }
        this.fileUtilCallback.resetMetadata(getUnzippedFileName(filePath));
        FileUtilCallback fileUtilCallback = this.fileUtilCallback;
        return fileUtilCallback.deleteFile(fileUtilCallback.getFileInInternalStorage(strAsDecryptedJSA));
    }

    @NotNull
    public final String encodeFileName(@NotNull String fileName) {
        fileName.getClass();
        return getZippedFileName(stripSdkNameAndVersion(asEncryptedJSA(fileName)));
    }

    @NotNull
    public final File getFileFromInternalStorage(@NotNull String fileName) {
        fileName.getClass();
        return this.fileUtilCallback.getFileInInternalStorage(asDecryptedJSA(decodeFileName(fileName)));
    }

    @NotNull
    public final String getFileNameForMetadata(@NotNull String fileName) {
        fileName.getClass();
        return getUnzippedFileName(fileName);
    }

    @NotNull
    public final FileUtilCallback getFileUtilCallback() {
        return this.fileUtilCallback;
    }

    @NotNull
    public final JSONObject getMetadata(@NotNull String fileName) {
        fileName.getClass();
        return this.fileUtilCallback.getMetadata(getUnzippedFileName(fileName));
    }

    @NotNull
    public final String getSdkNameAndVersion() {
        return this.sdkNameAndVersion;
    }

    @NotNull
    public final TrackerCallback getTrackerCallback() {
        return this.trackerCallback;
    }

    public final boolean isFilePresent(@NotNull String fileName) {
        fileName.getClass();
        String strDecodeFileName = decodeFileName(fileName);
        if (this.fileUtilCallback.getFileInInternalStorage(asDecryptedJSA(strDecodeFileName)).exists() || this.fileUtilCallback.getFileInInternalStorage(strDecodeFileName).exists()) {
            return true;
        }
        try {
            this.fileUtilCallback.getAssetFileAsInputStream(getUnzippedFileName(fileName));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final String readFileForHyperSDK(@NotNull String fileName) throws IOException {
        fileName.getClass();
        BufferedInputStream fileForHyperSDKAsStream = readFileForHyperSDKAsStream(fileName);
        if (fileForHyperSDKAsStream == null) {
            return "";
        }
        try {
            String str = new String(b.I(fileForHyperSDKAsStream), Charsets.UTF_8);
            fileForHyperSDKAsStream.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.j(fileForHyperSDKAsStream, th);
                throw th2;
            }
        }
    }

    public final BufferedInputStream readFileForHyperSDKAsStream(@NotNull String fileName) {
        fileName.getClass();
        String unzippedFileName = getUnzippedFileName(fileName);
        BufferedInputStream fileFromInternalStorageAsStream = readFileFromInternalStorageAsStream(unzippedFileName);
        return fileFromInternalStorageAsStream == null ? readFileFromAssetsAsStream(unzippedFileName) : fileFromInternalStorageAsStream;
    }

    public final String readFileFromInternalStorage(@NotNull String fileName) throws IOException {
        fileName.getClass();
        BufferedInputStream fileFromInternalStorageAsStream = readFileFromInternalStorageAsStream(fileName);
        if (fileFromInternalStorageAsStream == null) {
            return null;
        }
        try {
            String str = new String(b.I(fileFromInternalStorageAsStream), Charsets.UTF_8);
            fileFromInternalStorageAsStream.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.j(fileFromInternalStorageAsStream, th);
                throw th2;
            }
        }
    }

    public final BufferedInputStream readFileFromInternalStorageAsStream(@NotNull String fileName) {
        fileName.getClass();
        try {
            File fileInInternalStorage = this.fileUtilCallback.getFileInInternalStorage(asDecryptedJSA(decodeFileName(fileName)));
            if (fileInInternalStorage.exists()) {
                return new BufferedInputStream(new FileInputStream(fileInInternalStorage));
            }
            return null;
        } catch (FileNotFoundException unused) {
            this.fileUtilCallback.resetMetadata(fileName);
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    public final byte[] verifyFileForHyperSDK(byte[] newText, @NotNull String fileName) {
        fileName.getClass();
        return !x.p(fileName, ".zip", false) ? newText : unzipAndVerify(newText, fileName, this.fileUtilCallback.getFileInAssets("remoteAssetPublicKey"));
    }
}
