package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzyc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        String strW2 = null;
        byte[] bArrS = null;
        Point[] pointArr = null;
        zzxu zzxuVar = null;
        zzxx zzxxVar = null;
        zzxy zzxyVar = null;
        zzya zzyaVar = null;
        zzxz zzxzVar = null;
        zzxv zzxvVar = null;
        zzxr zzxrVar = null;
        zzxs zzxsVar = null;
        zzxt zzxtVar = null;
        int iA0 = 0;
        int iA1 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 2:
                    strW = a.w(i2, parcel);
                    break;
                case 3:
                    strW2 = a.w(i2, parcel);
                    break;
                case 4:
                    bArrS = a.s(i2, parcel);
                    break;
                case 5:
                    pointArr = (Point[]) a.z(parcel, i2, Point.CREATOR);
                    break;
                case 6:
                    iA1 = a.a0(i2, parcel);
                    break;
                case 7:
                    zzxuVar = (zzxu) a.v(parcel, i2, zzxu.CREATOR);
                    break;
                case '\b':
                    zzxxVar = (zzxx) a.v(parcel, i2, zzxx.CREATOR);
                    break;
                case '\t':
                    zzxyVar = (zzxy) a.v(parcel, i2, zzxy.CREATOR);
                    break;
                case '\n':
                    zzyaVar = (zzya) a.v(parcel, i2, zzya.CREATOR);
                    break;
                case 11:
                    zzxzVar = (zzxz) a.v(parcel, i2, zzxz.CREATOR);
                    break;
                case '\f':
                    zzxvVar = (zzxv) a.v(parcel, i2, zzxv.CREATOR);
                    break;
                case '\r':
                    zzxrVar = (zzxr) a.v(parcel, i2, zzxr.CREATOR);
                    break;
                case 14:
                    zzxsVar = (zzxs) a.v(parcel, i2, zzxs.CREATOR);
                    break;
                case 15:
                    zzxtVar = (zzxt) a.v(parcel, i2, zzxt.CREATOR);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzyb(iA0, strW, strW2, bArrS, pointArr, iA1, zzxuVar, zzxxVar, zzxyVar, zzyaVar, zzxzVar, zzxvVar, zzxrVar, zzxsVar, zzxtVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzyb[i2];
    }
}
