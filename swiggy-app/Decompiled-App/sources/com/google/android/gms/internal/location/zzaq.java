package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.n;

/* JADX INFO: loaded from: classes4.dex */
final class zzaq extends zzat {
    final /* synthetic */ boolean zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaq(zzau zzauVar, n nVar, boolean z) {
        super(nVar);
        this.zza = z;
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) throws RemoteException {
        ((zzda) bVar).zzA(this.zza, zzau.zza(this));
    }
}
