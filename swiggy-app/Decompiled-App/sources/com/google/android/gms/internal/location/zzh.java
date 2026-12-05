package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        Status status = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            if (((char) i2) != 1) {
                a.i0(i2, parcel);
            } else {
                status = (Status) a.v(parcel, i2, Status.CREATOR);
            }
        }
        a.B(iM0, parcel);
        return new zzg(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzg[i2];
    }
}
