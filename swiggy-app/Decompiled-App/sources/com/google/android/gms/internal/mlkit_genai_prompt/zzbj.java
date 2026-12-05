package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbj extends zzn implements zzbk {
    public zzbj() {
        super("com.google.android.apps.aicore.aidl.ILLMStreamingCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 != 2) {
            return false;
        }
        int i4 = parcel.readInt();
        String string = parcel.readString();
        zzo.zzb(parcel);
        zzd(i4, string);
        return true;
    }
}
