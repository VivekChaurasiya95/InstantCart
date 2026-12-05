package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends s {
    public final /* synthetic */ IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.play.core.appupdate.internal.p f22784c;

    public a(com.google.android.play.core.appupdate.internal.p pVar, IBinder iBinder) {
        this.f22784c = pVar;
        this.b = iBinder;
    }

    @Override // com.google.android.play.core.splitinstall.internal.s
    public final void a() {
        k iVar;
        c cVar = (c) this.f22784c.b;
        int i2 = j.b;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            iVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
            iVar = iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new i(iBinder);
        }
        cVar.f22797m = iVar;
        cVar.b.d("linkToDeath", new Object[0]);
        try {
            cVar.f22797m.asBinder().linkToDeath(cVar.f22794j, 0);
        } catch (RemoteException e2) {
            com.google.android.play.core.appupdate.internal.l lVar = cVar.b;
            Object[] objArr = new Object[0];
            lVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                LogInstrumentation.e("PlayCore", com.google.android.play.core.appupdate.internal.l.g(lVar.b, "linkToDeath failed", objArr), e2);
            }
        }
        cVar.f22791g = false;
        Iterator it = cVar.f22788d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        cVar.f22788d.clear();
    }
}
