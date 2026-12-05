package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements c0, Map, kotlin.jvm.internal.markers.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f6762a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f6763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f6764d;

    public s() {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c.f6476f;
        f fVarJ = m.j();
        r rVar = new r(fVarJ.g(), cVar);
        if (!(fVarJ instanceof a)) {
            rVar.b = new r(1L, cVar);
        }
        this.f6762a = rVar;
        this.b = new n(this, 0);
        this.f6763c = new n(this, 1);
        this.f6764d = new n(this, 2);
    }

    public static final boolean a(s sVar, r rVar, int i2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar) {
        boolean z;
        synchronized (t.f6765a) {
            int i3 = rVar.f6761d;
            if (i3 == i2) {
                rVar.f6760c = cVar;
                z = true;
                rVar.f6761d = i3 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(e0 e0Var) {
        e0Var.getClass();
        this.f6762a = (r) e0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final e0 c() {
        return this.f6762a;
    }

    @Override // java.util.Map
    public final void clear() {
        f fVarJ;
        r rVar = this.f6762a;
        rVar.getClass();
        r rVar2 = (r) m.h(rVar);
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c.f6476f;
        if (cVar != rVar2.f6760c) {
            r rVar3 = this.f6762a;
            rVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                r rVar4 = (r) m.w(rVar3, this, fVarJ);
                synchronized (t.f6765a) {
                    rVar4.f6760c = cVar;
                    rVar4.f6761d++;
                }
            }
            m.n(fVarJ, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return d().f6760c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return d().f6760c.containsValue(obj);
    }

    public final r d() {
        r rVar = this.f6762a;
        rVar.getClass();
        return (r) m.t(rVar, this);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.b;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return d().f6760c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return d().f6760c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f6763c;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar;
        int i2;
        Object objPut;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.f6765a) {
                r rVar = this.f6762a;
                rVar.getClass();
                r rVar2 = (r) m.h(rVar);
                cVar = rVar2.f6760c;
                i2 = rVar2.f6761d;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH = cVar.h();
            objPut = eVarH.put(obj, obj2);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = eVarH.f();
            if (Intrinsics.e(cVarF, cVar)) {
                break;
            }
            r rVar3 = this.f6762a;
            rVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = a(this, (r) m.w(rVar3, this, fVarJ), i2, cVarF);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar;
        int i2;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.f6765a) {
                r rVar = this.f6762a;
                rVar.getClass();
                r rVar2 = (r) m.h(rVar);
                cVar = rVar2.f6760c;
                i2 = rVar2.f6761d;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH = cVar.h();
            eVarH.putAll(map);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = eVarH.f();
            if (Intrinsics.e(cVarF, cVar)) {
                return;
            }
            r rVar3 = this.f6762a;
            rVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = a(this, (r) m.w(rVar3, this, fVarJ), i2, cVarF);
            }
            m.n(fVarJ, this);
        } while (!zA);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar;
        int i2;
        V vRemove;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.f6765a) {
                r rVar = this.f6762a;
                rVar.getClass();
                r rVar2 = (r) m.h(rVar);
                cVar = rVar2.f6760c;
                i2 = rVar2.f6761d;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH = cVar.h();
            vRemove = eVarH.remove(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = eVarH.f();
            if (Intrinsics.e(cVarF, cVar)) {
                break;
            }
            r rVar3 = this.f6762a;
            rVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = a(this, (r) m.w(rVar3, this, fVarJ), i2, cVarF);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return d().f6760c.size();
    }

    public final String toString() {
        r rVar = this.f6762a;
        rVar.getClass();
        return "SnapshotStateMap(value=" + ((r) m.h(rVar)).f6760c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f6764d;
    }
}
