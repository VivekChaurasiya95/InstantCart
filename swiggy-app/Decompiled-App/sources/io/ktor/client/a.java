package io.ktor.client;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import in.swiggy.android.nux.databinding.a0;
import io.ktor.client.plugins.i;
import io.ktor.client.plugins.l;
import io.ktor.client.plugins.n;
import io.ktor.client.plugins.q;
import io.ktor.client.plugins.s;
import io.ktor.client.plugins.t;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.h1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements d0, Closeable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f85790k = AtomicIntegerFieldUpdater.newUpdater(a.class, "closed");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.engine.okhttp.c f85791a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineContext f85792c;

    @NotNull
    private volatile /* synthetic */ int closed = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.ktor.client.request.e f85793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.ktor.client.statement.b f85794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.ktor.client.request.e f85795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.ktor.client.statement.b f85796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.ktor.util.e f85797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f85798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f85799j;

    public a(io.ktor.client.engine.okhttp.c cVar, c cVar2) {
        this.f85791a = cVar;
        CoroutineContext coroutineContext = cVar.f85873h;
        kotlinx.coroutines.a0 a0Var = kotlinx.coroutines.a0.b;
        h1 h1Var = new h1((g1) coroutineContext.get(a0Var));
        this.b = h1Var;
        this.f85792c = cVar.f85873h.plus(h1Var);
        this.f85793d = new io.ktor.client.request.e(0);
        int i2 = 1;
        this.f85794e = new io.ktor.client.statement.b(1);
        io.ktor.client.request.e eVar = new io.ktor.client.request.e(1);
        this.f85795f = eVar;
        this.f85796g = new io.ktor.client.statement.b(0);
        this.f85797h = new io.ktor.util.e();
        this.f85798i = new a0((byte) 0, 20);
        c cVar3 = new c();
        this.f85799j = cVar3;
        cVar.u3(this);
        eVar.f(io.ktor.client.request.e.p, new HttpClient$2(this, null));
        cVar3.b(t.b, new b(i2));
        cVar3.b(io.ktor.client.plugins.b.f85994c, new b(i2));
        cVar3.b(i.f86021d, new b(i2));
        if (cVar2.b) {
            ((LinkedHashMap) cVar3.f85804e).put("DefaultTransformers", new in.swiggy.dls.do_component_kit.offerwidget.v1.b(29));
        }
        cVar3.b(io.ktor.client.plugins.d0.b, new b(i2));
        io.ktor.client.plugins.api.c cVar4 = l.b;
        cVar3.b(cVar4, new b(i2));
        if (cVar2.f85801a) {
            cVar3.b(s.f86036d, new b(i2));
        }
        cVar3.f85801a = cVar2.f85801a;
        cVar3.b = cVar2.b;
        ((LinkedHashMap) cVar3.f85802c).putAll((LinkedHashMap) cVar2.f85802c);
        ((LinkedHashMap) cVar3.f85803d).putAll((LinkedHashMap) cVar2.f85803d);
        ((LinkedHashMap) cVar3.f85804e).putAll((LinkedHashMap) cVar2.f85804e);
        if (cVar2.b) {
            cVar3.b(q.b, new b(i2));
        }
        io.ktor.util.a aVar = io.ktor.client.plugins.c.f85998a;
        cVar3.b(cVar4, new io.ktor.client.plugins.a(cVar3));
        Iterator it = ((LinkedHashMap) cVar3.f85802c).values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this);
        }
        Iterator it2 = ((LinkedHashMap) cVar3.f85804e).values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(this);
        }
        this.f85794e.f(io.ktor.client.statement.b.f86091j, new HttpClient$4(this, null));
        io.ktor.client.engine.c.f85840d.incrementAndGet(cVar);
        CoroutineContext.Element element = this.f85792c.get(a0Var);
        element.getClass();
        ((g1) element).E(new in.swiggy.dls.componentkit.orderitemcard.ui.c(cVar, 10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(io.ktor.client.request.c cVar, ContinuationImpl continuationImpl) {
        HttpClient$execute$1 httpClient$execute$1;
        if (continuationImpl instanceof HttpClient$execute$1) {
            httpClient$execute$1 = (HttpClient$execute$1) continuationImpl;
            int i2 = httpClient$execute$1.f85789c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpClient$execute$1.f85789c = i2 - Integer.MIN_VALUE;
            } else {
                httpClient$execute$1 = new HttpClient$execute$1(this, continuationImpl);
            }
        } else {
            httpClient$execute$1 = new HttpClient$execute$1(this, continuationImpl);
        }
        Object objA = httpClient$execute$1.f85788a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpClient$execute$1.f85789c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            this.f85798i.Z(io.ktor.client.utils.a.f86099a);
            Object obj = cVar.f86050d;
            httpClient$execute$1.f85789c = 1;
            objA = this.f85793d.a(cVar, obj, httpClient$execute$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        objA.getClass();
        return (io.ktor.client.call.a) objA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (f85790k.compareAndSet(this, 0, 1)) {
            io.ktor.util.e eVar = (io.ktor.util.e) this.f85797h.b(n.f86029a);
            for (io.ktor.util.a aVar : CollectionsKt.E0(eVar.c().keySet())) {
                aVar.getClass();
                Object objB = eVar.b(aVar);
                if (objB instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) objB;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            kotlinx.io.a.w();
                            return;
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
            }
            this.b.i0();
        }
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f85792c;
    }

    public final String toString() {
        return "HttpClient[" + this.f85791a + ']';
    }
}
