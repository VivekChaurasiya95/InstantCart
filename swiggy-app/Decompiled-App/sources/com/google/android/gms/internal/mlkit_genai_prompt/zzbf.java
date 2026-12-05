package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbf extends zzn implements zzbg {
    public zzbf() {
        super("com.google.android.apps.aicore.aidl.ILLMResultCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 2) {
            zzcf zzcfVar = (zzcf) zzo.zza(parcel, zzcf.CREATOR);
            zzo.zzb(parcel);
            zzc(zzcfVar);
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
