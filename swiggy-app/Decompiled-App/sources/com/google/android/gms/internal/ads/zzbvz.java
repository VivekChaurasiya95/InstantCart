package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.l0;
import com.google.android.gms.ads.internal.client.m0;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.dynamic.b;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbvz extends zzayl implements zzbwa {
    public zzbvz() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            zzbwe zzbweVar = (zzbwe) zzaym.zza(parcel, zzbwe.CREATOR);
            zzaym.zzc(parcel);
            zzg(zzbweVar);
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 2) {
            zzq();
            parcel2.writeNoException();
            return true;
        }
        zzbwd zzbwbVar = null;
        zzbvy zzbvyVar = null;
        m0 l0Var = null;
        if (i2 == 3) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                zzbwbVar = iInterfaceQueryLocalInterface instanceof zzbwd ? (zzbwd) iInterfaceQueryLocalInterface : new zzbwb(strongBinder);
            }
            zzaym.zzc(parcel);
            zzo(zzbwbVar);
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 34) {
            boolean zZzg = zzaym.zzg(parcel);
            zzaym.zzc(parcel);
            zzn(zZzg);
            parcel2.writeNoException();
            return true;
        }
        switch (i2) {
            case 5:
                boolean zZzs = zzs();
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(zZzs ? 1 : 0);
                return true;
            case 6:
                zzh();
                parcel2.writeNoException();
                return true;
            case 7:
                zzj();
                parcel2.writeNoException();
                return true;
            case 8:
                zze();
                parcel2.writeNoException();
                return true;
            case 9:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzi(aVarD);
                parcel2.writeNoException();
                return true;
            case 10:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzk(aVarD2);
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzf(aVarD3);
                parcel2.writeNoException();
                return true;
            case 12:
                String strZzd = zzd();
                parcel2.writeNoException();
                parcel2.writeString(strZzd);
                return true;
            case 13:
                String string = parcel.readString();
                zzaym.zzc(parcel);
                zzp(string);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    l0Var = iInterfaceQueryLocalInterface2 instanceof m0 ? (m0) iInterfaceQueryLocalInterface2 : new l0(strongBinder2);
                }
                zzaym.zzc(parcel);
                zzl(l0Var);
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundleZzb = zzb();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZzb);
                return true;
            case 16:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                    zzbvyVar = iInterfaceQueryLocalInterface3 instanceof zzbvy ? (zzbvy) iInterfaceQueryLocalInterface3 : new zzbvy(strongBinder3);
                }
                zzaym.zzc(parcel);
                zzu(zzbvyVar);
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 18:
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzr(aVarD4);
                parcel2.writeNoException();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                String string2 = parcel.readString();
                zzaym.zzc(parcel);
                zzm(string2);
                parcel2.writeNoException();
                return true;
            case 20:
                boolean zZzt = zzt();
                parcel2.writeNoException();
                int i5 = zzaym.zza;
                parcel2.writeInt(zZzt ? 1 : 0);
                return true;
            case 21:
                s1 s1VarZzc = zzc();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, s1VarZzc);
                return true;
            default:
                return false;
        }
    }
}
