package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        ArrayList arrayListA = null;
        zzbs zzbsVar = null;
        zzch zzchVar = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i2, zzca.CREATOR);
            } else if (c2 == 2) {
                zzbsVar = (zzbs) in.swiggy.android.feature.logout.a.v(parcel, i2, zzbs.CREATOR);
            } else if (c2 != 3) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                zzchVar = (zzch) in.swiggy.android.feature.logout.a.v(parcel, i2, zzch.CREATOR);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzcf(arrayListA, zzbsVar, zzchVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzcf[i2];
    }
}
