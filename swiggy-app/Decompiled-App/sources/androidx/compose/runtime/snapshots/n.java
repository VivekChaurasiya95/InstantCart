package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Set, kotlin.jvm.internal.markers.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f6758a;
    public final /* synthetic */ int b;

    public n(s sVar, int i2) {
        this.b = i2;
        this.f6758a = sVar;
    }

    private final boolean a(Collection collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar;
        int i2;
        f fVarJ;
        boolean zA;
        Set setI0 = CollectionsKt.I0(collection);
        s sVar = this.f6758a;
        boolean z = false;
        do {
            synchronized (t.f6765a) {
                r rVar = sVar.f6762a;
                rVar.getClass();
                r rVar2 = (r) m.h(rVar);
                cVar = rVar2.f6760c;
                i2 = rVar2.f6761d;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH = cVar.h();
            Iterator it = sVar.b.iterator();
            while (((b0) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((b0) it).next();
                if (!setI0.contains(entry.getKey())) {
                    eVarH.remove(entry.getKey());
                    z = true;
                }
            }
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = eVarH.f();
            if (Intrinsics.e(cVarF, cVar)) {
                break;
            }
            r rVar3 = sVar.f6762a;
            rVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = s.a(sVar, (r) m.w(rVar3, sVar, fVarJ), i2, cVarF);
            }
            m.n(fVarJ, sVar);
        } while (!zA);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                t.e();
                throw null;
            case 1:
                t.e();
                throw null;
            default:
                t.e();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                t.e();
                throw null;
            case 1:
                t.e();
                throw null;
            default:
                t.e();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f6758a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i2 = this.b;
        s sVar = this.f6758a;
        switch (i2) {
            case 0:
                if (!kotlin.jvm.internal.u.L(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Intrinsics.e(sVar.get(entry.getKey()), entry.getValue());
            case 1:
                return sVar.containsKey(obj);
            default:
                return sVar.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i2 = this.b;
        s sVar = this.f6758a;
        switch (i2) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!sVar.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!sVar.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f6758a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.b;
        s sVar = this.f6758a;
        switch (i2) {
            case 0:
                return new b0(sVar, ((androidx.compose.runtime.external.kotlinx.collections.immutable.b) sVar.d().f6760c.entrySet()).iterator(), 0);
            case 1:
                return new b0(sVar, ((androidx.compose.runtime.external.kotlinx.collections.immutable.b) sVar.d().f6760c.entrySet()).iterator(), 1);
            default:
                return new b0(sVar, ((androidx.compose.runtime.external.kotlinx.collections.immutable.b) sVar.d().f6760c.entrySet()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:10:0x002d, B:27:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.b
            r1 = 0
            r2 = 1
            androidx.compose.runtime.snapshots.s r5 = r5.f6758a
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            androidx.compose.runtime.snapshots.n r0 = r5.b
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r3 = r0
            androidx.compose.runtime.snapshots.b0 r3 = (androidx.compose.runtime.snapshots.b0) r3
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L2d
            r3 = r0
            androidx.compose.runtime.snapshots.b0 r3 = (androidx.compose.runtime.snapshots.b0) r3
            java.lang.Object r3 = r3.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.Intrinsics.e(r4, r6)
            if (r4 == 0) goto Lf
            goto L2e
        L2d:
            r3 = 0
        L2e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L3a
            java.lang.Object r6 = r3.getKey()
            r5.remove(r6)
            r1 = r2
        L3a:
            return r1
        L3b:
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L42
            r1 = r2
        L42:
            return r1
        L43:
            boolean r0 = kotlin.jvm.internal.u.L(r6)
            if (r0 != 0) goto L4a
            goto L57
        L4a:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L57
            r1 = r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.n.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar;
        int i2;
        f fVarJ;
        boolean zA;
        boolean z = false;
        switch (this.b) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.f6758a.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.f6758a.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setI0 = CollectionsKt.I0(collection);
                s sVar = this.f6758a;
                do {
                    synchronized (t.f6765a) {
                        r rVar = sVar.f6762a;
                        rVar.getClass();
                        r rVar2 = (r) m.h(rVar);
                        cVar = rVar2.f6760c;
                        i2 = rVar2.f6761d;
                    }
                    cVar.getClass();
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH = cVar.h();
                    Iterator it3 = sVar.b.iterator();
                    while (((b0) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((b0) it3).next();
                        if (setI0.contains(entry.getValue())) {
                            eVarH.remove(entry.getKey());
                            z = true;
                        }
                    }
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = eVarH.f();
                    if (!Intrinsics.e(cVarF, cVar)) {
                        r rVar3 = sVar.f6762a;
                        rVar3.getClass();
                        synchronized (m.f6749c) {
                            fVarJ = m.j();
                            zA = s.a(sVar, (r) m.w(rVar3, sVar, fVarJ), i2, cVarF);
                        }
                        m.n(fVarJ, sVar);
                    }
                    return z;
                } while (!zA);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar;
        int i2;
        f fVarJ;
        boolean zA;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar2;
        int i3;
        f fVarJ2;
        boolean zA2;
        boolean z = false;
        switch (this.b) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iA = o0.a(kotlin.collections.b0.q(collection2, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                s sVar = this.f6758a;
                do {
                    synchronized (t.f6765a) {
                        r rVar = sVar.f6762a;
                        rVar.getClass();
                        r rVar2 = (r) m.h(rVar);
                        cVar = rVar2.f6760c;
                        i2 = rVar2.f6761d;
                    }
                    cVar.getClass();
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH = cVar.h();
                    Iterator it = sVar.b.iterator();
                    while (((b0) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((b0) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !Intrinsics.e(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            eVarH.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF = eVarH.f();
                    if (!Intrinsics.e(cVarF, cVar)) {
                        r rVar3 = sVar.f6762a;
                        rVar3.getClass();
                        synchronized (m.f6749c) {
                            fVarJ = m.j();
                            zA = s.a(sVar, (r) m.w(rVar3, sVar, fVarJ), i2, cVarF);
                        }
                        m.n(fVarJ, sVar);
                    }
                    return z;
                } while (!zA);
                return z;
            case 1:
                return a(collection);
            default:
                Set setI0 = CollectionsKt.I0(collection);
                s sVar2 = this.f6758a;
                do {
                    synchronized (t.f6765a) {
                        r rVar4 = sVar2.f6762a;
                        rVar4.getClass();
                        r rVar5 = (r) m.h(rVar4);
                        cVar2 = rVar5.f6760c;
                        i3 = rVar5.f6761d;
                    }
                    cVar2.getClass();
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVarH2 = cVar2.h();
                    Iterator it2 = sVar2.b.iterator();
                    while (((b0) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((b0) it2).next();
                        if (!setI0.contains(entry3.getValue())) {
                            eVarH2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarF2 = eVarH2.f();
                    if (!Intrinsics.e(cVarF2, cVar2)) {
                        r rVar6 = sVar2.f6762a;
                        rVar6.getClass();
                        synchronized (m.f6749c) {
                            fVarJ2 = m.j();
                            zA2 = s.a(sVar2, (r) m.w(rVar6, sVar2, fVarJ2), i3, cVarF2);
                        }
                        m.n(fVarJ2, sVar2);
                    }
                    return z;
                } while (!zA2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f6758a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }
}
