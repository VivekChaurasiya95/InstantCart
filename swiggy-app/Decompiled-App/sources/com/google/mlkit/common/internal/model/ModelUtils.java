package com.google.mlkit.common.internal.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.k;
import com.google.android.gms.internal.mlkit_common.zzh;
import com.google.android.gms.internal.mlkit_common.zzi;
import com.google.android.gms.internal.mlkit_common.zzu;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ModelUtils {
    private static final k zza = new k("ModelUtils", "");

    public static abstract class AutoMLManifest {
        @NonNull
        public abstract String getLabelsFile();

        @NonNull
        public abstract String getModelFile();

        @NonNull
        public abstract String getModelType();
    }

    public static abstract class ModelLoggingInfo {
        public static ModelLoggingInfo zza(long j2, String str, boolean z) {
            return new AutoValue_ModelUtils_ModelLoggingInfo(j2, zzu.zzb(str), z);
        }

        @NonNull
        public abstract String getHash();

        public abstract long getSize();

        public abstract boolean isManifestModel();
    }

    private ModelUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a A[Catch: all -> 0x00a3, IOException -> 0x00a5, TRY_ENTER, TryCatch #13 {IOException -> 0x00a5, all -> 0x00a3, blocks: (B:45:0x009a, B:51:0x00a9, B:52:0x00b4), top: B:100:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9 A[Catch: all -> 0x00a3, IOException -> 0x00a5, TryCatch #13 {IOException -> 0x00a5, all -> 0x00a3, blocks: (B:45:0x009a, B:51:0x00a9, B:52:0x00b4), top: B:100:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4 A[Catch: all -> 0x00a3, IOException -> 0x00a5, TRY_LEAVE, TryCatch #13 {IOException -> 0x00a5, all -> 0x00a3, blocks: (B:45:0x009a, B:51:0x00a9, B:52:0x00b4), top: B:100:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd A[Catch: all -> 0x00c6, IOException -> 0x00c8, TryCatch #2 {all -> 0x00c6, blocks: (B:54:0x00c1, B:61:0x00cd, B:62:0x00d0, B:72:0x00eb), top: B:100:0x0098 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static ModelLoggingInfo getModelLoggingInfo(@NonNull Context context, @NonNull LocalModel localModel) throws Throwable {
        long length;
        SharedPrefManager sharedPrefManager;
        String string;
        String strZzb;
        Throwable th;
        IOException e2;
        InputStream inputStreamZzb;
        String strZzc;
        ModelLoggingInfo modelLoggingInfoZza;
        String assetFilePath = localModel.getAssetFilePath();
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        Uri uri = localModel.getUri();
        ?? r5 = 0;
        if (assetFilePath == null) {
            if (absoluteFilePath != null) {
                if (!localModel.isManifestFile() || (absoluteFilePath = zzb(context, absoluteFilePath, false)) != null) {
                    length = new File(absoluteFilePath).length();
                }
            } else {
                if (uri == null) {
                    zza.b("ModelUtils", "Local model doesn't have any valid path.");
                    return null;
                }
                try {
                    AssetFileDescriptor assetFileDescriptorZza = zzi.zza(context, uri, "r");
                    try {
                        length = assetFileDescriptorZza.getLength();
                        assetFileDescriptorZza.close();
                    } catch (Throwable th2) {
                        if (assetFileDescriptorZza != null) {
                            try {
                                assetFileDescriptorZza.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (IOException e3) {
                    zza.c("ModelUtils", "Failed to open model file", e3);
                    return null;
                }
            }
            sharedPrefManager = (SharedPrefManager) MlKitContext.getInstance().get(SharedPrefManager.class);
            if (assetFilePath != null) {
                string = assetFilePath;
            } else if (absoluteFilePath != null) {
                string = absoluteFilePath;
            } else {
                c0.i(uri);
                string = uri.toString();
            }
            strZzb = sharedPrefManager.zzb(string, length);
            if (strZzb != null) {
                return ModelLoggingInfo.zza(length, strZzb, localModel.isManifestFile());
            }
            if (assetFilePath != null) {
                inputStreamZzb = context.getAssets().open(assetFilePath);
            } else if (absoluteFilePath != null) {
                inputStreamZzb = new FileInputStream(new File(absoluteFilePath));
            } else {
                c0.i(uri);
                int i2 = zzi.zza;
                inputStreamZzb = zzi.zzb(context, uri, zzh.zza);
            }
            if (inputStreamZzb != null) {
                strZzc = zzc(inputStreamZzb);
            } else {
                strZzc = null;
            }
            if (strZzc != null) {
                sharedPrefManager.zzc(string, length, strZzc);
            }
            modelLoggingInfoZza = ModelLoggingInfo.zza(length, strZzc, localModel.isManifestFile());
            if (inputStreamZzb != null) {
                inputStreamZzb.close();
                return modelLoggingInfoZza;
            }
            return modelLoggingInfoZza;
        }
        if (!localModel.isManifestFile() || (assetFilePath = zzb(context, assetFilePath, true)) != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(assetFilePath);
                try {
                    length = assetFileDescriptorOpenFd.getLength();
                    assetFileDescriptorOpenFd.close();
                    sharedPrefManager = (SharedPrefManager) MlKitContext.getInstance().get(SharedPrefManager.class);
                    if (assetFilePath != null) {
                        string = assetFilePath;
                    } else if (absoluteFilePath != null) {
                        string = absoluteFilePath;
                    } else {
                        c0.i(uri);
                        string = uri.toString();
                    }
                    strZzb = sharedPrefManager.zzb(string, length);
                    if (strZzb != null) {
                        return ModelLoggingInfo.zza(length, strZzb, localModel.isManifestFile());
                    }
                    try {
                        try {
                            if (assetFilePath != null) {
                                inputStreamZzb = context.getAssets().open(assetFilePath);
                            } else if (absoluteFilePath != null) {
                                inputStreamZzb = new FileInputStream(new File(absoluteFilePath));
                            } else {
                                c0.i(uri);
                                int i3 = zzi.zza;
                                inputStreamZzb = zzi.zzb(context, uri, zzh.zza);
                            }
                            if (inputStreamZzb != null) {
                                try {
                                    strZzc = zzc(inputStreamZzb);
                                } catch (IOException e4) {
                                    e2 = e4;
                                    zza.c("ModelUtils", "Failed to open model file", e2);
                                    if (inputStreamZzb != null) {
                                        try {
                                            inputStreamZzb.close();
                                        } catch (IOException e5) {
                                            zza.c("ModelUtils", "Failed to close model file", e5);
                                        }
                                    }
                                    return null;
                                }
                            } else {
                                strZzc = null;
                            }
                            if (strZzc != null) {
                                sharedPrefManager.zzc(string, length, strZzc);
                            }
                            modelLoggingInfoZza = ModelLoggingInfo.zza(length, strZzc, localModel.isManifestFile());
                            if (inputStreamZzb != null) {
                                try {
                                    inputStreamZzb.close();
                                    return modelLoggingInfoZza;
                                } catch (IOException e6) {
                                    zza.c("ModelUtils", "Failed to close model file", e6);
                                }
                            }
                            return modelLoggingInfoZza;
                        } catch (Throwable th4) {
                            th = th4;
                            r5 = context;
                            if (r5 != 0) {
                                try {
                                    r5.close();
                                } catch (IOException e7) {
                                    zza.c("ModelUtils", "Failed to close model file", e7);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e8) {
                        e2 = e8;
                        inputStreamZzb = null;
                    } catch (Throwable th5) {
                        th = th5;
                        if (r5 != 0) {
                            r5.close();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                    }
                    throw th6;
                }
            } catch (IOException e9) {
                zza.c("ModelUtils", "Failed to open model file", e9);
                return null;
            }
        }
        return null;
    }

    public static String getSHA256(@NonNull File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strZzc = zzc(fileInputStream);
                fileInputStream.close();
                return strZzc;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            zza.b("ModelUtils", "Failed to create FileInputStream for model: ".concat(e2.toString()));
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (new java.io.File(r6).exists() == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AutoMLManifest parseManifestFile(@NonNull String str, boolean z, @NonNull Context context) {
        byte[] bArr;
        String strValueOf = String.valueOf(str);
        k kVar = zza;
        kVar.a("ModelUtils", "Manifest file path: ".concat(strValueOf));
        if (z) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            } catch (IOException unused) {
                zza.b("ModelUtils", "Manifest file does not exist.");
                return null;
            }
        }
        try {
            if (str.isEmpty()) {
                bArr = new byte[0];
            } else {
                InputStream inputStreamOpen2 = z ? context.getAssets().open(str) : new FileInputStream(new File(str));
                try {
                    int iAvailable = inputStreamOpen2.available();
                    byte[] bArr2 = new byte[iAvailable];
                    inputStreamOpen2.read(bArr2, 0, iAvailable);
                    inputStreamOpen2.close();
                    bArr = bArr2;
                } catch (Throwable th) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            String str2 = new String(bArr, "UTF-8");
            kVar.a("ModelUtils", "Json string from the manifest file: ".concat(str2));
            JSONObject jSONObject = new JSONObject(str2);
            return new AutoValue_ModelUtils_AutoMLManifest(jSONObject.getString("modelType"), jSONObject.getString("modelFile"), jSONObject.getString("labelsFile"));
        } catch (IOException e2) {
            e = e2;
            zza.c("ModelUtils", "Error parsing the manifest file.", e);
            return null;
        } catch (JSONException e3) {
            e = e3;
            zza.c("ModelUtils", "Error parsing the manifest file.", e);
            return null;
        }
    }

    public static boolean zza(@NonNull File file, @NonNull String str) {
        String sha256 = getSHA256(file);
        zza.a("ModelUtils", "Calculated hash value is: ".concat(String.valueOf(sha256)));
        return str.equals(sha256);
    }

    private static String zzb(Context context, String str, boolean z) {
        AutoMLManifest manifestFile = parseManifestFile(str, z, context);
        if (manifestFile != null) {
            return new File(new File(str).getParent(), manifestFile.getModelFile()).toString();
        }
        zza.b("ModelUtils", "Failed to parse manifest file.");
        return null;
    }

    private static String zzc(InputStream inputStream) {
        int i2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[1048576];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i3);
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (IOException unused) {
            zza.b("ModelUtils", "Failed to read model file");
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            zza.b("ModelUtils", "Do not have SHA-256 algorithm");
            return null;
        }
    }
}
