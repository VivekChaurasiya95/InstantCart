package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        String strW = null;
        String strW2 = null;
        zaa zaaVar = null;
        int iA0 = 0;
        int iA1 = 0;
        boolean zT = false;
        int iA2 = 0;
        boolean zT2 = false;
        int iA3 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 2:
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 3:
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 4:
                    iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 5:
                    zT2 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 6:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 7:
                    iA3 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\b':
                    strW2 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case '\t':
                    zaaVar = (zaa) in.swiggy.android.feature.logout.a.v(parcel, i2, zaa.CREATOR);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new FastJsonResponse$Field(iA0, iA1, zT, iA2, zT2, strW, iA3, strW2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new FastJsonResponse$Field[i2];
    }
}
