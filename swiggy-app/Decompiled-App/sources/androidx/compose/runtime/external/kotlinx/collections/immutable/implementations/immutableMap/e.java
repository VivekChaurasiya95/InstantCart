package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e extends kotlin.collections.l implements Map, kotlin.jvm.internal.markers.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6481a;
    public androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b b = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f6482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6485f;

    public e(c cVar) {
        this.f6481a = cVar;
        this.f6482c = cVar.f6477d;
        this.f6485f = cVar.f6478e;
    }

    @Override // kotlin.collections.l
    public final Set a() {
        return new g(0, this);
    }

    @Override // kotlin.collections.l
    public final Set b() {
        return new g(1, this);
    }

    @Override // kotlin.collections.l
    public final int c() {
        return this.f6485f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f6482c = q.f6495e;
        h(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f6482c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.l
    public final Collection d() {
        return new j(this, 0);
    }

    /* JADX INFO: renamed from: e */
    public c f() {
        q qVar = this.f6482c;
        c cVar = this.f6481a;
        if (qVar != cVar.f6477d) {
            this.b = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b();
            cVar = new c(this.f6482c, c());
        }
        this.f6481a = cVar;
        return cVar;
    }

    public /* bridge */ c f() {
        return f();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f6482c.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void h(int i2) {
        this.f6485f = i2;
        this.f6484e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f6483d = null;
        this.f6482c = this.f6482c.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f6483d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        c cVarE = null;
        c cVar = map instanceof c ? (c) map : null;
        if (cVar == null) {
            e eVar = map instanceof e ? (e) map : null;
            if (eVar != null) {
                cVarE = eVar.f();
            }
        } else {
            cVarE = cVar;
        }
        if (cVarE == null) {
            super.putAll(map);
            return;
        }
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.a aVar = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.a();
        aVar.f6517a = 0;
        int i2 = this.f6485f;
        q qVar = this.f6482c;
        q qVar2 = cVarE.f6477d;
        qVar2.getClass();
        this.f6482c = qVar.m(qVar2, 0, aVar, this);
        int i3 = (cVarE.f6478e + i2) - aVar.f6517a;
        if (i2 != i3) {
            h(i3);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iC = c();
        q qVarO = this.f6482c.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (qVarO == null) {
            qVarO = q.f6495e;
        }
        this.f6482c = qVarO;
        return iC != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f6483d = null;
        q qVarN = this.f6482c.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (qVarN == null) {
            qVarN = q.f6495e;
        }
        this.f6482c = qVarN;
        return this.f6483d;
    }
}
