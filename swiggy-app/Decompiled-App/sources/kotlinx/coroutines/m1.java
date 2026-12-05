package kotlinx.coroutines;

import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
public class m1 implements g1, t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88162a = AtomicReferenceFieldUpdater.newUpdater(m1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(m1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public m1(boolean z) {
        this._state$volatile = z ? n.f88171j : n.f88170i;
    }

    public static r Z(kotlinx.coroutines.internal.i iVar) {
        while (iVar.h()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.i.b;
            kotlinx.coroutines.internal.i iVarE = iVar.e();
            if (iVarE == null) {
                Object obj = atomicReferenceFieldUpdater.get(iVar);
                while (true) {
                    iVar = (kotlinx.coroutines.internal.i) obj;
                    if (!iVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVar);
                }
            } else {
                iVar = iVarE;
            }
        }
        while (true) {
            iVar = iVar.g();
            if (!iVar.h()) {
                if (iVar instanceof r) {
                    return (r) iVar;
                }
                if (iVar instanceof p1) {
                    return null;
                }
            }
        }
    }

    public static String f0(Object obj) {
        if (!(obj instanceof l1)) {
            if (obj instanceof d1) {
                return ((d1) obj).a() ? "Active" : "New";
            }
            return obj instanceof v ? "Cancelled" : "Completed";
        }
        l1 l1Var = (l1) obj;
        if (l1Var.e()) {
            return "Cancelling";
        }
        return l1.b.get(l1Var) == 1 ? "Completing" : "Active";
    }

    public String A() {
        return "Job was cancelled";
    }

    public boolean B(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return x(th) && K();
    }

    public final void C(d1 d1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        q qVar = (q) atomicReferenceFieldUpdater.get(this);
        if (qVar != null) {
            qVar.dispose();
            atomicReferenceFieldUpdater.set(this, r1.f88184a);
        }
        CompletionHandlerException completionHandlerException = null;
        v vVar = obj instanceof v ? (v) obj : null;
        Throwable th = vVar != null ? vVar.f88286a : null;
        if (d1Var instanceof i1) {
            try {
                ((i1) d1Var).k(th);
                return;
            } catch (Throwable th2) {
                P(new CompletionHandlerException("Exception in completion handler " + d1Var + " for " + this, th2));
                return;
            }
        }
        p1 p1VarC = d1Var.c();
        if (p1VarC != null) {
            p1VarC.d(new kotlinx.coroutines.internal.h(1), 1);
            Object obj2 = kotlinx.coroutines.internal.i.f88117a.get(p1VarC);
            obj2.getClass();
            for (kotlinx.coroutines.internal.i iVarG = (kotlinx.coroutines.internal.i) obj2; !iVarG.equals(p1VarC); iVarG = iVarG.g()) {
                if (iVarG instanceof i1) {
                    try {
                        ((i1) iVarG).k(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            kotlin.e.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + iVarG + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                P(completionHandlerException);
            }
        }
    }

    public final Throwable D(Object obj) {
        Throwable thD;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(A(), null, this) : th;
        }
        obj.getClass();
        m1 m1Var = (m1) ((t1) obj);
        Object obj2 = f88162a.get(m1Var);
        if (obj2 instanceof l1) {
            thD = ((l1) obj2).d();
        } else if (obj2 instanceof v) {
            thD = ((v) obj2).f88286a;
        } else {
            if (obj2 instanceof d1) {
                com.google.gson.internal.c.j(obj2, "Cannot be cancelling child in this state: ");
                return null;
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(f0(obj2)), thD, m1Var) : cancellationException;
    }

    @Override // kotlinx.coroutines.g1
    public final q0 E(Function1 function1) {
        return T(true, new r0(function1, 1));
    }

    public final Object F(l1 l1Var, Object obj) {
        Throwable thJ;
        v vVar = obj instanceof v ? (v) obj : null;
        Throwable th = vVar != null ? vVar.f88286a : null;
        synchronized (l1Var) {
            l1Var.e();
            ArrayList<Throwable> arrayListF = l1Var.f(th);
            thJ = J(l1Var, arrayListF);
            if (thJ != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thJ && th2 != thJ && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        kotlin.e.a(thJ, th2);
                    }
                }
            }
        }
        if (thJ != null && thJ != th) {
            obj = new v(thJ, false);
        }
        if (thJ != null && (z(thJ) || O(thJ))) {
            obj.getClass();
            v.b.compareAndSet((v) obj, 0, 1);
        }
        b0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88162a;
        Object e1Var = obj instanceof d1 ? new e1((d1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, l1Var, e1Var) && atomicReferenceFieldUpdater.get(this) == l1Var) {
        }
        C(l1Var, obj);
        return obj;
    }

    public final Object G() throws Throwable {
        Object obj = f88162a.get(this);
        if (obj instanceof d1) {
            defpackage.e.f("This job has not completed yet");
            return null;
        }
        if (obj instanceof v) {
            throw ((v) obj).f88286a;
        }
        return n.C(obj);
    }

    public final Throwable J(l1 l1Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (l1Var.e()) {
                return new JobCancellationException(A(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean K() {
        return true;
    }

    public boolean L() {
        return this instanceof t;
    }

    @Override // kotlinx.coroutines.g1
    public final Object M(kotlin.coroutines.d dVar) {
        Object obj;
        do {
            obj = f88162a.get(this);
            if (!(obj instanceof d1)) {
                n.n(dVar.getContext());
                return Unit.f87273a;
            }
        } while (e0(obj) < 0);
        int i2 = 1;
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        mVar.w(new j(n.s(this, new p(mVar, i2)), i2));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objS != coroutineSingletons) {
            objS = Unit.f87273a;
        }
        return objS == coroutineSingletons ? objS : Unit.f87273a;
    }

    public final p1 N(d1 d1Var) {
        p1 p1VarC = d1Var.c();
        if (p1VarC != null) {
            return p1VarC;
        }
        if (d1Var instanceof s0) {
            return new p1();
        }
        if (d1Var instanceof i1) {
            d0((i1) d1Var);
            return null;
        }
        com.google.gson.internal.c.j(d1Var, "State should have list: ");
        return null;
    }

    public boolean O(Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.g1
    public final q0 Q(Function1 function1, boolean z, boolean z2) {
        return T(z2, z ? new f1(function1) : new r0(function1, 1));
    }

    public final void R(g1 g1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        r1 r1Var = r1.f88184a;
        if (g1Var == null) {
            atomicReferenceFieldUpdater.set(this, r1Var);
            return;
        }
        g1Var.start();
        q qVarR = g1Var.r(this);
        atomicReferenceFieldUpdater.set(this, qVarR);
        if (U()) {
            qVarR.dispose();
            atomicReferenceFieldUpdater.set(this, r1Var);
        }
    }

    public final q0 T(boolean z, i1 i1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z2;
        boolean zD;
        i1Var.f88098d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f88162a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof s0;
            r1 r1Var = r1.f88184a;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof d1)) {
                    z2 = false;
                    break;
                }
                d1 d1Var = (d1) obj;
                p1 p1VarC = d1Var.c();
                if (p1VarC == null) {
                    d0((i1) obj);
                } else {
                    if (i1Var.j()) {
                        l1 l1Var = d1Var instanceof l1 ? (l1) d1Var : null;
                        Throwable thD = l1Var != null ? l1Var.d() : null;
                        if (thD == null) {
                            zD = p1VarC.d(i1Var, 5);
                        } else if (z) {
                            i1Var.k(thD);
                            return r1Var;
                        }
                    } else {
                        zD = p1VarC.d(i1Var, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                s0 s0Var = (s0) obj;
                boolean z4 = s0Var.f88205a;
                if (z4) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, i1Var)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    p1 p1Var = new p1();
                    d1 c1Var = p1Var;
                    if (!z4) {
                        c1Var = new c1(p1Var);
                    }
                    j4.w(atomicReferenceFieldUpdater, this, s0Var, c1Var);
                }
            }
            return r1Var;
        }
        if (z2) {
            return i1Var;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            v vVar = obj2 instanceof v ? (v) obj2 : null;
            i1Var.k(vVar != null ? vVar.f88286a : null);
        }
        return r1Var;
    }

    public final boolean U() {
        return !(f88162a.get(this) instanceof d1);
    }

    public boolean V() {
        return this instanceof g;
    }

    public final boolean W(Object obj) {
        Object objG0;
        do {
            objG0 = g0(f88162a.get(this), obj);
            if (objG0 == n.f88165d) {
                return false;
            }
            if (objG0 == n.f88166e) {
                return true;
            }
        } while (objG0 == n.f88167f);
        p(objG0);
        return true;
    }

    public final Object X(Object obj) {
        Object objG0;
        do {
            objG0 = g0(f88162a.get(this), obj);
            if (objG0 == n.f88165d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                v vVar = obj instanceof v ? (v) obj : null;
                throw new IllegalStateException(str, vVar != null ? vVar.f88286a : null);
            }
        } while (objG0 == n.f88167f);
        return objG0;
    }

    public String Y() {
        return getClass().getSimpleName();
    }

    @Override // kotlinx.coroutines.g1
    public boolean a() {
        Object obj = f88162a.get(this);
        return (obj instanceof d1) && ((d1) obj).a();
    }

    public final void a0(p1 p1Var, Throwable th) {
        p1Var.d(new kotlinx.coroutines.internal.h(4), 4);
        Object obj = kotlinx.coroutines.internal.i.f88117a.get(p1Var);
        obj.getClass();
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.i iVarG = (kotlinx.coroutines.internal.i) obj; !iVarG.equals(p1Var); iVarG = iVarG.g()) {
            if ((iVarG instanceof i1) && ((i1) iVarG).j()) {
                try {
                    ((i1) iVarG).k(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.e.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + iVarG + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            P(completionHandlerException);
        }
        z(th);
    }

    public void b0(Object obj) {
    }

    public void c0() {
    }

    @Override // kotlinx.coroutines.g1
    public final Sequence d() {
        return new kotlin.io.o(new JobSupport$children$1(null, this), 1);
    }

    public final void d0(i1 i1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p1 p1Var = new p1();
        i1Var.getClass();
        kotlinx.coroutines.internal.i.b.set(p1Var, i1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.i.f88117a;
        atomicReferenceFieldUpdater2.set(p1Var, i1Var);
        loop0: while (atomicReferenceFieldUpdater2.get(i1Var) == i1Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(i1Var, i1Var, p1Var)) {
                    p1Var.f(i1Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(i1Var) == i1Var);
        }
        kotlinx.coroutines.internal.i iVarG = i1Var.g();
        do {
            atomicReferenceFieldUpdater = f88162a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, i1Var, iVarG)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == i1Var);
    }

    @Override // kotlinx.coroutines.g1, kotlinx.coroutines.channels.e
    public void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(A(), null, this);
        }
        y(cancellationException);
    }

    public final int e0(Object obj) {
        boolean z = obj instanceof s0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88162a;
        if (z) {
            if (((s0) obj).f88205a) {
                return 0;
            }
            s0 s0Var = n.f88171j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, s0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            c0();
            return 1;
        }
        if (!(obj instanceof c1)) {
            return 0;
        }
        p1 p1Var = ((c1) obj).f87724a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, p1Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        c0();
        return 1;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final Object g0(Object obj, Object obj2) {
        if (!(obj instanceof d1)) {
            return n.f88165d;
        }
        if (((obj instanceof s0) || (obj instanceof i1)) && !(obj instanceof r) && !(obj2 instanceof v)) {
            d1 d1Var = (d1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88162a;
            Object e1Var = obj2 instanceof d1 ? new e1((d1) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, d1Var, e1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != d1Var) {
                    return n.f88167f;
                }
            }
            b0(obj2);
            C(d1Var, obj2);
            return obj2;
        }
        d1 d1Var2 = (d1) obj;
        p1 p1VarN = N(d1Var2);
        if (p1VarN == null) {
            return n.f88167f;
        }
        l1 l1Var = d1Var2 instanceof l1 ? (l1) d1Var2 : null;
        if (l1Var == null) {
            l1Var = new l1(p1VarN, null);
        }
        synchronized (l1Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l1.b;
            if (atomicIntegerFieldUpdater.get(l1Var) == 1) {
                return n.f88165d;
            }
            atomicIntegerFieldUpdater.set(l1Var, 1);
            if (l1Var != d1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f88162a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, d1Var2, l1Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != d1Var2) {
                        return n.f88167f;
                    }
                }
            }
            boolean zE = l1Var.e();
            v vVar = obj2 instanceof v ? (v) obj2 : null;
            if (vVar != null) {
                l1Var.b(vVar.f88286a);
            }
            Throwable thD = zE ? null : l1Var.d();
            if (thD != null) {
                a0(p1VarN, thD);
            }
            r rVarZ = Z(p1VarN);
            if (rVarZ != null && h0(l1Var, rVarZ, obj2)) {
                return n.f88166e;
            }
            p1VarN.d(new kotlinx.coroutines.internal.h(2), 2);
            r rVarZ2 = Z(p1VarN);
            return (rVarZ2 == null || !h0(l1Var, rVarZ2, obj2)) ? F(l1Var, obj2) : n.f88166e;
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.a(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final kotlin.coroutines.h getKey() {
        return a0.b;
    }

    public final boolean h0(l1 l1Var, r rVar, Object obj) {
        while (rVar.f88181e.T(false, new k1(this, l1Var, rVar, obj)) == r1.f88184a) {
            rVar = Z(rVar);
            if (rVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.g1
    public final boolean isCancelled() {
        Object obj = f88162a.get(this);
        if (obj instanceof v) {
            return true;
        }
        return (obj instanceof l1) && ((l1) obj).e();
    }

    public Object k() {
        return G();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.b(this, hVar);
    }

    public void p(Object obj) {
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.g.c(this, coroutineContext);
    }

    @Override // kotlinx.coroutines.g1
    public final CancellationException q() {
        CancellationException cancellationException;
        Object obj = f88162a.get(this);
        if (obj instanceof l1) {
            Throwable thD = ((l1) obj).d();
            if (thD == null) {
                com.google.gson.internal.c.j(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
            return cancellationException == null ? new JobCancellationException(strConcat, thD, this) : cancellationException;
        }
        if (obj instanceof d1) {
            com.google.gson.internal.c.j(this, "Job is still new or active: ");
            return null;
        }
        if (!(obj instanceof v)) {
            return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((v) obj).f88286a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new JobCancellationException(A(), th, this) : cancellationException;
    }

    @Override // kotlinx.coroutines.g1
    public final q r(m1 m1Var) {
        r rVar = new r(m1Var);
        rVar.f88098d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88162a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof s0) {
                s0 s0Var = (s0) obj;
                boolean z = s0Var.f88205a;
                if (z) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, rVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                p1 p1Var = new p1();
                d1 c1Var = p1Var;
                if (!z) {
                    c1Var = new c1(p1Var);
                }
                j4.w(atomicReferenceFieldUpdater, this, s0Var, c1Var);
            } else {
                boolean z2 = obj instanceof d1;
                r1 r1Var = r1.f88184a;
                Throwable thD = null;
                if (!z2) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    v vVar = obj2 instanceof v ? (v) obj2 : null;
                    rVar.k(vVar != null ? vVar.f88286a : null);
                    return r1Var;
                }
                p1 p1VarC = ((d1) obj).c();
                if (p1VarC != null) {
                    if (p1VarC.d(rVar, 7)) {
                        break;
                    }
                    boolean zD = p1VarC.d(rVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof l1) {
                        thD = ((l1) obj3).d();
                    } else {
                        v vVar2 = obj3 instanceof v ? (v) obj3 : null;
                        if (vVar2 != null) {
                            thD = vVar2.f88286a;
                        }
                    }
                    rVar.k(thD);
                    if (zD) {
                        break;
                    }
                    return r1Var;
                }
                d0((i1) obj);
            }
        }
        return rVar;
    }

    @Override // kotlinx.coroutines.g1
    public final boolean start() {
        int iE0;
        do {
            iE0 = e0(f88162a.get(this));
            if (iE0 == 0) {
                return false;
            }
        } while (iE0 != 1);
        return true;
    }

    public void t(Object obj) {
        p(obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Y() + '{' + f0(f88162a.get(this)) + '}');
        sb.append('@');
        sb.append(f0.a(this));
        return sb.toString();
    }

    public final Object w(kotlin.coroutines.d dVar) throws Throwable {
        Object obj;
        do {
            obj = f88162a.get(this);
            if (!(obj instanceof d1)) {
                if (obj instanceof v) {
                    throw ((v) obj).f88286a;
                }
                return n.C(obj);
            }
        } while (e0(obj) < 0);
        j1 j1Var = new j1(kotlin.coroutines.intrinsics.a.c(dVar), this);
        j1Var.t();
        j1Var.w(new j(n.s(this, new r0(j1Var, 2)), 1));
        Object objS = j1Var.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r0
  0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:37:0x007b, B:35:0x0071, B:36:0x0075), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:37:0x007b, B:35:0x0071, B:36:0x0075), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:24:0x004f, B:26:0x005c, B:31:0x0064, B:37:0x007b, B:35:0x0071, B:36:0x0075), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:81:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00b3->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0042, please report this as an issue */
    public final boolean x(Object obj) {
        Throwable thD;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        Throwable thD2;
        com.google.android.play.core.appupdate.internal.l lVar;
        d1 d1Var;
        p1 p1VarN;
        l1 l1Var;
        Object objG0;
        Object objG1 = n.f88165d;
        if (L()) {
            do {
                Object obj3 = f88162a.get(this);
                if (obj3 instanceof d1) {
                    if (obj3 instanceof l1) {
                        if (l1.b.get((l1) obj3) == 1) {
                        }
                    }
                    objG1 = g0(obj3, new v(D(obj), false));
                }
                objG1 = n.f88165d;
                break;
            } while (objG1 == n.f88167f);
            if (objG1 != n.f88166e) {
                if (objG1 == n.f88165d) {
                    thD = null;
                    loop1: while (true) {
                        atomicReferenceFieldUpdater = f88162a;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof l1) {
                            synchronized (obj2) {
                                if (l1.f88154d.get((l1) obj2) == n.f88169h) {
                                    lVar = n.f88168g;
                                } else {
                                    boolean zE = ((l1) obj2).e();
                                    if (obj == null || !zE) {
                                        if (thD == null) {
                                            thD = D(obj);
                                        }
                                        ((l1) obj2).b(thD);
                                    }
                                    thD2 = zE ? null : ((l1) obj2).d();
                                    if (thD2 != null) {
                                        a0(((l1) obj2).f88155a, thD2);
                                    }
                                    lVar = n.f88165d;
                                }
                            }
                        } else if (obj2 instanceof d1) {
                            if (thD == null) {
                                thD = D(obj);
                            }
                            d1Var = (d1) obj2;
                            if (d1Var.a()) {
                                p1VarN = N(d1Var);
                                if (p1VarN == null) {
                                    continue;
                                } else {
                                    l1Var = new l1(p1VarN, thD);
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, d1Var, l1Var)) {
                                            a0(p1VarN, thD);
                                            lVar = n.f88165d;
                                        } else if (atomicReferenceFieldUpdater.get(this) != d1Var) {
                                        }
                                    }
                                }
                            } else {
                                objG0 = g0(obj2, new v(thD, false));
                                if (objG0 != n.f88165d) {
                                    com.google.gson.internal.c.j(obj2, "Cannot happen in ");
                                    return false;
                                }
                                if (objG0 != n.f88167f) {
                                    objG1 = objG0;
                                    break;
                                }
                            }
                        } else {
                            lVar = n.f88168g;
                        }
                        objG1 = lVar;
                        break;
                    }
                }
                if (objG1 != n.f88165d && objG1 != n.f88166e) {
                    if (objG1 == n.f88168g) {
                        return false;
                    }
                    p(objG1);
                    return true;
                }
            }
        } else {
            if (objG1 == n.f88165d) {
                thD = null;
                loop1: while (true) {
                    atomicReferenceFieldUpdater = f88162a;
                    obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 instanceof l1) {
                        synchronized (obj2) {
                            if (l1.f88154d.get((l1) obj2) == n.f88169h) {
                                lVar = n.f88168g;
                            } else {
                                boolean zE2 = ((l1) obj2).e();
                                if (obj == null) {
                                    if (thD == null) {
                                        thD = D(obj);
                                    }
                                    ((l1) obj2).b(thD);
                                } else {
                                    if (thD == null) {
                                        thD = D(obj);
                                    }
                                    ((l1) obj2).b(thD);
                                }
                                if (zE2) {
                                }
                                if (thD2 != null) {
                                    a0(((l1) obj2).f88155a, thD2);
                                }
                                lVar = n.f88165d;
                            }
                        }
                    } else if (obj2 instanceof d1) {
                        if (thD == null) {
                            thD = D(obj);
                        }
                        d1Var = (d1) obj2;
                        if (d1Var.a()) {
                            p1VarN = N(d1Var);
                            if (p1VarN == null) {
                                continue;
                            } else {
                                l1Var = new l1(p1VarN, thD);
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, d1Var, l1Var)) {
                                        a0(p1VarN, thD);
                                        lVar = n.f88165d;
                                    } else if (atomicReferenceFieldUpdater.get(this) != d1Var) {
                                    }
                                }
                            }
                        } else {
                            objG0 = g0(obj2, new v(thD, false));
                            if (objG0 != n.f88165d) {
                                com.google.gson.internal.c.j(obj2, "Cannot happen in ");
                                return false;
                            }
                            if (objG0 != n.f88167f) {
                                objG1 = objG0;
                                break;
                            }
                        }
                    } else {
                        lVar = n.f88168g;
                    }
                    objG1 = lVar;
                    break;
                }
            }
            if (objG1 != n.f88165d) {
                if (objG1 == n.f88168g) {
                    return false;
                }
                p(objG1);
                return true;
            }
        }
        return true;
    }

    public void y(Throwable th) {
        x(th);
    }

    public final boolean z(Throwable th) {
        if (V()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        q qVar = (q) b.get(this);
        if (qVar == null || qVar == r1.f88184a) {
            return z;
        }
        return qVar.b(th) || z;
    }

    public void P(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }
}
