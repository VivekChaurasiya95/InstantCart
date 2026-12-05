package in.swiggy.android.compose.search.result;

import androidx.lifecycle.ViewModelKt;
import androidx.navigation.p0;
import com.phonepe.intent.sdk.bridges.PermissionsHandler;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.eh;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.core.z0;
import in.swiggy.android.dagger.ea;
import in.swiggy.android.dagger.w9;
import in.swiggy.android.dagger.x9;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.q1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends in.swiggy.android.mvvm.aarch.a {
    public final kotlinx.coroutines.flow.e0 A;
    public final kotlinx.coroutines.flow.e0 B;
    public final kotlinx.coroutines.flow.e0 C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.f f36930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.veg.b f36931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w9 f36932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ea f36933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.compose.search.cart.a f36934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SearchRoute f36935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y f36936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f36937k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36938l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36939m;
    public boolean n;
    public final q0 o;
    public final kotlinx.coroutines.flow.e0 p;
    public final kotlinx.coroutines.channels.b q;
    public final kotlinx.coroutines.flow.b r;
    public final kotlinx.coroutines.flow.d0 s;
    public final kotlinx.coroutines.flow.e0 t;
    public final kotlinx.coroutines.flow.e0 u;
    public final kotlinx.coroutines.flow.e0 v;
    public final m w;
    public final kotlinx.coroutines.flow.e0 x;
    public final kotlinx.coroutines.flow.e0 y;
    public final kotlinx.coroutines.flow.e0 z;

    public n0(in.swiggy.android.commonapp.search.compose.result.n0 n0Var, d0 d0Var, in.swiggy.android.commonapp.search.compose.result.i0 i0Var, in.swiggy.android.commonapp.search.compose.result.d0 d0Var2, in.swiggy.android.commonapp.search.compose.result.q qVar, in.swiggy.android.commonapp.search.compose.result.q qVar2, in.swiggy.android.commonapp.search.compose.result.h0 h0Var, x9 x9Var, in.swiggy.android.commonapp.search.compose.result.filters.l lVar, in.swiggy.android.commonapp.search.compose.result.filters.k kVar, in.swiggy.android.commonapp.search.compose.result.overlays.a aVar, in.swiggy.android.commonapp.search.compose.result.overlays.o oVar, in.swiggy.android.commonapp.search.compose.result.overlays.f fVar, in.swiggy.android.commonapp.search.compose.result.veg.b bVar, in.swiggy.android.commonapp.search.compose.result.g gVar, in.swiggy.android.commonapp.search.compose.location.a aVar2, w9 w9Var, in.swiggy.android.commonapp.search.compose.analytics.c cVar, b2 b2Var, ea eaVar, in.swiggy.android.compose.search.cart.a aVar3) {
        n0Var.getClass();
        d0Var.getClass();
        i0Var.getClass();
        d0Var2.getClass();
        qVar.getClass();
        qVar2.getClass();
        h0Var.getClass();
        x9Var.getClass();
        lVar.getClass();
        kVar.getClass();
        aVar.getClass();
        oVar.getClass();
        fVar.getClass();
        bVar.getClass();
        gVar.getClass();
        aVar2.getClass();
        w9Var.getClass();
        cVar.getClass();
        b2Var.getClass();
        eaVar.getClass();
        aVar3.getClass();
        this.f36930d = fVar;
        this.f36931e = bVar;
        this.f36932f = w9Var;
        this.f36933g = eaVar;
        this.f36934h = aVar3;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new f1(new z0(null, null, false, false, 0L, 127), b1.f36082a, false, new in.swiggy.android.search.query.compose.q("", null, 30), false, null, false, null, null, 32752));
        this.o = q0VarA;
        this.p = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(-2, 6, null);
        this.q = bVarA;
        this.r = kotlinx.coroutines.flow.i.r(bVarA);
        this.s = b2Var.b;
        this.t = fVar.f31624i;
        this.u = aVar3.b;
        this.v = bVar.f31710j;
        m mVar = new m(ViewModelKt.getViewModelScope(this), q0VarA, n0Var, d0Var, i0Var, d0Var2, qVar, qVar2, h0Var, x9Var, lVar, kVar, aVar, oVar, fVar, bVar, gVar, new k0(this, 0), new in.swiggy.android.commonsui.ui.view.quickfilter.d(this, 10), new k0(this, 1), new in.swiggy.android.commonsui.ui.arch.c(this, cVar));
        this.w = mVar;
        this.x = mVar.Z;
        this.y = mVar.b0;
        this.z = mVar.e0;
        this.A = mVar.f0;
        this.B = mVar.g0;
        this.C = mVar.d0;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultViewModel$1(b2Var, this, null), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchResultViewModel$2(aVar2, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0155  */
    /* JADX WARN: Code duplicated, block: B:109:0x0161  */
    /* JADX WARN: Code duplicated, block: B:111:0x0165  */
    /* JADX WARN: Code duplicated, block: B:122:0x0186  */
    /* JADX WARN: Code duplicated, block: B:123:0x018e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0192  */
    /* JADX WARN: Code duplicated, block: B:133:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:0x0121  */
    /* JADX WARN: Code duplicated, block: B:86:0x0125  */
    /* JADX WARN: Code duplicated, block: B:88:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object R3(in.swiggy.android.commonapp.search.compose.result.veg.d dVar, in.swiggy.android.compose.search.navigation.e0 e0Var, ContinuationImpl continuationImpl) throws Exception {
        SearchResultViewModel$collectVegMode$1 searchResultViewModel$collectVegMode$1;
        boolean zIsTerminated;
        Throwable th;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        boolean zIsTerminated2;
        ExecutorService executorService;
        boolean zIsTerminated3;
        ExecutorService executorService2;
        boolean zIsTerminated4;
        if (continuationImpl instanceof SearchResultViewModel$collectVegMode$1) {
            searchResultViewModel$collectVegMode$1 = (SearchResultViewModel$collectVegMode$1) continuationImpl;
            int i2 = searchResultViewModel$collectVegMode$1.f36534d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchResultViewModel$collectVegMode$1.f36534d = i2 - Integer.MIN_VALUE;
            } else {
                searchResultViewModel$collectVegMode$1 = new SearchResultViewModel$collectVegMode$1(this, continuationImpl);
            }
        } else {
            searchResultViewModel$collectVegMode$1 = new SearchResultViewModel$collectVegMode$1(this, continuationImpl);
        }
        Object obj = searchResultViewModel$collectVegMode$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchResultViewModel$collectVegMode$1.f36534d;
        boolean z = false;
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            autoCloseable = searchResultViewModel$collectVegMode$1.f36532a;
            try {
                kotlin.l.b(obj);
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else {
                    if (autoCloseable instanceof ExecutorService) {
                        kotlinx.io.a.w();
                        return null;
                    }
                    executorService2 = (ExecutorService) autoCloseable;
                    if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated4 = executorService2.isTerminated())) {
                        executorService2.shutdown();
                        while (!zIsTerminated4) {
                            try {
                                zIsTerminated4 = executorService2.awaitTermination(1L, timeUnit);
                            } catch (InterruptedException unused) {
                                if (!z) {
                                    executorService2.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                return Unit.f87273a;
            } catch (Throwable th2) {
                th = th2;
                if (!(autoCloseable instanceof AutoCloseable)) {
                    autoCloseable.close();
                } else {
                    if (autoCloseable instanceof ExecutorService) {
                        kotlinx.io.a.w();
                        return null;
                    }
                    executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated3 = executorService.isTerminated())) {
                        executorService.shutdown();
                        while (!zIsTerminated3) {
                            try {
                                zIsTerminated3 = executorService.awaitTermination(1L, timeUnit);
                            } catch (InterruptedException unused2) {
                                if (!z) {
                                    executorService.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                throw th;
            }
        }
        kotlin.l.b(obj);
        if (this.n) {
            return Unit.f87273a;
        }
        in.swiggy.android.commonapp.search.compose.result.r rVar = new in.swiggy.android.commonapp.search.compose.result.r(15, this, e0Var);
        k0 k0Var = new k0(this, 3);
        in.swiggy.android.commonapp.search.compose.result.veg.b bVar = this.f36931e;
        bVar.getClass();
        dVar.getClass();
        if (bVar.b) {
            defpackage.e.f("Check failed.");
            return null;
        }
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = bVar.f31703c;
        if (eVar != null && (autoCloseable2 = (in.swiggy.android.commonapp.search.compose.result.veg.c) eVar.f29600e) != null) {
            if (autoCloseable2 instanceof AutoCloseable) {
                autoCloseable2.close();
            } else {
                if (!(autoCloseable2 instanceof ExecutorService)) {
                    kotlinx.io.a.w();
                    return null;
                }
                ExecutorService executorService3 = (ExecutorService) autoCloseable2;
                if (executorService3 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService3.isTerminated())) {
                    executorService3.shutdown();
                    boolean z2 = false;
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = executorService3.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused3) {
                            if (!z2) {
                                executorService3.shutdownNow();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = new in.swiggy.android.accounts.fragmentservices.impl.e(dVar, rVar, k0Var);
        bVar.f31703c = eVar2;
        p0 p0Var = new p0(14, bVar, eVar2);
        dVar.f31716d = false;
        in.swiggy.android.commonapp.search.compose.result.veg.c cVar = dVar.f31717e;
        if (cVar != null) {
            cVar.close();
        }
        in.swiggy.android.commonapp.search.compose.result.veg.c cVar2 = new in.swiggy.android.commonapp.search.compose.result.veg.c(dVar, p0Var);
        dVar.f31717e = cVar2;
        if (dVar.a()) {
            cVar2.a();
        }
        if (!bVar.b && bVar.f31703c == eVar2) {
            eVar2.f29600e = cVar2;
        } else if (cVar2 instanceof AutoCloseable) {
            cVar2.close();
        } else {
            if (!(cVar2 instanceof ExecutorService)) {
                kotlinx.io.a.w();
                return null;
            }
            ExecutorService executorService4 = (ExecutorService) cVar2;
            if (executorService4 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService4.isTerminated())) {
                executorService4.shutdown();
                boolean z3 = false;
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService4.awaitTermination(1L, timeUnit);
                    } catch (InterruptedException unused4) {
                        if (!z3) {
                            executorService4.shutdownNow();
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        in.swiggy.android.commonapp.search.compose.result.h hVar = new in.swiggy.android.commonapp.search.compose.result.h(2, eVar2, bVar);
        try {
            searchResultViewModel$collectVegMode$1.f36532a = hVar;
            searchResultViewModel$collectVegMode$1.f36534d = 1;
            if (bVar.a(searchResultViewModel$collectVegMode$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable = hVar;
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (autoCloseable instanceof ExecutorService) {
                    kotlinx.io.a.w();
                    return null;
                }
                executorService2 = (ExecutorService) autoCloseable;
                if (executorService2 != ForkJoinPool.commonPool()) {
                    executorService2.shutdown();
                    while (!zIsTerminated4) {
                        zIsTerminated4 = executorService2.awaitTermination(1L, timeUnit);
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            return Unit.f87273a;
        } catch (Throwable th3) {
            th = th3;
            autoCloseable = hVar;
            if (!(autoCloseable instanceof AutoCloseable)) {
                autoCloseable.close();
            } else {
                if (autoCloseable instanceof ExecutorService) {
                    kotlinx.io.a.w();
                    return null;
                }
                executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool()) {
                    executorService.shutdown();
                    while (!zIsTerminated3) {
                        zIsTerminated3 = executorService.awaitTermination(1L, timeUnit);
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            throw th;
        }
    }

    public final boolean S3(e eVar) {
        y yVar;
        eVar.getClass();
        if (this.n) {
            return false;
        }
        y yVar2 = this.f36936j;
        if (!Intrinsics.e(yVar2 != null ? yVar2.f37212a : null, eVar.b()) || (yVar = this.f36936j) == null || yVar.b != eVar.a()) {
            return false;
        }
        if (!(eVar instanceof b)) {
            return true;
        }
        f0 f0Var = ((f1) this.o.getValue()).f36101g;
        b bVar = (b) eVar;
        return (f0Var != null ? f0Var.f36592c : null) == bVar.f36557c && this.f36938l == bVar.f36558d;
    }

    public final boolean T3() {
        if (this.n || !this.f36939m) {
            return false;
        }
        q0 q0Var = this.o;
        return Intrinsics.e(((f1) q0Var.getValue()).b, c1.f36085a) && ((f1) q0Var.getValue()).f36101g != null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    public final void U3(SearchRoute searchRoute, in.swiggy.android.compose.search.core.p0 p0Var, y yVar) throws Throwable {
        y yVar2;
        y yVarA;
        y yVar3;
        SearchRoute searchRoute2;
        SearchRoute searchRouteA = searchRoute;
        searchRouteA.getClass();
        String str = searchRouteA.f34590g;
        p0Var.getClass();
        String str2 = p0Var.f36132h;
        if (this.n) {
            return;
        }
        String str3 = p0Var.f36134j;
        e1 e1Var = p0Var.b;
        if (Intrinsics.e(str, str2)) {
            if (yVar == null || Intrinsics.e(yVar.f37212a, str2)) {
                boolean zT3 = T3();
                q0 q0Var = this.o;
                f1 f1Var = (f1) q0Var.getValue();
                boolean zE = Intrinsics.e(this.f36937k, str3);
                this.f36937k = str3;
                z0 z0Var = f1Var.f36096a;
                e1 e1Var2 = f1Var.b;
                f0 f0Var = f1Var.f36101g;
                boolean zE2 = Intrinsics.e(z0Var.f36156a, p0Var.f36126a.f36156a);
                m mVar = this.w;
                if (zE2) {
                    SearchRoute searchRoute3 = this.f36935i;
                    if (!Intrinsics.e(searchRoute3 != null ? searchRoute3.f34590g : null, str)) {
                        this.f36938l++;
                        mVar.g();
                    }
                } else {
                    this.f36938l++;
                    mVar.g();
                }
                if (zE != 0 && searchRouteA.f34593j && (searchRoute2 = this.f36935i) != null) {
                    searchRouteA = SearchRoute.a(searchRoute2, null, searchRouteA.f34590g, null, null, 16319);
                }
                this.f36935i = searchRouteA;
                boolean z = yVar != null && ((yVar3 = this.f36936j) == null || yVar3.b != yVar.b);
                if (z) {
                    yVarA = yVar;
                } else {
                    yVarA = ((zE || yVar != null) && (yVar2 = this.f36936j) != null) ? y.a(yVar2, str2) : null;
                }
                this.f36936j = yVarA;
                boolean z2 = z;
                f1 f1VarA = f1.a(f1Var, p0Var.f36126a, p0Var.b, p0Var.f36127c, p0Var.f36128d, null, (yVarA == null || z2) ? null : f0Var, p0Var.f36132h, p0Var.f36133i, p0Var.f36134j, 0L, null, null, false, 30896);
                q0Var.getClass();
                q0Var.l(null, f1VarA);
                y yVar4 = this.f36936j;
                c1 c1Var = c1.f36085a;
                if (yVar4 == null) {
                    if (f0Var != null) {
                        m.d(this.w, false, false, false, false, 31);
                    }
                } else if (z2 && yVar != null) {
                    m.d(this.w, false, false, false, false, 31);
                    mVar.h();
                    b0 b0VarA = b0.a(yVar.f37214d, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, Integer.MAX_VALUE);
                    f1 f1VarA2 = f1.a((f1) q0Var.getValue(), null, null, false, null, null, new f0(yVar.b, yVar.f37213c, b0VarA), null, null, null, 0L, null, null, false, 32703);
                    q0Var.getClass();
                    q0Var.l(null, f1VarA2);
                    mVar.X(b0VarA);
                } else if (!Intrinsics.e(e1Var2, c1Var) && Intrinsics.e(e1Var, c1Var)) {
                    q0 q0Var2 = mVar.b;
                    h hVar = mVar.T;
                    if (hVar != null) {
                        c0 c0Var = hVar.b;
                        if (mVar.q(hVar)) {
                            in.swiggy.android.compose.search.result.filters.i0 i0Var = c0Var.f36578f;
                            in.swiggy.android.compose.search.result.filters.i0 i0Var2 = c0Var.f36579g;
                            if (i0Var != null) {
                                i0Var.c();
                            }
                            if (i0Var2 != null) {
                                i0Var2.c();
                            }
                            if (i0Var2 != null) {
                                androidx.compose.foundation.lazy.staggeredgrid.t tVar = hVar.f36871d;
                                String str4 = tVar != null ? (String) tVar.f4239h : null;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                mVar.O = str4;
                            }
                            f0 f0Var2 = ((f1) q0Var2.getValue()).f36101g;
                            String str5 = f0Var2 != null ? f0Var2.f36597h : null;
                            if (str5 == null) {
                                str5 = "";
                            }
                            mVar.P(i0Var2, str5);
                            f0 f0Var3 = ((f1) q0Var2.getValue()).f36101g;
                            String str6 = f0Var3 != null ? f0Var3.f36597h : null;
                            mVar.O(hVar, str6 != null ? str6 : "");
                            mVar.E(hVar, false);
                        }
                    }
                }
                if (!Intrinsics.e(e1Var2, e1Var)) {
                    this.f36931e.k(e1Var);
                }
                boolean zE3 = Intrinsics.e(e1Var, c1Var);
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = this.f36930d;
                if (!fVar.f31621f) {
                    if (!zE3) {
                        fVar.a(false);
                    }
                    in.swiggy.android.searchresults.categories.b bVar = fVar.n;
                    bVar.j(zE3 ? bVar.n : null);
                }
                X3();
                if (zT3 || !T3()) {
                    return;
                }
                W3();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x011b  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    public final void V3(q1 q1Var) throws Throwable {
        Object next;
        Map mapC;
        eh ehVar;
        List list;
        q1Var.getClass();
        if (T3()) {
            m mVar = this.w;
            in.swiggy.android.commonapp.search.compose.result.filters.k kVar = mVar.f36926l;
            q0 q0Var = mVar.b;
            f1 f1Var = (f1) q0Var.getValue();
            f0 f0Var = f1Var.f36101g;
            if (f0Var == null) {
                return;
            }
            String str = f0Var.f36597h;
            b0 b0Var = f0Var.f36592c;
            if (Intrinsics.e(f1Var.b, c1.f36085a)) {
                Iterator it = ((Iterable) mVar.Y.getValue()).iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Object value = ((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue();
                    in.swiggy.android.widget.primary.filters.compose.kit.l lVar = value instanceof in.swiggy.android.widget.primary.filters.compose.kit.l ? (in.swiggy.android.widget.primary.filters.compose.kit.l) value : null;
                    if (lVar != null && (list = lVar.f76394h) != null) {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.e(((in.swiggy.android.widget.primary.filters.compose.kit.b) it2.next()).f76356a, q1Var.f69948f)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                }
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) next;
                if (h0Var == null) {
                    return;
                }
                Object value2 = h0Var.f69889a.getValue();
                in.swiggy.android.widget.primary.filters.compose.kit.l lVar2 = value2 instanceof in.swiggy.android.widget.primary.filters.compose.kit.l ? (in.swiggy.android.widget.primary.filters.compose.kit.l) value2 : null;
                if (lVar2 == null) {
                    return;
                }
                mVar.G = h0Var;
                List list3 = lVar2.f76394h;
                ArrayList<in.swiggy.android.widget.primary.filters.compose.kit.b> arrayList = new ArrayList();
                for (Object obj : list3) {
                    if (((in.swiggy.android.widget.primary.filters.compose.kit.b) obj).f76361g) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                for (in.swiggy.android.widget.primary.filters.compose.kit.b bVar : arrayList) {
                    arrayList2.add(new eh(bVar.f76356a, bVar.b, bVar.f76358d));
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                Map mapB = arrayList2 != null ? o0.b(new Pair("QUERY_SUBSTITUTIONS", arrayList2)) : null;
                i iVar = mVar.F;
                if (iVar == null) {
                    mapC = b0Var.D;
                    if (mapC == null) {
                        mapC = kotlin.collections.p0.c();
                    }
                } else {
                    if (iVar.f36886a != b0Var) {
                        iVar = null;
                    }
                    if (iVar != null) {
                        mapC = iVar.b;
                    } else {
                        mapC = b0Var.D;
                        if (mapC == null) {
                            mapC = kotlin.collections.p0.c();
                        }
                    }
                }
                if (mapC.equals(mapB == null ? kotlin.collections.p0.c() : mapB)) {
                    return;
                }
                b0 b0VarA = mVar.f36919e.a(f0Var.b, b0Var);
                b0 b0VarA2 = b0VarA != null ? b0.a(b0VarA, f0Var.f36597h, null, false, null, null, null, null, null, kotlin.collections.p0.c(), kotlin.collections.p0.c(), null, kotlin.collections.p0.c(), false, null, null, null, mapB, false, 1602748413) : null;
                Map mapC2 = mapB;
                if (b0VarA2 != null && q0Var.getValue() == f1Var) {
                    f0 f0Var2 = f1Var.f36101g;
                    if ((f0Var2 != null ? f0Var2.f36592c : null) != b0Var) {
                        return;
                    }
                    List list4 = (List) mapC.get("QUERY_SUBSTITUTIONS");
                    mVar.F = new i(b0VarA2, mapC, (list4 == null || (ehVar = (eh) CollectionsKt.p0(list4)) == null) ? null : ehVar.f34886a, h0Var);
                    kVar.a(mapC2 == null ? kotlin.collections.p0.c() : mapC2);
                    h hVarL = mVar.l(str, mapC2);
                    if (hVarL != null) {
                        mVar.F = null;
                        if (mapC2 == null) {
                            mapC2 = kotlin.collections.p0.c();
                        }
                        kVar.a(mapC2);
                        f1 f1Var2 = (f1) q0Var.getValue();
                        f0 f0Var3 = f1Var2.f36101g;
                        if (f0Var3 == null) {
                            return;
                        }
                        q0Var.l(null, f1.a(f1Var2, null, null, false, null, null, f0.a(f0Var3, hVarL.f36869a, EmptyList.f87280a, null, true, null, null, 0, 0, false, null, null, 707), null, null, null, 0L, null, null, false, 32703));
                        kotlinx.coroutines.n.w(mVar.f36916a, null, null, new SearchResultDelegate$startCachedGuidedRefresh$1(mVar, hVarL, str, null), 3);
                        return;
                    }
                    in.swiggy.android.compose.search.result.filters.i0 i0Var = f0Var.f36601l;
                    if (i0Var != null) {
                        i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a((in.swiggy.android.compose.search.result.filters.h0) i0Var.f36747i.f87960a.getValue(), null, null, kotlin.collections.p0.c(), null, null, null, null, false, PermissionsHandler.JS_PERMISSIONS));
                    }
                    in.swiggy.android.compose.search.result.filters.i0 i0Var2 = f0Var.f36602m;
                    if (i0Var2 != null) {
                        i0Var2.d(in.swiggy.android.compose.search.result.filters.h0.a((in.swiggy.android.compose.search.result.filters.h0) i0Var2.f36747i.f87960a.getValue(), null, null, kotlin.collections.p0.c(), null, null, null, null, false, PermissionsHandler.JS_PERMISSIONS));
                    }
                    b0 b0Var2 = b0VarA2;
                    q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var, b0Var2, EmptyList.f87280a, null, true, null, null, 0, 0, false, null, null, 195), null, null, null, 0L, null, null, false, 32703));
                    m.d(mVar, false, false, false, false, 30);
                    mVar.X(b0Var2);
                }
            }
        }
    }

    public final void W3() {
        b0 b0Var;
        boolean zO;
        Object failure;
        f0 f0Var = ((f1) this.o.getValue()).f36101g;
        if (f0Var == null || (b0Var = f0Var.f36592c) == null) {
            return;
        }
        m mVar = this.w;
        b0 b0Var2 = mVar.z;
        if (b0Var2 == null) {
            zO = false;
        } else {
            mVar.z = null;
            zO = mVar.o(b0Var2);
        }
        if (zO) {
            y yVar = this.f36936j;
            if (yVar != null) {
                this.q.g(new b(yVar.f37212a, yVar.b, b0Var, this.f36938l));
                return;
            }
            return;
        }
        w9 w9Var = this.f36932f;
        try {
            kotlin.k kVar = Result.b;
            failure = w9Var.a();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        in.swiggy.android.compose.search.contract.n nVar = (in.swiggy.android.compose.search.contract.n) (failure instanceof Result.Failure ? null : failure);
        if (nVar != null) {
            mVar.z(nVar);
        }
    }

    public final void X3() {
        if (!T3()) {
            this.f36934h.f36021a.k(null);
        }
        this.w.B(T3());
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = this.f36930d;
        m mVar = this.w;
        kotlinx.coroutines.channels.b bVar = this.q;
        ea eaVar = this.f36933g;
        this.n = true;
        this.f36939m = false;
        q0 q0Var = this.o;
        f1 f1VarA = f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 32703);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        try {
            try {
                mVar.B(false);
                try {
                    mVar.K();
                    o6.x(eaVar);
                    try {
                        o6.x(fVar);
                    } finally {
                        bVar.f(null);
                        super.onCleared();
                    }
                } catch (Throwable th) {
                    o6.x(eaVar);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    mVar.K();
                    throw th2;
                } finally {
                    o6.x(eaVar);
                }
            }
        } catch (Throwable th3) {
            try {
                o6.x(fVar);
                throw th3;
            } finally {
                bVar.f(null);
                super.onCleared();
            }
        }
    }
}
