package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 2:
                    strW2 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 3:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 4:
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 5:
                    iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 6:
                    iA3 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 7:
                    iA4 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\b':
                    strW3 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzp(strW, strW2, iA0, iA1, iA2, iA3, iA4, strW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzp[i2];
    }
}
