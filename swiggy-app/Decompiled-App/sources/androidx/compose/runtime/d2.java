package androidx.compose.runtime;

import androidx.compose.runtime.internal.AtomicInt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f6429a;
    public final com.facebook.applinks.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.g1 f6431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f6432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f6434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.q0 f6435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f6437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f6438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.collection.p0 f6439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i1 f6440m;
    public final androidx.collection.p0 n;
    public final androidx.collection.p0 o;
    public ArrayList p;
    public androidx.collection.q0 q;
    public kotlinx.coroutines.m r;
    public final kotlinx.coroutines.flow.q0 s;
    public boolean t;
    public final kotlinx.coroutines.flow.q0 u;
    public final androidx.work.impl.model.z v;
    public final kotlinx.coroutines.h1 w;
    public final CoroutineContext x;
    public final w0 y;
    public static final kotlinx.coroutines.flow.q0 z = kotlinx.coroutines.flow.i.a(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b.f6504e);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public d2(CoroutineContext coroutineContext) {
        e eVar = new e(new a2(this, 0));
        this.f6429a = eVar;
        this.b = new com.facebook.applinks.c(new a2(this, 1));
        this.f6430c = new Object();
        this.f6433f = new ArrayList();
        this.f6435h = new androidx.collection.q0();
        this.f6436i = new androidx.compose.runtime.collection.c(new s[16]);
        this.f6437j = new ArrayList();
        this.f6438k = new ArrayList();
        this.f6439l = new androidx.collection.p0();
        this.f6440m = new i1();
        this.n = new androidx.collection.p0();
        this.o = new androidx.collection.p0();
        this.s = kotlinx.coroutines.flow.i.a(null);
        this.u = kotlinx.coroutines.flow.i.a(Recomposer$State.Inactive);
        this.v = new androidx.work.impl.model.z((byte) 0, 2);
        kotlinx.coroutines.h1 h1Var = new kotlinx.coroutines.h1((kotlinx.coroutines.g1) coroutineContext.get(kotlinx.coroutines.a0.b));
        h1Var.E(new androidx.compose.foundation.w(this, 7));
        this.w = h1Var;
        this.x = coroutineContext.plus(eVar).plus(h1Var);
        this.y = new w0(8);
    }

    public static final void B(d2 d2Var, b1 b1Var, b1 b1Var2) {
        List listE = b1Var2.e();
        if (listE != null) {
            int size = listE.size();
            for (int i2 = 0; i2 < size; i2++) {
                b1 b1Var3 = (b1) listE.get(i2);
                i1 i1Var = d2Var.f6440m;
                z0 z0VarC = b1Var3.c();
                j1 j1Var = new j1(b1Var3, b1Var);
                androidx.compose.runtime.collection.a.a((androidx.collection.p0) i1Var.f6551a, z0VarC, j1Var);
                androidx.compose.runtime.collection.a.a((androidx.collection.p0) i1Var.b, j1Var.a(), z0VarC);
                B(d2Var, b1Var, b1Var3);
            }
        }
    }

    public static final void L(ArrayList arrayList, d2 d2Var, s sVar) {
        arrayList.clear();
        synchronized (d2Var.f6430c) {
            Iterator it = d2Var.f6438k.iterator();
            while (it.hasNext()) {
                b1 b1Var = (b1) it.next();
                if (b1Var.b().equals(sVar)) {
                    arrayList.add(b1Var);
                    it.remove();
                }
            }
        }
    }

    public static void z(androidx.compose.runtime.snapshots.b bVar) {
        try {
            if (bVar.w() instanceof androidx.compose.runtime.snapshots.g) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            bVar.c();
        } catch (Throwable th) {
            bVar.c();
            throw th;
        }
    }

    public final void A() {
        synchronized (this.f6430c) {
            if (((Recomposer$State) this.u.getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                this.u.k(Recomposer$State.ShuttingDown);
            }
        }
        this.w.e(null);
    }

    public final kotlinx.coroutines.l C() {
        Recomposer$State recomposer$State;
        kotlinx.coroutines.flow.q0 q0Var = this.u;
        int iCompareTo = ((Recomposer$State) q0Var.getValue()).compareTo(Recomposer$State.ShuttingDown);
        kotlinx.coroutines.flow.q0 q0Var2 = this.s;
        ArrayList arrayList = this.f6438k;
        ArrayList arrayList2 = this.f6437j;
        androidx.compose.runtime.collection.c cVar = this.f6436i;
        if (iCompareTo > 0) {
            if (q0Var2.getValue() != null) {
                recomposer$State = Recomposer$State.Inactive;
            } else if (this.f6431d == null) {
                this.f6435h = new androidx.collection.q0();
                cVar.g();
                recomposer$State = (D() || F()) ? Recomposer$State.InactivePendingWork : Recomposer$State.Inactive;
            } else {
                recomposer$State = (cVar.f6311c != 0 || this.f6435h.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || D() || F() || this.f6439l.j()) ? Recomposer$State.PendingWork : Recomposer$State.Idle;
            }
            q0Var.k(recomposer$State);
            if (recomposer$State != Recomposer$State.PendingWork) {
                return null;
            }
            kotlinx.coroutines.m mVar = this.r;
            this.r = null;
            return mVar;
        }
        List listI = I();
        int size = listI.size();
        for (int i2 = 0; i2 < size; i2++) {
        }
        this.f6433f.clear();
        this.f6434g = EmptyList.f87280a;
        this.f6435h = new androidx.collection.q0();
        cVar.g();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        kotlinx.coroutines.m mVar2 = this.r;
        if (mVar2 != null) {
            mVar2.b(null);
        }
        this.r = null;
        q0Var2.k(null);
        return null;
    }

    public final boolean D() {
        return !this.t && (((AtomicInt) this.f6429a.b.f6553c).get() & 134217727) > 0;
    }

    public final boolean E() {
        return this.f6436i.f6311c != 0 || D() || F() || this.f6439l.j();
    }

    public final boolean F() {
        return !this.t && (((AtomicInt) ((androidx.compose.runtime.internal.b) this.b.f16241c).f6553c).get() & 134217727) > 0;
    }

    public final boolean G() {
        boolean z2;
        synchronized (this.f6430c) {
            z2 = this.f6435h.h() || this.f6436i.f6311c != 0 || D() || F();
        }
        return z2;
    }

    public final Object H(kotlin.coroutines.d dVar) {
        Object objL = kotlinx.coroutines.flow.i.l(this.u, new Recomposer$join$2(2, null), dVar);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    public final List I() {
        List list = this.f6434g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f6433f;
        List arrayList2 = arrayList.isEmpty() ? EmptyList.f87280a : new ArrayList(arrayList);
        this.f6434g = arrayList2;
        return arrayList2;
    }

    public final void J() {
        kotlinx.coroutines.l lVarC;
        synchronized (this.f6430c) {
            lVarC = C();
            if (((Recomposer$State) this.u.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                throw kotlinx.coroutines.f.a("Recomposer shutdown; frame clock awaiter will never resume", this.f6432e);
            }
        }
        if (lVarC != null) {
            kotlin.k kVar = Result.b;
            ((kotlinx.coroutines.m) lVarC).resumeWith(Unit.f87273a);
        }
    }

    public final void K(s sVar) {
        synchronized (this.f6430c) {
            ArrayList arrayList = this.f6438k;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((b1) arrayList.get(i2)).b().equals(sVar)) {
                    ArrayList arrayList2 = new ArrayList();
                    L(arrayList2, this, sVar);
                    while (!arrayList2.isEmpty()) {
                        M(arrayList2, null);
                        L(arrayList2, this, sVar);
                    }
                    return;
                }
            }
        }
    }

    public final List M(List list, androidx.collection.q0 q0Var) {
        androidx.compose.runtime.snapshots.b bVarC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            s sVarB = ((b1) obj).b();
            Object arrayList2 = map.get(sVarB);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(sVarB, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            s sVar = (s) entry.getKey();
            List list2 = (List) entry.getValue();
            if (sVar.v.F) {
                o.a("Check failed");
            }
            int i3 = 6;
            androidx.compose.foundation.w wVar = new androidx.compose.foundation.w(sVar, i3);
            androidx.compose.foundation.y yVar = new androidx.compose.foundation.y(i3, sVar, q0Var);
            androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
            androidx.compose.runtime.snapshots.b bVar = fVarJ instanceof androidx.compose.runtime.snapshots.b ? (androidx.compose.runtime.snapshots.b) fVarJ : null;
            if (bVar == null || (bVarC = bVar.C(wVar, yVar)) == null) {
                defpackage.e.f("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                androidx.compose.runtime.snapshots.f fVarJ2 = bVarC.j();
                try {
                    synchronized (this.f6430c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                b1 b1Var = (b1) list2.get(i4);
                                Object objB = androidx.compose.runtime.collection.a.b(this.f6439l, b1Var.c());
                                b1 b1Var2 = (b1) objB;
                                if (b1Var2 != null) {
                                    this.f6440m.a(b1Var2);
                                }
                                arrayList.add(new Pair(b1Var, objB));
                            }
                            int size3 = arrayList.size();
                            for (int i5 = 0; i5 < size3; i5++) {
                                Pair pair = (Pair) arrayList.get(i5);
                                if (pair.b == null) {
                                    if (((androidx.collection.p0) this.f6440m.f6551a).b(((b1) pair.f87263a).c())) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i6 = 0; i6 < size4; i6++) {
                                            Pair pair2 = (Pair) arrayList.get(i6);
                                            if (pair2.b == null) {
                                                i1 i1Var = this.f6440m;
                                                z0 z0VarC = ((b1) pair2.f87263a).c();
                                                androidx.collection.p0 p0Var = (androidx.collection.p0) i1Var.f6551a;
                                                j1 j1Var = (j1) androidx.compose.runtime.collection.a.b(p0Var, z0VarC);
                                                if (p0Var.i()) {
                                                    ((androidx.collection.p0) i1Var.b).a();
                                                }
                                                if (j1Var != null) {
                                                    b1 b1VarB = j1Var.b();
                                                    androidx.compose.runtime.collection.a.a(this.o, j1Var.a(), b1VarB);
                                                    pair2 = new Pair(pair2.f87263a, b1VarB);
                                                }
                                            }
                                            arrayList3.add(pair2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i7 = 0; i7 < size5; i7++) {
                        if (((Pair) arrayList.get(i7)).b != null) {
                            int size6 = arrayList.size();
                            for (int i8 = 0; i8 < size6; i8++) {
                                if (((Pair) arrayList.get(i8)).b == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i9 = 0; i9 < size7; i9++) {
                                        Pair pair3 = (Pair) arrayList.get(i9);
                                        b1 b1Var3 = pair3.b == null ? (b1) pair3.f87263a : null;
                                        if (b1Var3 != null) {
                                            arrayList4.add(b1Var3);
                                        }
                                    }
                                    synchronized (this.f6430c) {
                                        kotlin.collections.f0.u(arrayList4, this.f6438k);
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i10 = 0; i10 < size8; i10++) {
                                        Object obj2 = arrayList.get(i10);
                                        if (((Pair) obj2).b != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    sVar.u(arrayList);
                    androidx.compose.runtime.snapshots.f.q(fVarJ2);
                    z(bVarC);
                } catch (Throwable th2) {
                    androidx.compose.runtime.snapshots.f.q(fVarJ2);
                    throw th2;
                }
            } catch (Throwable th3) {
                z(bVarC);
                throw th3;
            }
        }
        return CollectionsKt.E0(map.keySet());
    }

    public final s N(s sVar, androidx.collection.q0 q0Var) {
        androidx.collection.q0 q0Var2;
        androidx.compose.runtime.snapshots.b bVarC;
        if (!sVar.v.F && !sVar.isDisposed() && ((q0Var2 = this.q) == null || !q0Var2.c(sVar))) {
            int i2 = 6;
            androidx.compose.foundation.w wVar = new androidx.compose.foundation.w(sVar, i2);
            androidx.compose.foundation.y yVar = new androidx.compose.foundation.y(i2, sVar, q0Var);
            androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
            androidx.compose.runtime.snapshots.b bVar = fVarJ instanceof androidx.compose.runtime.snapshots.b ? (androidx.compose.runtime.snapshots.b) fVarJ : null;
            if (bVar == null || (bVarC = bVar.C(wVar, yVar)) == null) {
                defpackage.e.f("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    androidx.compose.runtime.snapshots.f fVarJ2 = bVarC.j();
                    if (q0Var != null) {
                        try {
                            if (q0Var.h()) {
                                androidx.compose.animation.core.d dVar = new androidx.compose.animation.core.d(4, q0Var, sVar);
                                i0 i0Var = sVar.v;
                                if (i0Var.F) {
                                    o.a("Preparing a composition while composing is not supported");
                                }
                                i0Var.F = true;
                                try {
                                    dVar.invoke();
                                    i0Var.F = false;
                                } catch (Throwable th) {
                                    i0Var.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            androidx.compose.runtime.snapshots.f.q(fVarJ2);
                            throw th2;
                        }
                    }
                    boolean zY = sVar.y();
                    androidx.compose.runtime.snapshots.f.q(fVarJ2);
                    z(bVarC);
                    if (zY) {
                        return sVar;
                    }
                } catch (Throwable th3) {
                    z(bVarC);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final void O(Throwable th, s sVar) throws Throwable {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof ComposeRuntimeError)) {
            synchronized (this.f6430c) {
                in.swiggy.android.foodcartcommons.services.c.J("Error was captured in composition.", th);
                b2 b2Var = (b2) this.s.getValue();
                if (b2Var != null) {
                    throw b2Var.a();
                }
                kotlinx.coroutines.flow.q0 q0Var = this.s;
                b2 b2Var2 = new b2(th);
                q0Var.getClass();
                q0Var.l(null, b2Var2);
            }
            throw th;
        }
        synchronized (this.f6430c) {
            try {
                in.swiggy.android.foodcartcommons.services.c.J("Error was captured in composition while live edit was enabled.", th);
                this.f6437j.clear();
                this.f6436i.g();
                this.f6435h = new androidx.collection.q0();
                this.f6438k.clear();
                this.f6439l.a();
                this.n.a();
                kotlinx.coroutines.flow.q0 q0Var2 = this.s;
                b2 b2Var3 = new b2(th);
                q0Var2.getClass();
                q0Var2.l(null, b2Var3);
                if (sVar != null) {
                    Q(sVar);
                }
                if (C() != null) {
                    o.a("expected to go to inactive state due to composition error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean P() {
        boolean zE;
        synchronized (this.f6430c) {
            if (this.f6435h.g()) {
                return E();
            }
            List listI = I();
            androidx.compose.runtime.collection.e eVar = new androidx.compose.runtime.collection.e(this.f6435h);
            this.f6435h = new androidx.collection.q0();
            try {
                int size = listI.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((s) listI.get(i2)).z(eVar);
                    if (((Recomposer$State) this.u.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.f6430c) {
                    if (C() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zE = E();
                }
                return zE;
            } catch (Throwable th) {
                synchronized (this.f6430c) {
                    androidx.collection.q0 q0Var = this.f6435h;
                    q0Var.getClass();
                    Iterator<E> it = eVar.iterator();
                    while (it.hasNext()) {
                        q0Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void Q(s sVar) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(sVar)) {
            arrayList.add(sVar);
        }
        if (this.f6433f.remove(sVar)) {
            this.f6434g = null;
        }
    }

    public final Object R(kotlin.coroutines.d dVar) throws Throwable {
        Object objD = kotlinx.coroutines.n.D(this.f6429a, new Recomposer$recompositionRunner$2(this, new Recomposer$runRecomposeAndApplyChanges$2(this, null), j.m(dVar.getContext()), null), dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objD != coroutineSingletons) {
            objD = Unit.f87273a;
        }
        return objD == coroutineSingletons ? objD : Unit.f87273a;
    }

    @Override // androidx.compose.runtime.q
    public final void a(s sVar, Function2 function2) throws Throwable {
        Recomposer$State recomposer$State;
        boolean zContains;
        androidx.compose.runtime.snapshots.b bVarC;
        boolean z2 = sVar.v.F;
        synchronized (this.f6430c) {
            Recomposer$State recomposer$State2 = (Recomposer$State) this.u.getValue();
            recomposer$State = Recomposer$State.ShuttingDown;
            zContains = recomposer$State2.compareTo(recomposer$State) > 0 ? true ^ I().contains(sVar) : true;
        }
        try {
            int i2 = 6;
            androidx.compose.foundation.w wVar = new androidx.compose.foundation.w(sVar, i2);
            androidx.compose.foundation.y yVar = new androidx.compose.foundation.y(i2, sVar, null);
            androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
            androidx.compose.runtime.snapshots.b bVar = fVarJ instanceof androidx.compose.runtime.snapshots.b ? (androidx.compose.runtime.snapshots.b) fVarJ : null;
            if (bVar == null || (bVarC = bVar.C(wVar, yVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                androidx.compose.runtime.snapshots.f fVarJ2 = bVarC.j();
                try {
                    sVar.n(function2);
                    androidx.compose.runtime.snapshots.f.q(fVarJ2);
                    z(bVarC);
                    synchronized (this.f6430c) {
                        if (((Recomposer$State) this.u.getValue()).compareTo(recomposer$State) > 0 && !I().contains(sVar)) {
                            this.f6433f.add(sVar);
                            this.f6434g = null;
                        }
                    }
                    if (!z2) {
                        androidx.compose.runtime.snapshots.m.j().m();
                    }
                    try {
                        K(sVar);
                        try {
                            sVar.h();
                            sVar.j();
                            if (z2) {
                                return;
                            }
                            androidx.compose.runtime.snapshots.m.j().m();
                        } catch (Throwable th) {
                            O(th, null);
                        }
                    } catch (Throwable th2) {
                        O(th2, sVar);
                    }
                } catch (Throwable th3) {
                    androidx.compose.runtime.snapshots.f.q(fVarJ2);
                    throw th3;
                }
            } catch (Throwable th4) {
                z(bVarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.f6430c) {
                }
            }
            O(th5, sVar);
        }
    }

    @Override // androidx.compose.runtime.q
    public final androidx.collection.q0 b(s sVar, j2 j2Var, Function2 function2) {
        androidx.work.impl.model.z zVar = this.v;
        try {
            j2 j2Var2 = sVar.p;
            sVar.p = j2Var;
            try {
                a(sVar, function2);
                androidx.collection.q0 q0Var = (androidx.collection.q0) zVar.j();
                if (q0Var == null) {
                    q0Var = androidx.collection.x0.f2207a;
                    q0Var.getClass();
                }
                sVar.p = j2Var2;
                zVar.M(null);
                return q0Var;
            } catch (Throwable th) {
                sVar.p = j2Var2;
                throw th;
            }
        } catch (Throwable th2) {
            zVar.M(null);
            throw th2;
        }
    }

    @Override // androidx.compose.runtime.q
    public final void c(b1 b1Var) {
        kotlinx.coroutines.l lVarC;
        synchronized (this.f6430c) {
            try {
                androidx.compose.runtime.collection.a.a(this.f6439l, b1Var.c(), b1Var);
                if (b1Var.e() != null) {
                    B(this, b1Var, b1Var);
                }
                lVarC = C();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lVarC != null) {
            kotlin.k kVar = Result.b;
            ((kotlinx.coroutines.m) lVarC).resumeWith(Unit.f87273a);
        }
    }

    @Override // androidx.compose.runtime.q
    public final boolean e() {
        return ((Boolean) A.get()).booleanValue();
    }

    @Override // androidx.compose.runtime.q
    public final boolean f() {
        return false;
    }

    @Override // androidx.compose.runtime.q
    public final boolean g() {
        return false;
    }

    @Override // androidx.compose.runtime.q
    public final long h() {
        return 1000L;
    }

    @Override // androidx.compose.runtime.q
    public final p i() {
        return null;
    }

    @Override // androidx.compose.runtime.q
    public final CoroutineContext k() {
        return this.x;
    }

    @Override // androidx.compose.runtime.q
    public final boolean l() {
        return false;
    }

    @Override // androidx.compose.runtime.q
    public final void m(b1 b1Var) {
        kotlinx.coroutines.l lVarC;
        synchronized (this.f6430c) {
            this.f6438k.add(b1Var);
            lVarC = C();
        }
        if (lVarC != null) {
            kotlin.k kVar = Result.b;
            ((kotlinx.coroutines.m) lVarC).resumeWith(Unit.f87273a);
        }
    }

    @Override // androidx.compose.runtime.q
    public final void n(s sVar) {
        kotlinx.coroutines.l lVarC;
        synchronized (this.f6430c) {
            if (this.f6436i.h(sVar)) {
                lVarC = null;
            } else {
                this.f6436i.b(sVar);
                lVarC = C();
            }
        }
        if (lVarC != null) {
            kotlin.k kVar = Result.b;
            ((kotlinx.coroutines.m) lVarC).resumeWith(Unit.f87273a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c A[LOOP:0: B:16:0x004c->B:29:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:30:0x008f BREAK  A[LOOP:0: B:16:0x004c->B:29:0x008c], SYNTHETIC] */
    @Override // androidx.compose.runtime.q
    public final void o(b1 b1Var, a1 a1Var, b bVar) {
        androidx.collection.l0 l0Var;
        synchronized (this.f6430c) {
            this.n.m(b1Var, a1Var);
            Object objG = this.o.g(b1Var);
            if (objG == null) {
                l0Var = androidx.collection.u0.b;
                l0Var.getClass();
            } else if (objG instanceof androidx.collection.l0) {
                l0Var = (androidx.collection.l0) objG;
            } else {
                Object[] objArr = androidx.collection.u0.f2201a;
                androidx.collection.l0 l0Var2 = new androidx.collection.l0(1);
                l0Var2.a(objG);
                l0Var = l0Var2;
            }
            if (l0Var.i()) {
                androidx.collection.p0 p0VarC = a1Var.a().c(bVar, l0Var);
                Object[] objArr2 = p0VarC.b;
                Object[] objArr3 = p0VarC.f2183c;
                long[] jArr = p0VarC.f2182a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj = objArr2[i5];
                                    this.n.m((b1) obj, (a1) objArr3[i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.compose.runtime.q
    public final a1 p(b1 b1Var) {
        a1 a1Var;
        synchronized (this.f6430c) {
            a1Var = (a1) this.n.k(b1Var);
        }
        return a1Var;
    }

    @Override // androidx.compose.runtime.q
    public final androidx.collection.q0 q(s sVar, j2 j2Var, androidx.collection.q0 q0Var) {
        androidx.work.impl.model.z zVar = this.v;
        try {
            P();
            sVar.z(new androidx.compose.runtime.collection.e(q0Var));
            j2 j2Var2 = sVar.p;
            sVar.p = j2Var;
            try {
                s sVarN = N(sVar, null);
                if (sVarN != null) {
                    K(sVar);
                    sVarN.h();
                    sVarN.j();
                }
                androidx.collection.q0 q0Var2 = (androidx.collection.q0) zVar.j();
                if (q0Var2 == null) {
                    q0Var2 = androidx.collection.x0.f2207a;
                    q0Var2.getClass();
                }
                sVar.p = j2Var2;
                zVar.M(null);
                return q0Var2;
            } catch (Throwable th) {
                sVar.p = j2Var2;
                throw th;
            }
        } catch (Throwable th2) {
            zVar.M(null);
            throw th2;
        }
    }

    @Override // androidx.compose.runtime.q
    public final void r(Set set) {
    }

    @Override // androidx.compose.runtime.q
    public final void t(y1 y1Var) {
        androidx.work.impl.model.z zVar = this.v;
        androidx.collection.q0 q0Var = (androidx.collection.q0) zVar.j();
        if (q0Var == null) {
            androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
            q0Var = new androidx.collection.q0();
            zVar.M(q0Var);
        }
        q0Var.a(y1Var);
    }

    @Override // androidx.compose.runtime.q
    public final void u(s sVar) {
        synchronized (this.f6430c) {
            try {
                androidx.collection.q0 q0Var = this.q;
                if (q0Var == null) {
                    androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
                    q0Var = new androidx.collection.q0();
                    this.q = q0Var;
                }
                q0Var.a(sVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.q
    public final h v(Function0 function0) {
        com.facebook.applinks.c cVar = this.b;
        return ((androidx.compose.runtime.internal.b) cVar.f16241c).d(new k1(function0), (androidx.compose.animation.core.d) cVar.f16242d);
    }

    @Override // androidx.compose.runtime.q
    public final void y(s sVar) {
        synchronized (this.f6430c) {
            if (this.f6433f.remove(sVar)) {
                this.f6434g = null;
            }
            this.f6436i.j(sVar);
            this.f6437j.remove(sVar);
        }
    }
}
