package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20535a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f20535a) {
            case 0:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    } else {
                        intent = (Intent) in.swiggy.android.feature.logout.a.v(parcel, i2, Intent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new CloudMessage(intent);
            default:
                return new zzd(parcel.readStrongBinder());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.f20535a) {
            case 0:
                return new CloudMessage[i2];
            default:
                return new zzd[i2];
        }
    }
}
