package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        int iA0 = 1;
        zzdd zzddVar = null;
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderZ3 = null;
        String strW = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 2:
                    zzddVar = (zzdd) a.v(parcel, i2, zzdd.CREATOR);
                    break;
                case 3:
                    iBinderZ = a.Z(i2, parcel);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) a.v(parcel, i2, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderZ2 = a.Z(i2, parcel);
                    break;
                case 6:
                    iBinderZ3 = a.Z(i2, parcel);
                    break;
                case 7:
                default:
                    a.i0(i2, parcel);
                    break;
                case '\b':
                    strW = a.w(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzdf(iA0, zzddVar, iBinderZ, iBinderZ2, pendingIntent, iBinderZ3, strW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzdf[i2];
    }
}
