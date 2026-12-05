package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zbal extends zbk {
    final /* synthetic */ i zba;

    public zbal(zbap zbapVar, i iVar) {
        this.zba = iVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbl
    public final void zbb(Status status, BeginSignInResult beginSignInResult) throws RemoteException {
        b.G0(status, beginSignInResult, this.zba);
    }
}
