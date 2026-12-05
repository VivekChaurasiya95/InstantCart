package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.j0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbhp extends zzayk implements zzbhr {
    public zzbhp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbhr
    public final void zze(j0 j0Var, com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, j0Var);
        zzaym.zzf(parcelZza, aVar);
        zzdb(1, parcelZza);
    }
}
