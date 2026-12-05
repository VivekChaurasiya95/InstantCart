package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbue implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                iBinderZ = in.swiggy.android.feature.logout.a.Z(i2, parcel);
            } else if (c2 != 2) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                iBinderZ2 = in.swiggy.android.feature.logout.a.Z(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbud(iBinderZ, iBinderZ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbud[i2];
    }
}
