package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        boolean zT = false;
        zzn[] zznVarArr = null;
        zzf zzfVar = null;
        zzf zzfVar2 = null;
        String strW = null;
        String strW2 = null;
        float fX = 0.0f;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 2:
                    zznVarArr = (zzn[]) a.z(parcel, i2, zzn.CREATOR);
                    break;
                case 3:
                    zzfVar = (zzf) a.v(parcel, i2, zzf.CREATOR);
                    break;
                case 4:
                    zzfVar2 = (zzf) a.v(parcel, i2, zzf.CREATOR);
                    break;
                case 5:
                    strW = a.w(i2, parcel);
                    break;
                case 6:
                    fX = a.X(i2, parcel);
                    break;
                case 7:
                    strW2 = a.w(i2, parcel);
                    break;
                case '\b':
                    zT = a.T(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzr(zznVarArr, zzfVar, zzfVar2, strW, fX, strW2, zT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzr[i2];
    }
}
