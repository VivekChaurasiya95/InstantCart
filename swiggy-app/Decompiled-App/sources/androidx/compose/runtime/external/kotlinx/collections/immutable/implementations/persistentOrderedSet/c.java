package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.m;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends m implements Collection, kotlin.jvm.internal.markers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f6507a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e f6509d;

    public c(b bVar) {
        this.f6507a = bVar;
        this.b = bVar.b;
        this.f6508c = bVar.f6505c;
        this.f6509d = bVar.f6506d.f();
    }

    @Override // kotlin.collections.m
    public final int a() {
        return this.f6509d.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVar = this.f6509d;
        if (eVar.containsKey(obj)) {
            return false;
        }
        if (isEmpty()) {
            this.b = obj;
            this.f6508c = obj;
            eVar.put(obj, new a());
            return true;
        }
        V v = eVar.get(this.f6508c);
        v.getClass();
        eVar.put(this.f6508c, new a(((a) v).f6503a, obj));
        eVar.put(obj, new a(this.f6508c));
        this.f6508c = obj;
        return true;
    }

    public final b b() {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = this.f6509d.f();
        b bVar = this.f6507a;
        if (cVarF != bVar.f6506d) {
            bVar = new b(this.b, this.f6508c, cVarF);
        }
        this.f6507a = bVar;
        return bVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f6509d.clear();
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b.f6518a;
        this.b = bVar;
        this.f6508c = bVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f6509d.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVar = this.f6509d;
        a aVar = (a) eVar.remove(obj);
        if (aVar == null) {
            return false;
        }
        Object obj2 = aVar.b;
        Object obj3 = aVar.f6503a;
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b.f6518a;
        if (obj3 != bVar) {
            V v = eVar.get(obj3);
            v.getClass();
            eVar.put(obj3, new a(((a) v).f6503a, obj2));
        } else {
            this.b = obj2;
        }
        if (obj2 == bVar) {
            this.f6508c = obj3;
            return true;
        }
        V v2 = eVar.get(obj2);
        v2.getClass();
        eVar.put(obj2, new a(obj3, ((a) v2).b));
        return true;
    }
}
