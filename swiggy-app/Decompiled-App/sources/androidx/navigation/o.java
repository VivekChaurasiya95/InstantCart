package androidx.navigation;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.z0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.shape.e f11059a;
    public final kotlinx.coroutines.flow.q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f11060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f11062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f11063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s0 f11064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f11065h;

    public o(q qVar, s0 s0Var) {
        s0Var.getClass();
        this.f11065h = qVar;
        this.f11059a = new com.google.android.material.shape.e(6);
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(EmptyList.f87280a);
        this.b = q0VarA;
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(EmptySet.f87282a);
        this.f11060c = q0VarA2;
        this.f11062e = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f11063f = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.f11064g = s0Var;
    }

    public final void a(l lVar) {
        lVar.getClass();
        synchronized (this.f11059a) {
            kotlinx.coroutines.flow.q0 q0Var = this.b;
            ArrayList arrayListK0 = CollectionsKt.k0(lVar, (Collection) q0Var.getValue());
            q0Var.getClass();
            q0Var.l(null, arrayListK0);
        }
    }

    public final l b(a0 a0Var, Bundle bundle) {
        androidx.navigation.internal.h hVar = this.f11065h.b;
        hVar.getClass();
        return k.a(hVar.f11025a.f11081c, a0Var, bundle, hVar.i(), hVar.n);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    public final void c(l lVar) {
        r rVar;
        ViewModelStore viewModelStore;
        lVar.getClass();
        androidx.navigation.internal.h hVar = this.f11065h.b;
        kotlinx.coroutines.flow.q0 q0Var = hVar.f11031h;
        LinkedHashMap linkedHashMap = hVar.v;
        boolean zE = Intrinsics.e(linkedHashMap.get(lVar), Boolean.TRUE);
        kotlinx.coroutines.flow.q0 q0Var2 = this.f11060c;
        q0Var2.l(null, z0.g((Set) q0Var2.getValue(), lVar));
        linkedHashMap.remove(lVar);
        kotlin.collections.r rVar2 = hVar.f11029f;
        if (rVar2.contains(lVar)) {
            if (this.f11061d) {
                return;
            }
            hVar.u();
            kotlinx.coroutines.flow.q0 q0Var3 = hVar.f11030g;
            ArrayList arrayList = new ArrayList(rVar2);
            q0Var3.getClass();
            q0Var3.l(null, arrayList);
            ArrayList arrayListQ = hVar.q();
            q0Var.getClass();
            q0Var.l(null, arrayListQ);
            return;
        }
        hVar.t(lVar);
        androidx.navigation.internal.c cVar = lVar.f11055h;
        String str = lVar.f11053f;
        if (cVar.f11010k.getState().isAtLeast(Lifecycle.State.CREATED)) {
            lVar.a(Lifecycle.State.DESTROYED);
        }
        if (!rVar2.isEmpty()) {
            Iterator it = rVar2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(((l) it.next()).f11053f, str)) {
                }
            }
            if (!zE) {
                str.getClass();
                viewModelStore = (ViewModelStore) rVar.f11087a.remove(str);
                if (viewModelStore != null) {
                    viewModelStore.clear();
                }
            }
        } else if (!zE && (rVar = hVar.n) != null) {
            str.getClass();
            viewModelStore = (ViewModelStore) rVar.f11087a.remove(str);
            if (viewModelStore != null) {
                viewModelStore.clear();
            }
        }
        hVar.u();
        ArrayList arrayListQ2 = hVar.q();
        q0Var.getClass();
        q0Var.l(null, arrayListQ2);
    }

    public final void d(l lVar) {
        int iNextIndex;
        synchronized (this.f11059a) {
            try {
                ArrayList arrayListG0 = CollectionsKt.G0((Collection) this.f11062e.f87960a.getValue());
                ListIterator listIterator = arrayListG0.listIterator(arrayListG0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (Intrinsics.e(((l) listIterator.previous()).f11053f, lVar.f11053f)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayListG0.set(iNextIndex, lVar);
                kotlinx.coroutines.flow.q0 q0Var = this.b;
                q0Var.getClass();
                q0Var.l(null, arrayListG0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(l lVar, boolean z) throws Throwable {
        androidx.navigation.internal.h hVar = this.f11065h.b;
        androidx.activity.compose.g gVar = new androidx.activity.compose.g(this, lVar, z);
        hVar.getClass();
        s0 s0VarB = hVar.r.b(lVar.b.f10943a);
        hVar.v.put(lVar, Boolean.valueOf(z));
        if (!s0VarB.equals(this.f11064g)) {
            Object obj = hVar.s.get(s0VarB);
            obj.getClass();
            ((o) obj).e(lVar, z);
            return;
        }
        androidx.navigation.internal.f fVar = hVar.u;
        if (fVar != null) {
            fVar.invoke(lVar);
            gVar.invoke();
            return;
        }
        androidx.activity.e eVar = new androidx.activity.e(gVar, 22);
        kotlin.collections.r rVar = hVar.f11029f;
        int iIndexOf = rVar.indexOf(lVar);
        if (iIndexOf < 0) {
            in.swiggy.android.nux.loginlimit.h.H("Ignoring pop of " + lVar + " as it was not found on the current back stack");
            return;
        }
        int i2 = iIndexOf + 1;
        if (i2 != rVar.size()) {
            hVar.n(((l) rVar.get(i2)).b.b.f11041e, true, false);
        }
        androidx.navigation.internal.h.p(hVar, lVar);
        eVar.invoke();
        hVar.b.invoke();
        hVar.b();
    }

    public final void f(l lVar, boolean z) throws Throwable {
        Object objPrevious;
        kotlinx.coroutines.flow.q0 q0Var = this.f11060c;
        Iterable iterable = (Iterable) q0Var.getValue();
        boolean z2 = iterable instanceof Collection;
        kotlinx.coroutines.flow.e0 e0Var = this.f11062e;
        if (!z2 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((l) it.next()) == lVar) {
                    Iterable iterable2 = (Iterable) e0Var.f87960a.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((l) it2.next()) == lVar) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        q0Var.l(null, z0.j((Set) q0Var.getValue(), lVar));
        kotlinx.coroutines.flow.p0 p0Var = e0Var.f87960a;
        kotlinx.coroutines.flow.p0 p0Var2 = e0Var.f87960a;
        List list = (List) p0Var.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            l lVar2 = (l) objPrevious;
            if (!Intrinsics.e(lVar2, lVar) && ((List) p0Var2.getValue()).lastIndexOf(lVar2) < ((List) p0Var2.getValue()).lastIndexOf(lVar)) {
                break;
            }
        }
        l lVar3 = (l) objPrevious;
        if (lVar3 != null) {
            q0Var.l(null, z0.j((Set) q0Var.getValue(), lVar3));
        }
        e(lVar, z);
    }

    public final void g(l lVar) {
        lVar.getClass();
        androidx.navigation.internal.h hVar = this.f11065h.b;
        hVar.getClass();
        s0 s0VarB = hVar.r.b(lVar.b.f10943a);
        if (!s0VarB.equals(this.f11064g)) {
            Object obj = hVar.s.get(s0VarB);
            if (obj != null) {
                ((o) obj).g(lVar);
                return;
            } else {
                androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.v(new StringBuilder("NavigatorBackStack for "), lVar.b.f10943a, " should already be created"));
                return;
            }
        }
        Function1 function1 = hVar.t;
        if (function1 != null) {
            function1.invoke(lVar);
            a(lVar);
        } else {
            in.swiggy.android.nux.loginlimit.h.H("Ignoring add of destination " + lVar.b + " outside of the call to navigate(). ");
        }
    }

    public final void h(l lVar) {
        kotlinx.coroutines.flow.q0 q0Var = this.f11060c;
        Iterable iterable = (Iterable) q0Var.getValue();
        boolean z = iterable instanceof Collection;
        kotlinx.coroutines.flow.e0 e0Var = this.f11062e;
        if (!z || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((l) it.next()) == lVar) {
                    Iterable iterable2 = (Iterable) e0Var.f87960a.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((l) it2.next()) == lVar) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        l lVar2 = (l) CollectionsKt.d0((List) e0Var.f87960a.getValue());
        if (lVar2 != null) {
            LinkedHashSet linkedHashSetJ = z0.j((Set) q0Var.getValue(), lVar2);
            q0Var.getClass();
            q0Var.l(null, linkedHashSetJ);
        }
        LinkedHashSet linkedHashSetJ2 = z0.j((Set) q0Var.getValue(), lVar);
        q0Var.getClass();
        q0Var.l(null, linkedHashSetJ2);
        g(lVar);
    }
}
