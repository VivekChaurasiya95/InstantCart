package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzar extends zzb implements zzas {
    public zzar() {
        super("com.google.android.gms.time.trustedtime.internal.IOnRetrieveGlobalStateCallback");
    }

    @Override // com.google.android.gms.internal.time.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 != 1) {
            return false;
        }
        Status status = (Status) zzc.zza(parcel, Status.CREATOR);
        zzk zzkVar = (zzk) zzc.zza(parcel, zzk.CREATOR);
        zzc.zzb(parcel);
        zzb(status, zzkVar);
        return true;
    }
}
