package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.h;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbav {
    private j0 zza;
    private final Context zzb;
    private final String zzc;
    private final z1 zzd;
    private final com.google.android.gms.ads.appopen.a zze;
    private final zzbph zzf = new zzbph();
    private final r2 zzg = r2.f20129a;

    public zzbav(Context context, String str, z1 z1Var, com.google.android.gms.ads.appopen.a aVar) {
        this.zzb = context;
        this.zzc = str;
        this.zzd = z1Var;
    }

    public final void zza() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzr zzrVar = new zzr("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
            r rVar = u.f20132e.b;
            Context context = this.zzb;
            String str = this.zzc;
            zzbph zzbphVar = this.zzf;
            rVar.getClass();
            j0 j0Var = (j0) new h(rVar, context, zzrVar, str, zzbphVar).d(context, false);
            this.zza = j0Var;
            if (j0Var != null) {
                z1 z1Var = this.zzd;
                z1Var.f20157j = jCurrentTimeMillis;
                j0Var.z(new zzbai(null, str));
                j0 j0Var2 = this.zza;
                this.zzg.getClass();
                j0Var2.t(r2.a(context, z1Var));
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }
}
