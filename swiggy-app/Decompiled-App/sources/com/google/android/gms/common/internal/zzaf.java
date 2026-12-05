package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class zzaf extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectionResult f20814a;

    public zzaf(ConnectionResult connectionResult) {
        c0.b(connectionResult.a(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f20814a = connectionResult;
    }
}
