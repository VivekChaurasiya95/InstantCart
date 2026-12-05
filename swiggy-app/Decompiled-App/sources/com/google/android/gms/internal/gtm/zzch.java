package com.google.android.gms.internal.gtm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.analytics.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class zzch extends zzbu {
    private final zzax zza;

    public zzch(zzbx zzbxVar) {
        super(zzbxVar);
        this.zza = new zzax();
    }

    public final zzax zza() {
        zzV();
        return this.zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
        n nVarZzq = zzq();
        if (nVarZzq.f20312d == null) {
            synchronized (nVarZzq) {
                try {
                    if (nVarZzq.f20312d == null) {
                        zzax zzaxVar = new zzax();
                        PackageManager packageManager = nVarZzq.f20310a.getPackageManager();
                        String packageName = nVarZzq.f20310a.getPackageName();
                        zzaxVar.zzi(packageName);
                        zzaxVar.zzj(packageManager.getInstallerPackageName(packageName));
                        String str = null;
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(nVarZzq.f20310a.getPackageName(), 0);
                            if (packageInfo != null) {
                                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    packageName = applicationLabel.toString();
                                }
                                str = packageInfo.versionName;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                            LogInstrumentation.e("GAv4", "Error retrieving package info: appName set to " + packageName);
                        }
                        zzaxVar.zzk(packageName);
                        zzaxVar.zzl(str);
                        nVarZzq.f20312d = zzaxVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        nVarZzq.f20312d.zzc(this.zza);
        zzfv zzfvVarZzB = zzB();
        zzfvVarZzB.zzV();
        String str2 = zzfvVarZzB.zzb;
        if (str2 != null) {
            this.zza.zzk(str2);
        }
        zzfvVarZzB.zzV();
        String str3 = zzfvVarZzB.zza;
        if (str3 != null) {
            this.zza.zzl(str3);
        }
    }
}
