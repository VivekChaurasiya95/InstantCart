package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbb extends zzn implements zzbc {
    public zzbb() {
        super("com.google.android.apps.aicore.aidl.IDownloadListener2");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 2) {
            String string = parcel.readString();
            long j2 = parcel.readLong();
            zzo.zzb(parcel);
            zze(string, j2);
            return true;
        }
        if (i2 == 3) {
            String string2 = parcel.readString();
            long j3 = parcel.readLong();
            zzo.zzb(parcel);
            zzd(string2, j3);
            return true;
        }
        if (i2 != 4) {
            if (i2 != 5) {
                return false;
            }
            String string3 = parcel.readString();
            zzo.zzb(parcel);
            zzb(string3);
            return true;
        }
        String string4 = parcel.readString();
        int i4 = parcel.readInt();
        String string5 = parcel.readString();
        zzo.zzb(parcel);
        zzc(string4, i4, string5);
        return true;
    }
}
