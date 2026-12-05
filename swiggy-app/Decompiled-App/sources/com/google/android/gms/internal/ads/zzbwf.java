package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        zzm zzmVar = null;
        String strW = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 2) {
                zzmVar = (zzm) in.swiggy.android.feature.logout.a.v(parcel, i2, zzm.CREATOR);
            } else if (c2 != 3) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbwe(zzmVar, strW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbwe[i2];
    }
}
