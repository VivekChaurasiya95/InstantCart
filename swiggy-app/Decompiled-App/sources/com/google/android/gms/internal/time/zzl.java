package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        int iA0 = 0;
        Long lD0 = null;
        String strW = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                lD0 = a.d0(i2, parcel);
            } else if (c2 == 2) {
                strW = a.w(i2, parcel);
            } else if (c2 != 3) {
                a.i0(i2, parcel);
            } else {
                iA0 = a.a0(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzk(lD0, strW, iA0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzk[i2];
    }
}
