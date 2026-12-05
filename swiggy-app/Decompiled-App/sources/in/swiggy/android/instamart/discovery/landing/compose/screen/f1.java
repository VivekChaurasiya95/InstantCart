package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.widget.compose.kit.ItemFocusScrollBehavior;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 implements in.swiggy.android.widget.instamart.item.kit.pdp.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.pdp.a f53687a;
    public final IdentityHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f53688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IdentityHashMap f53689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f53690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f53692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.h0 f53693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f53694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j0 f53695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.flow.d0 f53696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j0 f53697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.flow.d0 f53698m;

    public f1(in.swiggy.android.widget.instamart.item.kit.pdp.a aVar) {
        aVar.getClass();
        this.f53687a = aVar;
        this.b = new IdentityHashMap();
        this.f53688c = new IdentityHashMap();
        this.f53689d = new IdentityHashMap();
        this.f53690e = EmptyList.f87280a;
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, bufferOverflow, 1);
        this.f53695j = j0VarB;
        this.f53696k = kotlinx.coroutines.flow.i.c(j0VarB);
        kotlinx.coroutines.flow.j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 1, bufferOverflow, 1);
        this.f53697l = j0VarB2;
        this.f53698m = kotlinx.coroutines.flow.i.c(j0VarB2);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final void a(int i2) {
        Iterable iterable;
        String strK;
        Object next;
        kotlinx.coroutines.flow.p0 p0Var;
        in.swiggy.android.widget.compose.kit.c2 c2Var;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) CollectionsKt.W(i2, this.f53690e);
        if (iMProductWithAnalytics == null) {
            return;
        }
        this.f53692g = i2;
        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) this.b.get(iMProductWithAnalytics);
        if (h0Var != null && h0Var != this.f53693h) {
            this.f53693h = h0Var;
            this.f53695j.a(h0Var);
        }
        in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) this.f53688c.get(iMProductWithAnalytics);
        if (h0Var2 == null) {
            return;
        }
        in.swiggy.android.widget.compose.kit.c2 c2Var2 = (in.swiggy.android.widget.compose.kit.c2) h0Var2.f69889a.getValue();
        if (c2Var2 instanceof in.swiggy.android.widget.grid.compose.i1) {
            iterable = ((in.swiggy.android.widget.grid.compose.i1) c2Var2).f71620d;
        } else if (c2Var2 instanceof in.swiggy.android.widget.stacked.widget.compose.kit.q) {
            Collection collectionValues = ((in.swiggy.android.widget.stacked.widget.compose.kit.q) c2Var2).f78500h.values();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                kotlin.collections.f0.u(((in.swiggy.android.widget.stacked.widget.compose.kit.d) it.next()).b, arrayList);
            }
            iterable = arrayList;
        } else {
            iterable = EmptyList.f87280a;
        }
        String uniqueItemId = iMProductWithAnalytics.getItem().getUniqueItemId();
        Iterator it2 = iterable.iterator();
        do {
            strK = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!kotlin.text.x.x(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue()).k(), uniqueItemId, false));
        in.swiggy.android.widget.compose.kit.h0 h0Var3 = (in.swiggy.android.widget.compose.kit.h0) next;
        if (h0Var3 != null && (p0Var = h0Var3.f69889a) != null && (c2Var = (in.swiggy.android.widget.compose.kit.c2) p0Var.getValue()) != null) {
            strK = c2Var.k();
        }
        String str = strK;
        if (str == null) {
            return;
        }
        long j2 = this.f53694i + 1;
        this.f53694i = j2;
        this.f53697l.a(new in.swiggy.android.widget.compose.kit.m0(j2, h0Var2.f69900m, str, ItemFocusScrollBehavior.Immediate));
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final void b() {
        in.swiggy.android.widget.instamart.item.kit.pdp.a aVar = this.f53687a;
        if (equals(aVar.f74444a)) {
            aVar.f74444a = null;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final int[] c() {
        in.swiggy.android.widget.compose.kit.s0 s0Var;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) CollectionsKt.W(this.f53692g, this.f53690e);
        return (iMProductWithAnalytics == null || (s0Var = (in.swiggy.android.widget.compose.kit.s0) this.f53689d.get(iMProductWithAnalytics)) == null) ? new int[0] : new int[]{(int) s0Var.f69958a, (int) s0Var.b, s0Var.f69959c, s0Var.f69960d};
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final void d(Integer num, Integer num2) {
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final int e() {
        return this.f53691f;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final in.swiggy.android.mvvm.base.a f() {
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.pdp.b
    public final List g() {
        return this.f53690e;
    }

    public final void h(in.swiggy.android.widget.compose.kit.h0 h0Var, List list) {
        h0Var.getClass();
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.b.put((IMProductWithAnalytics) it.next(), h0Var);
        }
    }
}
