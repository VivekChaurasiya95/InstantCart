package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbam extends zzayl implements zzban {
    public zzbam() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    public static zzban zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        return iInterfaceQueryLocalInterface instanceof zzban ? (zzban) iInterfaceQueryLocalInterface : new zzbal(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbau zzbasVar;
        switch (i2) {
            case 2:
                j0 j0VarZze = zze();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, j0VarZze);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                    if (iInterfaceQueryLocalInterface instanceof zzbar) {
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zzbasVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    zzbasVar = iInterfaceQueryLocalInterface2 instanceof zzbau ? (zzbau) iInterfaceQueryLocalInterface2 : new zzbas(strongBinder2);
                }
                zzaym.zzc(parcel);
                zzj(aVarD, zzbasVar);
                parcel2.writeNoException();
                return true;
            case 5:
                s1 s1VarZzf = zzf();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, s1VarZzf);
                return true;
            case 6:
                boolean zZzg = zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                zzh(zZzg);
                parcel2.writeNoException();
                return true;
            case 7:
                n1 n1VarD = n2.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzi(n1VarD);
                parcel2.writeNoException();
                return true;
            case 8:
                String strZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            default:
                return false;
        }
    }
}
