package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends kotlin.collections.l implements kotlinx.collections.immutable.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f87637a;
    public kotlinx.collections.immutable.internal.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f87638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f87639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87641f;

    public d(b bVar) {
        bVar.getClass();
        this.f87637a = bVar;
        this.b = new kotlinx.collections.immutable.internal.b();
        this.f87638c = bVar.f87633d;
        this.f87641f = bVar.c();
    }

    @Override // kotlin.collections.l
    public final Set a() {
        return new f(this, 0);
    }

    @Override // kotlin.collections.l
    public final Set b() {
        return new kotlin.collections.builders.i(this, 1);
    }

    @Override // kotlin.collections.l
    public final int c() {
        return this.f87641f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        j jVar = j.f87648e;
        jVar.getClass();
        this.f87638c = jVar;
        f(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f87638c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.l
    public final Collection d() {
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.j(this, 2);
    }

    @Override // kotlinx.collections.immutable.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final b build() {
        j jVar = this.f87638c;
        b bVar = this.f87637a;
        if (jVar != bVar.f87633d) {
            this.b = new kotlinx.collections.immutable.internal.b();
            bVar = new b(this.f87638c, c());
        }
        this.f87637a = bVar;
        return bVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f87641f == map.size()) {
                if (map instanceof b) {
                    return this.f87638c.g(((b) obj).f87633d, PersistentHashMapBuilder$equals$1.b);
                }
                if (map instanceof d) {
                    return this.f87638c.g(((d) obj).f87638c, PersistentHashMapBuilder$equals$2.b);
                }
                if (map instanceof kotlinx.collections.immutable.implementations.persistentOrderedMap.b) {
                    return this.f87638c.g(((kotlinx.collections.immutable.implementations.persistentOrderedMap.b) obj).f87661f.f87633d, PersistentHashMapBuilder$equals$3.b);
                }
                if (map instanceof kotlinx.collections.immutable.implementations.persistentOrderedMap.c) {
                    return this.f87638c.g(((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) obj).f87664d.f87638c, PersistentHashMapBuilder$equals$4.b);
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

    public final void f(int i2) {
        this.f87641f = i2;
        this.f87640e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.f87638c.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f87639d = null;
        this.f87638c = this.f87638c.m(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f87639d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        b bVarBuild = null;
        b bVar = map instanceof b ? (b) map : null;
        if (bVar == null) {
            d dVar = map instanceof d ? (d) map : null;
            if (dVar != null) {
                bVarBuild = dVar.build();
            }
        } else {
            bVarBuild = bVar;
        }
        if (bVarBuild == null) {
            super.putAll(map);
            return;
        }
        kotlinx.collections.immutable.internal.a aVar = new kotlinx.collections.immutable.internal.a();
        aVar.f87684a = 0;
        int iC = c();
        j jVar = this.f87638c;
        j jVar2 = bVarBuild.f87633d;
        jVar2.getClass();
        this.f87638c = jVar.n(jVar2, 0, aVar, this);
        int iC2 = (bVarBuild.c() + iC) - aVar.f87684a;
        if (iC != iC2) {
            f(iC2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iC = c();
        j jVarP = this.f87638c.p(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (jVarP == null) {
            jVarP = j.f87648e;
            jVarP.getClass();
        }
        this.f87638c = jVarP;
        return iC != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        this.f87639d = null;
        j jVarO = this.f87638c.o(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (jVarO == null) {
            jVarO = j.f87648e;
            jVarO.getClass();
        }
        this.f87638c = jVarO;
        return this.f87639d;
    }
}
