package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.analytics.n;
import com.google.android.gms.common.internal.c0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbs extends zzbu {
    private final zzcm zza;

    public zzbs(zzbx zzbxVar, zzby zzbyVar) {
        super(zzbxVar);
        c0.i(zzbyVar);
        this.zza = new zzcm(zzbxVar, zzbyVar);
    }

    public final long zza(zzbz zzbzVar) {
        zzV();
        c0.i(zzbzVar);
        n.b();
        long jZzb = this.zza.zzb(zzbzVar, true);
        if (jZzb != 0) {
            return jZzb;
        }
        this.zza.zzk(zzbzVar);
        return 0L;
    }

    public final void zzc() {
        zzV();
        Context contextZzo = zzo();
        if (!zzfk.zzb(contextZzo) || !zzfp.zzh(contextZzo)) {
            zze(null);
            return;
        }
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(contextZzo, "com.google.android.gms.analytics.AnalyticsService"));
        contextZzo.startService(intent);
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
        this.zza.zzW();
    }

    public final void zze(zzdb zzdbVar) {
        zzV();
        n nVarZzq = zzq();
        zzbq zzbqVar = new zzbq(this, zzdbVar);
        nVarZzq.getClass();
        nVarZzq.f20311c.submit(zzbqVar);
    }

    public final void zzf(String str, Runnable runnable) {
        c0.g(str, "campaign param can't be empty");
        n nVarZzq = zzq();
        zzbm zzbmVar = new zzbm(this, str, runnable);
        nVarZzq.getClass();
        nVarZzq.f20311c.submit(zzbmVar);
    }

    public final void zzg() {
        zzV();
        zzw();
        n nVarZzq = zzq();
        zzbp zzbpVar = new zzbp(this);
        nVarZzq.getClass();
        nVarZzq.f20311c.submit(zzbpVar);
    }

    public final void zzh(zzez zzezVar) {
        c0.i(zzezVar);
        zzV();
        zzF("Hit delivery requested", zzezVar);
        n nVarZzq = zzq();
        zzbo zzboVar = new zzbo(this, zzezVar);
        nVarZzq.getClass();
        nVarZzq.f20311c.submit(zzboVar);
    }

    public final void zzi() {
        n.b();
        this.zza.zzl();
    }

    public final void zzj() {
        n.b();
        this.zza.zzm();
    }

    public final void zzk() {
        zzV();
        n.b();
        n.b();
        zzcm zzcmVar = this.zza;
        zzcmVar.zzV();
        zzcmVar.zzN("Service disconnected");
    }

    public final void zzl(int i2) {
        zzV();
        zzF("setLocalDispatchPeriod (sec)", Integer.valueOf(i2));
        n nVarZzq = zzq();
        zzbn zzbnVar = new zzbn(this, i2);
        nVarZzq.getClass();
        nVarZzq.f20311c.submit(zzbnVar);
    }

    public final void zzm() {
        this.zza.zzZ();
    }

    public final boolean zzn() {
        zzV();
        try {
            zzq().a(new zzbr(this)).get(4L, TimeUnit.SECONDS);
            return true;
        } catch (InterruptedException e2) {
            zzR("syncDispatchLocalHits interrupted", e2);
            return false;
        } catch (ExecutionException e3) {
            zzJ("syncDispatchLocalHits failed", e3);
            return false;
        } catch (TimeoutException e4) {
            zzR("syncDispatchLocalHits timed out", e4);
            return false;
        }
    }
}
