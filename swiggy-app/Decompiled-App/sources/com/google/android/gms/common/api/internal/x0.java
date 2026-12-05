package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20676a;
    public final ConnectionResult b;

    public x0(ConnectionResult connectionResult, int i2) {
        com.google.android.gms.common.internal.c0.i(connectionResult);
        this.b = connectionResult;
        this.f20676a = i2;
    }

    public final int a() {
        return this.f20676a;
    }

    public final ConnectionResult b() {
        return this.b;
    }
}
