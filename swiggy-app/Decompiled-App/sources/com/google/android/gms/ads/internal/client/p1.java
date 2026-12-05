package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbph;

/* JADX INFO: loaded from: classes4.dex */
public final class p1 extends zzayk {
    public final o1 d(com.google.android.gms.dynamic.b bVar, zzbph zzbphVar) throws RemoteException {
        o1 o1Var;
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzf(parcelZza, zzbphVar);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = zzda(1, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            o1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            o1Var = iInterfaceQueryLocalInterface instanceof o1 ? (o1) iInterfaceQueryLocalInterface : new o1(strongBinder);
        }
        parcelZzda.recycle();
        return o1Var;
    }
}
