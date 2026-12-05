package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbww extends zzayl implements zzbwx {
    public zzbww() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            zzg();
        } else if (i2 == 2) {
            int i4 = parcel.readInt();
            zzaym.zzc(parcel);
            zze(i4);
        } else {
            if (i2 != 3) {
                return false;
            }
            zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
            zzaym.zzc(parcel);
            zzf(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
