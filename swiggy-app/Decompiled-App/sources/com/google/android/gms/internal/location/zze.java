package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import in.swiggy.android.feature.logout.a;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zze implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        List listZzk = zzds.zzk();
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        zzd zzdVar = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 2:
                    iA1 = a.a0(i2, parcel);
                    break;
                case 3:
                    strW = a.w(i2, parcel);
                    break;
                case 4:
                    strW2 = a.w(i2, parcel);
                    break;
                case 5:
                    iA2 = a.a0(i2, parcel);
                    break;
                case 6:
                    strW3 = a.w(i2, parcel);
                    break;
                case 7:
                    zzdVar = (zzd) a.v(parcel, i2, zzd.CREATOR);
                    break;
                case '\b':
                    listZzk = a.A(parcel, i2, Feature.CREATOR);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzd(iA0, iA1, strW, strW2, strW3, iA2, listZzk, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzd[i2];
    }
}
