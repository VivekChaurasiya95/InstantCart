package coil3.compose.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f implements CoroutineContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f13500a;

    public f(CoroutineContext coroutineContext) {
        this.f13500a = coroutineContext;
    }

    public final boolean equals(Object obj) {
        return Intrinsics.e(this.f13500a, obj);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return this.f13500a.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        return this.f13500a.get(hVar);
    }

    public final int hashCode() {
        return this.f13500a.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        CoroutineContext coroutineContextMinusKey = this.f13500a.minusKey(hVar);
        int i2 = i.b;
        kotlin.coroutines.e eVar = kotlin.coroutines.f.i1;
        CoroutineContext.Element element = get(eVar);
        z zVar = element instanceof z ? (z) element : null;
        CoroutineContext.Element element2 = coroutineContextMinusKey.get(eVar);
        z zVar2 = element2 instanceof z ? (z) element2 : null;
        if ((zVar instanceof e) && zVar != zVar2) {
            ((e) zVar).b = 0;
        }
        return new d(coroutineContextMinusKey);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextPlus = this.f13500a.plus(coroutineContext);
        int i2 = i.b;
        kotlin.coroutines.e eVar = kotlin.coroutines.f.i1;
        CoroutineContext.Element element = get(eVar);
        z zVar = element instanceof z ? (z) element : null;
        CoroutineContext.Element element2 = coroutineContextPlus.get(eVar);
        z zVar2 = element2 instanceof z ? (z) element2 : null;
        if ((zVar instanceof e) && zVar != zVar2) {
            ((e) zVar).b = 0;
        }
        return new d(coroutineContextPlus);
    }

    public final String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.f13500a + ")";
    }
}
