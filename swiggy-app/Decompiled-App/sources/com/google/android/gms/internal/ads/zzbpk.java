package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbpk extends zzayl implements zzbpl {
    public zzbpk() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbpl zzf(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof zzbpl ? (zzbpl) iInterfaceQueryLocalInterface : new zzbpj(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            String string = parcel.readString();
            zzaym.zzc(parcel);
            zzbpo zzbpoVarZzb = zzb(string);
            parcel2.writeNoException();
            zzaym.zzf(parcel2, zzbpoVarZzb);
        } else if (i2 == 2) {
            String string2 = parcel.readString();
            zzaym.zzc(parcel);
            boolean zZze = zze(string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZze ? 1 : 0);
        } else if (i2 == 3) {
            String string3 = parcel.readString();
            zzaym.zzc(parcel);
            zzbrk zzbrkVarZzc = zzc(string3);
            parcel2.writeNoException();
            zzaym.zzf(parcel2, zzbrkVarZzc);
        } else {
            if (i2 != 4) {
                return false;
            }
            String string4 = parcel.readString();
            zzaym.zzc(parcel);
            boolean zZzd = zzd(string4);
            parcel2.writeNoException();
            parcel2.writeInt(zZzd ? 1 : 0);
        }
        return true;
    }
}
