package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzur implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        long jC0 = 0;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                iA0 = a.a0(i2, parcel);
            } else if (c2 == 2) {
                iA1 = a.a0(i2, parcel);
            } else if (c2 == 3) {
                iA2 = a.a0(i2, parcel);
            } else if (c2 == 4) {
                iA3 = a.a0(i2, parcel);
            } else if (c2 != 5) {
                a.i0(i2, parcel);
            } else {
                jC0 = a.c0(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzuq(iA0, iA1, iA2, iA3, jC0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzuq[i2];
    }
}
