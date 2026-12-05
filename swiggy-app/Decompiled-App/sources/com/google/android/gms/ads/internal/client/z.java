package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends zzayk implements a0 {
    public z(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // com.google.android.gms.ads.internal.client.a0
    public final void zze(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(1);
        zzdb(2, parcelZza);
    }
}
