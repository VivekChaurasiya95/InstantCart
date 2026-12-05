package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        zzp zzpVar = null;
        String strW = null;
        String strW2 = null;
        zzq[] zzqVarArr = null;
        zzn[] zznVarArr = null;
        String[] strArrX = null;
        zzi[] zziVarArr = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 2:
                    zzpVar = (zzp) a.v(parcel, i2, zzp.CREATOR);
                    break;
                case 3:
                    strW = a.w(i2, parcel);
                    break;
                case 4:
                    strW2 = a.w(i2, parcel);
                    break;
                case 5:
                    zzqVarArr = (zzq[]) a.z(parcel, i2, zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (zzn[]) a.z(parcel, i2, zzn.CREATOR);
                    break;
                case 7:
                    strArrX = a.x(i2, parcel);
                    break;
                case '\b':
                    zziVarArr = (zzi[]) a.z(parcel, i2, zzi.CREATOR);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzl(zzpVar, strW, strW2, zzqVarArr, zznVarArr, strArrX, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzl[i2];
    }
}
