package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.x1;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f88139a;
    public final ThreadLocal b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f88140c;

    public v(androidx.room.coroutines.m mVar, ThreadLocal threadLocal) {
        this.f88139a = mVar;
        this.b = threadLocal;
        this.f88140c = new w(threadLocal);
    }

    @Override // kotlinx.coroutines.x1
    public final void H(Object obj) {
        this.b.set(obj);
    }

    @Override // kotlinx.coroutines.x1
    public final Object S() {
        ThreadLocal threadLocal = this.b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f88139a);
        return obj;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        if (this.f88140c.equals(hVar)) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final kotlin.coroutines.h getKey() {
        return this.f88140c;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        return this.f88140c.equals(hVar) ? EmptyCoroutineContext.f87364a : this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.g.c(this, coroutineContext);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f88139a + ", threadLocal = " + this.b + ')';
    }
}
