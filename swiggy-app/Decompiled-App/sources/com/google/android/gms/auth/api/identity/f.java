package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        boolean zT = false;
        boolean zT2 = false;
        boolean zT3 = false;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        ArrayList arrayListY = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 2:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 3:
                    strW2 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 4:
                    zT2 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 5:
                    strW3 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 6:
                    arrayListY = in.swiggy.android.feature.logout.a.y(i2, parcel);
                    break;
                case 7:
                    zT3 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new BeginSignInRequest.GoogleIdTokenRequestOptions(zT, strW, strW2, zT2, strW3, arrayListY, zT3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new BeginSignInRequest.GoogleIdTokenRequestOptions[i2];
    }
}
