package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o implements kotlinx.collections.immutable.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f87674e;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f87675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.implementations.immutableMap.b f87676d;

    static {
        kotlinx.collections.immutable.implementations.immutableMap.b bVar = kotlinx.collections.immutable.implementations.immutableMap.b.f87632f;
        bVar.getClass();
        kotlinx.collections.immutable.internal.b bVar2 = kotlinx.collections.immutable.internal.b.f87685a;
        f87674e = new b(bVar2, bVar2, bVar);
    }

    public b(Object obj, Object obj2, kotlinx.collections.immutable.implementations.immutableMap.b bVar) {
        bVar.getClass();
        this.b = obj;
        this.f87675c = obj2;
        this.f87676d = bVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f87676d.containsKey(obj);
    }

    @Override // kotlin.collections.o, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        boolean z = set instanceof b;
        kotlinx.collections.immutable.implementations.immutableMap.b bVar = this.f87676d;
        if (z) {
            return bVar.f87633d.g(((b) obj).f87676d.f87633d, PersistentOrderedSet$equals$1.b);
        }
        return set instanceof c ? bVar.f87633d.g(((c) obj).f87679d.f87638c, PersistentOrderedSet$equals$2.b) : super.equals(obj);
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f87676d.c();
    }

    @Override // kotlin.collections.o, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d(this.b, this.f87676d, 2);
    }
}
