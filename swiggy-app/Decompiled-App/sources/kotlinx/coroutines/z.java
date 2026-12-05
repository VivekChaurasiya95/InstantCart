package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z extends kotlin.coroutines.a implements kotlin.coroutines.f {

    @NotNull
    public static final y Key = new y(kotlin.coroutines.f.i1, new in.swiggy.swiggylytics.core.store.e(2));

    public z() {
        super(kotlin.coroutines.f.i1);
    }

    public static /* synthetic */ z limitedParallelism$default(z zVar, int i2, String str, int i3, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i3 & 2) != 0) {
            str = null;
        }
        return zVar.limitedParallelism(i2, str);
    }

    public abstract void dispatch(CoroutineContext coroutineContext, Runnable runnable);

    public void dispatchYield(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        kotlinx.coroutines.internal.f.e(this, coroutineContext, runnable);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull kotlin.coroutines.h hVar) {
        E e2;
        hVar.getClass();
        if (hVar instanceof kotlin.coroutines.b) {
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) hVar;
            kotlin.coroutines.h key = getKey();
            key.getClass();
            if ((key == bVar || bVar.b == key) && (e2 = (E) bVar.f87365a.invoke(this)) != null) {
                return e2;
            }
        } else if (kotlin.coroutines.f.i1 == hVar) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.f
    @NotNull
    public final <T> kotlin.coroutines.d<T> interceptContinuation(@NotNull kotlin.coroutines.d<? super T> dVar) {
        return new kotlinx.coroutines.internal.e(this, dVar);
    }

    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return !(this instanceof b2);
    }

    @NotNull
    public z limitedParallelism(int i2, String str) {
        kotlinx.coroutines.internal.f.a(i2);
        return new kotlinx.coroutines.internal.g(this, i2, str);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull kotlin.coroutines.h hVar) {
        hVar.getClass();
        if (!(hVar instanceof kotlin.coroutines.b)) {
            return kotlin.coroutines.f.i1 == hVar ? EmptyCoroutineContext.f87364a : this;
        }
        kotlin.coroutines.b bVar = (kotlin.coroutines.b) hVar;
        kotlin.coroutines.h key = getKey();
        key.getClass();
        return ((key == bVar || bVar.b == key) && ((CoroutineContext.Element) bVar.f87365a.invoke(this)) != null) ? EmptyCoroutineContext.f87364a : this;
    }

    @kotlin.d
    @NotNull
    public final z plus(@NotNull z zVar) {
        return zVar;
    }

    @Override // kotlin.coroutines.f
    public final void releaseInterceptedContinuation(@NotNull kotlin.coroutines.d<?> dVar) {
        dVar.getClass();
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) dVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f88104h;
        while (atomicReferenceFieldUpdater.get(eVar) == kotlinx.coroutines.internal.f.b) {
        }
        Object obj = atomicReferenceFieldUpdater.get(eVar);
        m mVar = obj instanceof m ? (m) obj : null;
        if (mVar != null) {
            mVar.p();
        }
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '@' + f0.a(this);
    }

    @kotlin.d
    public /* synthetic */ z limitedParallelism(int i2) {
        return limitedParallelism(i2, null);
    }
}
