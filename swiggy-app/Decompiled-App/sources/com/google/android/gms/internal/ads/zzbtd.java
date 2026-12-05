package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbtd extends zzayl implements zzbte {
    public zzbtd() {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    public static zzbte zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        return iInterfaceQueryLocalInterface instanceof zzbte ? (zzbte) iInterfaceQueryLocalInterface : new zzbtc(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                Intent intent = (Intent) zzaym.zza(parcel, Intent.CREATOR);
                zzaym.zzc(parcel);
                zze(intent);
                break;
            case 2:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzaym.zzc(parcel);
                zzi(aVarD, string, string2);
                break;
            case 3:
                zzh();
                break;
            case 4:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzg(aVarD2);
                break;
            case 5:
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzf(strArrCreateStringArray, iArrCreateIntArray, aVarD3);
                break;
            case 6:
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zza zzaVar = (zza) zzaym.zza(parcel, zza.CREATOR);
                zzaym.zzc(parcel);
                zzj(aVarD4, zzaVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
