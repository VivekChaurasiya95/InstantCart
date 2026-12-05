package com.google.android.gms.internal.gtm;

import android.util.DisplayMetrics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcz extends zzbu {
    public zzcz(zzbx zzbxVar) {
        super(zzbxVar);
    }

    public final zzbc zza() {
        zzV();
        DisplayMetrics displayMetrics = zzq().f20310a.getResources().getDisplayMetrics();
        zzbc zzbcVar = new zzbc();
        zzbcVar.zze(zzfu.zzd(Locale.getDefault()));
        zzbcVar.zza = displayMetrics.widthPixels;
        zzbcVar.zzb = displayMetrics.heightPixels;
        return zzbcVar;
    }

    public final String zzb() {
        zzV();
        zzbc zzbcVarZza = zza();
        return zzbcVarZza.zza + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + zzbcVarZza.zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
    }
}
