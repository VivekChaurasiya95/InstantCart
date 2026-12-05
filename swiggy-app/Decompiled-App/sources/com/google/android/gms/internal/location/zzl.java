package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            int i4 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            zzc.zzb(parcel);
            zzb(i4, strArrCreateStringArray);
        } else if (i2 == 2) {
            int i5 = parcel.readInt();
            String[] strArrCreateStringArray2 = parcel.createStringArray();
            zzc.zzb(parcel);
            zzd(i5, strArrCreateStringArray2);
        } else {
            if (i2 != 3) {
                return false;
            }
            int i6 = parcel.readInt();
            PendingIntent pendingIntent = (PendingIntent) zzc.zza(parcel, PendingIntent.CREATOR);
            zzc.zzb(parcel);
            zzc(i6, pendingIntent);
        }
        return true;
    }
}
