package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        double dV = 0.0d;
        int iA0 = 0;
        int iA1 = 0;
        boolean zT = false;
        String strW = null;
        String strW2 = null;
        Point[] pointArr = null;
        zzn zznVar = null;
        zzq zzqVar = null;
        zzr zzrVar = null;
        zzt zztVar = null;
        zzs zzsVar = null;
        zzo zzoVar = null;
        zzk zzkVar = null;
        zzl zzlVar = null;
        zzm zzmVar = null;
        byte[] bArrS = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 2:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 3:
                    strW = a.w(i2, parcel);
                    break;
                case 4:
                    strW2 = a.w(i2, parcel);
                    break;
                case 5:
                    iA1 = a.a0(i2, parcel);
                    break;
                case 6:
                    pointArr = (Point[]) a.z(parcel, i2, Point.CREATOR);
                    break;
                case 7:
                    zznVar = (zzn) a.v(parcel, i2, zzn.CREATOR);
                    break;
                case '\b':
                    zzqVar = (zzq) a.v(parcel, i2, zzq.CREATOR);
                    break;
                case '\t':
                    zzrVar = (zzr) a.v(parcel, i2, zzr.CREATOR);
                    break;
                case '\n':
                    zztVar = (zzt) a.v(parcel, i2, zzt.CREATOR);
                    break;
                case 11:
                    zzsVar = (zzs) a.v(parcel, i2, zzs.CREATOR);
                    break;
                case '\f':
                    zzoVar = (zzo) a.v(parcel, i2, zzo.CREATOR);
                    break;
                case '\r':
                    zzkVar = (zzk) a.v(parcel, i2, zzk.CREATOR);
                    break;
                case 14:
                    zzlVar = (zzl) a.v(parcel, i2, zzl.CREATOR);
                    break;
                case 15:
                    zzmVar = (zzm) a.v(parcel, i2, zzm.CREATOR);
                    break;
                case 16:
                    bArrS = a.s(i2, parcel);
                    break;
                case 17:
                    zT = a.T(i2, parcel);
                    break;
                case 18:
                    dV = a.V(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzu(iA0, strW, strW2, iA1, pointArr, zznVar, zzqVar, zzrVar, zztVar, zzsVar, zzoVar, zzkVar, zzlVar, zzmVar, bArrS, zT, dV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzu[i2];
    }
}
