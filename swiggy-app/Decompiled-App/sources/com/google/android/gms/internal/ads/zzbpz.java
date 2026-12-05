package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.dynamic.b;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbpz extends zzayl implements zzbqa {
    public zzbpz() {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    public static zzbqa zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        return iInterfaceQueryLocalInterface instanceof zzbqa ? (zzbqa) iInterfaceQueryLocalInterface : new zzbpy(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 2:
                String strZzs = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 3:
                List listZzv = zzv();
                parcel2.writeNoException();
                parcel2.writeList(listZzv);
                return true;
            case 4:
                String strZzq = zzq();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 5:
                zzbgg zzbggVarZzl = zzl();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbggVarZzl);
                return true;
            case 6:
                String strZzr = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 7:
                String strZzp = zzp();
                parcel2.writeNoException();
                parcel2.writeString(strZzp);
                return true;
            case 8:
                double dZze = zze();
                parcel2.writeNoException();
                parcel2.writeDouble(dZze);
                return true;
            case 9:
                String strZzu = zzu();
                parcel2.writeNoException();
                parcel2.writeString(strZzu);
                return true;
            case 10:
                String strZzt = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzt);
                return true;
            case 11:
                v1 v1VarZzj = zzj();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, v1VarZzj);
                return true;
            case 12:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 13:
                com.google.android.gms.dynamic.a aVarZzm = zzm();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzm);
                return true;
            case 14:
                com.google.android.gms.dynamic.a aVarZzn = zzn();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzn);
                return true;
            case 15:
                com.google.android.gms.dynamic.a aVarZzo = zzo();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzo);
                return true;
            case 16:
                Bundle bundleZzi = zzi();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZzi);
                return true;
            case 17:
                boolean zZzB = zzB();
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(zZzB ? 1 : 0);
                return true;
            case 18:
                boolean zZzA = zzA();
                parcel2.writeNoException();
                int i5 = zzaym.zza;
                parcel2.writeInt(zZzA ? 1 : 0);
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                zzx();
                parcel2.writeNoException();
                return true;
            case 20:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzw(aVarD);
                parcel2.writeNoException();
                return true;
            case 21:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzy(aVarD2, aVarD3, aVarD4);
                parcel2.writeNoException();
                return true;
            case 22:
                com.google.android.gms.dynamic.a aVarD5 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzz(aVarD5);
                parcel2.writeNoException();
                return true;
            case 23:
                float fZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzf);
                return true;
            case 24:
                float fZzh = zzh();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzh);
                return true;
            case 25:
                float fZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzg);
                return true;
            default:
                return false;
        }
    }
}
