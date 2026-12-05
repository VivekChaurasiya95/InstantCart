package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        int iA0 = 0;
        short s = 0;
        int iA1 = 0;
        double dV = 0.0d;
        double dV2 = 0.0d;
        float fX = 0.0f;
        long jC0 = 0;
        int iA2 = -1;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    strW = a.w(i2, parcel);
                    break;
                case 2:
                    jC0 = a.c0(i2, parcel);
                    break;
                case 3:
                    a.n0(parcel, i2, 4);
                    s = (short) parcel.readInt();
                    break;
                case 4:
                    dV = a.V(i2, parcel);
                    break;
                case 5:
                    dV2 = a.V(i2, parcel);
                    break;
                case 6:
                    fX = a.X(i2, parcel);
                    break;
                case 7:
                    iA0 = a.a0(i2, parcel);
                    break;
                case '\b':
                    iA1 = a.a0(i2, parcel);
                    break;
                case '\t':
                    iA2 = a.a0(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzdh(strW, iA0, s, dV, dV2, fX, jC0, iA1, iA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzdh[i2];
    }
}
