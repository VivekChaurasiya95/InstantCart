package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class q implements ServiceConnection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f12894c = androidx.work.r.g("RemoteWMgr.Connection");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.h f12895a = new androidx.work.impl.utils.futures.h();
    public final RemoteWorkManagerClient b;

    public q(RemoteWorkManagerClient remoteWorkManagerClient) {
        this.b = remoteWorkManagerClient;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        androidx.work.r.e().a(f12894c, "Binding died");
        this.f12895a.g(new RuntimeException("Binding died"));
        this.b.d();
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        androidx.work.r.e().c(f12894c, "Unable to bind to service");
        this.f12895a.g(new RuntimeException("Cannot bind to service " + componentName));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object dVar;
        androidx.work.r.e().a(f12894c, "Service connected");
        int i2 = u.b;
        if (iBinder == null) {
            dVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(e.W0);
            dVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e)) ? new d(iBinder) : (e) iInterfaceQueryLocalInterface;
        }
        androidx.work.impl.utils.futures.h hVar = this.f12895a;
        hVar.getClass();
        if (dVar == null) {
            dVar = androidx.work.impl.utils.futures.g.f12752g;
        }
        if (androidx.work.impl.utils.futures.g.f12751f.h(hVar, null, dVar)) {
            androidx.work.impl.utils.futures.g.b(hVar);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        androidx.work.r.e().a(f12894c, "Service disconnected");
        this.f12895a.g(new RuntimeException("Service disconnected"));
        this.b.d();
    }
}
