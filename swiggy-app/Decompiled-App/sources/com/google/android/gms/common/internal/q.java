package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class q implements b, c {
    public static q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RootTelemetryConfiguration f20789c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f20790a;

    public static synchronized q a() {
        try {
            if (b == null) {
                b = new q();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    @Override // com.google.android.gms.common.internal.b
    public void onConnected(Bundle bundle) {
        ((com.google.android.gms.common.api.internal.g) this.f20790a).onConnected(bundle);
    }

    @Override // com.google.android.gms.common.internal.c
    public void onConnectionFailed(ConnectionResult connectionResult) {
        ((com.google.android.gms.common.api.internal.p) this.f20790a).onConnectionFailed(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.b
    public void onConnectionSuspended(int i2) {
        ((com.google.android.gms.common.api.internal.g) this.f20790a).onConnectionSuspended(i2);
    }
}
