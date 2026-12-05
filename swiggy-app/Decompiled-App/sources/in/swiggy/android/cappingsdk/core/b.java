package in.swiggy.android.cappingsdk.core;

import android.content.Context;
import androidx.concurrent.futures.q;
import defpackage.g;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile b f30854f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f30855a = LazyKt.lazy(new in.swiggy.android.blpathways.d(3));
    public final Lazy b = LazyKt.lazy(new in.swiggy.android.blpathways.d(4));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f30856c = LazyKt.lazy(new in.swiggy.android.blpathways.d(5));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f30857d = LazyKt.lazy(new in.swiggy.android.blpathways.d(6));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f30858e;

    public b() {
        h1 h1VarB = n.b();
        h1 h1Var = (h1) in.swiggy.android.cappingsdk.module.a.f30951e.getF87262a();
        z zVar = ((g) in.swiggy.android.cappingsdk.module.a.f30950d.getF87262a()).b;
        h1Var.getClass();
        this.f30858e = n.a(kotlin.coroutines.g.c(h1VarB, kotlin.coroutines.g.c(h1Var, zVar)));
    }

    public final d a() {
        return (d) this.f30856c.getF87262a();
    }

    public final void b(Context context, in.swiggy.android.cappingsdk.config.a aVar) {
        context.getClass();
        synchronized (kotlin.jvm.internal.q.a(b.class)) {
            try {
                in.swiggy.android.cappingsdk.module.b bVar = in.swiggy.android.cappingsdk.module.b.f30960a;
                if (in.swiggy.android.cappingsdk.module.b.a()) {
                    a().b("CappingSDK is already initialized!");
                } else {
                    synchronized (bVar) {
                        AtomicBoolean atomicBoolean = in.swiggy.android.cappingsdk.module.b.b;
                        if (!atomicBoolean.get()) {
                            in.swiggy.android.cappingsdk.module.b.f30961c = context.getApplicationContext();
                            in.swiggy.android.cappingsdk.module.b.f30962d = aVar;
                            atomicBoolean.set(true);
                        }
                    }
                    if (in.swiggy.android.cappingsdk.module.b.a()) {
                        n.w(this.f30858e, null, null, new CappingSDKImpl$init$1$1(this, null), 3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object c(String str, String str2, String str3, kotlin.coroutines.d dVar) {
        return ((in.swiggy.android.cappingsdk.integration.b) this.f30855a.getF87262a()).b(str, str2, str3, dVar);
    }

    public final void d(in.swiggy.android.cappingsdk.data.models.a aVar) {
        n.w(this.f30858e, null, null, new CappingSDKImpl$track$1(this, aVar, null), 3);
    }
}
