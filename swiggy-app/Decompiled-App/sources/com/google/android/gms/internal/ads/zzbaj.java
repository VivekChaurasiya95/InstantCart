package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.appopen.b;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.k;
import com.google.android.gms.ads.p;
import com.google.android.gms.ads.u;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbaj extends b {
    k zza;
    private final zzban zzb;

    @NonNull
    private volatile String zzc;
    private final zzbak zzd = new zzbak();
    private p zze;

    public zzbaj(zzban zzbanVar, String str) {
        this.zzb = zzbanVar;
        this.zzc = str;
    }

    public final String getAdUnitId() {
        String str;
        if (this.zzc != null && !this.zzc.isEmpty()) {
            return this.zzc;
        }
        synchronized (this) {
            try {
                String strZzg = this.zzb.zzg();
                if (strZzg != null && !strZzg.isEmpty()) {
                    this.zzc = strZzg;
                }
            } catch (RemoteException e2) {
                e.g("#007 Could not call remote method.", e2);
            }
            str = this.zzc;
        }
        return str;
    }

    public final k getFullScreenContentCallback() {
        return this.zza;
    }

    public final p getOnPaidEventListener() {
        return null;
    }

    @NonNull
    public final u getResponseInfo() {
        s1 s1VarZzf;
        try {
            s1VarZzf = this.zzb.zzf();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            s1VarZzf = null;
        }
        return new u(s1VarZzf);
    }

    public final void setFullScreenContentCallback(k kVar) {
        this.zza = kVar;
        this.zzd.zzg(kVar);
    }

    public final void setImmersiveMode(boolean z) {
        try {
            this.zzb.zzh(z);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void setOnPaidEventListener(p pVar) {
        try {
            this.zzb.zzi(new n2());
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void show(@NonNull Activity activity) {
        try {
            this.zzb.zzj(new com.google.android.gms.dynamic.b(activity), this.zzd);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }
}
