package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        while (parcel.dataPosition() < iM0) {
            in.swiggy.android.feature.logout.a.i0(parcel.readInt(), parcel);
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbp();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbp[i2];
    }
}
