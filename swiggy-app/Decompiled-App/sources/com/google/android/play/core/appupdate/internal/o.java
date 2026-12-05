package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends m {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f22647c;

    public o(p pVar, IBinder iBinder) {
        this.f22647c = pVar;
        this.b = iBinder;
    }

    @Override // com.google.android.play.core.appupdate.internal.m
    public final void a() {
        h fVar;
        q qVar = (q) this.f22647c.b;
        int i2 = g.b;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            fVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            fVar = iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new f(iBinder);
        }
        qVar.f22660m = fVar;
        l lVar = qVar.b;
        lVar.d("linkToDeath", new Object[0]);
        try {
            qVar.f22660m.asBinder().linkToDeath(qVar.f22657j, 0);
        } catch (RemoteException e2) {
            lVar.c(e2, "linkToDeath failed", new Object[0]);
        }
        qVar.f22654g = false;
        Iterator it = qVar.f22651d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        qVar.f22651d.clear();
    }
}
