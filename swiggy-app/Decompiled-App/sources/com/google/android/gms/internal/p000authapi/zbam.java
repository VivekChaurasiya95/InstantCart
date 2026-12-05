package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zbam extends i {
    final /* synthetic */ com.google.android.gms.tasks.i zba;

    public zbam(zbap zbapVar, com.google.android.gms.tasks.i iVar) {
        this.zba = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.j
    public final void onResult(Status status) throws RemoteException {
        b.G0(status, null, this.zba);
    }
}
