package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.dynamic.b;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbgz extends zzayl implements zzbha {
    public zzbgz() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    public static zzbha zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof zzbha ? (zzbha) iInterfaceQueryLocalInterface : new zzbgy(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                String string = parcel.readString();
                zzaym.zzc(parcel);
                String strZzj = zzj(string);
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 2:
                String string2 = parcel.readString();
                zzaym.zzc(parcel);
                zzbgg zzbggVarZzg = zzg(string2);
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbggVarZzg);
                return true;
            case 3:
                List<String> listZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeStringList(listZzk);
                return true;
            case 4:
                String strZzi = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzaym.zzc(parcel);
                zzn(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                zzo();
                parcel2.writeNoException();
                return true;
            case 7:
                v1 v1VarZze = zze();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, v1VarZze);
                return true;
            case 8:
                zzl();
                parcel2.writeNoException();
                return true;
            case 9:
                com.google.android.gms.dynamic.a aVarZzh = zzh();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzh);
                return true;
            case 10:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                boolean zZzs = zzs(aVarD);
                parcel2.writeNoException();
                parcel2.writeInt(zZzs ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 12:
                boolean zZzq = zzq();
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(zZzq ? 1 : 0);
                return true;
            case 13:
                boolean zZzt = zzt();
                parcel2.writeNoException();
                int i5 = zzaym.zza;
                parcel2.writeInt(zZzt ? 1 : 0);
                return true;
            case 14:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzp(aVarD2);
                parcel2.writeNoException();
                return true;
            case 15:
                zzm();
                parcel2.writeNoException();
                return true;
            case 16:
                zzbgd zzbgdVarZzf = zzf();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbgdVarZzf);
                return true;
            case 17:
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                boolean zZzr = zzr(aVarD3);
                parcel2.writeNoException();
                parcel2.writeInt(zZzr ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
