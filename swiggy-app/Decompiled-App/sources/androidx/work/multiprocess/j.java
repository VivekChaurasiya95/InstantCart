package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f12866e = androidx.work.r.g("ListenableWorkerImplClient");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12867a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12868c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f12869d;

    public j(Context context, ExecutorService executorService) {
        this.f12867a = context;
        this.b = executorService;
    }

    public final androidx.concurrent.futures.p a(ComponentName componentName, l lVar) {
        androidx.work.impl.utils.futures.h hVar;
        synchronized (this.f12868c) {
            try {
                if (this.f12869d == null) {
                    androidx.work.r rVarE = androidx.work.r.e();
                    String str = f12866e;
                    rVarE.a(str, "Binding to " + componentName.getPackageName() + ", " + componentName.getClassName());
                    this.f12869d = new i();
                    try {
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        if (!this.f12867a.bindService(intent, this.f12869d, 1)) {
                            i iVar = this.f12869d;
                            RuntimeException runtimeException = new RuntimeException("Unable to bind to service");
                            androidx.work.r.e().d(str, "Unable to bind to service", runtimeException);
                            iVar.f12865a.g(runtimeException);
                        }
                    } catch (Throwable th) {
                        i iVar2 = this.f12869d;
                        androidx.work.r.e().d(f12866e, "Unable to bind to service", th);
                        iVar2.f12865a.g(th);
                    }
                }
                hVar = this.f12869d.f12865a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o.a(this.b, hVar, lVar);
    }
}
