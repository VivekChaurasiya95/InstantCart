package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzyh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        zzxw zzxwVar = null;
        String strW = null;
        String strW2 = null;
        zzxx[] zzxxVarArr = null;
        zzxu[] zzxuVarArr = null;
        String[] strArrX = null;
        zzxp[] zzxpVarArr = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    zzxwVar = (zzxw) a.v(parcel, i2, zzxw.CREATOR);
                    break;
                case 2:
                    strW = a.w(i2, parcel);
                    break;
                case 3:
                    strW2 = a.w(i2, parcel);
                    break;
                case 4:
                    zzxxVarArr = (zzxx[]) a.z(parcel, i2, zzxx.CREATOR);
                    break;
                case 5:
                    zzxuVarArr = (zzxu[]) a.z(parcel, i2, zzxu.CREATOR);
                    break;
                case 6:
                    strArrX = a.x(i2, parcel);
                    break;
                case 7:
                    zzxpVarArr = (zzxp[]) a.z(parcel, i2, zzxp.CREATOR);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzxs(zzxwVar, strW, strW2, zzxxVarArr, zzxuVarArr, strArrX, zzxpVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzxs[i2];
    }
}
