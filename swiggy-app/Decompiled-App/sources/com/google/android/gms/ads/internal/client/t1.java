package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;
import com.google.android.gms.internal.ads.zzaym;

/* JADX INFO: loaded from: classes4.dex */
public final class t1 extends zzayk implements v1 {
    public t1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // com.google.android.gms.ads.internal.client.v1
    public final void zzm(x1 x1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, null);
        zzdb(8, parcelZza);
    }
}
