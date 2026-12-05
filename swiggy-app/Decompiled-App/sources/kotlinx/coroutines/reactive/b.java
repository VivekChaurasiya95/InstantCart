package kotlinx.coroutines.reactive;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements org.reactivestreams.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f88194a;
    public final CoroutineContext b;

    public b(n nVar, CoroutineContext coroutineContext) {
        this.f88194a = nVar;
        this.b = coroutineContext;
    }

    @Override // org.reactivestreams.a
    public final void a(org.reactivestreams.b bVar) {
        bVar.getClass();
        bVar.onSubscribe(new e(this.f88194a, bVar, this.b));
    }
}
