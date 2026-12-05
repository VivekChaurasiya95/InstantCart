package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        PinConfig.Glyph glyph = null;
        int iA0 = 0;
        int iA1 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 2) {
                iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
            } else if (c2 == 3) {
                iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
            } else if (c2 != 4) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                glyph = (PinConfig.Glyph) in.swiggy.android.feature.logout.a.v(parcel, i2, PinConfig.Glyph.CREATOR);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new PinConfig(iA0, iA1, glyph);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new PinConfig[i2];
    }
}
