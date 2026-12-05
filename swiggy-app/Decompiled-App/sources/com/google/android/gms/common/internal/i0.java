package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f20766g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(f fVar, int i2, Bundle bundle) {
        super(fVar, i2, bundle);
        this.f20766g = fVar;
    }

    @Override // com.google.android.gms.common.internal.x
    public final boolean a() {
        this.f20766g.zzc.c(ConnectionResult.f20565f);
        return true;
    }

    @Override // com.google.android.gms.common.internal.x
    public final void b(ConnectionResult connectionResult) {
        f fVar = this.f20766g;
        if (fVar.enableLocalFallback() && fVar.zzg()) {
            fVar.zzf(16);
        } else {
            fVar.zzc.c(connectionResult);
            fVar.onConnectionFailed(connectionResult);
        }
    }
}
