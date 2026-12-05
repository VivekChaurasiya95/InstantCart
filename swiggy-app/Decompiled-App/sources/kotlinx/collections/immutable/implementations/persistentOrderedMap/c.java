package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.builders.i;
import kotlin.collections.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends l implements kotlinx.collections.immutable.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f87662a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f87663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.collections.immutable.implementations.immutableMap.d f87664d;

    public c(b bVar) {
        this.f87662a = bVar;
        this.b = bVar.f87659d;
        this.f87663c = bVar.f87660e;
        kotlinx.collections.immutable.implementations.immutableMap.b bVar2 = bVar.f87661f;
        bVar2.getClass();
        this.f87664d = new kotlinx.collections.immutable.implementations.immutableMap.d(bVar2);
    }

    @Override // kotlin.collections.l
    public final Set a() {
        return new kotlinx.collections.immutable.implementations.immutableMap.f(this, 1);
    }

    @Override // kotlin.collections.l
    public final Set b() {
        return new i(this, 2);
    }

    @Override // kotlinx.collections.immutable.d
    public final kotlinx.collections.immutable.e build() {
        kotlinx.collections.immutable.implementations.immutableMap.b bVarBuild = this.f87664d.build();
        b bVar = this.f87662a;
        if (bVarBuild == bVar.f87661f) {
            Object obj = bVar.f87659d;
            Object obj2 = bVar.f87660e;
        } else {
            bVar = new b(this.b, this.f87663c, bVarBuild);
        }
        this.f87662a = bVar;
        return bVar;
    }

    @Override // kotlin.collections.l
    public final int c() {
        return this.f87664d.c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f87664d.clear();
        kotlinx.collections.immutable.internal.b bVar = kotlinx.collections.immutable.internal.b.f87685a;
        this.b = bVar;
        this.f87663c = bVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f87664d.containsKey(obj);
    }

    @Override // kotlin.collections.l
    public final Collection d() {
        return new j(this, 3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            kotlinx.collections.immutable.implementations.immutableMap.d dVar = this.f87664d;
            Map map = (Map) obj;
            if (dVar.c() == map.size()) {
                if (map instanceof b) {
                    return dVar.f87638c.g(((b) obj).f87661f.f87633d, PersistentOrderedMapBuilder$equals$1.b);
                }
                if (map instanceof c) {
                    return dVar.f87638c.g(((c) obj).f87664d.f87638c, PersistentOrderedMapBuilder$equals$2.b);
                }
                if (map instanceof kotlinx.collections.immutable.implementations.immutableMap.b) {
                    return dVar.f87638c.g(((kotlinx.collections.immutable.implementations.immutableMap.b) obj).f87633d, PersistentOrderedMapBuilder$equals$3.b);
                }
                if (map instanceof kotlinx.collections.immutable.implementations.immutableMap.d) {
                    return dVar.f87638c.g(((kotlinx.collections.immutable.implementations.immutableMap.d) obj).f87638c, PersistentOrderedMapBuilder$equals$4.b);
                }
                if (c() != map.size()) {
                    com.google.gson.internal.c.t("Failed requirement.");
                    return false;
                }
                if (map.isEmpty()) {
                    return true;
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (!org.jose4j.jwk.a.a(this, (Map.Entry) it.next())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        a aVar = (a) this.f87664d.get(obj);
        if (aVar != null) {
            return aVar.f87656a;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        kotlinx.collections.immutable.implementations.immutableMap.d dVar = this.f87664d;
        a aVar = (a) dVar.get(obj);
        if (aVar != null) {
            Object obj3 = aVar.f87656a;
            if (obj3 == obj2) {
                return obj2;
            }
            dVar.put(obj, new a(obj2, aVar.b, aVar.f87657c));
            return obj3;
        }
        boolean zIsEmpty = isEmpty();
        kotlinx.collections.immutable.internal.b bVar = kotlinx.collections.immutable.internal.b.f87685a;
        if (zIsEmpty) {
            this.b = obj;
            this.f87663c = obj;
            dVar.put(obj, new a(obj2, bVar, bVar));
            return null;
        }
        Object obj4 = this.f87663c;
        Object obj5 = dVar.get(obj4);
        obj5.getClass();
        a aVar2 = (a) obj5;
        dVar.put(obj4, new a(aVar2.f87656a, aVar2.b, obj));
        dVar.put(obj, new a(obj2, obj4, bVar));
        this.f87663c = obj;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        kotlinx.collections.immutable.implementations.immutableMap.d dVar = this.f87664d;
        a aVar = (a) dVar.remove(obj);
        if (aVar == null) {
            return null;
        }
        Object obj2 = aVar.f87657c;
        Object obj3 = aVar.b;
        kotlinx.collections.immutable.internal.b bVar = kotlinx.collections.immutable.internal.b.f87685a;
        if (obj3 != bVar) {
            Object obj4 = dVar.get(obj3);
            obj4.getClass();
            a aVar2 = (a) obj4;
            dVar.put(obj3, new a(aVar2.f87656a, aVar2.b, obj2));
        } else {
            this.b = obj2;
        }
        if (obj2 != bVar) {
            Object obj5 = dVar.get(obj2);
            obj5.getClass();
            a aVar3 = (a) obj5;
            dVar.put(obj2, new a(aVar3.f87656a, obj3, aVar3.f87657c));
        } else {
            this.f87663c = obj3;
        }
        return aVar.f87656a;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        a aVar = (a) this.f87664d.get(obj);
        if (aVar == null || !Intrinsics.e(aVar.f87656a, obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
