package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbmi extends zzayl implements zzbmj {
    public zzbmi() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbmm zzbmkVar;
        if (i2 == 3) {
            v1 v1VarZzb = zzb();
            parcel2.writeNoException();
            zzaym.zzf(parcel2, v1VarZzb);
            return true;
        }
        if (i2 == 4) {
            zzd();
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 5) {
            com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbmkVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                zzbmkVar = iInterfaceQueryLocalInterface instanceof zzbmm ? (zzbmm) iInterfaceQueryLocalInterface : new zzbmk(strongBinder);
            }
            zzaym.zzc(parcel);
            zzf(aVarD, zzbmkVar);
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 6) {
            com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
            zzaym.zzc(parcel);
            zze(aVarD2);
            parcel2.writeNoException();
            return true;
        }
        if (i2 != 7) {
            return false;
        }
        zzbgd zzbgdVarZzc = zzc();
        parcel2.writeNoException();
        zzaym.zzf(parcel2, zzbgdVarZzc);
        return true;
    }
}
