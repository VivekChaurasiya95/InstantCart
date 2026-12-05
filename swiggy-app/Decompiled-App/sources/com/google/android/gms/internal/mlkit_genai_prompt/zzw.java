package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        ArrayList arrayListA = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            if (((char) i2) != 1) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i2, zzx.CREATOR);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzv(arrayListA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzv[i2];
    }
}
