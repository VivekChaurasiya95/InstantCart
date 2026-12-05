package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbqx extends zzayl implements zzbqy {
    public zzbqx() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
            zzaym.zzc(parcel);
            zzg(aVarD);
        } else if (i2 == 2) {
            String string = parcel.readString();
            zzaym.zzc(parcel);
            zze(string);
        } else if (i2 == 3) {
            zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
            zzaym.zzc(parcel);
            zzf(zzeVar);
        } else {
            if (i2 != 4) {
                return false;
            }
            zzbpu zzbpuVarZzb = zzbpt.zzb(parcel.readStrongBinder());
            zzaym.zzc(parcel);
            zzh(zzbpuVarZzb);
        }
        parcel2.writeNoException();
        return true;
    }
}
