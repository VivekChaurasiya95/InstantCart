package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        String strW = null;
        int iA0 = 0;
        int iA1 = 0;
        String strW2 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
            } else if (c2 == 2) {
                iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
            } else if (c2 == 3) {
                strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
            } else if (c2 != 4) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                strW2 = in.swiggy.android.feature.logout.a.w(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzx(iA0, iA1, strW, strW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzx[i2];
    }
}
