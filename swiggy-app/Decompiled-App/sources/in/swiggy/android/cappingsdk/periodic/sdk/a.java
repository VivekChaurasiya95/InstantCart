package in.swiggy.android.cappingsdk.periodic.sdk;

import android.content.Context;
import androidx.concurrent.futures.q;
import defpackage.g;
import in.swiggy.android.cappingsdk.core.d;
import in.swiggy.android.cappingsdk.periodic.module.b;
import in.swiggy.android.cappingsdk.periodic.module.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile a f31012h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31013a = LazyKt.lazy(new b(9));
    public final Lazy b = LazyKt.lazy(new b(10));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f31014c = LazyKt.lazy(new b(11));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31015d = LazyKt.lazy(new b(12));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31016e = LazyKt.lazy(new b(13));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31017f = LazyKt.lazy(new b(14));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f31018g;

    public a() {
        h1 h1VarB = n.b();
        h1 h1Var = (h1) c.f30997d.getF87262a();
        z zVar = ((g) c.f30996c.getF87262a()).b;
        h1Var.getClass();
        this.f31018g = n.a(kotlin.coroutines.g.c(h1VarB, kotlin.coroutines.g.c(h1Var, zVar)));
    }

    public final void a(Context context) {
        context.getClass();
        synchronized (kotlin.jvm.internal.q.a(a.class)) {
            AtomicBoolean atomicBoolean = in.swiggy.android.cappingsdk.periodic.module.a.f30993a;
            if (atomicBoolean.get()) {
                ((d) this.f31017f.getF87262a()).b("PeriodicCappingSDK is already initialized!");
            } else if (atomicBoolean.compareAndSet(false, true)) {
                in.swiggy.android.cappingsdk.periodic.module.a.b = context.getApplicationContext();
            }
        }
    }

    public final void b(in.swiggy.android.cappingsdk.periodic.data.models.d dVar) {
        n.w(this.f31018g, null, null, new PeriodicCappingSDKImpl$track$1(dVar, this, null), 3);
    }

    public final void c(in.swiggy.android.cappingsdk.periodic.data.models.d dVar) {
        n.w(this.f31018g, null, null, new PeriodicCappingSDKImpl$updateSoftDismiss$1(dVar, this, null), 3);
    }
}
