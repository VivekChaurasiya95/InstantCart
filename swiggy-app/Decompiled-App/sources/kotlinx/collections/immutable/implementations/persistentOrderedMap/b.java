package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.o;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.i;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends i implements kotlinx.collections.immutable.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f87658g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f87659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f87660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.collections.immutable.implementations.immutableMap.b f87661f;

    static {
        kotlinx.collections.immutable.implementations.immutableMap.b bVar = kotlinx.collections.immutable.implementations.immutableMap.b.f87632f;
        bVar.getClass();
        kotlinx.collections.immutable.internal.b bVar2 = kotlinx.collections.immutable.internal.b.f87685a;
        f87658g = new b(bVar2, bVar2, bVar);
    }

    public b(Object obj, Object obj2, kotlinx.collections.immutable.implementations.immutableMap.b bVar) {
        bVar.getClass();
        this.f87659d = obj;
        this.f87660e = obj2;
        this.f87661f = bVar;
    }

    @Override // kotlin.collections.i
    public final Set a() {
        return new f(this, 0);
    }

    @Override // kotlin.collections.i
    public final Set b() {
        return new f(this, 1);
    }

    @Override // kotlin.collections.i
    public final int c() {
        return this.f87661f.size();
    }

    @Override // kotlin.collections.i, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f87661f.containsKey(obj);
    }

    @Override // kotlin.collections.i
    public final Collection d() {
        return new o(this, 3);
    }

    @Override // kotlin.collections.i, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (c() != map.size()) {
            return false;
        }
        boolean z = map instanceof b;
        kotlinx.collections.immutable.implementations.immutableMap.b bVar = this.f87661f;
        if (z) {
            return bVar.f87633d.g(((b) obj).f87661f.f87633d, PersistentOrderedMap$equals$1.b);
        }
        if (map instanceof c) {
            return bVar.f87633d.g(((c) obj).f87664d.f87638c, PersistentOrderedMap$equals$2.b);
        }
        if (map instanceof kotlinx.collections.immutable.implementations.immutableMap.b) {
            return bVar.f87633d.g(((kotlinx.collections.immutable.implementations.immutableMap.b) obj).f87633d, PersistentOrderedMap$equals$3.b);
        }
        return map instanceof kotlinx.collections.immutable.implementations.immutableMap.d ? bVar.f87633d.g(((kotlinx.collections.immutable.implementations.immutableMap.d) obj).f87638c, PersistentOrderedMap$equals$4.b) : super.equals(obj);
    }

    @Override // kotlin.collections.i, java.util.Map
    public final Object get(Object obj) {
        a aVar = (a) this.f87661f.get(obj);
        if (aVar != null) {
            return aVar.f87656a;
        }
        return null;
    }
}
