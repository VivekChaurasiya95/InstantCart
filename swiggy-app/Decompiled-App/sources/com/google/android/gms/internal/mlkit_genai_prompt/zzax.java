package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzax extends zzn implements zzay {
    public zzax() {
        super("com.google.android.apps.aicore.aidl.ICortanaStateCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 != 2) {
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzo.zza(parcel, ParcelFileDescriptor.CREATOR);
        zzo.zzb(parcel);
        zzd(parcelFileDescriptor);
        return true;
    }
}
