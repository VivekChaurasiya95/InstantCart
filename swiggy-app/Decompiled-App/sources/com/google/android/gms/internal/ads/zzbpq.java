package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbpq extends zzayl implements zzbpr {
    public zzbpq() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static zzbpr zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface : new zzbpp(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                zze();
                break;
            case 2:
                zzf();
                break;
            case 3:
                int i4 = parcel.readInt();
                zzaym.zzc(parcel);
                zzg(i4);
                break;
            case 4:
                zzn();
                break;
            case 5:
                zzp();
                break;
            case 6:
                zzo();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                }
                zzaym.zzc(parcel);
                break;
            case 8:
                zzm();
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzaym.zzc(parcel);
                zzq(string, string2);
                break;
            case 10:
                zzbgz.zzb(parcel.readStrongBinder());
                parcel.readString();
                zzaym.zzc(parcel);
                break;
            case 11:
                zzw();
                break;
            case 12:
                parcel.readString();
                zzaym.zzc(parcel);
                break;
            case 13:
                zzz();
                break;
            case 14:
                zzbwj zzbwjVar = (zzbwj) zzaym.zza(parcel, zzbwj.CREATOR);
                zzaym.zzc(parcel);
                zzs(zzbwjVar);
                break;
            case 15:
                zzx();
                break;
            case 16:
                zzbwn zzbwnVarZzb = zzbwm.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzt(zzbwnVarZzb);
                break;
            case 17:
                int i5 = parcel.readInt();
                zzaym.zzc(parcel);
                zzj(i5);
                break;
            case 18:
                zzv();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                zzaym.zzc(parcel);
                break;
            case 20:
                zzy();
                break;
            case 21:
                String string3 = parcel.readString();
                zzaym.zzc(parcel);
                zzl(string3);
                break;
            case 22:
                int i6 = parcel.readInt();
                String string4 = parcel.readString();
                zzaym.zzc(parcel);
                zzi(i6, string4);
                break;
            case 23:
                zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
                zzaym.zzc(parcel);
                zzh(zzeVar);
                break;
            case 24:
                zze zzeVar2 = (zze) zzaym.zza(parcel, zze.CREATOR);
                zzaym.zzc(parcel);
                zzk(zzeVar2);
                break;
            case 25:
                zzu();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
