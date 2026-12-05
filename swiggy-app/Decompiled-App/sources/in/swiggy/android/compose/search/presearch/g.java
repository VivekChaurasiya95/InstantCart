package in.swiggy.android.compose.search.presearch;

import androidx.work.impl.model.p;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.nh;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.t;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f36460a;
    public final in.swiggy.android.commonapp.search.compose.presearch.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.presearch.d f36461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.presearch.c f36462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f36463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f36464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e1 f36467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f36468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g1 f36469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36471m;
    public boolean n;
    public boolean o;
    public long p;
    public boolean q;
    public t r;
    public boolean s;
    public h0 t;
    public h0 u;
    public List v;
    public f w;
    public g1 x;
    public final q0 y;
    public final e0 z;

    public g(d0 d0Var, in.swiggy.android.commonapp.search.compose.presearch.e eVar, in.swiggy.android.commonapp.search.compose.presearch.d dVar, in.swiggy.android.commonapp.search.compose.presearch.c cVar, Function1 function1, Function0 function0) {
        d0Var.getClass();
        eVar.getClass();
        dVar.getClass();
        this.f36460a = d0Var;
        this.b = eVar;
        this.f36461c = dVar;
        this.f36462d = cVar;
        this.f36463e = function1;
        this.f36464f = function0;
        this.f36467i = b1.f36082a;
        this.r = new t();
        EmptyList emptyList = EmptyList.f87280a;
        this.v = emptyList;
        this.w = d.f36458a;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(emptyList);
        this.y = q0VarA;
        this.z = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static final void a(g gVar) {
        gVar.q = true;
        gVar.n();
        gVar.r.W(Unit.f87273a);
        gVar.p(gVar.f36468j);
    }

    public static final boolean b(g gVar, g1 g1Var, long j2) {
        return !gVar.s && gVar.f36468j == j2 && gVar.f36469k == g1Var;
    }

    public static final void c(g gVar, List list) {
        gVar.w = list.isEmpty() ? d.f36458a : new c(list);
        Iterator it = gVar.v.iterator();
        while (it.hasNext()) {
            m((h0) it.next());
        }
        gVar.v = list;
        h0 h0Var = gVar.u;
        if (h0Var != null) {
            m(h0Var);
        }
        gVar.u = null;
        gVar.k();
    }

    public static void m(h0 h0Var) {
        g0 g0Var = h0Var.w;
        try {
            k kVar = Result.b;
            g0Var.invoke();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public final void d() {
        if (this.f36471m && !this.n && !this.s && this.f36465g && Intrinsics.e(this.f36467i, b1.f36082a)) {
            this.n = true;
            this.f36464f.invoke();
        }
    }

    public final void e(h0 h0Var) {
        this.w = e.f36459a;
        if (!this.v.isEmpty()) {
            Iterator it = this.v.iterator();
            while (it.hasNext()) {
                m((h0) it.next());
            }
            this.v = EmptyList.f87280a;
        }
        h0 h0Var2 = this.u;
        this.u = h0Var;
        if (h0Var2 != null && h0Var2 != h0Var) {
            m(h0Var2);
        }
        k();
    }

    public final void f() {
        this.f36468j++;
        g1 g1Var = this.f36469k;
        if (g1Var != null) {
            g1Var.e(null);
        }
        this.f36469k = null;
        g1 g1Var2 = this.x;
        if (g1Var2 != null) {
            g1Var2.e(null);
        }
        this.x = null;
        this.f36470l = false;
        this.q = false;
        this.r = new t();
        this.f36471m = false;
        this.n = false;
        h0 h0Var = this.t;
        this.t = null;
        if (h0Var != null) {
            m(h0Var);
        }
        k();
    }

    public final boolean g() {
        return !this.s && this.f36466h && Intrinsics.e(this.f36467i, b1.f36082a);
    }

    public final void h() {
        if (this.s || !g() || this.f36462d == null) {
            return;
        }
        g1 g1Var = this.x;
        if (g1Var != null) {
            g1Var.e(null);
        }
        this.x = null;
        this.o = false;
        p(this.f36468j);
    }

    public final void i(e1 e1Var) {
        e1Var.getClass();
        if (this.s) {
            return;
        }
        this.f36467i = e1Var;
        k();
        o();
        d();
    }

    public final void j(SearchRoute searchRoute, e1 e1Var) {
        searchRoute.getClass();
        String str = searchRoute.b;
        e1Var.getClass();
        if (this.s) {
            return;
        }
        f();
        Set set = nh.f35316a;
        boolean z = false;
        boolean z2 = nh.a(str) && searchRoute.f34588e;
        this.f36465g = z2;
        if (!z2) {
            this.r.W(Unit.f87273a);
        }
        if (nh.a(str) && !searchRoute.f34594k) {
            z = true;
        }
        this.f36466h = z;
        this.f36467i = e1Var;
        this.f36463e.invoke(this.f36465g ? in.swiggy.android.compose.search.core.d.f36086a : in.swiggy.android.compose.search.core.e.f36089a);
        k();
        o();
    }

    public final void k() {
        Object objJ0;
        Iterable iterableK;
        if (!Intrinsics.e(this.f36467i, b1.f36082a) || this.s) {
            objJ0 = EmptyList.f87280a;
        } else {
            Collection collectionK = this.f36465g ? a0.k(this.t) : EmptyList.f87280a;
            if (this.f36466h) {
                f fVar = this.w;
                if (fVar instanceof d) {
                    iterableK = EmptyList.f87280a;
                } else if (fVar instanceof e) {
                    iterableK = a0.k(this.u);
                } else {
                    if (!(fVar instanceof c)) {
                        p.j();
                        return;
                    }
                    iterableK = ((c) fVar).f36457a;
                }
            } else {
                iterableK = EmptyList.f87280a;
            }
            objJ0 = CollectionsKt.j0(iterableK, collectionK);
        }
        this.y.k(objJ0);
    }

    public final void l() {
        if (this.s) {
            return;
        }
        this.s = true;
        f();
        h0 h0Var = this.t;
        this.t = null;
        if (h0Var != null) {
            m(h0Var);
        }
        k();
        this.w = d.f36458a;
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            m((h0) it.next());
        }
        this.v = EmptyList.f87280a;
        h0 h0Var2 = this.u;
        if (h0Var2 != null) {
            m(h0Var2);
        }
        this.u = null;
        k();
    }

    public final void n() {
        in.swiggy.android.commonapp.search.compose.presearch.c cVar;
        if (g()) {
            if ((!this.f36465g || this.q) && this.x != null && (this.w instanceof e) && this.u == null && (cVar = this.f36462d) != null) {
                e(cVar.b());
            }
        }
    }

    public final void o() {
        if ((!this.s && this.f36465g && Intrinsics.e(this.f36467i, b1.f36082a)) || g()) {
            p(this.f36468j);
            n();
            if (this.f36470l || !this.f36465g) {
                return;
            }
            this.f36470l = true;
            long j2 = this.f36468j;
            this.f36463e.invoke(in.swiggy.android.compose.search.core.d.f36086a);
            SearchPreSearchDelegate$startLocalRemoval$1 searchPreSearchDelegate$startLocalRemoval$1 = new SearchPreSearchDelegate$startLocalRemoval$1(this, j2, null);
            if (this.f36469k != null) {
                defpackage.e.f("Pre-search already has active work");
                return;
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            u1 u1VarW = n.w(this.f36460a, null, CoroutineStart.LAZY, new SearchPreSearchDelegate$launchOwned$2(searchPreSearchDelegate$startLocalRemoval$1, ref$ObjectRef, this, null), 1);
            ref$ObjectRef.f87429a = u1VarW;
            this.f36469k = u1VarW;
            u1VarW.start();
        }
    }

    public final void p(long j2) {
        in.swiggy.android.commonapp.search.compose.presearch.c cVar = this.f36462d;
        if (cVar != null && g() && this.x == null && !this.o) {
            long j3 = this.p + 1;
            this.p = j3;
            e((!this.f36465g || this.q) ? cVar.b() : null);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            u1 u1VarW = n.w(this.f36460a, null, CoroutineStart.LAZY, new SearchPreSearchDelegate$startRemoteSections$1(cVar, this, j2, j3, ref$ObjectRef, null), 1);
            ref$ObjectRef.f87429a = u1VarW;
            this.x = u1VarW;
            u1VarW.start();
        }
    }
}
