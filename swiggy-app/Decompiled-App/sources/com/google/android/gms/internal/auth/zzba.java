package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzba implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        int iA0 = 0;
        byte[] bArrS = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                iA0 = a.a0(i2, parcel);
            } else if (c2 == 2) {
                strW = a.w(i2, parcel);
            } else if (c2 != 3) {
                a.i0(i2, parcel);
            } else {
                bArrS = a.s(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzaz(iA0, strW, bArrS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzaz[i2];
    }
}
