package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            if (((char) i2) != 2) {
                a.i0(i2, parcel);
            } else {
                strW = a.w(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzp(strW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzp[i2];
    }
}
