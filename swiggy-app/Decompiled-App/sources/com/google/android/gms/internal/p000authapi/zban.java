package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.appupdate.b;

/* JADX INFO: loaded from: classes4.dex */
final class zban extends zbp {
    final /* synthetic */ i zba;

    public zban(zbap zbapVar, i iVar) {
        this.zba = iVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbq
    public final void zbb(Status status, PendingIntent pendingIntent) throws RemoteException {
        b.G0(status, pendingIntent, this.zba);
    }
}
