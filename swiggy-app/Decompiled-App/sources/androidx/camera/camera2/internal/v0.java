package androidx.camera.camera2.internal;

import com.squareup.wire.internal.MathMethodsKt;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1250a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f1251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f1252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.a f1253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1255g = MathMethodsKt.NANOS_PER_SECOND;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1256h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t0 f1257i = new t0(this);

    public v0(int i2, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar, q qVar, boolean z, androidx.camera.camera2.internal.compat.workaround.a aVar) {
        this.f1250a = i2;
        this.b = kVar;
        this.f1251c = dVar;
        this.f1252d = qVar;
        this.f1254f = z;
        this.f1253e = aVar;
    }

    public final com.google.common.util.concurrent.j a(int i2) {
        boolean zIsEmpty = this.f1256h.isEmpty();
        com.google.common.util.concurrent.j jVar = androidx.camera.core.impl.utils.futures.m.f1593c;
        if (zIsEmpty) {
            return jVar;
        }
        if (this.f1257i.b()) {
            x0 x0Var = new x0(null);
            q qVar = this.f1252d;
            qVar.m(x0Var);
            k kVar = new k(7, qVar, x0Var);
            androidx.camera.core.impl.utils.executor.k kVar2 = qVar.f1168c;
            androidx.concurrent.futures.m mVar = x0Var.b;
            mVar.addListener(kVar, kVar2);
            jVar = mVar;
        }
        androidx.camera.core.impl.utils.futures.d dVarA = androidx.camera.core.impl.utils.futures.d.a(jVar);
        s0 s0Var = new s0(this, i2, 0);
        Executor executor = this.b;
        return androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(dVarA, s0Var, executor), new n0(this), executor);
    }
}
