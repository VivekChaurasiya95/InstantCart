package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.facebook.appevents.f;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
final class zby extends zbh {
    final /* synthetic */ i zba;

    public zby(zbz zbzVar, i iVar) {
        this.zba = iVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbi
    public final void zbb(Status status, AuthorizationResult authorizationResult) throws RemoteException {
        boolean zA = status.a();
        i iVar = this.zba;
        if (zA) {
            iVar.b(authorizationResult);
        } else {
            iVar.a(f.t(status));
        }
    }
}
