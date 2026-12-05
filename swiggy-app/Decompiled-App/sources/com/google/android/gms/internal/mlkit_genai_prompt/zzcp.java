package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcp implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        boolean zT = false;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            if (((char) i2) != 1) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzco(zT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzco[i2];
    }
}
