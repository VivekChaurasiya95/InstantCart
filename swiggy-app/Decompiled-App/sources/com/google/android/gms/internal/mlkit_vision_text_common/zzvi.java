package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzvi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        boolean zT = false;
        int iA0 = 0;
        boolean zT2 = false;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        String strW4 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    strW = a.w(i2, parcel);
                    break;
                case 2:
                    strW2 = a.w(i2, parcel);
                    break;
                case 3:
                    strW3 = a.w(i2, parcel);
                    break;
                case 4:
                    zT = a.T(i2, parcel);
                    break;
                case 5:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 6:
                    strW4 = a.w(i2, parcel);
                    break;
                case 7:
                    zT2 = a.T(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzvh(strW, strW2, strW3, zT, iA0, strW4, zT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzvh[i2];
    }
}
