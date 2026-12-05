package androidx.work.multiprocess;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {
    public static final String b = androidx.work.r.g("ListenableCallbackRbl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.a f12864a;

    public h(androidx.compose.runtime.a aVar) {
        this.f12864a = aVar;
    }

    public static void a(g gVar, Throwable th) {
        try {
            gVar.d0(th.getMessage());
        } catch (RemoteException e2) {
            androidx.work.r.e().d(b, "Unable to notify failures in operation", e2);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.compose.runtime.a aVar = this.f12864a;
        g gVar = (g) aVar.b;
        try {
            try {
                gVar.p0(aVar.q(((com.google.common.util.concurrent.j) aVar.f6273c).get()));
            } catch (RemoteException e2) {
                androidx.work.r.e().d(b, "Unable to notify successful operation", e2);
            }
        } catch (Throwable th) {
            a(gVar, th);
        }
    }
}
