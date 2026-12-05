package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.admanager.c;
import com.google.android.gms.ads.admanager.e;
import com.google.android.gms.ads.internal.client.j;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.p2;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.w;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.k;
import com.google.android.gms.ads.l;
import com.google.android.gms.ads.p;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbmq extends c {
    private final Context zza;
    private final r2 zzb;
    private final j0 zzc;
    private volatile String zzd;
    private final zzbph zze;
    private final long zzf;
    private e zzg;
    private k zzh;
    private p zzi;

    public zzbmq(Context context, String str) {
        zzbph zzbphVar = new zzbph();
        this.zze = zzbphVar;
        this.zzf = System.currentTimeMillis();
        this.zza = context;
        this.zzd = str;
        this.zzb = r2.f20129a;
        r rVar = u.f20132e.b;
        zzr zzrVar = new zzr("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
        rVar.getClass();
        this.zzc = (j0) new j(rVar, context, zzrVar, str, zzbphVar).d(context, false);
    }

    public final String getAdUnitId() {
        String str;
        if (this.zzd != null && !this.zzd.isEmpty()) {
            return this.zzd;
        }
        synchronized (this) {
            try {
                String strZzr = this.zzc.zzr();
                if (strZzr != null && !strZzr.isEmpty()) {
                    this.zzd = strZzr;
                }
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
            str = this.zzd;
        }
        return str;
    }

    public final e getAppEventListener() {
        return this.zzg;
    }

    public final k getFullScreenContentCallback() {
        return this.zzh;
    }

    public final p getOnPaidEventListener() {
        return null;
    }

    @NonNull
    public final com.google.android.gms.ads.u getResponseInfo() {
        s1 s1VarZzk = null;
        try {
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                s1VarZzk = j0Var.zzk();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        return new com.google.android.gms.ads.u(s1VarZzk);
    }

    public final void setAppEventListener(e eVar) {
        try {
            this.zzg = eVar;
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                j0Var.s(eVar != null ? new zzazi(eVar) : null);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.interstitial.a
    public final void setFullScreenContentCallback(k kVar) {
        try {
            this.zzh = kVar;
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                j0Var.a0(new w(kVar));
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.interstitial.a
    public final void setImmersiveMode(boolean z) {
        try {
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                j0Var.n0(z);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void setOnPaidEventListener(p pVar) {
        try {
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                j0Var.w(new n2());
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.interstitial.a
    public final void show(@NonNull Activity activity) {
        if (activity == null) {
            com.google.android.gms.ads.internal.util.client.e.e("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                j0Var.C(new b(activity));
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void zza(z1 z1Var, com.google.android.gms.ads.c cVar) {
        try {
            j0 j0Var = this.zzc;
            if (j0Var != null) {
                z1Var.f20157j = this.zzf;
                r2 r2Var = this.zzb;
                Context context = this.zza;
                r2Var.getClass();
                j0Var.J(r2.a(context, z1Var), new p2(cVar, this));
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            com.google.ads.mediation.c cVar2 = (com.google.ads.mediation.c) cVar;
            cVar2.b.onAdFailedToLoad(cVar2.f16603a, new l(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }

    public zzbmq(Context context, String str, j0 j0Var) {
        this.zze = new zzbph();
        this.zzf = System.currentTimeMillis();
        this.zza = context;
        this.zzd = str;
        this.zzb = r2.f20129a;
        this.zzc = j0Var;
    }
}
