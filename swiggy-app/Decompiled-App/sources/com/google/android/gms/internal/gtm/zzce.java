package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.os.RemoteException;
import com.google.android.gms.analytics.n;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.stats.a;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public final class zzce extends zzbu {
    private final zzcd zza;
    private final zzcy zzb;
    private final zzfq zzc;
    private zzfa zzd;

    public zzce(zzbx zzbxVar) {
        super(zzbxVar);
        this.zzc = new zzfq(zzbxVar.zzr());
        this.zza = new zzcd(this);
        this.zzb = new zzca(this, zzbxVar);
    }

    public static /* synthetic */ void zzb(zzce zzceVar, ComponentName componentName) {
        n.b();
        if (zzceVar.zzd != null) {
            zzceVar.zzd = null;
            zzceVar.zzO("Disconnected from device AnalyticsService", componentName);
            zzceVar.zzs().zzk();
        }
    }

    public static /* synthetic */ void zzi(zzce zzceVar, zzfa zzfaVar) {
        n.b();
        zzceVar.zzd = zzfaVar;
        zzceVar.zzj();
        zzceVar.zzs().zzj();
    }

    private final void zzj() {
        this.zzc.zzb();
        zzw();
        this.zzb.zzg(((Long) zzew.zzK.zzb()).longValue());
    }

    public final void zzc() {
        n.b();
        zzV();
        try {
            a.b().c(zzo(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        if (this.zzd != null) {
            this.zzd = null;
            zzs().zzk();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
    }

    public final boolean zze() {
        n.b();
        zzV();
        zzfa zzfaVar = this.zzd;
        if (zzfaVar == null) {
            return false;
        }
        try {
            zzfaVar.zze();
            zzj();
            return true;
        } catch (RemoteException unused) {
            zzN("Failed to clear hits from AnalyticsService");
            return false;
        }
    }

    public final boolean zzf() {
        n.b();
        zzV();
        if (this.zzd != null) {
            return true;
        }
        zzfa zzfaVarZza = this.zza.zza();
        if (zzfaVarZza == null) {
            return false;
        }
        this.zzd = zzfaVarZza;
        zzj();
        return true;
    }

    public final boolean zzg() {
        n.b();
        zzV();
        return this.zzd != null;
    }

    public final boolean zzh(zzez zzezVar) {
        String strZzk;
        c0.i(zzezVar);
        n.b();
        zzV();
        zzfa zzfaVar = this.zzd;
        if (zzfaVar == null) {
            return false;
        }
        if (zzezVar.zzh()) {
            zzw();
            strZzk = zzcv.zzi();
        } else {
            zzw();
            strZzk = zzcv.zzk();
        }
        try {
            zzfaVar.zzf(zzezVar.zzg(), zzezVar.zzd(), strZzk, Collections.EMPTY_LIST);
            zzj();
            return true;
        } catch (RemoteException unused) {
            zzN("Failed to send hits to AnalyticsService");
            return false;
        }
    }
}
