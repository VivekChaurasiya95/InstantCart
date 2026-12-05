package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaq extends zzm implements zzas {
    public zzaq(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.aicore.aidl.ICancellationCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzas
    public final void zzd() throws RemoteException {
        zzc(2, zza());
    }
}
