package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements k, IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f22804a;

    public i(IBinder iBinder) {
        this.f22804a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22804a;
    }

    @Override // com.google.android.play.core.splitinstall.internal.k
    public final void f0(String str, ArrayList arrayList, Bundle bundle, com.google.android.play.core.splitinstall.e eVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        parcelObtain.writeString(str);
        parcelObtain.writeTypedList(arrayList);
        int i2 = p.f22808a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(eVar);
        try {
            this.f22804a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
