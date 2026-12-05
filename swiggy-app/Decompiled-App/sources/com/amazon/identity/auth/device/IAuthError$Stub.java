package com.amazon.identity.auth.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IAuthError$Stub extends Binder implements b {
    public IAuthError$Stub() {
        attachInterface(this, "com.amazon.identity.auth.device.IAuthError");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 != 1598968902) {
            return super.onTransact(i2, parcel, parcel2, i3);
        }
        parcel2.writeString("com.amazon.identity.auth.device.IAuthError");
        return true;
    }
}
