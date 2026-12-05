package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbn extends zzn implements zzbo {
    public zzbn() {
        super("com.google.android.apps.aicore.aidl.ITokenizationCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 2) {
            int i4 = parcel.readInt();
            zzo.zzb(parcel);
            zze(i4);
            return true;
        }
        if (i2 == 3) {
            int i5 = parcel.readInt();
            zzo.zzb(parcel);
            zzb(i5);
            return true;
        }
        if (i2 == 4) {
            zzcl zzclVar = (zzcl) zzo.zza(parcel, zzcl.CREATOR);
            zzo.zzb(parcel);
            zzd(zzclVar);
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        zzr zzrVar = (zzr) zzo.zza(parcel, zzr.CREATOR);
        zzo.zzb(parcel);
        zzc(zzrVar);
        return true;
    }
}
