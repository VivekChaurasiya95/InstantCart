package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzvg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        ArrayList arrayListA = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                strW = a.w(i2, parcel);
            } else if (c2 != 2) {
                a.i0(i2, parcel);
            } else {
                arrayListA = a.A(parcel, i2, zzuz.CREATOR);
            }
        }
        a.B(iM0, parcel);
        return new zzvf(strW, arrayListA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzvf[i2];
    }
}
