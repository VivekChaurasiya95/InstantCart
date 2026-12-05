package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzo implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        while (parcel.dataPosition() < iM0) {
            a.i0(parcel.readInt(), parcel);
        }
        a.B(iM0, parcel);
        return new zzn();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzn[i2];
    }
}
