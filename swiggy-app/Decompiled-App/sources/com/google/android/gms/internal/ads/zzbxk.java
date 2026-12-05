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

/* JADX INFO: loaded from: classes4.dex */
public final class zzbxk extends com.google.android.gms.ads.rewardedinterstitial.a {
    private final String zza;
    private final zzbwq zzb;
    private final Context zzc;
    private final zzbxi zzd;
    private k zze;
    private com.google.android.gms.ads.rewarded.a zzf;
    private p zzg;
    private final long zzh = System.currentTimeMillis();

    public zzbxk(Context context, String str) {
        this.zza = str;
        this.zzc = context.getApplicationContext();
        r rVar = u.f20132e.b;
        zzbph zzbphVar = new zzbph();
        rVar.getClass();
        this.zzb = (zzbwq) new com.google.android.gms.ads.internal.client.a(context, str, zzbphVar).d(context, false);
        this.zzd = new zzbxi();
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

    public final String getAdUnitId() {
        return this.zza;
    }

    public final k getFullScreenContentCallback() {
        return this.zze;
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
        try {
            zzbwq zzbwqVar = this.zzb;
            zzbwn zzbwnVarZzd = zzbwqVar != null ? zzbwqVar.zzd() : null;
            if (zzbwnVarZzd != null) {
                return new zzbxa(zzbwnVarZzd);
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
        return b.b1;
    }

    public final void setFullScreenContentCallback(k kVar) {
        this.zze = kVar;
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
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                zzbwqVar.zzm(new zzbxe(eVar));
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void show(@NonNull Activity activity, @NonNull q qVar) {
        zzbxi zzbxiVar = this.zzd;
        zzbxiVar.zzc(qVar);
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

    public final void zza(z1 z1Var, com.google.android.gms.ads.rewardedinterstitial.b bVar) {
        try {
            zzbwq zzbwqVar = this.zzb;
            if (zzbwqVar != null) {
                z1Var.f20157j = this.zzh;
                zzbwqVar.zzh(r2.a(this.zzc, z1Var), new zzbxj(bVar, this));
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }
}
