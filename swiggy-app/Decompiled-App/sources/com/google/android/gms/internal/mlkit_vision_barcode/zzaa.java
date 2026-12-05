package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        String strW2 = null;
        int iA0 = 0;
        String strW3 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 2) {
                iA0 = a.a0(i2, parcel);
            } else if (c2 == 3) {
                strW = a.w(i2, parcel);
            } else if (c2 == 4) {
                strW3 = a.w(i2, parcel);
            } else if (c2 != 5) {
                a.i0(i2, parcel);
            } else {
                strW2 = a.w(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzn(iA0, strW, strW3, strW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzn[i2];
    }
}
