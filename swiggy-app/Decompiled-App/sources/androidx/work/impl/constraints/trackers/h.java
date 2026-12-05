package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f12564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f12565g;

    public h(Context context, androidx.work.impl.utils.taskexecutor.c cVar) {
        super(context, cVar);
        Object systemService = this.b.getSystemService("connectivity");
        systemService.getClass();
        this.f12564f = (ConnectivityManager) systemService;
        this.f12565g = new g(this, 0);
    }

    @Override // androidx.work.impl.constraints.trackers.e
    public final Object a() {
        return i.a(this.f12564f);
    }

    @Override // androidx.work.impl.constraints.trackers.e
    public final void c() {
        try {
            r.e().a(i.f12566a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f12564f;
            g gVar = this.f12565g;
            connectivityManager.getClass();
            gVar.getClass();
            connectivityManager.registerDefaultNetworkCallback(gVar);
        } catch (IllegalArgumentException e2) {
            r.e().d(i.f12566a, "Received exception while registering network callback", e2);
        } catch (SecurityException e3) {
            r.e().d(i.f12566a, "Received exception while registering network callback", e3);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.e
    public final void d() {
        try {
            r.e().a(i.f12566a, "Unregistering network callback");
            ConnectivityManager connectivityManager = this.f12564f;
            g gVar = this.f12565g;
            connectivityManager.getClass();
            gVar.getClass();
            connectivityManager.unregisterNetworkCallback(gVar);
        } catch (IllegalArgumentException e2) {
            r.e().d(i.f12566a, "Received exception while unregistering network callback", e2);
        } catch (SecurityException e3) {
            r.e().d(i.f12566a, "Received exception while unregistering network callback", e3);
        }
    }
}
