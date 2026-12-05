package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        int iA0 = 0;
        boolean zT = false;
        int iA1 = 0;
        int iA2 = 0;
        zzr[] zzrVarArr = null;
        zzf zzfVar = null;
        zzf zzfVar2 = null;
        zzf zzfVar3 = null;
        String strW = null;
        String strW2 = null;
        float fX = 0.0f;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 2:
                    zzrVarArr = (zzr[]) a.z(parcel, i2, zzr.CREATOR);
                    break;
                case 3:
                    zzfVar = (zzf) a.v(parcel, i2, zzf.CREATOR);
                    break;
                case 4:
                    zzfVar2 = (zzf) a.v(parcel, i2, zzf.CREATOR);
                    break;
                case 5:
                    zzfVar3 = (zzf) a.v(parcel, i2, zzf.CREATOR);
                    break;
                case 6:
                    strW = a.w(i2, parcel);
                    break;
                case 7:
                    fX = a.X(i2, parcel);
                    break;
                case '\b':
                    strW2 = a.w(i2, parcel);
                    break;
                case '\t':
                    iA0 = a.a0(i2, parcel);
                    break;
                case '\n':
                    zT = a.T(i2, parcel);
                    break;
                case 11:
                    iA1 = a.a0(i2, parcel);
                    break;
                case '\f':
                    iA2 = a.a0(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzl(zzrVarArr, zzfVar, zzfVar2, zzfVar3, strW, fX, strW2, iA0, zT, iA1, iA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzl[i2];
    }
}
