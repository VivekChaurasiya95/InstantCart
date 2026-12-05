package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfw;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbfw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        int iA0 = 0;
        boolean zT = false;
        int iA1 = 0;
        boolean zT2 = false;
        int iA2 = 0;
        boolean zT3 = false;
        int iA3 = 0;
        int iA4 = 0;
        boolean zT4 = false;
        int iA5 = 0;
        zzfw zzfwVar = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 2:
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 3:
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 4:
                    zT2 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 5:
                    iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 6:
                    zzfwVar = (zzfw) in.swiggy.android.feature.logout.a.v(parcel, i2, zzfw.CREATOR);
                    break;
                case 7:
                    zT3 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case '\b':
                    iA3 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\t':
                    iA4 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\n':
                    zT4 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 11:
                    iA5 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbfv(iA0, zT, iA1, zT2, iA2, zzfwVar, zT3, iA3, iA4, zT4, iA5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbfv[i2];
    }
}
