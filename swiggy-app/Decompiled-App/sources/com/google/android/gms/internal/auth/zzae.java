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
final class zzae extends d {
    final /* synthetic */ String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzae(zzal zzalVar, i iVar, n nVar, String str) {
        super(iVar, nVar);
        this.zza = str;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ r createFailedResult(Status status) {
        return new zzai(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final void doExecute(b bVar) throws RemoteException {
        e eVar = (e) ((zzam) bVar).getService();
        zzad zzadVar = new zzad(this);
        String str = this.zza;
        c cVar = (c) eVar;
        Parcel parcelZza = cVar.zza();
        zzc.zzd(parcelZza, zzadVar);
        parcelZza.writeString(str);
        cVar.zzc(2, parcelZza);
    }

    @Override // com.google.android.gms.common.api.internal.d, com.google.android.gms.common.api.internal.e
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((r) obj);
    }
}
