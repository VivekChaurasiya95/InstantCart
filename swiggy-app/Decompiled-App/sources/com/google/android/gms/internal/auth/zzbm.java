package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzbm extends zzbd {
    final /* synthetic */ i zza;

    public zzbm(zzbo zzboVar, i iVar) {
        this.zza = iVar;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzb(ProxyResponse proxyResponse) throws RemoteException {
        b.G0(new Status(proxyResponse.f20457a, null, null, null), proxyResponse, this.zza);
    }
}
