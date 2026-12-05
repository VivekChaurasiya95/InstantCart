package androidx.work.multiprocess;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.appcompat.app.v;

/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerClient extends p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f12849j = androidx.work.r.g("RemoteWorkManagerClient");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.work.impl.model.p f12850k = new androidx.work.impl.model.p(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f12851a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.q f12852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.appcompat.app.r f12853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f12855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f12857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f12858i;

    public RemoteWorkManagerClient(@NonNull Context context, @NonNull androidx.work.impl.q qVar, long j2) {
        this.b = context.getApplicationContext();
        this.f12852c = qVar;
        this.f12853d = ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a;
        this.f12854e = new Object();
        this.f12851a = null;
        this.f12858i = new r(this);
        this.f12856g = j2;
        this.f12857h = qVar.b.f12356g;
    }

    @Override // androidx.work.multiprocess.p
    public final androidx.concurrent.futures.p a(String str) {
        return k.a(f(new androidx.camera.camera2.internal.compat.workaround.b(str, 1, false)), f12850k, this.f12853d);
    }

    public final void d() {
        synchronized (this.f12854e) {
            androidx.work.r.e().a(f12849j, "Cleaning up.");
            this.f12851a = null;
        }
    }

    public final androidx.concurrent.futures.p e(androidx.work.impl.n nVar) {
        return k.a(f(new v(nVar, 15)), f12850k, this.f12853d);
    }

    public final androidx.concurrent.futures.p f(l lVar) {
        androidx.work.impl.utils.futures.h hVar;
        Intent intent = new Intent(this.b, (Class<?>) RemoteWorkManagerService.class);
        synchronized (this.f12854e) {
            try {
                this.f12855f++;
                if (this.f12851a == null) {
                    androidx.work.r rVarE = androidx.work.r.e();
                    String str = f12849j;
                    rVarE.a(str, "Creating a new session");
                    q qVar = new q(this);
                    this.f12851a = qVar;
                    try {
                        if (!this.b.bindService(intent, qVar, 1)) {
                            q qVar2 = this.f12851a;
                            RuntimeException runtimeException = new RuntimeException("Unable to bind to service");
                            androidx.work.r.e().d(str, "Unable to bind to service", runtimeException);
                            qVar2.f12895a.g(runtimeException);
                        }
                    } catch (Throwable th) {
                        q qVar3 = this.f12851a;
                        androidx.work.r.e().d(f12849j, "Unable to bind to service", th);
                        qVar3.f12895a.g(th);
                    }
                }
                ((Handler) this.f12857h.b).removeCallbacks(this.f12858i);
                hVar = this.f12851a.f12895a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        androidx.activity.d dVar = new androidx.activity.d(5, this, hVar);
        androidx.appcompat.app.r rVar = this.f12853d;
        hVar.addListener(dVar, rVar);
        androidx.concurrent.futures.p pVarA = o.a(rVar, hVar, lVar);
        pVarA.addListener(new defpackage.i(this, 7), rVar);
        return pVarA;
    }

    public RemoteWorkManagerClient(@NonNull Context context, @NonNull androidx.work.impl.q qVar) {
        this(context, qVar, 6000000L);
    }
}
