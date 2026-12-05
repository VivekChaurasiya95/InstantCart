package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        byte[] bArrS = null;
        boolean zT = false;
        String strW = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
            } else if (c2 == 2) {
                bArrS = in.swiggy.android.feature.logout.a.s(i2, parcel);
            } else if (c2 != 3) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new BeginSignInRequest.PasskeysRequestOptions(strW, zT, bArrS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new BeginSignInRequest.PasskeysRequestOptions[i2];
    }
}
