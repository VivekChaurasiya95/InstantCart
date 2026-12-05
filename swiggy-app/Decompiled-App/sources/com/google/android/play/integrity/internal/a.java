package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f22859a;
    public final String b;

    public a(IBinder iBinder, String str) {
        this.f22859a = iBinder;
        this.b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22859a;
    }

    public final void d(int i2, Parcel parcel) {
        try {
            this.f22859a.transact(i2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
