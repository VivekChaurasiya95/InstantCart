package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzal extends zzm implements zzan {
    public zzal(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.aicore.aidl.IAiCoreServiceProvider");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzan
    public final void zzd(zzap zzapVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzo.zza;
        parcelZza.writeStrongBinder(zzapVar);
        zzc(2, parcelZza);
    }
}
