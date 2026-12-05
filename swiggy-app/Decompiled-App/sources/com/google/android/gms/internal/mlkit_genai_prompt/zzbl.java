package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbl extends zzn implements zzbm {
    public zzbl() {
        super("com.google.android.apps.aicore.aidl.IPrepareInferenceEngineCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 2) {
            zzd();
            return true;
        }
        if (i2 == 3) {
            int i4 = parcel.readInt();
            zzo.zzb(parcel);
            zzb(i4);
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        zzr zzrVar = (zzr) zzo.zza(parcel, zzr.CREATOR);
        zzo.zzb(parcel);
        zzc(zzrVar);
        return true;
    }
}
