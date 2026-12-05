package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbyu extends zzayl implements zzbyv {
    public zzbyu() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    public static zzbyv zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        return iInterfaceQueryLocalInterface instanceof zzbyv ? (zzbyv) iInterfaceQueryLocalInterface : new zzbyt(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbys zzbyqVar = null;
        switch (i2) {
            case 1:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzbyz zzbyzVar = (zzbyz) zzaym.zza(parcel, zzbyz.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    zzbyqVar = iInterfaceQueryLocalInterface instanceof zzbys ? (zzbys) iInterfaceQueryLocalInterface : new zzbyq(strongBinder);
                }
                zzaym.zzc(parcel);
                zzf(aVarD, zzbyzVar, zzbyqVar);
                parcel2.writeNoException();
                return true;
            case 2:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzk(aVarD2);
                parcel2.writeNoException();
                return true;
            case 3:
                b.d(parcel.readStrongBinder());
                b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 4:
                b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzbua zzbuaVarZzb = zzbtz.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzm(arrayListCreateTypedArrayList, aVarD3, zzbuaVarZzb);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zzbua zzbuaVarZzb2 = zzbtz.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzl(arrayListCreateTypedArrayList2, aVarD4, zzbuaVarZzb2);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbud zzbudVar = (zzbud) zzaym.zza(parcel, zzbud.CREATOR);
                zzaym.zzc(parcel);
                zzg(zzbudVar);
                parcel2.writeNoException();
                return true;
            case 8:
                com.google.android.gms.dynamic.a aVarD5 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzj(aVarD5);
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                com.google.android.gms.dynamic.a aVarD6 = b.d(parcel.readStrongBinder());
                zzbua zzbuaVarZzb3 = zzbtz.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzi(arrayListCreateTypedArrayList3, aVarD6, zzbuaVarZzb3);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                com.google.android.gms.dynamic.a aVarD7 = b.d(parcel.readStrongBinder());
                zzbua zzbuaVarZzb4 = zzbtz.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzh(arrayListCreateTypedArrayList4, aVarD7, zzbuaVarZzb4);
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.dynamic.a aVarD8 = b.d(parcel.readStrongBinder());
                com.google.android.gms.dynamic.a aVarD9 = b.d(parcel.readStrongBinder());
                String string = parcel.readString();
                com.google.android.gms.dynamic.a aVarD10 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                com.google.android.gms.dynamic.a aVarZze = zze(aVarD8, aVarD9, string, aVarD10);
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZze);
                return true;
            default:
                return false;
        }
    }
}
