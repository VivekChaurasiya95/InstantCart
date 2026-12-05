package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import in.swiggy.android.feature.logout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzde implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayListA = null;
        String strW = null;
        String strW2 = null;
        boolean zT = false;
        boolean zT2 = false;
        boolean zT3 = false;
        boolean zT4 = false;
        long jC0 = Long.MAX_VALUE;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                locationRequest = (LocationRequest) a.v(parcel, i2, LocationRequest.CREATOR);
            } else if (c2 != 5) {
                switch (c2) {
                    case '\b':
                        zT = a.T(i2, parcel);
                        break;
                    case '\t':
                        zT2 = a.T(i2, parcel);
                        break;
                    case '\n':
                        strW = a.w(i2, parcel);
                        break;
                    case 11:
                        zT3 = a.T(i2, parcel);
                        break;
                    case '\f':
                        zT4 = a.T(i2, parcel);
                        break;
                    case '\r':
                        strW2 = a.w(i2, parcel);
                        break;
                    case 14:
                        jC0 = a.c0(i2, parcel);
                        break;
                    default:
                        a.i0(i2, parcel);
                        break;
                }
            } else {
                arrayListA = a.A(parcel, i2, ClientIdentity.CREATOR);
            }
        }
        a.B(iM0, parcel);
        return new zzdd(locationRequest, arrayListA, zT, zT2, strW, zT3, zT4, strW2, jC0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzdd[i2];
    }
}
