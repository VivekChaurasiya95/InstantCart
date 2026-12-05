package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzat extends zzn implements zzau {
    public zzat() {
        super("com.google.android.apps.aicore.aidl.ICortanaResultCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 2) {
            zzag zzagVar = (zzag) zzo.zza(parcel, zzag.CREATOR);
            zzo.zzb(parcel);
            zzc(zzagVar);
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        int i4 = parcel.readInt();
        zzo.zzb(parcel);
        zzb(i4);
        return true;
    }
}
