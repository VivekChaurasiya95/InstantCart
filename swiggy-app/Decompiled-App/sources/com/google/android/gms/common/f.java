package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.z;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.internal.common.zzad;
import com.google.android.gms.internal.common.zzah;
import com.google.android.gms.internal.common.zzal;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f20709c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20710a;
    public volatile String b;

    public f(Context context) {
        this.f20710a = context.getApplicationContext();
    }

    public static f a(Context context) {
        c0.i(context);
        synchronized (f.class) {
            if (f20709c == null) {
                i iVar = n.f20841a;
                synchronized (n.class) {
                    if (n.f20844e == null) {
                        n.f20844e = context.getApplicationContext();
                    } else {
                        LogInstrumentation.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f20709c = new f(context);
            }
        }
        return f20709c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean c(PackageInfo packageInfo, boolean z) {
        zzah zzahVarZzj;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                zzah zzahVar = z ? m.f20826c : m.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] byteArray = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        byteArray = signatureArr[0].toByteArray();
                    }
                    zzahVarZzj = byteArray != null ? zzah.zzk(byteArray) : zzah.zzj();
                } else {
                    com.google.android.gms.internal.common.zzr.zza(i2 >= 28);
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        zzahVarZzj = zzah.zzj();
                    } else {
                        int i3 = zzah.zzd;
                        zzad zzadVar = new zzad();
                        for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                            zzadVar.zzb(signature.toByteArray());
                        }
                        zzahVarZzj = zzadVar.zzd();
                    }
                }
                if (zzahVarZzj.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                zzah zzahVarZzh = zzahVarZzj.zzh();
                int size = zzahVarZzh.size();
                int i4 = 0;
                while (i4 < size) {
                    byte[] bArr = (byte[]) zzahVarZzh.get(i4);
                    zzal zzalVarListIterator = zzahVar.listIterator(0);
                    do {
                        int i5 = i4 + 1;
                        if (!zzalVarListIterator.hasNext()) {
                            i4 = i5;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) zzalVarListIterator.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                LogInstrumentation.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? d(packageInfo, m.f20825a) : d(packageInfo, m.f20825a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static j d(PackageInfo packageInfo, j... jVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                LogInstrumentation.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            k kVar = new k(packageInfo.signatures[0].toByteArray());
            for (int i2 = 0; i2 < jVarArr.length; i2++) {
                if (jVarArr[i2].equals(kVar)) {
                    return jVarArr[i2];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0166  */
    public final boolean b(int i2) {
        p pVarB;
        p pVarB2;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.f20710a.getPackageManager().getPackagesForUid(i2);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            pVarB = p.b("no pkgs");
        } else {
            pVarB = null;
            for (String str : packagesForUid) {
                if (str == null) {
                    pVarB = p.b("null pkg");
                } else if (str.equals(this.b)) {
                    pVarB = p.f20846d;
                } else {
                    i iVar = n.f20841a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            n.a();
                            boolean zQ = ((z) n.f20842c).q();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zQ) {
                                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a();
                                aVar.Y(str);
                                aVar.Z(e.a(this.f20710a));
                                aVar.a0();
                                com.bumptech.glide.manager.a aVarB0 = aVar.b0();
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                try {
                                    c0.i(n.f20844e);
                                    try {
                                        n.a();
                                        c0.i(n.f20844e);
                                        zzp zzpVarK = aVarB0.k(n.f20844e);
                                        try {
                                            zzr zzrVarK = aVarB0.j() ? ((z) n.f20842c).k(zzpVarK) : ((z) n.f20842c).r(zzpVarK);
                                            if (zzrVarK.zza()) {
                                                zzrVarK.zze();
                                                pVarB2 = p.e();
                                            } else {
                                                String strZzb = zzrVarK.zzb();
                                                PackageManager.NameNotFoundException nameNotFoundException = zzrVarK.zzd() == 4 ? new PackageManager.NameNotFoundException() : null;
                                                if (strZzb == null) {
                                                    strZzb = "error checking package certificate";
                                                }
                                                zzrVarK.zze();
                                                zzrVarK.zzd();
                                                pVarB2 = p.f(strZzb, nameNotFoundException);
                                            }
                                        } catch (RemoteException e2) {
                                            LogInstrumentation.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                            pVarB2 = p.c("module call", e2);
                                        }
                                    } catch (DynamiteModule$LoadingException e3) {
                                        LogInstrumentation.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                                        pVarB2 = p.c("module init: ".concat(String.valueOf(e3.getMessage())), e3);
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                } catch (Throwable th) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                    throw th;
                                }
                            } else {
                                try {
                                    PackageInfo packageInfo = this.f20710a.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                    boolean zA = e.a(this.f20710a);
                                    if (packageInfo == null) {
                                        pVarB2 = p.b("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            pVarB2 = p.b("single cert required");
                                        } else {
                                            k kVar = new k(packageInfo.signatures[0].toByteArray());
                                            String str2 = packageInfo.packageName;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                            try {
                                                p pVarB3 = n.b(str2, kVar, zA, false);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                if (!pVarB3.f20847a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                    pVarB2 = pVarB3;
                                                } else {
                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                    try {
                                                        p pVarB4 = n.b(str2, kVar, false, true);
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        if (pVarB4.f20847a) {
                                                            pVarB2 = p.b("debuggable release cert app rejected");
                                                        } else {
                                                            pVarB2 = pVarB3;
                                                        }
                                                    } catch (Throwable th2) {
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                throw th3;
                                            }
                                        }
                                    }
                                } catch (PackageManager.NameNotFoundException e4) {
                                    pVarB = p.c("no pkg ".concat(str), e4);
                                }
                            }
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } catch (RemoteException | DynamiteModule$LoadingException e5) {
                        LogInstrumentation.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (pVarB2.f20847a) {
                        this.b = str;
                    }
                    pVarB = pVarB2;
                }
                if (!pVarB.f20847a) {
                }
            }
            c0.i(pVarB);
        }
        pVarB.d();
        return pVarB.f20847a;
    }
}
