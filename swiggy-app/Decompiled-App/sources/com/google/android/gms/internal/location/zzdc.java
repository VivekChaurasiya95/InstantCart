package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        int iA0 = 0;
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        PendingIntent pendingIntent = null;
        String strW = null;
        String strW2 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = a.a0(i2, parcel);
                    break;
                case 2:
                    iBinderZ = a.Z(i2, parcel);
                    break;
                case 3:
                    iBinderZ2 = a.Z(i2, parcel);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) a.v(parcel, i2, PendingIntent.CREATOR);
                    break;
                case 5:
                    strW = a.w(i2, parcel);
                    break;
                case 6:
                    strW2 = a.w(i2, parcel);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzdb(iA0, iBinderZ, iBinderZ2, pendingIntent, strW, strW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzdb[i2];
    }
}
