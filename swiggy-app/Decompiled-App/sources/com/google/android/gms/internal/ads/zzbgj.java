package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbgj extends zzayl implements zzbgk {
    public zzbgj() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    public static zzbgk zzdC(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
        return iInterfaceQueryLocalInterface instanceof zzbgk ? (zzbgk) iInterfaceQueryLocalInterface : new zzbgi(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbgd zzbgbVar;
        switch (i2) {
            case 1:
                String string = parcel.readString();
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzdx(string, aVarD);
                parcel2.writeNoException();
                return true;
            case 2:
                String string2 = parcel.readString();
                zzaym.zzc(parcel);
                com.google.android.gms.dynamic.a aVarZzb = zzb(string2);
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzb);
                return true;
            case 3:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzdB(aVarD2);
                parcel2.writeNoException();
                return true;
            case 4:
                zzc();
                parcel2.writeNoException();
                return true;
            case 5:
                b.d(parcel.readStrongBinder());
                parcel.readInt();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzdy(aVarD3);
                parcel2.writeNoException();
                return true;
            case 7:
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzd(aVarD4);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbgbVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    zzbgbVar = iInterfaceQueryLocalInterface instanceof zzbgd ? (zzbgd) iInterfaceQueryLocalInterface : new zzbgb(strongBinder);
                }
                zzaym.zzc(parcel);
                zzdz(zzbgbVar);
                parcel2.writeNoException();
                return true;
            case 9:
                com.google.android.gms.dynamic.a aVarD5 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzdA(aVarD5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
