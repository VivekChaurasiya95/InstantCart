package com.google.android.gms.internal.time;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.util.a;
import in.swiggy.android.listingkit.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzbq extends BroadcastReceiver {
    final /* synthetic */ a zza;

    public zzbq(zzbr zzbrVar, a aVar) {
        this.zza = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i2 = zzbr.zza;
        zzq zzqVar = (zzq) e.v(intent, "om.google.android.gms.time.TIME_SIGNAL_RESULT", zzq.CREATOR);
        if (zzqVar == null) {
            ((zzec) zzaj.zza.zzc()).zzm("Intent received=%s contains unexpectedly null time signal", intent);
            return;
        }
        a aVar = this.zza;
        ((zzec) zzaj.zza.zzf()).zzn("Intent received=%s containing time signal=%s", intent, zzqVar);
        aVar.accept(zzqVar);
    }
}
