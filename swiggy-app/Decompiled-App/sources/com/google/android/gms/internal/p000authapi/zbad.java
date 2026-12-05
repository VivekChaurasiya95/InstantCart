package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.facebook.appevents.f;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
final class zbad extends zbr {
    final /* synthetic */ i zba;

    public zbad(zbaf zbafVar, i iVar) {
        this.zba = iVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbs
    public final void zbb(Status status, SaveAccountLinkingTokenResult saveAccountLinkingTokenResult) throws RemoteException {
        boolean zA = status.a();
        i iVar = this.zba;
        if (zA) {
            iVar.b(saveAccountLinkingTokenResult);
        } else {
            iVar.a(f.t(status));
        }
    }
}
