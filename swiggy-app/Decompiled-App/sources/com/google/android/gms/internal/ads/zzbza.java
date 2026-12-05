package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbza implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        String strW = null;
        String strW2 = null;
        zzr zzrVar = null;
        zzm zzmVar = null;
        String strW3 = null;
        int iA0 = 0;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 2:
                    strW2 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 3:
                    zzrVar = (zzr) in.swiggy.android.feature.logout.a.v(parcel, i2, zzr.CREATOR);
                    break;
                case 4:
                    zzmVar = (zzm) in.swiggy.android.feature.logout.a.v(parcel, i2, zzm.CREATOR);
                    break;
                case 5:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 6:
                    strW3 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbyz(strW, strW2, zzrVar, zzmVar, iA0, strW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbyz[i2];
    }
}
