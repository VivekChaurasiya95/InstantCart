package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.c1;
import com.google.android.gms.ads.internal.client.d1;
import com.google.android.gms.ads.internal.client.g1;
import com.google.android.gms.ads.internal.client.h1;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.v1;
import com.google.mlkit.genai.common.GenAiException;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbhz extends zzayl implements zzbia {
    public zzbhz() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbhx zzbhvVar = null;
        d1 c1Var = null;
        switch (i2) {
            case 2:
                String strZzq = zzq();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 3:
                List listZzu = zzu();
                parcel2.writeNoException();
                parcel2.writeList(listZzu);
                return true;
            case 4:
                String strZzo = zzo();
                parcel2.writeNoException();
                parcel2.writeString(strZzo);
                return true;
            case 5:
                zzbgg zzbggVarZzk = zzk();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbggVarZzk);
                return true;
            case 6:
                String strZzp = zzp();
                parcel2.writeNoException();
                parcel2.writeString(strZzp);
                return true;
            case 7:
                String strZzn = zzn();
                parcel2.writeNoException();
                parcel2.writeString(strZzn);
                return true;
            case 8:
                double dZze = zze();
                parcel2.writeNoException();
                parcel2.writeDouble(dZze);
                return true;
            case 9:
                String strZzt = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzt);
                return true;
            case 10:
                String strZzs = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 11:
                v1 v1VarZzh = zzh();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, v1VarZzh);
                return true;
            case 12:
                String strZzr = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 13:
                zzx();
                parcel2.writeNoException();
                return true;
            case 14:
                zzbfz zzbfzVarZzi = zzi();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbfzVarZzi);
                return true;
            case 15:
                Bundle bundle = (Bundle) zzaym.zza(parcel, Bundle.CREATOR);
                zzaym.zzc(parcel);
                zzz(bundle);
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) zzaym.zza(parcel, Bundle.CREATOR);
                zzaym.zzc(parcel);
                boolean zZzJ = zzJ(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zZzJ ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) zzaym.zza(parcel, Bundle.CREATOR);
                zzaym.zzc(parcel);
                zzC(bundle3);
                parcel2.writeNoException();
                return true;
            case 18:
                com.google.android.gms.dynamic.a aVarZzm = zzm();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzm);
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.google.android.gms.dynamic.a aVarZzl = zzl();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzl);
                return true;
            case 20:
                Bundle bundleZzf = zzf();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZzf);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    zzbhvVar = iInterfaceQueryLocalInterface instanceof zzbhx ? (zzbhx) iInterfaceQueryLocalInterface : new zzbhv(strongBinder);
                }
                zzaym.zzc(parcel);
                zzG(zzbhvVar);
                parcel2.writeNoException();
                return true;
            case 22:
                zzw();
                parcel2.writeNoException();
                return true;
            case 23:
                List listZzv = zzv();
                parcel2.writeNoException();
                parcel2.writeList(listZzv);
                return true;
            case 24:
                boolean zZzI = zzI();
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(zZzI ? 1 : 0);
                return true;
            case 25:
                h1 h1VarD = g1.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzy(h1VarD);
                parcel2.writeNoException();
                return true;
            case 26:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    c1Var = iInterfaceQueryLocalInterface2 instanceof d1 ? (d1) iInterfaceQueryLocalInterface2 : new c1(strongBinder2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                }
                zzaym.zzc(parcel);
                zzE(c1Var);
                parcel2.writeNoException();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                zzD();
                parcel2.writeNoException();
                return true;
            case 28:
                zzA();
                parcel2.writeNoException();
                return true;
            case 29:
                zzbgd zzbgdVarZzj = zzj();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbgdVarZzj);
                return true;
            case 30:
                boolean zZzH = zzH();
                parcel2.writeNoException();
                int i5 = zzaym.zza;
                parcel2.writeInt(zZzH ? 1 : 0);
                return true;
            case 31:
                s1 s1VarZzg = zzg();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, s1VarZzg);
                return true;
            case 32:
                n1 n1VarD = n2.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzF(n1VarD);
                parcel2.writeNoException();
                return true;
            case 33:
                Bundle bundle4 = (Bundle) zzaym.zza(parcel, Bundle.CREATOR);
                zzaym.zzc(parcel);
                zzB(bundle4);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
