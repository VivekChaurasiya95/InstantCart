package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends zza {
    public final a d() throws RemoteException {
        a aVar;
        Parcel parcelZzJ = zzJ(4, zza());
        IBinder strongBinder = parcelZzJ.readStrongBinder();
        if (strongBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            aVar = iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(strongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
        }
        parcelZzJ.recycle();
        return aVar;
    }

    public final e k(com.google.android.gms.dynamic.b bVar, GoogleMapOptions googleMapOptions) {
        e eVar;
        Parcel parcelZza = zza();
        zzc.zzg(parcelZza, bVar);
        zzc.zze(parcelZza, googleMapOptions);
        Parcel parcelZzJ = zzJ(3, parcelZza);
        IBinder strongBinder = parcelZzJ.readStrongBinder();
        if (strongBinder == null) {
            eVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            eVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new e(strongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
        }
        parcelZzJ.recycle();
        return eVar;
    }
}
