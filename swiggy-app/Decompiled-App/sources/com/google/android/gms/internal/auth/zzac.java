package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.account.c;
import com.google.android.gms.auth.account.e;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.r;

/* JADX INFO: loaded from: classes4.dex */
final class zzac extends d {
    final /* synthetic */ boolean zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzal zzalVar, i iVar, n nVar, boolean z) {
        super(iVar, nVar);
        this.zza = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final r createFailedResult(Status status) {
        return new zzaj(status);
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final void doExecute(b bVar) throws RemoteException {
        e eVar = (e) ((zzam) bVar).getService();
        boolean z = this.zza;
        c cVar = (c) eVar;
        Parcel parcelZza = cVar.zza();
        int i2 = zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        cVar.zzc(1, parcelZza);
        setResult(new zzaj(Status.f20586e));
    }

    @Override // com.google.android.gms.common.api.internal.d, com.google.android.gms.common.api.internal.e
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((r) obj);
    }
}
