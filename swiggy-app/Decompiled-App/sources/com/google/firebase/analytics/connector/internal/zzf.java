package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.w1;

/* JADX INFO: loaded from: classes4.dex */
final class zzf implements w1 {
    private final /* synthetic */ zzc zza;

    public zzf(zzc zzcVar) {
        this.zza = zzcVar;
    }

    @Override // com.google.android.gms.measurement.internal.w1
    public final void onEvent(String str, String str2, Bundle bundle, long j2) {
        if (this.zza.zza.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", zzd.zza(str2));
            this.zza.zzb.onMessageTriggered(2, bundle2);
        }
    }
}
