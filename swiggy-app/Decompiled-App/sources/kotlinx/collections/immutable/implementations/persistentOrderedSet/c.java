package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.m;
import kotlin.jvm.internal.markers.f;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends m implements Set, Collection, kotlin.jvm.internal.markers.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f87677a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f87678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.implementations.immutableMap.d f87679d;

    public c(b bVar) {
        bVar.getClass();
        this.f87677a = bVar;
        this.b = bVar.b;
        this.f87678c = bVar.f87675c;
        kotlinx.collections.immutable.implementations.immutableMap.b bVar2 = bVar.f87676d;
        bVar2.getClass();
        this.f87679d = new kotlinx.collections.immutable.implementations.immutableMap.d(bVar2);
    }

    @Override // kotlin.collections.m
    public final int a() {
        return this.f87679d.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        kotlinx.collections.immutable.implementations.immutableMap.d dVar = this.f87679d;
        if (dVar.containsKey(obj)) {
            return false;
        }
        boolean zIsEmpty = isEmpty();
        kotlinx.collections.immutable.internal.b bVar = kotlinx.collections.immutable.internal.b.f87685a;
        if (zIsEmpty) {
            this.b = obj;
            this.f87678c = obj;
            dVar.put(obj, new a(bVar, bVar));
            return true;
        }
        Object obj2 = dVar.get(this.f87678c);
        obj2.getClass();
        dVar.put(this.f87678c, new a(((a) obj2).f87673a, obj));
        dVar.put(obj, new a(this.f87678c, bVar));
        this.f87678c = obj;
        return true;
    }

    public final b b() {
        kotlinx.collections.immutable.implementations.immutableMap.b bVarBuild = this.f87679d.build();
        b bVar = this.f87677a;
        if (bVarBuild != bVar.f87676d) {
            bVar = new b(this.b, this.f87678c, bVarBuild);
        }
        this.f87677a = bVar;
        return bVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f87679d.clear();
        kotlinx.collections.immutable.internal.b bVar = kotlinx.collections.immutable.internal.b.f87685a;
        this.b = bVar;
        this.f87678c = bVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f87679d.containsKey(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (a() != set.size()) {
            return false;
        }
        boolean z = set instanceof b;
        kotlinx.collections.immutable.implementations.immutableMap.d dVar = this.f87679d;
        if (z) {
            return dVar.f87638c.g(((b) obj).f87676d.f87633d, PersistentOrderedSetBuilder$equals$1.b);
        }
        return set instanceof c ? dVar.f87638c.g(((c) obj).f87679d.f87638c, PersistentOrderedSetBuilder$equals$2.b) : super.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        kotlinx.collections.immutable.implementations.immutableMap.d dVar = this.f87679d;
        a aVar = (a) dVar.remove(obj);
        if (aVar == null) {
            return false;
        }
        Object obj2 = aVar.b;
        Object obj3 = aVar.f87673a;
        kotlinx.collections.immutable.internal.b bVar = kotlinx.collections.immutable.internal.b.f87685a;
        if (obj3 != bVar) {
            Object obj4 = dVar.get(obj3);
            obj4.getClass();
            dVar.put(obj3, new a(((a) obj4).f87673a, obj2));
        } else {
            this.b = obj2;
        }
        if (obj2 == bVar) {
            this.f87678c = obj3;
            return true;
        }
        Object obj5 = dVar.get(obj2);
        obj5.getClass();
        dVar.put(obj2, new a(obj3, ((a) obj5).b));
        return true;
    }
}
