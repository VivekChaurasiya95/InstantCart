package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends u {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f22870c;

    public b(d dVar, IBinder iBinder) {
        this.b = iBinder;
        this.f22870c = dVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        e eVar = this.f22870c.f22871a;
        eVar.n = (IInterface) eVar.f22879i.g(this.b);
        t tVar = eVar.b;
        tVar.b("linkToDeath", new Object[0]);
        try {
            eVar.n.asBinder().linkToDeath(eVar.f22881k, 0);
        } catch (RemoteException e2) {
            tVar.a(e2, "linkToDeath failed", new Object[0]);
        }
        eVar.f22877g = false;
        Iterator it = eVar.f22874d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        eVar.f22874d.clear();
    }
}
