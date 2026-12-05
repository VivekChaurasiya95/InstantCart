package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzye implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        int iA0 = 0;
        boolean zT = false;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                iA0 = a.a0(i2, parcel);
            } else if (c2 != 2) {
                a.i0(i2, parcel);
            } else {
                zT = a.T(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzyd(iA0, zT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzyd[i2];
    }
}
