package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        zzg zzgVar = null;
        zzi zziVar = null;
        zzo zzoVar = null;
        ArrayList arrayListA = null;
        ArrayList arrayListA2 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                zzgVar = (zzg) a.v(parcel, i2, zzg.CREATOR);
            } else if (c2 == 2) {
                zziVar = (zzi) a.v(parcel, i2, zzi.CREATOR);
            } else if (c2 == 3) {
                zzoVar = (zzo) a.v(parcel, i2, zzo.CREATOR);
            } else if (c2 == 4) {
                arrayListA = a.A(parcel, i2, zzm.CREATOR);
            } else if (c2 != 5) {
                a.i0(i2, parcel);
            } else {
                arrayListA2 = a.A(parcel, i2, zzm.CREATOR);
            }
        }
        a.B(iM0, parcel);
        return new zzq(zzgVar, zziVar, zzoVar, arrayListA, arrayListA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzq[i2];
    }
}
