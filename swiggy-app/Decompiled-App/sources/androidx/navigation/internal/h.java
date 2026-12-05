package androidx.navigation.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.collection.a1;
import androidx.collection.b1;
import androidx.compose.material.i1;
import androidx.compose.ui.platform.p2;
import androidx.compose.ui.text.r0;
import androidx.core.app.j1;
import androidx.core.view.d2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.a0;
import androidx.navigation.c0;
import androidx.navigation.h0;
import androidx.navigation.l;
import androidx.navigation.m;
import androidx.navigation.n;
import androidx.navigation.o;
import androidx.navigation.q;
import androidx.navigation.s0;
import androidx.navigation.t0;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.g0;
import kotlin.collections.p0;
import kotlin.collections.r;
import kotlin.collections.u0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.u;
import kotlin.sequences.Sequence;
import kotlin.sequences.s;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f11025a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f11026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f11027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle[] f11028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f11029f = new r();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f11030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f11031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f11032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f11033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f11034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f11035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LifecycleOwner f11036m;
    public androidx.navigation.r n;
    public final ArrayList o;
    public Lifecycle.State p;
    public final p2 q;
    public final t0 r;
    public final LinkedHashMap s;
    public Function1 t;
    public f u;
    public final LinkedHashMap v;
    public int w;
    public final ArrayList x;
    public final j0 y;

    public h(q qVar, n nVar) {
        this.f11025a = qVar;
        this.b = nVar;
        EmptyList emptyList = EmptyList.f87280a;
        this.f11030g = kotlinx.coroutines.flow.i.a(emptyList);
        this.f11031h = kotlinx.coroutines.flow.i.a(emptyList);
        this.f11032i = new LinkedHashMap();
        this.f11033j = new LinkedHashMap();
        this.f11034k = new LinkedHashMap();
        this.f11035l = new LinkedHashMap();
        this.o = new ArrayList();
        this.p = Lifecycle.State.INITIALIZED;
        this.q = new p2(this, 2);
        this.r = new t0();
        this.s = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.x = new ArrayList();
        this.y = kotlinx.coroutines.flow.k.b(1, 0, BufferOverflow.DROP_OLDEST, 2);
    }

    public static a0 e(int i2, a0 a0Var, a0 a0Var2, boolean z) {
        if (a0Var.b.f11041e == i2 && (a0Var2 == null || (a0Var.equals(a0Var2) && Intrinsics.e(a0Var.f10944c, a0Var2.f10944c)))) {
            return a0Var;
        }
        c0 c0Var = a0Var instanceof c0 ? (c0) a0Var : null;
        if (c0Var == null) {
            c0Var = a0Var.f10944c;
            c0Var.getClass();
        }
        return c0Var.f10950g.c(i2, c0Var, a0Var2, z);
    }

    public static /* synthetic */ void p(h hVar, l lVar) {
        hVar.o(lVar, false, new r());
    }

    public final void a(a0 a0Var, Bundle bundle, l lVar, List list) {
        Object objPrevious;
        Object objPrevious2;
        androidx.compose.ui.text.font.a aVar = this.f11025a.f11081c;
        a0 a0Var2 = lVar.b;
        boolean z = a0Var2 instanceof androidx.navigation.e;
        r rVar = this.f11029f;
        if (!z) {
            while (!rVar.isEmpty() && (((l) rVar.last()).b instanceof androidx.navigation.e) && n(((l) rVar.last()).b.b.f11041e, true, false)) {
            }
        }
        r<l> rVar2 = new r();
        Object obj = null;
        if (a0Var instanceof c0) {
            a0 a0Var3 = a0Var2;
            do {
                a0Var3.getClass();
                a0Var3 = a0Var3.f10944c;
                if (a0Var3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!Intrinsics.e(((l) objPrevious2).b, a0Var3));
                    l lVarA = (l) objPrevious2;
                    if (lVarA == null) {
                        lVarA = androidx.navigation.k.a(aVar, a0Var3, bundle, i(), this.n);
                    }
                    rVar2.addFirst(lVarA);
                    if (!rVar.isEmpty() && ((l) rVar.last()).b == a0Var3) {
                        p(this, (l) rVar.last());
                    }
                }
                if (a0Var3 == null) {
                    break;
                }
            } while (a0Var3 != a0Var);
        }
        a0 a0Var4 = rVar2.isEmpty() ? a0Var2 : ((l) rVar2.first()).b;
        while (a0Var4 != null && d(a0Var4.b.f11041e, a0Var4) != a0Var4) {
            a0Var4 = a0Var4.f10944c;
            if (a0Var4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!Intrinsics.e(((l) objPrevious).b, a0Var4));
                l lVarA2 = (l) objPrevious;
                if (lVarA2 == null) {
                    lVarA2 = androidx.navigation.k.a(aVar, a0Var4, a0Var4.a(bundle2), i(), this.n);
                }
                rVar2.addFirst(lVarA2);
            }
        }
        if (!rVar2.isEmpty()) {
            a0Var2 = ((l) rVar2.first()).b;
        }
        while (!rVar.isEmpty() && (((l) rVar.last()).b instanceof c0)) {
            a0 a0Var5 = ((l) rVar.last()).b;
            a0Var5.getClass();
            if (((a1) ((c0) a0Var5).f10950g.f20559d).b(a0Var2.b.f11041e) != null) {
                break;
            } else {
                p(this, (l) rVar.last());
            }
        }
        l lVar2 = (l) rVar.c();
        if (lVar2 == null) {
            lVar2 = (l) rVar2.c();
        }
        if (!Intrinsics.e(lVar2 != null ? lVar2.b : null, this.f11026c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                a0 a0Var6 = ((l) objPrevious3).b;
                c0 c0Var = this.f11026c;
                c0Var.getClass();
                if (Intrinsics.e(a0Var6, c0Var)) {
                    obj = objPrevious3;
                    break;
                }
            }
            l lVarA3 = (l) obj;
            if (lVarA3 == null) {
                c0 c0Var2 = this.f11026c;
                c0Var2.getClass();
                c0 c0Var3 = this.f11026c;
                c0Var3.getClass();
                lVarA3 = androidx.navigation.k.a(aVar, c0Var2, c0Var3.a(bundle), i(), this.n);
            }
            rVar2.addFirst(lVarA3);
        }
        for (l lVar3 : rVar2) {
            Object obj2 = this.s.get(this.r.b(lVar3.b.f10943a));
            if (obj2 == null) {
                p.g(androidx.camera.camera2.internal.l.v(new StringBuilder("NavigatorBackStack for "), a0Var.f10943a, " should already be created"));
                return;
            }
            ((o) obj2).a(lVar3);
        }
        rVar.addAll(rVar2);
        rVar.addLast(lVar);
        for (l lVar4 : CollectionsKt.k0(lVar, rVar2)) {
            c0 c0Var4 = lVar4.b.f10944c;
            if (c0Var4 != null) {
                k(lVar4, f(c0Var4.b.f11041e));
            }
        }
    }

    public final boolean b() {
        r rVar;
        while (true) {
            rVar = this.f11029f;
            if (rVar.isEmpty() || !(((l) rVar.last()).b instanceof c0)) {
                break;
            }
            p(this, (l) rVar.last());
        }
        l lVar = (l) rVar.f();
        ArrayList arrayList = this.x;
        if (lVar != null) {
            arrayList.add(lVar);
        }
        this.w++;
        u();
        int i2 = this.w - 1;
        this.w = i2;
        if (i2 == 0) {
            ArrayList<l> arrayListG0 = CollectionsKt.G0(arrayList);
            arrayList.clear();
            for (l lVar2 : arrayListG0) {
                Iterator it = CollectionsKt.E0(this.o).iterator();
                while (it.hasNext()) {
                    ((androidx.navigation.p) it.next()).onDestinationChanged(this.f11025a, lVar2.b, lVar2.f11055h.a());
                }
                this.y.a(lVar2);
            }
            ArrayList arrayList2 = new ArrayList(rVar);
            q0 q0Var = this.f11030g;
            q0Var.getClass();
            q0Var.l(null, arrayList2);
            ArrayList arrayListQ = q();
            q0 q0Var2 = this.f11031h;
            q0Var2.getClass();
            q0Var2.l(null, arrayListQ);
        }
        return lVar != null;
    }

    public final boolean c(ArrayList arrayList, a0 a0Var, boolean z, boolean z2) {
        final h hVar;
        boolean z3;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        r rVar = new r();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                hVar = this;
                z3 = z2;
                break;
            }
            s0 s0Var = (s0) it.next();
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            l lVar = (l) this.f11029f.last();
            hVar = this;
            z3 = z2;
            f fVar = new f(ref$BooleanRef2, ref$BooleanRef, hVar, z3, rVar, 0);
            s0Var.getClass();
            lVar.getClass();
            hVar.u = fVar;
            s0Var.i(lVar, z3);
            hVar.u = null;
            if (!ref$BooleanRef2.f87424a) {
                break;
            }
            this = hVar;
            z2 = z3;
        }
        if (z3) {
            final int i2 = 1;
            LinkedHashMap linkedHashMap = hVar.f11034k;
            if (!z) {
                Sequence sequenceC = kotlin.sequences.q.c(new r0(17), a0Var);
                final int i3 = 0;
                Function1 function1 = new Function1(hVar) { // from class: androidx.navigation.internal.g
                    public final /* synthetic */ h b;

                    {
                        this.b = hVar;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean zContainsKey;
                        int i4 = i3;
                        h hVar2 = this.b;
                        a0 a0Var2 = (a0) obj;
                        switch (i4) {
                            case 0:
                                a0Var2.getClass();
                                zContainsKey = hVar2.f11034k.containsKey(Integer.valueOf(a0Var2.b.f11041e));
                                break;
                            default:
                                a0Var2.getClass();
                                zContainsKey = hVar2.f11034k.containsKey(Integer.valueOf(a0Var2.b.f11041e));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                };
                sequenceC.getClass();
                Iterator it2 = new kotlin.sequences.g(sequenceC, function1, 1).iterator();
                while (true) {
                    kotlin.sequences.f fVar2 = (kotlin.sequences.f) it2;
                    if (!fVar2.hasNext()) {
                        break;
                    }
                    Integer numValueOf = Integer.valueOf(((a0) fVar2.next()).b.f11041e);
                    m mVar = (m) rVar.c();
                    linkedHashMap.put(numValueOf, mVar != null ? mVar.b() : null);
                }
            }
            if (!rVar.isEmpty()) {
                m mVar2 = (m) rVar.first();
                Sequence sequenceC2 = kotlin.sequences.q.c(new r0(18), hVar.d(mVar2.a(), null));
                Function1 function2 = new Function1(hVar) { // from class: androidx.navigation.internal.g
                    public final /* synthetic */ h b;

                    {
                        this.b = hVar;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean zContainsKey;
                        int i4 = i2;
                        h hVar2 = this.b;
                        a0 a0Var2 = (a0) obj;
                        switch (i4) {
                            case 0:
                                a0Var2.getClass();
                                zContainsKey = hVar2.f11034k.containsKey(Integer.valueOf(a0Var2.b.f11041e));
                                break;
                            default:
                                a0Var2.getClass();
                                zContainsKey = hVar2.f11034k.containsKey(Integer.valueOf(a0Var2.b.f11041e));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                };
                sequenceC2.getClass();
                Iterator it3 = new kotlin.sequences.g(sequenceC2, function2, 1).iterator();
                while (true) {
                    kotlin.sequences.f fVar3 = (kotlin.sequences.f) it3;
                    if (!fVar3.hasNext()) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((a0) fVar3.next()).b.f11041e), mVar2.b());
                }
                if (linkedHashMap.values().contains(mVar2.b())) {
                    hVar.f11035l.put(mVar2.b(), rVar);
                }
            }
        }
        hVar.b.invoke();
        return ref$BooleanRef.f87424a;
    }

    public final a0 d(int i2, a0 a0Var) {
        a0 a0Var2;
        c0 c0Var = this.f11026c;
        if (c0Var == null) {
            return null;
        }
        if (c0Var.b.f11041e == i2) {
            if (a0Var == null) {
                return c0Var;
            }
            if (Intrinsics.e(c0Var, a0Var) && a0Var.f10944c == null) {
                return this.f11026c;
            }
        }
        l lVar = (l) this.f11029f.f();
        if (lVar == null || (a0Var2 = lVar.b) == null) {
            a0Var2 = this.f11026c;
            a0Var2.getClass();
        }
        return e(i2, a0Var2, a0Var, false);
    }

    public final l f(int i2) {
        Object objPrevious;
        r rVar = this.f11029f;
        ListIterator<E> listIterator = rVar.listIterator(rVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((l) objPrevious).b.b.f11041e != i2);
        l lVar = (l) objPrevious;
        if (lVar != null) {
            return lVar;
        }
        StringBuilder sbR = w.r(i2, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        sbR.append(g());
        throw new IllegalArgumentException(sbR.toString().toString());
    }

    public final a0 g() {
        l lVar = (l) this.f11029f.f();
        if (lVar != null) {
            return lVar.b;
        }
        return null;
    }

    public final c0 h() {
        c0 c0Var = this.f11026c;
        if (c0Var != null) {
            c0Var.getClass();
            return c0Var;
        }
        defpackage.e.f("You must call setGraph() before calling getGraph()");
        return null;
    }

    public final Lifecycle.State i() {
        return this.f11036m == null ? Lifecycle.State.CREATED : this.p;
    }

    public final c0 j() {
        a0 a0Var;
        l lVar = (l) this.f11029f.f();
        if (lVar == null || (a0Var = lVar.b) == null) {
            a0Var = this.f11026c;
            a0Var.getClass();
        }
        c0 c0Var = a0Var instanceof c0 ? (c0) a0Var : null;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = a0Var.f10944c;
        c0Var2.getClass();
        return c0Var2;
    }

    public final void k(l lVar, l lVar2) {
        this.f11032i.put(lVar, lVar2);
        LinkedHashMap linkedHashMap = this.f11033j;
        if (linkedHashMap.get(lVar2) == null) {
            linkedHashMap.put(lVar2, new a());
        }
        Object obj = linkedHashMap.get(lVar2);
        obj.getClass();
        ((a) obj).f10999a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119 A[LOOP:4: B:50:0x0112->B:52:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:58:0x0180  */
    /* JADX WARN: Code duplicated, block: B:63:0x0199 A[LOOP:6: B:61:0x0193->B:63:0x0199, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x018b A[SYNTHETIC] */
    public final void l(final a0 a0Var, Bundle bundle, h0 h0Var) {
        int i2;
        boolean zN;
        t0 t0Var;
        LinkedHashMap linkedHashMap;
        boolean z;
        int iNextIndex;
        a0 a0Var2;
        r<l> rVar;
        c0 c0Var;
        a0Var.getClass();
        LinkedHashMap linkedHashMap2 = this.s;
        Iterator it = linkedHashMap2.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else {
                ((o) it.next()).f11061d = true;
            }
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if (h0Var != null) {
            boolean z2 = h0Var.f10987e;
            boolean z3 = h0Var.f10986d;
            int i3 = h0Var.f10985c;
            if (i3 != -1) {
                zN = n(i3, z3, z2);
            } else {
                zN = false;
            }
        } else {
            zN = false;
        }
        final Bundle bundleA = a0Var.a(bundle);
        j jVar = a0Var.b;
        if (h0Var == null || !h0Var.b) {
            t0Var = this.r;
            if (h0Var == null && h0Var.f10984a) {
                r rVar2 = this.f11029f;
                l lVar = (l) rVar2.f();
                ListIterator listIterator = rVar2.listIterator(rVar2.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((l) listIterator.previous()).b == a0Var) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    linkedHashMap = linkedHashMap2;
                    z = false;
                } else if (a0Var instanceof c0) {
                    int i4 = c0.f10949h;
                    List listO = s.o(s.l(kotlin.sequences.q.c(new r0(9), (c0) a0Var), new r0(15)));
                    if (rVar2.size() - iNextIndex == listO.size()) {
                        List listSubList = rVar2.subList(iNextIndex, rVar2.size());
                        ArrayList arrayList = new ArrayList(b0.q(listSubList, 10));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((l) it2.next()).b.b.f11041e));
                        }
                        if (arrayList.equals(listO)) {
                            rVar = new r();
                            for (i2 = 1; rVar2.size() - i2 >= iNextIndex; i2 = 1) {
                                l lVar2 = (l) f0.C(rVar2);
                                t(lVar2);
                                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                l lVar3 = new l(lVar2.f11049a, lVar2.b, lVar2.b.a(bundle), lVar2.f11051d, lVar2.f11052e, lVar2.f11053f, lVar2.f11054g);
                                Lifecycle.State state = lVar2.f11051d;
                                c cVar = lVar3.f11055h;
                                cVar.getClass();
                                state.getClass();
                                cVar.f11003d = state;
                                Lifecycle.State state2 = lVar2.f11055h.f11011l;
                                state2.getClass();
                                cVar.f11011l = state2;
                                cVar.b();
                                rVar.addFirst(lVar3);
                                linkedHashMap2 = linkedHashMap3;
                            }
                            linkedHashMap = linkedHashMap2;
                            for (l lVar4 : rVar) {
                                c0Var = lVar4.b.f10944c;
                                if (c0Var != null) {
                                    k(lVar4, f(c0Var.b.f11041e));
                                }
                                rVar2.addLast(lVar4);
                            }
                            for (l lVar5 : rVar) {
                                t0Var.b(lVar5.b.f10943a).f(lVar5);
                            }
                            z = true;
                        }
                    }
                    linkedHashMap = linkedHashMap2;
                    z = false;
                } else if (lVar == null || (a0Var2 = lVar.b) == null || jVar.f11041e != a0Var2.b.f11041e) {
                    linkedHashMap = linkedHashMap2;
                    z = false;
                } else {
                    rVar = new r();
                    while (rVar2.size() - i2 >= iNextIndex) {
                        l lVar6 = (l) f0.C(rVar2);
                        t(lVar6);
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        l lVar7 = new l(lVar6.f11049a, lVar6.b, lVar6.b.a(bundle), lVar6.f11051d, lVar6.f11052e, lVar6.f11053f, lVar6.f11054g);
                        Lifecycle.State state3 = lVar6.f11051d;
                        c cVar2 = lVar7.f11055h;
                        cVar2.getClass();
                        state3.getClass();
                        cVar2.f11003d = state3;
                        Lifecycle.State state4 = lVar6.f11055h.f11011l;
                        state4.getClass();
                        cVar2.f11011l = state4;
                        cVar2.b();
                        rVar.addFirst(lVar7);
                        linkedHashMap2 = linkedHashMap4;
                    }
                    linkedHashMap = linkedHashMap2;
                    while (r3.hasNext()) {
                        c0Var = lVar4.b.f10944c;
                        if (c0Var != null) {
                            k(lVar4, f(c0Var.b.f11041e));
                        }
                        rVar2.addLast(lVar4);
                    }
                    while (r3.hasNext()) {
                        t0Var.b(lVar5.b.f10943a).f(lVar5);
                    }
                    z = true;
                }
            } else {
                linkedHashMap = linkedHashMap2;
                z = false;
            }
            if (!z) {
                l lVarA = androidx.navigation.k.a(this.f11025a.f11081c, a0Var, bundleA, i(), this.n);
                s0 s0VarB = t0Var.b(a0Var.f10943a);
                List listC = z.c(lVarA);
                Function1 function1 = new Function1() { // from class: androidx.navigation.internal.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar8 = (l) obj;
                        lVar8.getClass();
                        ref$BooleanRef.f87424a = true;
                        this.a(a0Var, bundleA, lVar8, EmptyList.f87280a);
                        return Unit.f87273a;
                    }
                };
                listC.getClass();
                this.t = function1;
                s0VarB.d(listC, h0Var);
                this.t = null;
            }
        } else if (this.f11034k.containsKey(Integer.valueOf(jVar.f11041e))) {
            ref$BooleanRef.f87424a = r(jVar.f11041e, bundleA, h0Var);
            linkedHashMap = linkedHashMap2;
            z = false;
        } else {
            t0Var = this.r;
            if (h0Var == null) {
                linkedHashMap = linkedHashMap2;
                z = false;
            } else {
                linkedHashMap = linkedHashMap2;
                z = false;
            }
            if (!z) {
                l lVarA2 = androidx.navigation.k.a(this.f11025a.f11081c, a0Var, bundleA, i(), this.n);
                s0 s0VarB2 = t0Var.b(a0Var.f10943a);
                List listC2 = z.c(lVarA2);
                Function1 function2 = new Function1() { // from class: androidx.navigation.internal.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar8 = (l) obj;
                        lVar8.getClass();
                        ref$BooleanRef.f87424a = true;
                        this.a(a0Var, bundleA, lVar8, EmptyList.f87280a);
                        return Unit.f87273a;
                    }
                };
                listC2.getClass();
                this.t = function2;
                s0VarB2.d(listC2, h0Var);
                this.t = null;
            }
        }
        this.b.invoke();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((o) it3.next()).f11061d = false;
        }
        if (zN || ref$BooleanRef.f87424a || z) {
            b();
        } else {
            u();
        }
    }

    public final boolean m(int i2, boolean z, boolean z2) {
        return n(i2, z, z2) && b();
    }

    public final boolean n(int i2, boolean z, boolean z2) {
        a0 a0Var;
        j jVar;
        r rVar = this.f11029f;
        if (rVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.n0(rVar).iterator();
        do {
            if (!it.hasNext()) {
                a0Var = null;
                break;
            }
            a0Var = ((l) it.next()).b;
            String str = a0Var.f10943a;
            jVar = a0Var.b;
            s0 s0VarB = this.r.b(str);
            if (z || jVar.f11041e != i2) {
                arrayList.add(s0VarB);
            }
        } while (jVar.f11041e != i2);
        if (a0Var != null) {
            return c(arrayList, a0Var, z, z2);
        }
        int i3 = a0.f10942f;
        in.swiggy.android.nux.loginlimit.h.H("Ignoring popBackStack to destination " + com.facebook.appevents.f.w(this.f11025a.f11081c, i2) + " as it was not found on the current back stack");
        return false;
    }

    public final void o(l lVar, boolean z, r rVar) {
        androidx.navigation.r rVar2;
        e0 e0Var;
        Set set;
        lVar.getClass();
        r rVar3 = this.f11029f;
        l lVar2 = (l) rVar3.last();
        if (!Intrinsics.e(lVar2, lVar)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(lVar.b);
            a0 a0Var = lVar2.b;
            sb.append(", which is not the top of the back stack (");
            sb.append(a0Var);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        f0.C(rVar3);
        o oVar = (o) this.s.get(this.r.b(lVar2.b.f10943a));
        boolean z2 = true;
        if ((oVar == null || (e0Var = oVar.f11063f) == null || (set = (Set) e0Var.f87960a.getValue()) == null || !set.contains(lVar2)) && !this.f11033j.containsKey(lVar2)) {
            z2 = false;
        }
        Lifecycle.State state = lVar2.f11055h.f11010k.getState();
        Lifecycle.State state2 = Lifecycle.State.CREATED;
        if (state.isAtLeast(state2)) {
            if (z) {
                lVar2.a(state2);
                rVar.addFirst(new m(lVar2));
            }
            if (z2) {
                lVar2.a(state2);
            } else {
                lVar2.a(Lifecycle.State.DESTROYED);
                t(lVar2);
            }
        }
        if (z || z2 || (rVar2 = this.n) == null) {
            return;
        }
        String str = lVar2.f11053f;
        str.getClass();
        ViewModelStore viewModelStore = (ViewModelStore) rVar2.f11087a.remove(str);
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((o) it.next()).f11063f.f87960a.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                l lVar = (l) obj;
                if (!arrayList.contains(lVar) && !lVar.f11055h.f11011l.isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            f0.u(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f11029f) {
            l lVar2 = (l) obj2;
            if (!arrayList.contains(lVar2) && lVar2.f11055h.f11011l.isAtLeast(Lifecycle.State.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        f0.u(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((l) obj3).b instanceof c0)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean r(int i2, Bundle bundle, h0 h0Var) {
        a0 a0VarH;
        l lVar;
        a0 a0Var;
        Integer numValueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.f11034k;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i2));
        f0.z(linkedHashMap.values(), new i1(str, 3));
        r<m> rVar = (r) u.k(this.f11035l).remove(str);
        androidx.compose.ui.text.font.a aVar = this.f11025a.f11081c;
        ArrayList arrayList = new ArrayList();
        l lVar2 = (l) this.f11029f.f();
        if (lVar2 == null || (a0VarH = lVar2.b) == null) {
            a0VarH = h();
        }
        if (rVar != null) {
            for (m mVar : rVar) {
                a0 a0VarE = e(mVar.a(), a0VarH, null, true);
                if (a0VarE == null) {
                    int i3 = a0.f10942f;
                    com.google.gson.internal.c.m("Restore State failed: destination ", com.facebook.appevents.f.w(aVar, mVar.a()), " cannot be found from the current destination ", a0VarH);
                    return false;
                }
                arrayList.add(mVar.c(aVar, a0VarE, i(), this.n));
                a0VarH = a0VarE;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList<l> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((l) obj).b instanceof c0)) {
                arrayList3.add(obj);
            }
        }
        for (l lVar3 : arrayList3) {
            List list = (List) CollectionsKt.d0(arrayList2);
            if (Intrinsics.e((list == null || (lVar = (l) CollectionsKt.c0(list)) == null || (a0Var = lVar.b) == null) ? null : a0Var.f10943a, lVar3.b.f10943a)) {
                list.add(lVar3);
            } else {
                arrayList2.add(kotlin.collections.a0.l(lVar3));
            }
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        for (List list2 : arrayList2) {
            s0 s0VarB = this.r.b(((l) CollectionsKt.U(list2)).b.f10943a);
            this.t = new androidx.activity.compose.c(ref$BooleanRef, arrayList, new Ref$IntRef(), this, bundle, 3);
            s0VarB.d(list2, h0Var);
            this.t = null;
        }
        return ref$BooleanRef.f87424a;
    }

    public final void s(c0 c0Var, Bundle bundle) {
        boolean z;
        Intent intent;
        int[] intArray;
        String strW;
        a0 a0VarJ;
        androidx.compose.ui.text.font.a aVar;
        c0 c0Var2;
        Bundle bundle2;
        a0 a0VarJ2;
        c0 c0Var3;
        com.google.android.gms.cloudmessaging.l lVar = c0Var.f10950g;
        r<l> rVar = this.f11029f;
        if (!rVar.isEmpty() && i() == Lifecycle.State.DESTROYED) {
            defpackage.e.f("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
            return;
        }
        if (Intrinsics.e(this.f11026c, c0Var)) {
            int iE = ((a1) lVar.f20559d).e();
            for (int i2 = 0; i2 < iE; i2++) {
                a0 a0Var = (a0) ((a1) lVar.f20559d).f(i2);
                c0 c0Var4 = this.f11026c;
                c0Var4.getClass();
                int iC = ((a1) c0Var4.f10950g.f20559d).c(i2);
                c0 c0Var5 = this.f11026c;
                c0Var5.getClass();
                a1 a1Var = (a1) c0Var5.f10950g.f20559d;
                if (a1Var.f2099a) {
                    b1.a(a1Var);
                }
                int iA = androidx.collection.internal.a.a(a1Var.f2101d, iC, a1Var.b);
                if (iA >= 0) {
                    Object[] objArr = a1Var.f2100c;
                    Object obj = objArr[iA];
                    objArr[iA] = a0Var;
                }
            }
            for (l lVar2 : rVar) {
                int i3 = a0.f10942f;
                a0 a0Var2 = lVar2.b;
                a0Var2.getClass();
                u0 u0VarG = g0.G(s.o(kotlin.sequences.q.c(new r0(8), a0Var2)));
                a0 a0VarJ3 = this.f11026c;
                a0VarJ3.getClass();
                Iterator it = u0VarG.iterator();
                while (true) {
                    ListIterator listIterator = ((kotlin.collections.t0) it).f87350a;
                    if (listIterator.hasPrevious()) {
                        a0 a0Var3 = (a0) listIterator.previous();
                        if (!Intrinsics.e(a0Var3, this.f11026c) || !a0VarJ3.equals(c0Var)) {
                            if (a0VarJ3 instanceof c0) {
                                a0VarJ3 = ((c0) a0VarJ3).j(a0Var3.b.f11041e);
                                a0VarJ3.getClass();
                            }
                        }
                    }
                }
                lVar2.b = a0VarJ3;
            }
            return;
        }
        c0 c0Var6 = this.f11026c;
        LinkedHashMap linkedHashMap = this.s;
        boolean z2 = true;
        if (c0Var6 != null) {
            for (Integer num : new ArrayList(this.f11034k.keySet())) {
                num.getClass();
                int iIntValue = num.intValue();
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((o) it2.next()).f11061d = true;
                }
                boolean zR = r(iIntValue, null, in.swiggy.android.notificationkit.processors.b.z(new r0(16)));
                Iterator it3 = linkedHashMap.values().iterator();
                while (it3.hasNext()) {
                    ((o) it3.next()).f11061d = false;
                }
                if (zR) {
                    n(iIntValue, true, false);
                }
            }
            n(c0Var6.b.f11041e, true, false);
        }
        this.f11026c = c0Var;
        q qVar = this.f11025a;
        h hVar = qVar.b;
        androidx.compose.ui.text.font.a aVar2 = qVar.f11081c;
        Bundle bundle3 = this.f11027d;
        t0 t0Var = this.r;
        if (bundle3 != null && bundle3.containsKey("android-support-nav:controller:navigatorState:names")) {
            for (String str : com.google.android.play.core.appupdate.b.n0(bundle3, "android-support-nav:controller:navigatorState:names")) {
                s0 s0VarB = t0Var.b(str);
                if (bundle3.containsKey(str)) {
                    s0VarB.g(com.google.android.play.core.appupdate.b.k0(bundle3, str));
                }
            }
        }
        Bundle[] bundleArr = this.f11028e;
        if (bundleArr != null) {
            int length = bundleArr.length;
            int i4 = 0;
            while (i4 < length) {
                m mVar = new m(bundleArr[i4]);
                a0 a0VarD = d(mVar.a(), null);
                if (a0VarD == null) {
                    int i5 = a0.f10942f;
                    d2.l(w.v("Restoring the Navigation back stack failed: destination ", com.facebook.appevents.f.w(aVar2, mVar.a()), " cannot be found from the current destination "), g());
                    return;
                }
                boolean z3 = z2;
                l lVarC = mVar.c(aVar2, a0VarD, i(), this.n);
                s0 s0VarB2 = t0Var.b(a0VarD.f10943a);
                Object oVar = linkedHashMap.get(s0VarB2);
                if (oVar == null) {
                    oVar = new o(qVar, s0VarB2);
                    linkedHashMap.put(s0VarB2, oVar);
                }
                rVar.addLast(lVarC);
                ((o) oVar).a(lVarC);
                c0 c0Var7 = lVarC.b.f10944c;
                if (c0Var7 != null) {
                    k(lVarC, f(c0Var7.b.f11041e));
                }
                i4++;
                z2 = z3;
            }
            z = z2;
            this.b.invoke();
            this.f11028e = null;
        } else {
            z = true;
        }
        Collection collectionValues = p0.o(t0Var.f11091a).values();
        ArrayList<s0> arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!((s0) obj2).b) {
                arrayList.add(obj2);
            }
        }
        for (s0 s0Var : arrayList) {
            Object oVar2 = linkedHashMap.get(s0Var);
            if (oVar2 == null) {
                s0Var.getClass();
                oVar2 = new o(qVar, s0Var);
                linkedHashMap.put(s0Var, oVar2);
            }
            s0Var.e((o) oVar2);
        }
        if (this.f11026c == null || !rVar.isEmpty()) {
            b();
            return;
        }
        Activity activity = qVar.f11082d;
        if (!qVar.f11083e && activity != null && (intent = activity.getIntent()) != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                try {
                    intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                } catch (Exception e2) {
                    Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e2);
                    intArray = null;
                }
            } else {
                intArray = null;
            }
            ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
            p0.c();
            Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Bundle bundle4 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
            if (bundle4 != null) {
                bundleG.putAll(bundle4);
            }
            if (intArray == null || intArray.length == 0) {
                c0 c0VarJ = hVar.j();
                androidx.navigation.z zVarK = c0VarJ.k(new com.facebook.applinks.c(7, intent.getData(), intent.getAction(), intent.getType()), c0VarJ);
                if (zVarK != null) {
                    a0 a0Var4 = zVarK.f11109a;
                    int[] iArrB = a0Var4.b(null);
                    Bundle bundleA = a0Var4.a(zVarK.b);
                    if (bundleA != null) {
                        bundleG.putAll(bundleA);
                    }
                    intArray = iArrB;
                    parcelableArrayList = null;
                }
            }
            if (intArray != null && intArray.length != 0) {
                hVar.getClass();
                c0 c0Var8 = hVar.f11026c;
                int length2 = intArray.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        strW = null;
                        break;
                    }
                    int i7 = intArray[i6];
                    if (i6 == 0) {
                        c0 c0Var9 = hVar.f11026c;
                        c0Var9.getClass();
                        a0VarJ2 = c0Var9.b.f11041e == i7 ? hVar.f11026c : null;
                    } else {
                        c0Var8.getClass();
                        a0VarJ2 = c0Var8.j(i7);
                    }
                    if (a0VarJ2 == null) {
                        int i8 = a0.f10942f;
                        strW = com.facebook.appevents.f.w(hVar.f11025a.f11081c, i7);
                        break;
                    }
                    if (i6 != intArray.length - 1 && (a0VarJ2 instanceof c0)) {
                        while (true) {
                            c0Var3 = (c0) a0VarJ2;
                            c0Var3.getClass();
                            com.google.android.gms.cloudmessaging.l lVar3 = c0Var3.f10950g;
                            if (!(c0Var3.j(lVar3.b) instanceof c0)) {
                                break;
                            } else {
                                a0VarJ2 = c0Var3.j(lVar3.b);
                            }
                        }
                        c0Var8 = c0Var3;
                    }
                    i6++;
                }
                if (strW == null) {
                    bundleG.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                    int length3 = intArray.length;
                    Bundle[] bundleArr2 = new Bundle[length3];
                    for (int i9 = 0; i9 < length3; i9++) {
                        p0.c();
                        Bundle bundleG2 = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        bundleG2.putAll(bundleG);
                        if (parcelableArrayList != null && (bundle2 = (Bundle) parcelableArrayList.get(i9)) != null) {
                            bundleG2.putAll(bundle2);
                        }
                        bundleArr2[i9] = bundleG2;
                    }
                    int flags = intent.getFlags();
                    int i10 = 268435456 & flags;
                    if (i10 != 0 && (flags & MessageValidator.MAX_MESSAGE_LEN) == 0) {
                        intent.addFlags(MessageValidator.MAX_MESSAGE_LEN);
                        j1 j1VarD = j1.d(qVar.f11080a);
                        j1VarD.a(intent);
                        j1VarD.f();
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                        return;
                    }
                    if (i10 != 0 ? z : false) {
                        if (!hVar.f11029f.isEmpty()) {
                            c0 c0Var10 = hVar.f11026c;
                            c0Var10.getClass();
                            hVar.n(c0Var10.b.f11041e, z, false);
                        }
                        int i11 = 0;
                        while (i11 < intArray.length) {
                            int i12 = intArray[i11];
                            int i13 = i11 + 1;
                            Bundle bundle5 = bundleArr2[i11];
                            a0 a0VarD2 = hVar.d(i12, null);
                            if (a0VarD2 == null) {
                                int i14 = a0.f10942f;
                                d2.l(w.v("Deep Linking failed: destination ", com.facebook.appevents.f.w(aVar2, i12), " cannot be found from the current destination "), hVar.g());
                                return;
                            } else {
                                hVar.l(a0VarD2, bundle5, in.swiggy.android.notificationkit.processors.b.z(new androidx.activity.compose.i(29, a0VarD2, qVar)));
                                i11 = i13;
                            }
                        }
                        qVar.f11083e = true;
                        return;
                    }
                    c0 c0Var11 = hVar.f11026c;
                    int length4 = intArray.length;
                    int i15 = 0;
                    while (i15 < length4) {
                        int i16 = intArray[i15];
                        Bundle bundle6 = bundleArr2[i15];
                        if (i15 == 0) {
                            a0VarJ = hVar.f11026c;
                        } else {
                            c0Var11.getClass();
                            a0VarJ = c0Var11.j(i16);
                        }
                        if (a0VarJ == null) {
                            int i17 = a0.f10942f;
                            d2.i("Deep Linking failed: destination ", com.facebook.appevents.f.w(aVar2, i16), " cannot be found in graph ", c0Var11);
                            return;
                        }
                        if (i15 != intArray.length - 1) {
                            if (a0VarJ instanceof c0) {
                                while (true) {
                                    c0Var2 = (c0) a0VarJ;
                                    c0Var2.getClass();
                                    com.google.android.gms.cloudmessaging.l lVar4 = c0Var2.f10950g;
                                    if (!(c0Var2.j(lVar4.b) instanceof c0)) {
                                        break;
                                    } else {
                                        a0VarJ = c0Var2.j(lVar4.b);
                                    }
                                }
                                c0Var11 = c0Var2;
                            }
                            aVar = aVar2;
                        } else {
                            c0 c0Var12 = hVar.f11026c;
                            c0Var12.getClass();
                            i15 = i15;
                            aVar = aVar2;
                            intArray = intArray;
                            length4 = length4;
                            hVar = hVar;
                            qVar = qVar;
                            hVar.l(a0VarJ, bundle6, new h0(false, false, c0Var12.b.f11041e, true, false, 0, 0, -1, -1));
                        }
                        i15++;
                        intArray = intArray;
                        hVar = hVar;
                        aVar2 = aVar;
                        bundleArr2 = bundleArr2;
                        qVar = qVar;
                        length4 = length4;
                    }
                    qVar.f11083e = true;
                    return;
                }
                in.swiggy.android.nux.loginlimit.h.H("Could not find destination " + strW + " in the navigation graph, ignoring the deep link from " + intent);
            }
        }
        c0 c0Var13 = this.f11026c;
        c0Var13.getClass();
        l(c0Var13, bundle, null);
    }

    public final void t(l lVar) {
        lVar.getClass();
        l lVar2 = (l) this.f11032i.remove(lVar);
        if (lVar2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f11033j;
        a aVar = (a) linkedHashMap.get(lVar2);
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.f10999a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            o oVar = (o) this.s.get(this.r.b(lVar2.b.f10943a));
            if (oVar != null) {
                oVar.c(lVar2);
            }
            linkedHashMap.remove(lVar2);
        }
    }

    public final void u() {
        a aVar;
        e0 e0Var;
        Set set;
        ArrayList<l> arrayListG0 = CollectionsKt.G0(this.f11029f);
        if (arrayListG0.isEmpty()) {
            return;
        }
        ArrayList arrayListL = kotlin.collections.a0.l(((l) CollectionsKt.c0(arrayListG0)).b);
        ArrayList arrayList = new ArrayList();
        if (CollectionsKt.c0(arrayListL) instanceof androidx.navigation.e) {
            Iterator it = CollectionsKt.n0(arrayListG0).iterator();
            while (it.hasNext()) {
                a0 a0Var = ((l) it.next()).b;
                arrayList.add(a0Var);
                if (!(a0Var instanceof androidx.navigation.e) && !(a0Var instanceof c0)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (l lVar : CollectionsKt.n0(arrayListG0)) {
            Lifecycle.State state = lVar.f11055h.f11011l;
            a0 a0Var2 = lVar.b;
            a0 a0Var3 = (a0) CollectionsKt.firstOrNull(arrayListL);
            if (a0Var3 != null && a0Var3.b.f11041e == a0Var2.b.f11041e) {
                Lifecycle.State state2 = Lifecycle.State.RESUMED;
                if (state != state2) {
                    o oVar = (o) this.s.get(this.r.b(lVar.b.f10943a));
                    if (Intrinsics.e((oVar == null || (e0Var = oVar.f11063f) == null || (set = (Set) e0Var.f87960a.getValue()) == null) ? null : Boolean.valueOf(set.contains(lVar)), Boolean.TRUE) || ((aVar = (a) this.f11033j.get(lVar)) != null && aVar.f10999a.get() == 0)) {
                        map.put(lVar, Lifecycle.State.STARTED);
                    } else {
                        map.put(lVar, state2);
                    }
                }
                a0 a0Var4 = (a0) CollectionsKt.firstOrNull(arrayList);
                if (a0Var4 != null && a0Var4.b.f11041e == a0Var2.b.f11041e) {
                    f0.B(arrayList);
                }
                f0.B(arrayListL);
                c0 c0Var = a0Var2.f10944c;
                if (c0Var != null) {
                    arrayListL.add(c0Var);
                }
            } else if (arrayList.isEmpty() || a0Var2.b.f11041e != ((a0) CollectionsKt.U(arrayList)).b.f11041e) {
                lVar.a(Lifecycle.State.CREATED);
            } else {
                a0 a0Var5 = (a0) f0.B(arrayList);
                if (state == Lifecycle.State.RESUMED) {
                    lVar.a(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state3 = Lifecycle.State.STARTED;
                    if (state != state3) {
                        map.put(lVar, state3);
                    }
                }
                c0 c0Var2 = a0Var5.f10944c;
                if (c0Var2 != null && !arrayList.contains(c0Var2)) {
                    arrayList.add(c0Var2);
                }
            }
        }
        for (l lVar2 : arrayListG0) {
            Lifecycle.State state4 = (Lifecycle.State) map.get(lVar2);
            if (state4 != null) {
                lVar2.getClass();
                c cVar = lVar2.f11055h;
                cVar.getClass();
                cVar.f11011l = state4;
                cVar.b();
            } else {
                lVar2.f11055h.b();
            }
        }
    }
}
