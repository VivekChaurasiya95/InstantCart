package androidx.camera.core.impl.utils.futures;

import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class d implements com.google.common.util.concurrent.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.util.concurrent.j f1582a;
    public androidx.concurrent.futures.j b;

    public d() {
        this.f1582a = v.p(new f.b(this));
    }

    public static d a(com.google.common.util.concurrent.j jVar) {
        return jVar instanceof d ? (d) jVar : new d(jVar);
    }

    @Override // com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        this.f1582a.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.f1582a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f1582a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1582a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1582a.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j2, TimeUnit timeUnit) {
        return this.f1582a.get(j2, timeUnit);
    }

    public d(com.google.common.util.concurrent.j jVar) {
        jVar.getClass();
        this.f1582a = jVar;
    }
}
