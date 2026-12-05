package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbap extends zzayl implements zzbaq {
    public zzbap() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    public static zzbaq zze(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
        return iInterfaceQueryLocalInterface instanceof zzbaq ? (zzbaq) iInterfaceQueryLocalInterface : new zzbao(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzban zzbalVar;
        if (i2 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbalVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
                zzbalVar = iInterfaceQueryLocalInterface instanceof zzban ? (zzban) iInterfaceQueryLocalInterface : new zzbal(strongBinder);
            }
            zzaym.zzc(parcel);
            zzd(zzbalVar);
        } else if (i2 == 2) {
            parcel.readInt();
            zzaym.zzc(parcel);
        } else {
            if (i2 != 3) {
                return false;
            }
            zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
            zzaym.zzc(parcel);
            zzc(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
