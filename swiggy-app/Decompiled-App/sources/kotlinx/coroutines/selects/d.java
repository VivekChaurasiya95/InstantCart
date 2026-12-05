package kotlinx.coroutines.selects;

import androidx.work.impl.model.p;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements k, e, e2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88251f = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f88252a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f88253c;
    private volatile /* synthetic */ Object state$volatile = g.f88257a;
    public ArrayList b = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88254d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f88255e = g.f88259d;

    public d(CoroutineContext coroutineContext) {
        this.f88252a = coroutineContext;
    }

    @Override // kotlinx.coroutines.e2
    public final void a(r rVar, int i2) {
        this.f88253c = rVar;
        this.f88254d = i2;
    }

    @Override // kotlinx.coroutines.k
    public final void b(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88251f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == g.b) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, g.f88258c)) {
                    ArrayList arrayList = this.b;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).a();
                    }
                    this.f88255e = g.f88259d;
                    this.b = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final Object c(ContinuationImpl continuationImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88251f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        obj.getClass();
        c cVar = (c) obj;
        Object obj2 = cVar.f88245d;
        Object obj3 = this.f88255e;
        ArrayList<c> arrayList = this.b;
        if (arrayList != null) {
            for (c cVar2 : arrayList) {
                if (cVar2 != cVar) {
                    cVar2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, g.b);
            this.f88255e = g.f88259d;
            this.b = null;
        }
        Object objInvoke = cVar.f88244c.invoke(cVar.f88243a, obj2, obj3);
        kotlin.coroutines.jvm.internal.b bVar = cVar.f88246e;
        return obj2 == g.f88260e ? ((Function1) bVar).invoke(continuationImpl) : ((Function2) bVar).invoke(objInvoke, continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i2 = selectImplementation$doSelectSuspend$1.f88241c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.f88241c = i2 - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object obj = selectImplementation$doSelectSuspend$1.f88240a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = selectImplementation$doSelectSuspend$1.f88241c;
        if (i3 == 0) {
            l.b(obj);
            selectImplementation$doSelectSuspend$1.f88241c = 1;
            m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(selectImplementation$doSelectSuspend$1));
            mVar.t();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88251f;
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                com.google.android.play.core.appupdate.internal.l lVar = g.f88257a;
                if (obj3 == lVar) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, mVar)) {
                            mVar.w(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    if (!(obj3 instanceof List)) {
                        if (!(obj3 instanceof c)) {
                            com.google.gson.internal.c.j(obj3, "unexpected state: ");
                            return null;
                        }
                        Unit unit = Unit.f87273a;
                        c cVar = (c) obj3;
                        Object obj4 = this.f88255e;
                        kotlin.jvm.functions.c cVar2 = cVar.f88247f;
                        mVar.m(unit, cVar2 != null ? (kotlin.jvm.functions.c) cVar2.invoke(this, cVar.f88245d, obj4) : null);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, lVar)) {
                            Iterator it = ((Iterable) obj3).iterator();
                            while (it.hasNext()) {
                                c cVarE = e(it.next());
                                cVarE.getClass();
                                cVarE.f88248g = null;
                                cVarE.f88249h = -1;
                                f(cVarE, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                }
            }
            Object objS = mVar.s();
            if (objS != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objS = Unit.f87273a;
            }
            if (objS != obj2) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        selectImplementation$doSelectSuspend$1.f88241c = 2;
        Object objC = c(selectImplementation$doSelectSuspend$1);
        return objC == obj2 ? obj2 : objC;
    }

    public final c e(Object obj) {
        Object next;
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((c) next).f88243a != obj);
        c cVar = (c) next;
        if (cVar != null) {
            return cVar;
        }
        in.swiggy.android.widget.dish.compose.factory.d.h(obj, "Clause with object ", " is not found");
        return null;
    }

    public final void f(c cVar, boolean z) {
        Object obj = cVar.f88243a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88251f;
        if (atomicReferenceFieldUpdater.get(this) instanceof c) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.b;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((c) it.next()).f88243a == obj) {
                        p.g(w.j(obj, "Cannot use select clauses on the same object: "));
                        return;
                    }
                }
            }
        }
        cVar.b.invoke(obj, this, cVar.f88245d);
        if (this.f88255e != g.f88259d) {
            atomicReferenceFieldUpdater.set(this, cVar);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.b;
            arrayList2.getClass();
            arrayList2.add(cVar);
        }
        cVar.f88248g = this.f88253c;
        cVar.f88249h = this.f88254d;
        this.f88253c = null;
        this.f88254d = -1;
    }

    public final boolean g(Object obj, Object obj2) {
        return i(obj, obj2) == 0;
    }

    public final TrySelectDetailedResult h(kotlinx.coroutines.channels.b bVar, Unit unit) {
        int i2 = i(bVar, unit);
        if (i2 == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (i2 == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (i2 == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (i2 == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        kotlinx.io.a.p(i2, "Unexpected internal result: ");
        return null;
    }

    public final int i(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88251f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof kotlinx.coroutines.l)) {
                if (Intrinsics.e(obj3, g.b) || (obj3 instanceof c)) {
                    return 3;
                }
                if (Intrinsics.e(obj3, g.f88258c)) {
                    return 2;
                }
                if (Intrinsics.e(obj3, g.f88257a)) {
                    List listC = z.c(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listC)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    com.google.gson.internal.c.j(obj3, "Unexpected state: ");
                    return 0;
                }
                ArrayList arrayListK0 = CollectionsKt.k0(obj, (Collection) obj3);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListK0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    }
                }
                return 1;
            }
            c cVarE = e(obj);
            if (cVarE != null) {
                kotlin.jvm.functions.c cVar = cVarE.f88247f;
                kotlin.jvm.functions.c cVar2 = cVar != null ? (kotlin.jvm.functions.c) cVar.invoke(this, cVarE.f88245d, obj2) : null;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, cVarE)) {
                        kotlinx.coroutines.l lVar = (kotlinx.coroutines.l) obj3;
                        this.f88255e = obj2;
                        com.google.android.play.core.appupdate.internal.l lVarC = lVar.c(Unit.f87273a, cVar2);
                        if (lVarC == null) {
                            this.f88255e = g.f88259d;
                            return 2;
                        }
                        lVar.o(lVarC);
                        return 0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj3);
            } else {
                continue;
            }
        }
    }
}
