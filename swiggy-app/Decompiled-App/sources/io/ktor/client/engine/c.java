package io.ktor.client.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f85839c = AtomicIntegerFieldUpdater.newUpdater(c.class, "closed");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f85840d = AtomicIntegerFieldUpdater.newUpdater(c.class, "clientRefCount$internal");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f85841a;
    public final Lazy b;

    @NotNull
    private volatile /* synthetic */ int closed = 0;

    @NotNull
    public volatile /* synthetic */ int clientRefCount$internal = 0;

    public c() {
        final int i2 = 0;
        this.f85841a = LazyKt.lazy(new Function0(this) { // from class: io.ktor.client.engine.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        ((io.ktor.client.engine.okhttp.c) cVar).f85870e.getClass();
                        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                        return kotlinx.coroutines.scheduling.d.f88225a;
                    default:
                        return kotlin.coroutines.g.c(new w1(null), new coil.f(a0.f87708a, 24)).plus((z) cVar.f85841a.getF87262a()).plus(new c0("ktor-okhttp-context"));
                }
            }
        });
        final int i3 = 1;
        this.b = LazyKt.lazy(new Function0(this) { // from class: io.ktor.client.engine.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        ((io.ktor.client.engine.okhttp.c) cVar).f85870e.getClass();
                        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                        return kotlinx.coroutines.scheduling.d.f88225a;
                    default:
                        return kotlin.coroutines.g.c(new w1(null), new coil.f(a0.f87708a, 24)).plus((z) cVar.f85841a.getF87262a()).plus(new c0("ktor-okhttp-context"));
                }
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (f85839c.compareAndSet(this, 0, 1)) {
            CoroutineContext.Element element = getCoroutineContext().get(a0.b);
            h1 h1Var = element instanceof h1 ? (h1) element : null;
            if (h1Var == null) {
                return;
            }
            h1Var.i0();
        }
    }

    @Override // kotlinx.coroutines.d0
    public CoroutineContext getCoroutineContext() {
        return (CoroutineContext) this.b.getF87262a();
    }
}
