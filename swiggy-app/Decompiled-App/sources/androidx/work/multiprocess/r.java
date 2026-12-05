package androidx.work.multiprocess;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {
    public static final String b = androidx.work.r.g("SessionHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteWorkManagerClient f12896a;

    public r(RemoteWorkManagerClient remoteWorkManagerClient) {
        this.f12896a = remoteWorkManagerClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j2 = this.f12896a.f12855f;
        synchronized (this.f12896a.f12854e) {
            try {
                long j3 = this.f12896a.f12855f;
                q qVar = this.f12896a.f12851a;
                if (qVar != null) {
                    if (j2 == j3) {
                        androidx.work.r.e().a(b, "Unbinding service");
                        this.f12896a.b.unbindService(qVar);
                        androidx.work.r.e().a(q.f12894c, "Binding died");
                        qVar.f12895a.g(new RuntimeException("Binding died"));
                        qVar.b.d();
                    } else {
                        androidx.work.r.e().a(b, "Ignoring request to unbind.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
