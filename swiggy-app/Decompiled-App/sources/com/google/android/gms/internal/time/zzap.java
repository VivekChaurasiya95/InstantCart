package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzap extends zzb implements zzaq {
    public zzap() {
        super("com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback");
    }

    @Override // com.google.android.gms.internal.time.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 != 1) {
            return false;
        }
        Status status = (Status) zzc.zza(parcel, Status.CREATOR);
        zzq zzqVar = (zzq) zzc.zza(parcel, zzq.CREATOR);
        zzc.zzb(parcel);
        zzb(status, zzqVar);
        return true;
    }
}
