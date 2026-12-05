package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        int iA0 = 0;
        long jC0 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                jC0 = a.c0(i2, parcel);
            } else if (c2 != 2) {
                a.i0(i2, parcel);
            } else {
                iA0 = a.a0(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzg(jC0, iA0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzg[i2];
    }
}
