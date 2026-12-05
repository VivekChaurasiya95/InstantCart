package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        int iA0 = 0;
        int iA1 = 0;
        String strW = null;
        IBinder iBinderZ = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 2) {
                strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
            } else if (c2 == 3) {
                iBinderZ = in.swiggy.android.feature.logout.a.Z(i2, parcel);
            } else if (c2 == 4) {
                iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
            } else if (c2 != 5) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        PinConfig.Glyph glyph = new PinConfig.Glyph();
        glyph.f21252c = -5041134;
        glyph.f21253d = -16777216;
        glyph.f21251a = strW;
        glyph.b = iBinderZ != null ? new b(com.google.android.gms.dynamic.b.d(iBinderZ)) : null;
        glyph.f21252c = iA0;
        glyph.f21253d = iA1;
        return glyph;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new PinConfig.Glyph[i2];
    }
}
