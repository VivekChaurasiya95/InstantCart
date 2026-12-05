package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzyg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        String strW4 = null;
        String strW5 = null;
        zzxq zzxqVar = null;
        zzxq zzxqVar2 = null;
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
                    strW4 = a.w(i2, parcel);
                    break;
                case 5:
                    strW5 = a.w(i2, parcel);
                    break;
                case 6:
                    zzxqVar = (zzxq) a.v(parcel, i2, zzxq.CREATOR);
                    break;
                case 7:
                    zzxqVar2 = (zzxq) a.v(parcel, i2, zzxq.CREATOR);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzxr(strW, strW2, strW3, strW4, strW5, zzxqVar, zzxqVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzxr[i2];
    }
}
