package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzim {
    public static final /* synthetic */ int zza = 0;
    private static final String[] zzb = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze", "com.waze."};
    private static final String[] zzc;
    private static final String[] zzd;

    static {
        String str = Build.HARDWARE;
        zzc = new String[]{"media", (str.equals("goldfish") || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        zzd = new String[]{"", "", "com.google.android.apps.docs.storage.legacy"};
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ab A[Catch: IOException -> 0x0153, FileNotFoundException -> 0x0156, TryCatch #3 {FileNotFoundException -> 0x0156, IOException -> 0x0153, blocks: (B:68:0x0113, B:70:0x012b, B:72:0x0133, B:75:0x0140, B:77:0x0146, B:110:0x01bd, B:87:0x0168, B:89:0x016e, B:91:0x0174, B:94:0x017f, B:96:0x018c, B:98:0x0190, B:101:0x019b, B:102:0x019e, B:104:0x01ab, B:106:0x01af, B:109:0x01ba, B:84:0x0159, B:112:0x01c3, B:114:0x01c9, B:115:0x01d4), top: B:127:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01af A[Catch: IOException -> 0x0153, FileNotFoundException -> 0x0156, TryCatch #3 {FileNotFoundException -> 0x0156, IOException -> 0x0153, blocks: (B:68:0x0113, B:70:0x012b, B:72:0x0133, B:75:0x0140, B:77:0x0146, B:110:0x01bd, B:87:0x0168, B:89:0x016e, B:91:0x0174, B:94:0x017f, B:96:0x018c, B:98:0x0190, B:101:0x019b, B:102:0x019e, B:104:0x01ab, B:106:0x01af, B:109:0x01ba, B:84:0x0159, B:112:0x01c3, B:114:0x01c9, B:115:0x01d4), top: B:127:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x019b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01ba A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0168 A[Catch: IOException -> 0x0153, FileNotFoundException -> 0x0156, TryCatch #3 {FileNotFoundException -> 0x0156, IOException -> 0x0153, blocks: (B:68:0x0113, B:70:0x012b, B:72:0x0133, B:75:0x0140, B:77:0x0146, B:110:0x01bd, B:87:0x0168, B:89:0x016e, B:91:0x0174, B:94:0x017f, B:96:0x018c, B:98:0x0190, B:101:0x019b, B:102:0x019e, B:104:0x01ab, B:106:0x01af, B:109:0x01ba, B:84:0x0159, B:112:0x01c3, B:114:0x01c9, B:115:0x01d4), top: B:127:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x017f A[Catch: IOException -> 0x0153, FileNotFoundException -> 0x0156, TryCatch #3 {FileNotFoundException -> 0x0156, IOException -> 0x0153, blocks: (B:68:0x0113, B:70:0x012b, B:72:0x0133, B:75:0x0140, B:77:0x0146, B:110:0x01bd, B:87:0x0168, B:89:0x016e, B:91:0x0174, B:94:0x017f, B:96:0x018c, B:98:0x0190, B:101:0x019b, B:102:0x019e, B:104:0x01ab, B:106:0x01af, B:109:0x01ba, B:84:0x0159, B:112:0x01c3, B:114:0x01c9, B:115:0x01d4), top: B:127:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x018c A[Catch: IOException -> 0x0153, FileNotFoundException -> 0x0156, TryCatch #3 {FileNotFoundException -> 0x0156, IOException -> 0x0153, blocks: (B:68:0x0113, B:70:0x012b, B:72:0x0133, B:75:0x0140, B:77:0x0146, B:110:0x01bd, B:87:0x0168, B:89:0x016e, B:91:0x0174, B:94:0x017f, B:96:0x018c, B:98:0x0190, B:101:0x019b, B:102:0x019e, B:104:0x01ab, B:106:0x01af, B:109:0x01ba, B:84:0x0159, B:112:0x01c3, B:114:0x01c9, B:115:0x01d4), top: B:127:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0190 A[Catch: IOException -> 0x0153, FileNotFoundException -> 0x0156, TryCatch #3 {FileNotFoundException -> 0x0156, IOException -> 0x0153, blocks: (B:68:0x0113, B:70:0x012b, B:72:0x0133, B:75:0x0140, B:77:0x0146, B:110:0x01bd, B:87:0x0168, B:89:0x016e, B:91:0x0174, B:94:0x017f, B:96:0x018c, B:98:0x0190, B:101:0x019b, B:102:0x019e, B:104:0x01ab, B:106:0x01af, B:109:0x01ba, B:84:0x0159, B:112:0x01c3, B:114:0x01c9, B:115:0x01d4), top: B:127:0x0113 }] */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c1, code lost:
    
        if (r3 == r9.zzb) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r9.zzb == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r9.zzb != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InputStream zza(final Context context, Uri uri, zzik zzikVar) throws FileNotFoundException {
        Context contextCreateDeviceProtectedStorageContext;
        File[] fileArrZze;
        int length;
        int i2;
        int i3;
        File file;
        File dataDir;
        ContentResolver contentResolver = context.getContentResolver();
        if (Build.VERSION.SDK_INT < 30) {
            uri = Uri.parse(uri.toString());
        }
        String scheme = uri.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openInputStream(uri);
        }
        int i4 = 0;
        if (FirebaseAnalytics.Param.CONTENT.equals(scheme)) {
            String authority = uri.getAuthority();
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
            if (providerInfoResolveContentProvider == null) {
                int iLastIndexOf = authority.lastIndexOf(64);
                if (iLastIndexOf >= 0) {
                    authority = authority.substring(iLastIndexOf + 1);
                    providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
                }
                if (providerInfoResolveContentProvider == null) {
                }
            }
            if (zzik.zzc(zzikVar, context, new zzin(uri, providerInfoResolveContentProvider, authority)) - 1 != 1) {
                if (!context.getPackageName().equals(providerInfoResolveContentProvider.packageName)) {
                    if (!zzikVar.zzb) {
                        if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), 1) != 0 && providerInfoResolveContentProvider.exported) {
                            String[] strArr = zzc;
                            int length2 = strArr.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= 2) {
                                    String[] strArr2 = zzd;
                                    int length3 = strArr2.length;
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= 3) {
                                            String[] strArr3 = zzb;
                                            while (i4 < 7) {
                                                String str = strArr3[i4];
                                                char cCharAt = str.charAt(str.length() - 1);
                                                String str2 = providerInfoResolveContentProvider.packageName;
                                                if (cCharAt == '.') {
                                                    if (!str2.startsWith(str)) {
                                                        i4++;
                                                    }
                                                } else if (!str2.equals(str)) {
                                                    i4++;
                                                }
                                            }
                                            break;
                                        }
                                        if (strArr2[i6].equals(authority)) {
                                            break;
                                        }
                                        i6++;
                                    }
                                } else {
                                    if (strArr[i5].equals(authority)) {
                                        break;
                                    }
                                    i5++;
                                }
                            }
                        }
                        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            return inputStreamOpenInputStream;
                        }
                        throw new FileNotFoundException("Content resolver returned null value.");
                    }
                }
            }
            throw new FileNotFoundException("Can't open content uri.");
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.fromFile(new File(uri.getPath()).getCanonicalFile()), "r");
            try {
                String canonicalPath = new File(uri.getPath()).getCanonicalPath();
                zzc(parcelFileDescriptorOpenFileDescriptor, canonicalPath);
                if (!canonicalPath.startsWith("/proc/") && !canonicalPath.startsWith("/data/misc/")) {
                    zzik.zza(zzikVar);
                    int iZzd = zzik.zzd(zzikVar, context, canonicalPath) - 1;
                    if (iZzd != 0) {
                        if (iZzd != 1) {
                            File dataDir2 = context.getDataDir();
                            if (dataDir2 != null) {
                                if (!canonicalPath.startsWith(zzb(dataDir2))) {
                                    contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                                    if (contextCreateDeviceProtectedStorageContext != null || (dataDir = contextCreateDeviceProtectedStorageContext.getDataDir()) == null || !canonicalPath.startsWith(zzb(dataDir))) {
                                        fileArrZze = zze(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzig
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                int i7 = zzim.zza;
                                                return context.getExternalFilesDirs(null);
                                            }
                                        });
                                        length = fileArrZze.length;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 >= length) {
                                                for (File file2 : zze(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzih
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        int i7 = zzim.zza;
                                                        return context.getExternalCacheDirs();
                                                    }
                                                })) {
                                                    if (file2 != null || !canonicalPath.startsWith(zzb(file2))) {
                                                    }
                                                }
                                                break;
                                            }
                                            file = fileArrZze[i2];
                                            if (file != null || !canonicalPath.startsWith(zzb(file))) {
                                                i2++;
                                            }
                                        }
                                    }
                                }
                            } else if (!canonicalPath.startsWith(zzb(Environment.getDataDirectory()))) {
                                contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                                if (contextCreateDeviceProtectedStorageContext != null) {
                                    fileArrZze = zze(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzig
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            int i7 = zzim.zza;
                                            return context.getExternalFilesDirs(null);
                                        }
                                    });
                                    length = fileArrZze.length;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 >= length) {
                                            while (i3 < r1) {
                                                if (file2 != null) {
                                                }
                                            }
                                            break;
                                            break;
                                        }
                                        file = fileArrZze[i2];
                                        if (file != null) {
                                        }
                                        i2++;
                                    }
                                } else {
                                    fileArrZze = zze(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzig
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            int i7 = zzim.zza;
                                            return context.getExternalFilesDirs(null);
                                        }
                                    });
                                    length = fileArrZze.length;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 >= length) {
                                            while (i3 < r1) {
                                                if (file2 != null) {
                                                }
                                            }
                                            break;
                                            break;
                                        }
                                        file = fileArrZze[i2];
                                        if (file != null) {
                                        }
                                        i2++;
                                    }
                                }
                            }
                            i4 = 1;
                        }
                    }
                    return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
                }
                throw new FileNotFoundException("Can't open file: ".concat(canonicalPath));
            } catch (FileNotFoundException e2) {
                zzd(parcelFileDescriptorOpenFileDescriptor, e2);
                throw e2;
            } catch (IOException e3) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
                fileNotFoundException.initCause(e3);
                zzd(parcelFileDescriptorOpenFileDescriptor, fileNotFoundException);
                throw fileNotFoundException;
            }
        } catch (IOException e4) {
            FileNotFoundException fileNotFoundException2 = new FileNotFoundException("Canonicalization failed.");
            fileNotFoundException2.initCause(e4);
            throw fileNotFoundException2;
        }
    }

    private static String zzb(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith(RemoteSettings.FORWARD_SLASH_STRING) ? canonicalPath.concat(RemoteSettings.FORWARD_SLASH_STRING) : canonicalPath;
    }

    private static void zzc(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException {
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(str);
                if (OsConstants.S_ISLNK(structStatLstat.st_mode)) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(str)));
                }
                if (structStatFstat.st_dev != structStatLstat.st_dev || structStatFstat.st_ino != structStatLstat.st_ino) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(str)));
                }
            } catch (ErrnoException e2) {
                throw new IOException(e2);
            }
        } catch (ErrnoException e3) {
            throw new IOException(e3);
        }
    }

    private static void zzd(ParcelFileDescriptor parcelFileDescriptor, FileNotFoundException fileNotFoundException) {
        try {
            parcelFileDescriptor.close();
        } catch (IOException e2) {
            fileNotFoundException.addSuppressed(e2);
        }
    }

    private static File[] zze(Callable callable) {
        try {
            return (File[]) callable.call();
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Exception e3) {
            kotlinx.io.a.n(e3);
            return null;
        }
    }
}
