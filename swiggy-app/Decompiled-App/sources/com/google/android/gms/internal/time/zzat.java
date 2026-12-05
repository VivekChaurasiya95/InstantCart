package com.google.android.gms.internal.time;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiMetadata;

/* JADX INFO: loaded from: classes4.dex */
public final class zzat extends zza implements IInterface {
    public zzat(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.time.trustedtime.internal.ITrustedTimeService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzaq zzaqVar, ApiMetadata apiMetadata) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeStrongBinder(zzaqVar);
        zzc.zzc(parcelZza, apiMetadata);
        zzb(4, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzas zzasVar, ApiMetadata apiMetadata) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeStrongBinder(zzasVar);
        zzc.zzc(parcelZza, apiMetadata);
        zzb(1, parcelZza);
    }
}
