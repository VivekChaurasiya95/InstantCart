package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbwh extends zzayl implements zzbwi {
    public zzbwh() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public static zzbwi zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof zzbwi ? (zzbwi) iInterfaceQueryLocalInterface : new zzbwg(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzl(aVarD);
                break;
            case 2:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                zzaym.zzc(parcel);
                zzk(aVarD2, i4);
                break;
            case 3:
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzi(aVarD3);
                break;
            case 4:
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzj(aVarD4);
                break;
            case 5:
                com.google.android.gms.dynamic.a aVarD5 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzp(aVarD5);
                break;
            case 6:
                com.google.android.gms.dynamic.a aVarD6 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzf(aVarD6);
                break;
            case 7:
                com.google.android.gms.dynamic.a aVarD7 = b.d(parcel.readStrongBinder());
                zzbwj zzbwjVar = (zzbwj) zzaym.zza(parcel, zzbwj.CREATOR);
                zzaym.zzc(parcel);
                zzm(aVarD7, zzbwjVar);
                break;
            case 8:
                com.google.android.gms.dynamic.a aVarD8 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zze(aVarD8);
                break;
            case 9:
                com.google.android.gms.dynamic.a aVarD9 = b.d(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                zzaym.zzc(parcel);
                zzg(aVarD9, i5);
                break;
            case 10:
                com.google.android.gms.dynamic.a aVarD10 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzh(aVarD10);
                break;
            case 11:
                com.google.android.gms.dynamic.a aVarD11 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzo(aVarD11);
                break;
            case 12:
                zzaym.zzc(parcel);
                break;
            case 13:
                com.google.android.gms.dynamic.a aVarD12 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzn(aVarD12);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
