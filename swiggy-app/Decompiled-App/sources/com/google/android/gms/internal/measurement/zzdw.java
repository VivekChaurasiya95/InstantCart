package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzdw implements Parcelable.Creator<zzdt> {
    @Override // android.os.Parcelable.Creator
    public final zzdt createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        long jC0 = 0;
        long jC1 = 0;
        boolean zT = false;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        Bundle bundleR = null;
        String strW4 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    jC0 = a.c0(i2, parcel);
                    break;
                case 2:
                    jC1 = a.c0(i2, parcel);
                    break;
                case 3:
                    zT = a.T(i2, parcel);
                    break;
                case 4:
                    strW = a.w(i2, parcel);
                    break;
                case 5:
                    strW2 = a.w(i2, parcel);
                    break;
                case 6:
                    strW3 = a.w(i2, parcel);
                    break;
                case 7:
                    bundleR = a.r(i2, parcel);
                    break;
                case '\b':
                    strW4 = a.w(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzdt(jC0, jC1, zT, strW, strW2, strW3, bundleR, strW4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzdt[] newArray(int i2) {
        return new zzdt[i2];
    }
}
