package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        String strW = null;
        Bundle bundleR = null;
        zzv zzvVar = null;
        float fX = 0.0f;
        float fX2 = 0.0f;
        int iA0 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 2:
                    fX = in.swiggy.android.feature.logout.a.X(i2, parcel);
                    break;
                case 3:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 4:
                    fX2 = in.swiggy.android.feature.logout.a.X(i2, parcel);
                    break;
                case 5:
                    bundleR = in.swiggy.android.feature.logout.a.r(i2, parcel);
                    break;
                case 6:
                    zzvVar = (zzv) in.swiggy.android.feature.logout.a.v(parcel, i2, zzv.CREATOR);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzca(strW, fX, iA0, fX2, bundleR, zzvVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzca[i2];
    }
}
