package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class y implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f20803a;

    public y(IBinder iBinder) {
        this.f20803a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f20803a;
    }

    public final void d(f0 f0Var, GetServiceRequest getServiceRequest) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(f0Var.asBinder());
            parcelObtain.writeInt(1);
            androidx.databinding.o.a(getServiceRequest, parcelObtain, 0);
            this.f20803a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
