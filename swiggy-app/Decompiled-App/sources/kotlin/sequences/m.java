package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends n implements Iterator, kotlin.coroutines.d, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87526a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f87527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.coroutines.d f87528d;

    @Override // kotlin.sequences.n
    public final CoroutineSingletons a(Object obj, kotlin.coroutines.d dVar) {
        this.b = obj;
        this.f87526a = 3;
        this.f87528d = dVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        dVar.getClass();
        return coroutineSingletons;
    }

    @Override // kotlin.sequences.n
    public final Object d(Iterator it, kotlin.coroutines.d dVar) {
        if (!it.hasNext()) {
            return Unit.f87273a;
        }
        this.f87527c = it;
        this.f87526a = 2;
        this.f87528d = dVar;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final RuntimeException e() {
        int i2 = this.f87526a;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f87526a);
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return EmptyCoroutineContext.f87364a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i2 = this.f87526a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2 || i2 == 3) {
                        return true;
                    }
                    if (i2 == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator it = this.f87527c;
                it.getClass();
                if (it.hasNext()) {
                    this.f87526a = 2;
                    return true;
                }
                this.f87527c = null;
            }
            this.f87526a = 5;
            kotlin.coroutines.d dVar = this.f87528d;
            dVar.getClass();
            this.f87528d = null;
            Unit unit = Unit.f87273a;
            kotlin.k kVar = Result.b;
            dVar.resumeWith(unit);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87526a;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            retrofit2.b.a();
            return null;
        }
        if (i2 == 2) {
            this.f87526a = 1;
            Iterator it = this.f87527c;
            it.getClass();
            return it.next();
        }
        if (i2 != 3) {
            throw e();
        }
        this.f87526a = 0;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        kotlin.l.b(obj);
        this.f87526a = 4;
    }
}
