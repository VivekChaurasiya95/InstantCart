package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbrd extends zzayl implements zzbre {
    public zzbrd() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            zzbqa zzbqaVarZzb = zzbpz.zzb(parcel.readStrongBinder());
            zzaym.zzc(parcel);
            zzg(zzbqaVarZzb);
        } else if (i2 == 2) {
            String string = parcel.readString();
            zzaym.zzc(parcel);
            zze(string);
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
