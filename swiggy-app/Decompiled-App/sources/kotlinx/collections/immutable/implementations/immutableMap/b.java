package kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.o;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends kotlin.collections.i implements kotlinx.collections.immutable.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f87632f = new b(j.f87648e, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f87633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f87634e;

    public b(j jVar, int i2) {
        jVar.getClass();
        this.f87633d = jVar;
        this.f87634e = i2;
    }

    @Override // kotlin.collections.i
    public final Set a() {
        return new h(this, 0);
    }

    @Override // kotlin.collections.i
    public final Set b() {
        return new h(this, 1);
    }

    @Override // kotlin.collections.i
    public final int c() {
        return this.f87634e;
    }

    @Override // kotlin.collections.i, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f87633d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.i
    public final Collection d() {
        return new o(this, 2);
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
        boolean z = map instanceof kotlinx.collections.immutable.implementations.persistentOrderedMap.b;
        j jVar = this.f87633d;
        if (z) {
            return jVar.g(((kotlinx.collections.immutable.implementations.persistentOrderedMap.b) obj).f87661f.f87633d, PersistentHashMap$equals$1.b);
        }
        if (map instanceof kotlinx.collections.immutable.implementations.persistentOrderedMap.c) {
            return jVar.g(((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) obj).f87664d.f87638c, PersistentHashMap$equals$2.b);
        }
        if (map instanceof b) {
            return jVar.g(((b) obj).f87633d, PersistentHashMap$equals$3.b);
        }
        return map instanceof d ? jVar.g(((d) obj).f87638c, PersistentHashMap$equals$4.b) : super.equals(obj);
    }

    @Override // kotlin.collections.i, java.util.Map
    public final Object get(Object obj) {
        return this.f87633d.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
