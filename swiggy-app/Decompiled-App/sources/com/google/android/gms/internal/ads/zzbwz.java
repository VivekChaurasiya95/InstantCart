package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.m2;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.k;
import com.google.android.gms.ads.p;
import com.google.android.gms.ads.q;
import com.google.android.gms.ads.rewarded.b;
import com.google.android.gms.ads.rewarded.c;
import com.google.android.gms.ads.rewarded.d;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwz extends c {
    private volatile String zza;
    private final zzbwq zzb;
    private final Context zzc;
    private final zzbxi zzd;
    private com.google.android.gms.ads.rewarded.a zze;
    private p zzf;
    private k zzg;
    private final long zzh;

    public zzbwz(Context context, String str) {
        r rVar = u.f20132e.b;
        zzbph zzbphVar = new zzbph();
        rVar.getClass();
        this(context, str, (zzbwq) new com.google.android.gms.ads.internal.client.a(context, str, zzbphVar).d(context, false));
    }

    public final Bundle getAdMetadata() {
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                return zzbwqVar.zzb();
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
        return new Bundle();
    }

    @NonNull
    public final String getAdUnitId() {
        String str;
        if (this.zza != null && !this.zza.isEmpty()) {
            return this.zza;
        }
        synchronized (this) {
            try {
                String strZze = this.zzb.zze();
                if (strZze != null && !strZze.isEmpty()) {
                    this.zza = strZze;
                }
            } catch (RemoteException e2) {
                e.g("#007 Could not call remote method.", e2);
            }
            str = this.zza;
        }
        return str;
    }

    public final k getFullScreenContentCallback() {
        return this.zzg;
    }

    public final com.google.android.gms.ads.rewarded.a getOnAdMetadataChangedListener() {
        return null;
    }

    public final p getOnPaidEventListener() {
        return null;
    }

    @NonNull
    public final com.google.android.gms.ads.u getResponseInfo() {
        s1 s1VarZzc = null;
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                s1VarZzc = zzbwqVar.zzc();
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
        return new com.google.android.gms.ads.u(s1VarZzc);
    }

    @NonNull
    public final b getRewardItem() {
        com.google.android.gms.ads.internal.client.k kVar = b.b1;
        try {
            zzbwq zzbwqVar = this.zzb;
            zzbwn zzbwnVarZzd = zzbwqVar != null ? zzbwqVar.zzd() : null;
            return zzbwnVarZzd == null ? kVar : new zzbxa(zzbwnVarZzd);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            return kVar;
        }
    }

    public final void setFullScreenContentCallback(k kVar) {
        this.zzg = kVar;
        this.zzd.zzb(kVar);
    }

    public final void setImmersiveMode(boolean z) {
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                zzbwqVar.zzi(z);
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void setOnAdMetadataChangedListener(com.google.android.gms.ads.rewarded.a aVar) {
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                zzbwqVar.zzj(new m2());
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void setOnPaidEventListener(p pVar) {
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                zzbwqVar.zzk(new n2());
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void setServerSideVerificationOptions(com.google.android.gms.ads.rewarded.e eVar) {
    }

    public final void show(@NonNull Activity activity, @NonNull q qVar) {
        zzbxi zzbxiVar = this.zzd;
        zzbxiVar.zzc(qVar);
        if (activity == null) {
            e.e("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                zzbwqVar.zzl(zzbxiVar);
                zzbwqVar.zzn(new com.google.android.gms.dynamic.b(activity));
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void zza(z1 z1Var, d dVar) {
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                z1Var.f20157j = this.zzh;
                zzbwqVar.zzg(r2.a(this.zzc, z1Var), new zzbxd(dVar, this));
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public zzbwz(Context context, String str, zzbwq zzbwqVar) {
        this.zzh = System.currentTimeMillis();
        this.zzc = context.getApplicationContext();
        this.zza = str;
        this.zzb = zzbwqVar;
        this.zzd = new zzbxi();
    }
}
