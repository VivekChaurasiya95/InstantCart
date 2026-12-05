package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.n;

/* JADX INFO: loaded from: classes4.dex */
final class zzcv implements n {
    final /* synthetic */ zzcw zza;

    public zzcv(zzcw zzcwVar) {
        this.zza = zzcwVar;
    }

    @Override // com.google.android.gms.common.api.internal.n
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        this.zza.zza.zzb();
    }

    @Override // com.google.android.gms.common.api.internal.n
    public final void onNotifyListenerFailed() {
    }
}
