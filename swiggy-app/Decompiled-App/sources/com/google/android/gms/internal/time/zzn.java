package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzn implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        zzg zzgVar = null;
        zzg zzgVar2 = null;
        zzg zzgVar3 = null;
        zzg zzgVar4 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                zzgVar = (zzg) a.v(parcel, i2, zzg.CREATOR);
            } else if (c2 == 2) {
                zzgVar2 = (zzg) a.v(parcel, i2, zzg.CREATOR);
            } else if (c2 == 3) {
                zzgVar3 = (zzg) a.v(parcel, i2, zzg.CREATOR);
            } else if (c2 != 4) {
                a.i0(i2, parcel);
            } else {
                zzgVar4 = (zzg) a.v(parcel, i2, zzg.CREATOR);
            }
        }
        a.B(iM0, parcel);
        return new zzm(zzgVar, zzgVar2, zzgVar3, zzgVar4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzm[i2];
    }
}
