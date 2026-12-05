package com.amazon.identity.auth.device;

import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f14706a;

    public a(IBinder iBinder) {
        this.f14706a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14706a;
    }
}
