package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        boolean zT = false;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 2:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 3:
                    iA1 = a.a0(i2, parcel);
                    break;
                case 4:
                    iA2 = a.a0(i2, parcel);
                    break;
                case 5:
                    iA3 = a.a0(i2, parcel);
                    break;
                case 6:
                    iA4 = a.a0(i2, parcel);
                    break;
                case 7:
                    iA5 = a.a0(i2, parcel);
                    break;
                case '\b':
                    zT = a.T(i2, parcel);
                    break;
                case '\t':
                    strW = a.w(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzj(iA0, iA1, iA2, iA3, iA4, iA5, zT, strW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzj[i2];
    }
}
