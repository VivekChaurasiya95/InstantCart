package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.n;
import com.google.android.gms.location.c;
import in.swiggy.koordinates.compass.impl.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzcx implements n {
    final /* synthetic */ Location zza;

    public zzcx(zzcz zzczVar, Location location) {
        this.zza = location;
    }

    @Override // com.google.android.gms.common.api.internal.n
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((a) ((c) obj)).a(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.n
    public final void onNotifyListenerFailed() {
    }
}
