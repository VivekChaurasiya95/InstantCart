package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        String strW = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                parcelFileDescriptor = (ParcelFileDescriptor) in.swiggy.android.feature.logout.a.v(parcel, i2, ParcelFileDescriptor.CREATOR);
            } else if (c2 != 2) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbu(parcelFileDescriptor, strW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbu[i2];
    }
}
