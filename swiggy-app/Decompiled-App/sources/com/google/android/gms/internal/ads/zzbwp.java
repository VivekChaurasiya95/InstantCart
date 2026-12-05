package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.k1;
import com.google.android.gms.ads.internal.client.l1;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbwp extends zzayl implements zzbwq {
    public zzbwp() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public static zzbwq zzr(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return iInterfaceQueryLocalInterface instanceof zzbwq ? (zzbwq) iInterfaceQueryLocalInterface : new zzbwo(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbwx zzbwvVar = null;
        zzbwx zzbwvVar2 = null;
        l1 k1Var = null;
        zzbwy zzbwyVar = null;
        zzbwt zzbwrVar = null;
        switch (i2) {
            case 1:
                zzm zzmVar = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzbwvVar = iInterfaceQueryLocalInterface instanceof zzbwx ? (zzbwx) iInterfaceQueryLocalInterface : new zzbwv(strongBinder);
                }
                zzaym.zzc(parcel);
                zzg(zzmVar, zzbwvVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    zzbwrVar = iInterfaceQueryLocalInterface2 instanceof zzbwt ? (zzbwt) iInterfaceQueryLocalInterface2 : new zzbwr(strongBinder2);
                }
                zzaym.zzc(parcel);
                zzl(zzbwrVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzp = zzp();
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(zZzp ? 1 : 0);
                return true;
            case 4:
                String strZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeString(strZzf);
                return true;
            case 5:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzn(aVarD);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    zzbwyVar = iInterfaceQueryLocalInterface3 instanceof zzbwy ? (zzbwy) iInterfaceQueryLocalInterface3 : new zzbwy(strongBinder3);
                }
                zzaym.zzc(parcel);
                zzq(zzbwyVar);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbxe zzbxeVar = (zzbxe) zzaym.zza(parcel, zzbxe.CREATOR);
                zzaym.zzc(parcel);
                zzm(zzbxeVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    k1Var = iInterfaceQueryLocalInterface4 instanceof l1 ? (l1) iInterfaceQueryLocalInterface4 : new k1(strongBinder4, "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                }
                zzaym.zzc(parcel);
                zzj(k1Var);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleZzb = zzb();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZzb);
                return true;
            case 10:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                boolean zZzg = zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                zzo(aVarD2, zZzg);
                parcel2.writeNoException();
                return true;
            case 11:
                zzbwn zzbwnVarZzd = zzd();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbwnVarZzd);
                return true;
            case 12:
                s1 s1VarZzc = zzc();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, s1VarZzc);
                return true;
            case 13:
                n1 n1VarD = n2.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzk(n1VarD);
                parcel2.writeNoException();
                return true;
            case 14:
                zzm zzmVar2 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzbwvVar2 = iInterfaceQueryLocalInterface5 instanceof zzbwx ? (zzbwx) iInterfaceQueryLocalInterface5 : new zzbwv(strongBinder5);
                }
                zzaym.zzc(parcel);
                zzh(zzmVar2, zzbwvVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zZzg2 = zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                zzi(zZzg2);
                parcel2.writeNoException();
                return true;
            case 16:
                String strZze = zze();
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            default:
                return false;
        }
    }
}
