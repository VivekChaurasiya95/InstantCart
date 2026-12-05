package androidx.collection;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Map, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f2208a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f2209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e1 f2210d;

    public y(p0 p0Var) {
        p0Var.getClass();
        this.f2208a = p0Var;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f2208a.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f2208a.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        j jVar = this.b;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this.f2208a, 0);
        this.b = jVar2;
        return jVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.e(this.f2208a, ((y) obj).f2208a);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f2208a.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f2208a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f2208a.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        j jVar = this.f2209c;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this.f2208a, 1);
        this.f2209c = jVar2;
        return jVar2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f2208a.f2185e;
    }

    public final String toString() {
        return this.f2208a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        e1 e1Var = this.f2210d;
        if (e1Var != null) {
            return e1Var;
        }
        e1 e1Var2 = new e1(this.f2208a);
        this.f2210d = e1Var2;
        return e1Var2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
