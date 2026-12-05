package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzyk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        double dV = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dV2 = 0.0d;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                dV = a.V(i2, parcel);
            } else if (c2 != 2) {
                a.i0(i2, parcel);
            } else {
                dV2 = a.V(i2, parcel);
            }
        }
        a.B(iM0, parcel);
        return new zzxv(dV, dV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzxv[i2];
    }
}
