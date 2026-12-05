package dev.chrisbanes.snapper;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.s;
import kotlin.sequences.u;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f27390a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f27391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f27392d;

    public b(d0 d0Var, Function2 function2) {
        d0Var.getClass();
        function2.getClass();
        this.f27390a = d0Var;
        this.b = function2;
        this.f27391c = t.p(0);
        this.f27392d = t.h(new Function0<c>() { // from class: dev.chrisbanes.snapper.LazyListSnapperLayoutInfo$currentItem$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                b bVar = this.b;
                u uVarL = s.l(CollectionsKt.L(bVar.f27390a.i().f4270k), LazyListSnapperLayoutInfo$visibleItems$1.b);
                Iterator it = uVarL.f87531a.iterator();
                Object obj = null;
                while (it.hasNext()) {
                    Object objInvoke = uVarL.b.invoke(it.next());
                    c cVar = (c) objInvoke;
                    if (cVar.f27393a.o <= ((Number) bVar.b.invoke(bVar, cVar)).intValue()) {
                        obj = objInvoke;
                    }
                }
                return (c) obj;
            }
        });
    }

    public final boolean a() {
        d0 d0Var = this.f27390a;
        v vVar = (v) CollectionsKt.d0(d0Var.i().f4270k);
        if (vVar == null) {
            return false;
        }
        return vVar.f4273a < d0Var.i().n - 1 || vVar.o + vVar.p > e();
    }

    public final int b(int i2) {
        Object objInvoke;
        int iB;
        int iIntValue;
        u uVarL = s.l(CollectionsKt.L(this.f27390a.i().f4270k), LazyListSnapperLayoutInfo$visibleItems$1.b);
        Iterator it = uVarL.f87531a.iterator();
        do {
            if (!it.hasNext()) {
                objInvoke = null;
                break;
            }
            objInvoke = uVarL.b.invoke(it.next());
        } while (((c) objInvoke).f27393a.f4273a != i2);
        c cVar = (c) objInvoke;
        Function2 function2 = this.b;
        if (cVar != null) {
            iB = cVar.f27393a.o;
            iIntValue = ((Number) function2.invoke(this, cVar)).intValue();
        } else {
            c cVarD = d();
            if (cVarD == null) {
                return 0;
            }
            v vVar = cVarD.f27393a;
            iB = kotlin.math.c.b(c() * (i2 - vVar.f4273a)) + vVar.o;
            iIntValue = ((Number) function2.invoke(this, cVarD)).intValue();
        }
        return iB - iIntValue;
    }

    public final float c() {
        Object next;
        d0 d0Var = this.f27390a;
        androidx.compose.foundation.lazy.u uVarI = d0Var.i();
        List list = uVarI.f4270k;
        List list2 = uVarI.f4270k;
        if (list.isEmpty()) {
            return -1.0f;
        }
        Iterator it = list2.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i2 = ((v) next).o;
                do {
                    Object next3 = it.next();
                    int i3 = ((v) next3).o;
                    if (i2 > i3) {
                        next = next3;
                        i2 = i3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        v vVar = (v) next;
        if (vVar == null) {
            return -1.0f;
        }
        Iterator it2 = list2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                v vVar2 = (v) next2;
                int i4 = vVar2.o + vVar2.p;
                do {
                    Object next4 = it2.next();
                    v vVar3 = (v) next4;
                    int i5 = vVar3.o + vVar3.p;
                    if (i4 < i5) {
                        next2 = next4;
                        i4 = i5;
                    }
                } while (it2.hasNext());
            }
        }
        v vVar4 = (v) next2;
        if (vVar4 == null) {
            return -1.0f;
        }
        int iMax = Math.max(vVar.o + vVar.p, vVar4.o + vVar4.p) - Math.min(vVar.o, vVar4.o);
        if (iMax == 0) {
            return -1.0f;
        }
        List list3 = d0Var.i().f4270k;
        int i6 = 0;
        if (list3.size() >= 2) {
            v vVar5 = (v) list3.get(0);
            i6 = ((v) list3.get(1)).o - (vVar5.p + vVar5.o);
        }
        return (iMax + i6) / list2.size();
    }

    public final c d() {
        return (c) this.f27392d.getValue();
    }

    public final int e() {
        return this.f27390a.i().f4272m - ((Number) ((w2) this.f27391c).getValue()).intValue();
    }
}
