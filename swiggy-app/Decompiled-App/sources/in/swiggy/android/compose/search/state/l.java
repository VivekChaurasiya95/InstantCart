package in.swiggy.android.compose.search.state;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonapp.search.compose.result.h0;
import in.swiggy.android.commonapp.search.compose.result.i0;
import in.swiggy.android.commonapp.search.compose.result.k0;
import in.swiggy.android.commonapp.search.compose.result.m0;
import in.swiggy.android.commonapp.search.compose.result.n0;
import in.swiggy.android.commonapp.search.compose.result.overlays.n;
import in.swiggy.android.commonapp.search.compose.result.overlays.o;
import in.swiggy.android.commonapp.search.compose.result.r;
import in.swiggy.android.commonapp.search.compose.suggestion.f0;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.nh;
import in.swiggy.android.compose.search.contract.SearchAnalyticsScreen;
import in.swiggy.android.compose.search.contract.SearchBackSource;
import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.compose.search.core.a0;
import in.swiggy.android.compose.search.core.a1;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c0;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.core.j0;
import in.swiggy.android.compose.search.core.l0;
import in.swiggy.android.compose.search.core.o0;
import in.swiggy.android.compose.search.core.p;
import in.swiggy.android.compose.search.core.r0;
import in.swiggy.android.compose.search.core.s;
import in.swiggy.android.compose.search.core.s0;
import in.swiggy.android.compose.search.core.t0;
import in.swiggy.android.compose.search.core.v;
import in.swiggy.android.compose.search.core.w;
import in.swiggy.android.compose.search.core.w0;
import in.swiggy.android.compose.search.core.x0;
import in.swiggy.android.compose.search.core.y;
import in.swiggy.android.compose.search.core.z0;
import in.swiggy.android.compose.search.navigation.t;
import in.swiggy.android.compose.search.navigation.x;
import in.swiggy.android.compose.search.result.SearchStackBehaviour;
import in.swiggy.android.compose.search.result.b0;
import in.swiggy.android.compose.search.result.g0;
import in.swiggy.android.compose.search.suggestion.SearchSuggestionRequestOrigin;
import in.swiggy.android.compose.search.suggestion.u;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.dagger.t9;
import in.swiggy.android.dagger.u9;
import in.swiggy.android.dagger.v9;
import in.swiggy.android.dagger.w9;
import in.swiggy.android.dagger.x9;
import in.swiggy.android.search.query.compose.q;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends in.swiggy.android.mvvm.aarch.a {
    public boolean A;
    public final e0 A0;
    public final d0 A1;
    public long B;
    public boolean C;
    public final e0 C0;
    public final in.swiggy.android.compose.search.presearch.g C1;
    public boolean D;
    public final String E;
    public q F;
    public u1 G;
    public final q0 H;
    public final e0 I;
    public final q0 J;
    public final e0 K;
    public final q0 L;
    public final e0 M;
    public b0 N;
    public boolean O;
    public final e0 P;
    public final e0 Q;
    public final e0 R;
    public g1 S;
    public u1 T;
    public final e0 T1;
    public u1 U;
    public final u U1;
    public SearchRoute V;
    public final e0 V1;
    public final in.swiggy.android.compose.search.suggestion.d0 W;
    public final e0 X;
    public m Y;
    public final q0 Z;
    public final e0 c0;
    public final e0 c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.presearch.e f37516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.presearch.d f37517e;
    public final e0 e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.presearch.c f37518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.location.a f37519g;
    public final e0 g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.entry.a f37520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.analytics.c f37521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f37522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.d0 f37523k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f37524l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.k f37525m;
    public final in.swiggy.android.commonapp.search.compose.result.overlays.f n;
    public final in.swiggy.android.commonapp.search.compose.result.actions.b o;
    public final in.swiggy.android.commonapp.search.compose.result.veg.b p;
    public final in.swiggy.android.compose.search.result.m p0;
    public final e0 p1;
    public final in.swiggy.android.commonapp.search.compose.result.g q;
    public final v9 r;
    public final SearchStackBehaviour s;
    public SearchRoute t;
    public boolean u;
    public long v;
    public long w;
    public boolean x;
    public final kotlinx.coroutines.channels.b x1;
    public boolean y;
    public final kotlinx.coroutines.flow.b y1;
    public boolean z;

    /* JADX WARN: Type inference failed for: r10v10, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public l(SearchRoute searchRoute, in.swiggy.android.commonapp.search.compose.presearch.e eVar, in.swiggy.android.commonapp.search.compose.presearch.d dVar, in.swiggy.android.commonapp.search.compose.presearch.c cVar, in.swiggy.android.commonapp.search.compose.location.a aVar, in.swiggy.android.commonapp.search.compose.entry.a aVar2, in.swiggy.android.commonapp.search.compose.analytics.c cVar2, in.swiggy.android.commonapp.search.compose.suggestion.e0 e0Var, f0 f0Var, in.swiggy.android.commonapp.search.compose.suggestion.g gVar, w9 w9Var, in.swiggy.android.commonapp.search.compose.suggestion.f fVar, in.swiggy.android.commonapp.search.compose.suggestion.d dVar2, u9 u9Var, t9 t9Var, i0 i0Var, n0 n0Var, in.swiggy.android.compose.search.result.d0 d0Var, in.swiggy.android.commonapp.search.compose.result.d0 d0Var2, in.swiggy.android.commonapp.search.compose.result.q qVar, in.swiggy.android.commonapp.search.compose.result.q qVar2, h0 h0Var, x9 x9Var, in.swiggy.android.commonapp.search.compose.result.filters.l lVar, in.swiggy.android.commonapp.search.compose.result.filters.k kVar, in.swiggy.android.commonapp.search.compose.result.overlays.a aVar3, n nVar, o oVar, in.swiggy.android.commonapp.search.compose.result.overlays.k kVar2, in.swiggy.android.commonapp.search.compose.result.overlays.f fVar2, in.swiggy.android.commonapp.search.compose.result.actions.b bVar, in.swiggy.android.commonapp.search.compose.result.veg.b bVar2, in.swiggy.android.commonapp.search.compose.result.g gVar2, in.swiggy.android.widget.compact.item.compose.factory.j jVar, v9 v9Var, b2 b2Var) throws Throwable {
        SearchStackBehaviour searchStackBehaviour;
        ?? r10;
        searchRoute.getClass();
        eVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        e0Var.getClass();
        f0Var.getClass();
        gVar.getClass();
        w9Var.getClass();
        fVar.getClass();
        dVar2.getClass();
        u9Var.getClass();
        n0Var.getClass();
        d0Var.getClass();
        d0Var2.getClass();
        qVar.getClass();
        qVar2.getClass();
        h0Var.getClass();
        lVar.getClass();
        kVar.getClass();
        aVar3.getClass();
        nVar.getClass();
        oVar.getClass();
        kVar2.getClass();
        fVar2.getClass();
        bVar2.getClass();
        gVar2.getClass();
        b2Var.getClass();
        this.f37516d = eVar;
        this.f37517e = dVar;
        this.f37518f = cVar;
        this.f37519g = aVar;
        this.f37520h = aVar2;
        this.f37521i = cVar2;
        this.f37522j = i0Var;
        this.f37523k = d0Var2;
        this.f37524l = oVar;
        this.f37525m = kVar2;
        this.n = fVar2;
        this.o = bVar;
        this.p = bVar2;
        this.q = gVar2;
        this.r = v9Var;
        try {
            int i2 = m0.f31593a[in.swiggy.android.widget.list.expandable.cta.di.a.E((IFeatureFlags) jVar.b, (SearchEntryPoint) jVar.f69688c).ordinal()];
            if (i2 == 1) {
                searchStackBehaviour = SearchStackBehaviour.Default;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                searchStackBehaviour = SearchStackBehaviour.Requery;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            searchStackBehaviour = SearchStackBehaviour.Default;
        }
        this.s = searchStackBehaviour;
        this.t = searchRoute;
        boolean z = searchRoute.n;
        SearchResultDeeplinkData searchResultDeeplinkData = searchRoute.f34589f;
        this.u = (z || StringsKt.T(searchRoute.f34585a) || searchResultDeeplinkData == null) ? false : true;
        in.swiggy.android.searchutils.a aVar4 = SearchEntryPoint.Companion;
        String str = searchRoute.b;
        aVar4.getClass();
        this.E = in.swiggy.android.searchutils.a.a(str).name();
        String strJ4 = (searchResultDeeplinkData == null || (strJ4 = searchResultDeeplinkData.f34571a) == null) ? j4() : strJ4;
        this.F = this.f37520h.b();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.compose.search.result.overlays.f0(nVar.b.getString(in.swiggy.android.commonapp.m.feedback_toast), in.swiggy.android.apputils.u.green_tick_circular, false));
        this.H = q0VarA;
        this.I = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(null);
        this.J = q0VarA2;
        this.K = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.L = q0VarA3;
        this.M = kotlinx.coroutines.flow.i.d(q0VarA3);
        this.P = this.f37525m.p;
        this.Q = this.n.f31624i;
        this.R = this.o.f31450k;
        this.W = new in.swiggy.android.compose.search.suggestion.d0(e0Var, f0Var, w9Var);
        this.X = this.p.f31710j;
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(in.swiggy.android.foodcartcommons.services.c.k0(searchRoute, strJ4, this.v, this.F, nh.b(searchRoute) && searchRoute.f34588e && !searchRoute.f34594k, null, false));
        this.Z = q0VarA4;
        this.c0 = kotlinx.coroutines.flow.i.d(q0VarA4);
        in.swiggy.android.compose.search.result.m mVar = new in.swiggy.android.compose.search.result.m(ViewModelKt.getViewModelScope(this), q0VarA4, n0Var, d0Var, this.f37522j, this.f37523k, qVar, qVar2, h0Var, x9Var, lVar, kVar, aVar3, this.f37524l, this.n, this.p, this.q, new j(this, 0), new SearchComposeViewModel$resultDelegate$2(2, this, l.class, "onResultRedirection", "onResultRedirection(Lin/swiggy/android/compose/search/result/SearchResultRequest;Lin/swiggy/android/compose/search/result/SearchResultRedirection;)V", 0), new j(this, 1), new SearchComposeViewModel$resultDelegate$4(1, this, l.class, "reportInteraction", "reportInteraction(Lin/swiggy/android/compose/search/contract/SearchInteractionEvent;)V", 0));
        this.p0 = mVar;
        this.A0 = mVar.Z;
        this.C0 = mVar.d0;
        this.c1 = mVar.e0;
        this.e1 = mVar.f0;
        this.g1 = mVar.g0;
        this.p1 = mVar.i0;
        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(-2, 6, null);
        this.x1 = bVarA;
        this.y1 = kotlinx.coroutines.flow.i.r(bVarA);
        this.A1 = b2Var.b;
        in.swiggy.android.compose.search.presearch.g gVar3 = new in.swiggy.android.compose.search.presearch.g(ViewModelKt.getViewModelScope(this), this.f37516d, this.f37517e, this.f37518f, new SearchComposeViewModel$preSearchDelegate$1(1, this, l.class, "updatePreSearchState", "updatePreSearchState(Lin/swiggy/android/compose/search/core/PreSearchState;)V", 0), new SearchComposeViewModel$preSearchDelegate$2(0, this, l.class, "announceSearchContent", "announceSearchContent()V", 0));
        this.C1 = gVar3;
        this.T1 = gVar3.z;
        u uVar = new u(ViewModelKt.getViewModelScope(this), e0Var, f0Var, gVar, w9Var, fVar, dVar2, u9Var, t9Var, this.f37521i, new j(this, 2), new SearchComposeViewModel$suggestionDelegate$1(1, this, l.class, "submitSuggestion", "submitSuggestion(Lin/swiggy/android/compose/search/core/SearchSubmitCommand;)V", 0), new SearchComposeViewModel$suggestionDelegate$2(1, this, l.class, "showSuggestions", "showSuggestions(Ljava/lang/String;)V", 0), new SearchComposeViewModel$suggestionDelegate$3(1, this, l.class, "onQueryDebounced", "onQueryDebounced(Ljava/lang/String;)V", 0), false, new j(this, 3));
        this.U1 = uVar;
        this.V1 = uVar.C;
        in.swiggy.android.commonapp.search.compose.location.a aVar5 = this.f37519g;
        if (aVar5 != null) {
            r10 = 0;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchComposeViewModel$2$1(aVar5, this, null), 3);
        } else {
            r10 = 0;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, CoroutineStart.UNDISPATCHED, new SearchComposeViewModel$3(this, r10), 1);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new SearchComposeViewModel$4(this, r10), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new SearchComposeViewModel$5(nVar, this, r10), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new SearchComposeViewModel$6(this, r10), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new SearchComposeViewModel$7(b2Var, this, r10), 3);
        n4(new in.swiggy.android.compose.search.contract.l(in.swiggy.android.foodcartcommons.services.c.c(((f1) q0VarA4.getValue()).b)));
        if (in.swiggy.android.foodcartcommons.services.c.d0(searchRoute)) {
            o4();
        }
        gVar3.j(searchRoute, ((f1) q0VarA4.getValue()).b);
        if (a4(searchRoute) || d4(searchRoute)) {
            return;
        }
        c4(searchRoute, false);
    }

    public static String j4() {
        return androidx.compose.ui.unit.a.g();
    }

    public final in.swiggy.android.compose.search.contract.a R3(SearchBackSource searchBackSource, f1 f1Var) {
        boolean z = ((Boolean) this.M.f87960a.getValue()).booleanValue() || (f1Var.f36101g != null && this.s == SearchStackBehaviour.Requery);
        SearchAnalyticsScreen searchAnalyticsScreenC = in.swiggy.android.foodcartcommons.services.c.c(f1Var.b);
        String str = z ? f1Var.f36096a.b : "";
        String strY3 = z ? Y3() : "";
        String lowerCase = this.t.b.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new in.swiggy.android.compose.search.contract.a(searchBackSource, searchAnalyticsScreenC, str, strY3, lowerCase);
    }

    public final void S3() {
        u1 u1Var = this.U;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.U = null;
        this.V = null;
        q0 q0Var = this.Z;
        if (((f1) q0Var.getValue()).o) {
            f1 f1VarA = f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 16383);
            q0Var.getClass();
            q0Var.l(null, f1VarA);
        }
    }

    public final void T3(t tVar) {
        if (!this.x && this.C && ((Boolean) tVar.invoke()).booleanValue()) {
            u1 u1Var = this.T;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.T = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchComposeViewModel$clearCart$1(this, null), 3);
        }
    }

    public final void U3() {
        u1 u1Var = this.G;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.G = null;
        q0 q0Var = this.H;
        in.swiggy.android.compose.search.result.overlays.f0 f0VarA = in.swiggy.android.compose.search.result.overlays.f0.a((in.swiggy.android.compose.search.result.overlays.f0) q0Var.getValue(), false);
        q0Var.getClass();
        q0Var.l(null, f0VarA);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object V3(t tVar, x xVar, r rVar, ContinuationImpl continuationImpl) throws Throwable {
        SearchComposeViewModel$collectCartErrors$1 searchComposeViewModel$collectCartErrors$1;
        g1 g1Var;
        if (continuationImpl instanceof SearchComposeViewModel$collectCartErrors$1) {
            searchComposeViewModel$collectCartErrors$1 = (SearchComposeViewModel$collectCartErrors$1) continuationImpl;
            int i2 = searchComposeViewModel$collectCartErrors$1.f37485d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchComposeViewModel$collectCartErrors$1.f37485d = i2 - Integer.MIN_VALUE;
            } else {
                searchComposeViewModel$collectCartErrors$1 = new SearchComposeViewModel$collectCartErrors$1(this, continuationImpl);
            }
        } else {
            searchComposeViewModel$collectCartErrors$1 = new SearchComposeViewModel$collectCartErrors$1(this, continuationImpl);
        }
        Object obj = searchComposeViewModel$collectCartErrors$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchComposeViewModel$collectCartErrors$1.f37485d;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g1Var = searchComposeViewModel$collectCartErrors$1.f37483a;
            try {
                kotlin.l.b(obj);
                if (this.S == g1Var) {
                    this.S = null;
                }
                return Unit.f87273a;
            } catch (Throwable th) {
                th = th;
                if (this.S == g1Var) {
                    this.S = null;
                }
                throw th;
            }
        }
        kotlin.l.b(obj);
        if (this.x) {
            return Unit.f87273a;
        }
        g1 g1VarR = kotlinx.coroutines.n.r(searchComposeViewModel$collectCartErrors$1.getContext());
        g1 g1Var2 = this.S;
        if (g1Var2 != null) {
            if (g1Var2 == g1VarR) {
                g1Var2 = null;
            }
            if (g1Var2 != null) {
                g1Var2.e(null);
            }
        }
        this.S = g1VarR;
        try {
            in.swiggy.android.commonapp.search.compose.result.actions.b bVar = this.o;
            i iVar = new i(this, tVar, 0);
            i iVar2 = new i(this, xVar, 1);
            searchComposeViewModel$collectCartErrors$1.f37483a = g1VarR;
            searchComposeViewModel$collectCartErrors$1.f37485d = 1;
            if (bVar.d(iVar, iVar2, rVar, searchComposeViewModel$collectCartErrors$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            g1Var = g1VarR;
            if (this.S == g1Var) {
                this.S = null;
            }
            return Unit.f87273a;
        } catch (Throwable th2) {
            th = th2;
            g1Var = g1VarR;
            if (this.S == g1Var) {
                this.S = null;
            }
            throw th;
        }
    }

    public final void W3() {
        String strY3;
        g0 g0Var;
        f1 f1Var = (f1) this.Z.getValue();
        if (Intrinsics.e(f1Var.b, c1.f36085a)) {
            String str = f1Var.f36096a.f36156a;
            in.swiggy.android.compose.search.result.f0 f0Var = f1Var.f36101g;
            if (f0Var == null || (g0Var = f0Var.b) == null || (strY3 = g0Var.f36865c) == null) {
                strY3 = Y3();
            }
            this.U1.f(str, strY3);
        }
    }

    public final void X3() throws Exception {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        boolean zIsTerminated3;
        if (this.x) {
            return;
        }
        this.x = true;
        g1 g1Var = this.S;
        if (g1Var != null) {
            g1Var.e(null);
        }
        this.S = null;
        u1 u1Var = this.T;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.T = null;
        this.o.close();
        AutoCloseable autoCloseable = this.p;
        boolean z = autoCloseable instanceof AutoCloseable;
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (z) {
            autoCloseable.close();
        } else {
            if (!(autoCloseable instanceof ExecutorService)) {
                kotlinx.io.a.w();
                return;
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                executorService.shutdown();
                boolean z2 = false;
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService.awaitTermination(1L, timeUnit);
                    } catch (InterruptedException unused) {
                        if (!z2) {
                            executorService.shutdownNow();
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        AutoCloseable autoCloseable2 = this.f37525m;
        if (autoCloseable2 instanceof AutoCloseable) {
            autoCloseable2.close();
        } else {
            if (!(autoCloseable2 instanceof ExecutorService)) {
                kotlinx.io.a.w();
                return;
            }
            ExecutorService executorService2 = (ExecutorService) autoCloseable2;
            if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                executorService2.shutdown();
                boolean z3 = false;
                while (!zIsTerminated2) {
                    try {
                        zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                    } catch (InterruptedException unused2) {
                        if (!z3) {
                            executorService2.shutdownNow();
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        AutoCloseable autoCloseable3 = this.n;
        if (autoCloseable3 instanceof AutoCloseable) {
            autoCloseable3.close();
        } else {
            if (!(autoCloseable3 instanceof ExecutorService)) {
                kotlinx.io.a.w();
                return;
            }
            ExecutorService executorService3 = (ExecutorService) autoCloseable3;
            if (executorService3 != ForkJoinPool.commonPool() && !(zIsTerminated3 = executorService3.isTerminated())) {
                executorService3.shutdown();
                boolean z4 = false;
                while (!zIsTerminated3) {
                    try {
                        zIsTerminated3 = executorService3.awaitTermination(1L, timeUnit);
                    } catch (InterruptedException unused3) {
                        if (!z4) {
                            executorService3.shutdownNow();
                            z4 = true;
                        }
                    }
                }
                if (z4) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.L;
        q0Var.getClass();
        q0Var.l(null, bool);
        this.O = false;
        this.J.k(null);
        this.N = null;
        U3();
        u4();
        this.Y = null;
        q0 q0Var2 = this.Z;
        f1 f1VarA = f1.a((f1) q0Var2.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 32703);
        q0Var2.getClass();
        q0Var2.l(null, f1VarA);
        in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
        this.U1.r();
        e4(false);
        this.x1.g(t0.f36145a);
    }

    public final String Y3() {
        return ((f1) this.Z.getValue()).f36104j;
    }

    public final boolean Z3(SearchBackSource searchBackSource) throws Throwable {
        in.swiggy.android.compose.search.contract.a aVar;
        m mVar;
        boolean z;
        String str;
        String str2;
        q0 q0Var = this.Z;
        f1 f1Var = (f1) q0Var.getValue();
        e1 e1Var = f1Var.b;
        z0 z0Var = f1Var.f36096a;
        c1 c1Var = c1.f36085a;
        boolean zE = Intrinsics.e(e1Var, c1Var);
        SearchStackBehaviour searchStackBehaviour = this.s;
        if (zE && searchStackBehaviour == SearchStackBehaviour.Requery && z0Var.f36156a.length() > 0) {
            in.swiggy.android.compose.search.result.m mVar2 = this.p0;
            q0 q0Var2 = mVar2.b;
            mVar2.g();
            u1 u1Var = mVar2.w;
            if (u1Var != null) {
                u1Var.e(null);
            }
            mVar2.w = null;
            mVar2.f((in.swiggy.android.compose.search.result.loading.g) mVar2.a0.getValue());
            u1 u1Var2 = mVar2.v;
            mVar2.v = null;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            in.swiggy.android.compose.search.result.f0 f0Var = ((f1) q0Var2.getValue()).f36101g;
            if (f0Var != null && f0Var.f36595f) {
                q0Var2.l(null, f1.a((f1) q0Var2.getValue(), null, null, false, null, null, in.swiggy.android.compose.search.result.f0.a(f0Var, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
            }
            W3();
            o4();
            return true;
        }
        if (Intrinsics.e(e1Var, c1Var) && z0Var.f36156a.length() == 0 && this.Y != null) {
            m4();
            return true;
        }
        boolean zE2 = Intrinsics.e(e1Var, c1Var);
        d1 d1Var = d1.f36088a;
        b1 b1Var = b1.f36082a;
        in.swiggy.android.compose.search.presearch.g gVar = this.C1;
        u uVar = this.U1;
        if (zE2 && (mVar = this.Y) != null) {
            f1 f1Var2 = mVar.f37526a;
            String str3 = mVar.b;
            this.Y = null;
            in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
            f1 f1VarA = f1.a(mVar.f37526a, null, null, false, null, null, null, this.t.f34590g, null, null, 0L, null, null, false, 32511);
            q0Var.getClass();
            q0Var.l(null, f1VarA);
            q4(str3);
            if (uVar.A || !(uVar.z instanceof in.swiggy.android.compose.search.suggestion.l) || (str = uVar.t) == null || (str2 = uVar.u) == null) {
                z = false;
            } else {
                z = false;
                uVar.b(str, str2, null, false, SearchSuggestionRequestOrigin.Query);
            }
            gVar.i(f1Var2.b);
            String str4 = f1Var2.f36096a.f36156a;
            if (Intrinsics.e(f1Var2.b, b1Var) && !StringsKt.T(str4) && nh.b(this.t)) {
                uVar.f(str4, str3);
            }
            if (Intrinsics.e(((f1) q0Var.getValue()).b, d1Var)) {
                o4();
                return true;
            }
            e4(z);
            return true;
        }
        if (!Intrinsics.e(e1Var, d1Var)) {
            if (Intrinsics.e(e1Var, b1Var) && searchBackSource == SearchBackSource.Hardware) {
                SearchAnalyticsScreen searchAnalyticsScreen = SearchAnalyticsScreen.PreSearch;
                String str5 = z0Var.b;
                String strY3 = Y3();
                String lowerCase = this.t.b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                n4(new in.swiggy.android.compose.search.contract.a(searchBackSource, searchAnalyticsScreen, str5, strY3, lowerCase));
            }
            e4(false);
            return false;
        }
        SearchBackSource searchBackSource2 = SearchBackSource.Hardware;
        if (searchBackSource == searchBackSource2) {
            if (f1Var.f36101g == null || searchStackBehaviour != SearchStackBehaviour.Default) {
                SearchAnalyticsScreen searchAnalyticsScreenC = in.swiggy.android.foodcartcommons.services.c.c(e1Var);
                String str6 = z0Var.b;
                String strY4 = Y3();
                String lowerCase2 = this.t.b.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                aVar = new in.swiggy.android.compose.search.contract.a(searchBackSource2, searchAnalyticsScreenC, str6, strY4, lowerCase2);
            } else {
                aVar = R3(searchBackSource2, f1Var);
            }
            n4(aVar);
        }
        f1 f1Var3 = (f1) q0Var.getValue();
        in.swiggy.android.compose.search.result.f0 f0Var2 = f1Var3.f36101g;
        if (f0Var2 == null || searchStackBehaviour != SearchStackBehaviour.Default) {
            if (this.u) {
                e4(false);
                return false;
            }
            m4();
            return true;
        }
        uVar.e();
        this.v++;
        g0 g0Var = f0Var2.b;
        String str7 = g0Var.f36865c;
        if (str7 != null) {
            q4(str7);
        }
        String strY5 = Y3();
        z0 z0Var2 = f1Var3.f36096a;
        String str8 = g0Var.f36864a;
        q0Var.l(null, f1.a(f1Var3, z0.a(z0Var2, str8, g0Var.b, false, false, str8.length() > 0, this.v, f1Var3.f36096a.f36161g + 1, 12), c1Var, false, null, null, null, null, strY5, null, 0L, null, null, false, 32252));
        gVar.i(c1Var);
        e4(false);
        return true;
    }

    public final boolean a4(SearchRoute searchRoute) {
        if (!searchRoute.f34593j) {
            return false;
        }
        this.u = false;
        this.p0.g();
        this.t = SearchRoute.a(this.t, null, searchRoute.f34590g, null, null, 15807);
        q0 q0Var = this.Z;
        f1 f1VarA = f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, searchRoute.f34590g, null, null, 0L, null, null, false, 32511);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        u1 u1Var = this.G;
        if (u1Var != null) {
            u1Var.e(null);
        }
        q0 q0Var2 = this.H;
        in.swiggy.android.compose.search.result.overlays.f0 f0VarA = in.swiggy.android.compose.search.result.overlays.f0.a((in.swiggy.android.compose.search.result.overlays.f0) q0Var2.getValue(), true);
        q0Var2.getClass();
        q0Var2.l(null, f0VarA);
        this.G = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchComposeViewModel$handleFeedbackAcknowledgement$1(this, null), 3);
        return true;
    }

    public final boolean b4() {
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        this.o.F0();
        in.swiggy.android.compose.search.result.m mVar = this.p0;
        q0 q0Var = mVar.b;
        f1 f1Var = (f1) q0Var.getValue();
        in.swiggy.android.compose.search.result.f0 f0Var = f1Var.f36101g;
        if (f0Var != null && (i0Var = f0Var.f36601l) != null) {
            in.swiggy.android.compose.search.result.filters.h0 h0Var = (in.swiggy.android.compose.search.result.filters.h0) i0Var.f36747i.f87960a.getValue();
            if (h0Var.f36733i != null) {
                i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a(h0Var, null, null, null, null, null, null, null, false, 767));
            }
        }
        if (q0Var.getValue() == f1Var) {
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = mVar.f36927m;
            if (!aVar.f31610c) {
                aVar.f31609a.d();
            }
        }
        return Z3(SearchBackSource.Hardware);
    }

    public final boolean c4(SearchRoute searchRoute, boolean z) throws Throwable {
        long j2;
        SearchResultDeeplinkData searchResultDeeplinkData = searchRoute.f34589f;
        String str = searchRoute.f34585a;
        if (searchResultDeeplinkData != null && !StringsKt.T(str)) {
            S3();
            i0 i0Var = this.f37522j;
            q0 q0Var = this.Z;
            if (!z && Intrinsics.e(searchResultDeeplinkData.b, "VOICE_SEARCH") && ((Boolean) i0Var.f31572f.invoke()).booleanValue()) {
                SearchResultDeeplinkData searchResultDeeplinkData2 = searchRoute.f34589f;
                if (searchResultDeeplinkData2 == null) {
                    return true;
                }
                this.V = searchRoute;
                q0Var.l(null, f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, true, 16383));
                this.U = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchComposeViewModel$parkVoiceResultDeeplink$1(searchResultDeeplinkData2, this, searchRoute, null), 3);
                return true;
            }
            f1 f1VarA = (f1) q0Var.getValue();
            String strJ4 = searchResultDeeplinkData.f34571a;
            if (strJ4 == null) {
                strJ4 = j4();
            }
            String str2 = strJ4;
            g0 g0Var = new g0(str, StringsKt.u0(str).toString(), str2, SearchSubmitSource.Route, searchResultDeeplinkData, false, 32);
            b0 b0VarA = i0Var.a(g0Var, null);
            if (b0VarA != null && q0Var.getValue() == f1VarA) {
                q qVarB = this.f37520h.b();
                if (Intrinsics.e(f1VarA.b, d1.f36088a)) {
                    String strL = in.swiggy.android.widget.grid.meals.view.di.a.L(str);
                    j2 = 1;
                    f1VarA = f1.a(f1VarA, z0.a(f1VarA.f36096a, strL, StringsKt.u0(strL).toString(), false, false, strL.length() > 0, this.v + 1, f1VarA.f36096a.f36161g + 1, 12), null, false, null, null, null, searchRoute.f34590g, str2, null, 0L, null, null, false, 31998);
                } else {
                    j2 = 1;
                }
                e1 e1Var = f1VarA.b;
                c1 c1Var = c1.f36085a;
                if (!Intrinsics.e(e1Var, c1Var)) {
                    this.Y = new m(f1VarA, str2);
                    this.U1.p();
                }
                if (!Intrinsics.e(searchRoute.f34590g, this.t.f34590g)) {
                    this.u = false;
                }
                this.t = searchRoute;
                this.D = false;
                q4(str2);
                this.F = qVarB;
                this.v += j2;
                f4();
                this.p0.h();
                String strY3 = Y3();
                long j3 = this.v;
                long j4 = this.B + j2;
                this.B = j4;
                f1 f1VarK0 = in.swiggy.android.foodcartcommons.services.c.k0(searchRoute, strY3, j3, qVarB, false, new in.swiggy.android.compose.search.result.f0(j4, g0Var, b0VarA), false);
                q0Var.getClass();
                q0Var.l(null, f1VarK0);
                in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
                e4(false);
                this.C1.j(searchRoute, c1Var);
                return true;
            }
        }
        return false;
    }

    public final boolean d4(SearchRoute searchRoute) throws Throwable {
        b0 b0Var;
        in.swiggy.android.compose.search.result.f0 f0Var;
        if (!searchRoute.f34594k) {
            return false;
        }
        this.u = false;
        this.Y = null;
        this.U1.e();
        this.t = searchRoute;
        this.D = false;
        q4(j4());
        this.F = this.f37520h.b();
        this.v++;
        g0 g0Var = new g0("", "", Y3(), SearchSubmitSource.Route, null, false, 48);
        String strY3 = Y3();
        i0 i0Var = this.f37522j;
        in.swiggy.android.apputils.bottombar.d dVar = i0Var.f31569c;
        strY3.getClass();
        if (StringsKt.T(strY3)) {
            b0Var = null;
        } else {
            try {
                in.swiggy.android.compose.search.contract.n nVarA = i0Var.f31568a.a();
                ListBuilder listBuilderB = z.b();
                MarketPlaces marketPlaces = MarketPlaces.FOOD;
                listBuilderB.add(k0.d(marketPlaces));
                if (dVar.g()) {
                    listBuilderB.add(k0.d(MarketPlaces.INSTAMART));
                }
                if (dVar.f()) {
                    listBuilderB.add(k0.d(MarketPlaces.DINEOUT));
                }
                ListBuilder listBuilderA = z.a(listBuilderB);
                SharedPreferences sharedPreferences = i0Var.b;
                sharedPreferences.getClass();
                boolean z = sharedPreferences.getBoolean("SWIGGY_DASH_AVAILABLE", false);
                String string = UUID.randomUUID().toString();
                string.getClass();
                b0Var = new b0("", "", nVarA, strY3, "DEEPLINK", null, z, string, false, EmptyList.f87280a, z.c(k0.d(marketPlaces)), listBuilderA, null, null, null, null, null, null, null, null, null, false, null, 2013249536);
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
                b0Var = null;
            }
        }
        if (b0Var != null) {
            long j2 = this.B + 1;
            this.B = j2;
            f0Var = new in.swiggy.android.compose.search.result.f0(j2, g0Var, b0Var);
        } else {
            f0Var = null;
        }
        f1 f1VarK0 = in.swiggy.android.foodcartcommons.services.c.k0(searchRoute, Y3(), this.v, this.F, false, f0Var, f0Var == null);
        q0 q0Var = this.Z;
        q0Var.getClass();
        q0Var.l(null, f1VarK0);
        in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
        this.p0.h();
        e4(false);
        this.C1.j(searchRoute, c1.f36085a);
        return true;
    }

    public final void e4(boolean z) {
        q0 q0Var = this.Z;
        f1 f1VarA = f1.a((f1) q0Var.getValue(), z0.a(((f1) q0Var.getValue()).f36096a, null, null, false, z ? ((f1) q0Var.getValue()).f36096a.f36158d : false, false, 0L, 0L, 115), null, false, null, null, null, null, null, null, 0L, null, null, false, 32766);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        if (this.A) {
            return;
        }
        this.A = true;
        long j2 = this.w + 1;
        this.w = j2;
        this.x1.g(new r0(j2));
    }

    public final void f4() {
        if (this.O) {
            Boolean bool = Boolean.FALSE;
            q0 q0Var = this.L;
            q0Var.getClass();
            q0Var.l(null, bool);
        }
    }

    public final boolean g4(in.swiggy.android.compose.search.result.overlays.r0 r0Var) {
        r0Var.getClass();
        if (this.x || !this.C) {
            return false;
        }
        b0 b0Var = this.N;
        in.swiggy.android.compose.search.result.f0 f0Var = ((f1) this.Z.getValue()).f36101g;
        return b0Var == (f0Var != null ? f0Var.f36592c : null) && this.J.getValue() == r0Var;
    }

    public final void h4() {
        if (this.t.f34594k || this.D) {
            return;
        }
        this.D = true;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "explore_compose", p0.i(new Pair("searchEntryPoint", this.E), new Pair("isDineoutEntryPoint", Boolean.FALSE))));
    }

    public final void i4(SearchBackSource searchBackSource) throws Exception {
        if (this.x) {
            return;
        }
        f1 f1Var = (f1) this.Z.getValue();
        if (searchBackSource == SearchBackSource.Toolbar) {
            n4(R3(searchBackSource, f1Var));
        }
        SearchBackSource searchBackSource2 = SearchBackSource.Hardware;
        if (searchBackSource == searchBackSource2 && ((in.swiggy.android.compose.search.result.overlays.n) this.Q.f87960a.getValue()).b != null) {
            this.n.a(true);
            return;
        }
        if (searchBackSource == searchBackSource2 && Intrinsics.e(f1Var.b, c1.f36085a)) {
            n4(R3(searchBackSource, f1Var));
        }
        if (searchBackSource == searchBackSource2 ? b4() : Z3(searchBackSource)) {
            return;
        }
        X3();
    }

    public final void k4(o0 o0Var) {
        Object failure;
        in.swiggy.android.contextualtriggerkit.models.a aVar;
        in.swiggy.android.contextualtriggerkit.models.a aVar2;
        Integer intOrNull;
        in.swiggy.android.compose.search.result.f0 f0Var;
        Long l2;
        e1 e1Var;
        o0Var.getClass();
        if (this.x) {
            return;
        }
        boolean z = o0Var instanceof v;
        in.swiggy.android.compose.search.presearch.g gVar = this.C1;
        e1 e1Var2 = b1.f36082a;
        u uVar = this.U1;
        c1 c1Var = c1.f36085a;
        in.swiggy.android.compose.search.result.m mVar = this.p0;
        in.swiggy.android.compose.search.result.f0 f0Var2 = null;
        q0 q0Var = this.Z;
        if (z) {
            String str = ((v) o0Var).f36148a;
            S3();
            String strL = in.swiggy.android.widget.grid.meals.view.di.a.L(str);
            boolean z2 = StringsKt.T(strL) && p4((f1) q0Var.getValue());
            if (!strL.equals(((f1) q0Var.getValue()).f36096a.f36156a)) {
                mVar.g();
            }
            boolean zEquals = strL.equals(str);
            if (Intrinsics.e(((f1) q0Var.getValue()).b, c1Var) && !z2) {
                this.Y = null;
            }
            if (!zEquals) {
                this.v++;
            }
            f1 f1Var = (f1) q0Var.getValue();
            z0 z0VarA = z0.a(((f1) q0Var.getValue()).f36096a, strL, StringsKt.u0(strL).toString(), false, false, strL.length() > 0, !zEquals ? this.v : ((f1) q0Var.getValue()).f36096a.f36160f, ((f1) q0Var.getValue()).f36096a.f36161g + 1, 12);
            if (z2) {
                e1Var = c1Var;
            } else {
                if (!StringsKt.T(strL)) {
                    e1Var2 = ((f1) q0Var.getValue()).b;
                }
                e1Var = e1Var2;
            }
            q0Var.l(null, f1.a(f1Var, z0VarA, e1Var, false, null, null, (!StringsKt.T(strL) || z2) ? ((f1) q0Var.getValue()).f36101g : null, null, null, null, 0L, null, null, false, 32700));
            if (StringsKt.T(strL) && !z2) {
                this.u = false;
                in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
            }
            if (nh.b(this.t)) {
                uVar.n(strL, Y3());
            } else {
                uVar.e();
            }
            gVar.i(((f1) q0Var.getValue()).b);
            return;
        }
        boolean zEquals2 = o0Var.equals(in.swiggy.android.compose.search.core.h0.f36111a);
        SearchStackBehaviour searchStackBehaviour = this.s;
        if (zEquals2) {
            o4();
            if (searchStackBehaviour == SearchStackBehaviour.Requery) {
                W3();
            } else if (Intrinsics.e(((f1) q0Var.getValue()).b, c1Var)) {
                r4();
            }
            if (this.y) {
                return;
            }
            this.y = true;
            n4(new in.swiggy.android.compose.search.contract.d(in.swiggy.android.foodcartcommons.services.c.c(((f1) q0Var.getValue()).b)));
            return;
        }
        if (o0Var instanceof p) {
            boolean z3 = ((p) o0Var).f36125a;
            f1 f1Var2 = (f1) q0Var.getValue();
            if (z3) {
                this.A = false;
            }
            q0Var.l(null, f1.a((f1) q0Var.getValue(), z0.a(((f1) q0Var.getValue()).f36096a, null, null, z3, z3 ? true : ((f1) q0Var.getValue()).f36096a.f36158d, false, 0L, 0L, 115), null, false, null, null, null, null, null, null, 0L, null, null, false, 32766));
            if (z3 && Intrinsics.e(f1Var2.b, c1Var) && searchStackBehaviour == SearchStackBehaviour.Requery && !f1Var2.f36096a.f36158d) {
                W3();
                return;
            }
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.j.f36114a)) {
            S3();
            f1 f1Var3 = (f1) q0Var.getValue();
            z0 z0Var = f1Var3.f36096a;
            e1 e1Var3 = f1Var3.b;
            String str2 = z0Var.b;
            boolean zP4 = p4(f1Var3);
            if (!zP4) {
                this.Y = null;
            }
            if (!zP4 || !Intrinsics.e(e1Var3, c1Var)) {
                uVar.e();
            }
            this.v++;
            q0Var.l(null, f1.a((f1) q0Var.getValue(), z0.a(((f1) q0Var.getValue()).f36096a, "", "", false, false, false, this.v, ((f1) q0Var.getValue()).f36096a.f36161g + 1, 12), zP4 ? c1Var : e1Var2, false, null, null, zP4 ? f1Var3.f36101g : null, null, null, null, 0L, null, null, false, 32700));
            if (!zP4) {
                this.u = false;
            }
            if (!zP4) {
                in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
                f4();
            }
            gVar.i(((f1) q0Var.getValue()).b);
            o4();
            n4(new in.swiggy.android.compose.search.contract.c(in.swiggy.android.foodcartcommons.services.c.c(e1Var3), str2));
            q4(j4());
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.t.f36144a)) {
            f1 f1Var4 = (f1) q0Var.getValue();
            if (Intrinsics.e(f1Var4.b, e1Var2) && f1Var4.f36096a.f36156a.length() <= 0 && f1Var4.f36101g == null) {
                return;
            }
            m4();
            return;
        }
        boolean z4 = o0Var instanceof in.swiggy.android.compose.search.core.g;
        d1 d1Var = d1.f36088a;
        if (z4) {
            in.swiggy.android.compose.search.suggestion.f fVar = ((in.swiggy.android.compose.search.core.g) o0Var).f36108a;
            f1 f1Var5 = (f1) q0Var.getValue();
            String str3 = fVar.f37571a;
            in.swiggy.android.compose.search.suggestion.e eVar = fVar.f37573d;
            if (Intrinsics.e(str3, this.t.f34590g) && Intrinsics.e(fVar.b, Y3())) {
                long j2 = fVar.f37572c;
                z0 z0Var2 = f1Var5.f36096a;
                e1 e1Var4 = f1Var5.b;
                if (j2 != z0Var2.f36161g) {
                    return;
                }
                boolean z5 = eVar instanceof in.swiggy.android.compose.search.suggestion.b;
                in.swiggy.android.compose.search.suggestion.b bVar = z5 ? (in.swiggy.android.compose.search.suggestion.b) eVar : null;
                if (bVar == null) {
                    if (Intrinsics.e(e1Var4, d1Var)) {
                        if (eVar instanceof in.swiggy.android.compose.search.suggestion.d) {
                            a1 a1Var = ((in.swiggy.android.compose.search.suggestion.d) eVar).f37568a;
                            if (a1Var.f36077c == SearchSubmitSource.Ime) {
                                q0Var.l(null, f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 30719));
                            }
                            t4(a1Var);
                            return;
                        }
                        if (eVar instanceof in.swiggy.android.compose.search.suggestion.c) {
                            l4(((in.swiggy.android.compose.search.suggestion.c) eVar).f37564a);
                            return;
                        } else {
                            if (z5) {
                                return;
                            }
                            if (eVar.equals(in.swiggy.android.compose.search.suggestion.a.f37554a)) {
                                e4(false);
                                return;
                            } else {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                        }
                    }
                    return;
                }
                long j3 = bVar.b;
                String str4 = bVar.f37560a;
                boolean z6 = bVar.f37561c;
                if (!z6 || Intrinsics.e(e1Var4, d1Var)) {
                    f1 f1Var6 = (f1) q0Var.getValue();
                    if (z6) {
                        if (Intrinsics.e(str4, f1Var6.f36103i) && j3 == f1Var6.f36096a.f36161g) {
                            q0Var.l(null, f1.a(f1Var6, null, null, false, null, null, null, null, null, null, 0L, bVar.f37560a, Long.valueOf(j3), false, 20479));
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.e(f1Var6.f36107m, str4) && (l2 = f1Var6.n) != null && l2.longValue() == j3) {
                        q0Var.l(null, f1.a(f1Var6, null, null, false, null, null, null, null, null, null, 0L, null, null, false, 20479));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean z7 = o0Var instanceof a0;
        in.swiggy.android.commonapp.search.compose.result.overlays.k kVar = this.f37525m;
        if (z7) {
            a0 a0Var = (a0) o0Var;
            if (Intrinsics.e(a0Var.f36075a, this.t.f34590g) && (f0Var = ((f1) q0Var.getValue()).f36101g) != null && a0Var.b == f0Var.f36591a) {
                h4();
                boolean z8 = kVar.f31646i;
                if (z8) {
                    return;
                }
                kVar.f31643f.f42624a++;
                if (z8) {
                    return;
                }
                kVar.f31639a.f();
                return;
            }
            return;
        }
        boolean z9 = o0Var instanceof w;
        q0 q0Var2 = this.J;
        if (z9) {
            w wVar = (w) o0Var;
            in.swiggy.android.compose.search.result.overlays.r0 r0Var = wVar.f36150a;
            String str5 = wVar.b;
            if (g4(r0Var)) {
                o oVar = this.f37524l;
                oVar.getClass();
                str5.getClass();
                if (oVar.d(r0Var) && oVar.f31655c.a() && (intOrNull = StringsKt.toIntOrNull(str5)) != null) {
                    in.swiggy.android.feature.search.presearchquery.h hVar = (in.swiggy.android.feature.search.presearchquery.h) CollectionsKt.W(intOrNull.intValue(), oVar.f31660h);
                    if (hVar == null) {
                        return;
                    }
                    hVar.onClick();
                    if (q0Var2.getValue() == r0Var) {
                        f4();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.x) {
            if (g4(((in.swiggy.android.compose.search.core.x) o0Var).f36152a)) {
                f4();
                return;
            }
            return;
        }
        boolean z10 = o0Var instanceof in.swiggy.android.compose.search.core.z;
        q0 q0Var3 = this.L;
        if (z10) {
            if (((Boolean) q0Var3.getValue()).booleanValue() && q0Var2.getValue() == ((in.swiggy.android.compose.search.core.z) o0Var).f36155a) {
                this.O = true;
                return;
            }
            return;
        }
        if (o0Var instanceof y) {
            if (((Boolean) q0Var3.getValue()).booleanValue() || q0Var2.getValue() != ((y) o0Var).f36154a) {
                return;
            }
            this.O = false;
            q0Var2.k(null);
            this.N = null;
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.k.f36116a)) {
            if (kVar.a() && (aVar2 = kVar.f31649l) != null) {
                in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar3 = kVar.b;
                String str6 = aVar2.f39072l;
                aVar3.a("explore", str6, str6, aVar2.f39073m, aVar2.v);
                if (kVar.a() && kVar.f31649l == aVar2) {
                    kVar.f31640c.k(new in.swiggy.android.analytics.attribution.b("explore", (String) null, (String) null, "contextual_trigger", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, aVar2.f39072l, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.P(aVar2.v), null, null, aVar2.f39072l, aVar2.f39073m, null, null, null, 14595), 32));
                    if (kVar.a() && kVar.f31649l == aVar2) {
                        kVar.f31639a.t.invoke();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.l.f36118a)) {
            if (kVar.a()) {
                in.swiggy.android.contextualtriggerkit.models.a aVar4 = kVar.f31649l;
                if (aVar4 != null) {
                    kVar.b.b("explore", aVar4.f39072l, false);
                }
                if (kVar.a() && kVar.f31649l == aVar4) {
                    kVar.e();
                    return;
                }
                return;
            }
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.n.f36122a)) {
            in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar = kVar.f31639a;
            q0 q0Var4 = kVar.o;
            if (!kVar.f31646i && ((in.swiggy.android.compose.search.result.overlays.e0) q0Var4.getValue()).f37029e && ((Boolean) kVar.n.invoke()).booleanValue()) {
                cVar.i();
                if (kVar.f31647j != ContextualTriggerState.Shown || kVar.f31648k || ((Boolean) cVar.v.invoke()).booleanValue() || (aVar = kVar.f31649l) == null || aVar.w) {
                    return;
                }
                kVar.f31648k = ((in.swiggy.android.compose.search.result.overlays.e0) q0Var4.getValue()).f37027c;
                q0Var4.l(null, in.swiggy.android.compose.search.result.overlays.e0.a((in.swiggy.android.compose.search.result.overlays.e0) q0Var4.getValue(), null, false, false, false, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU));
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.m) {
            boolean z11 = ((in.swiggy.android.compose.search.core.m) o0Var).f36120a;
            if (kVar.f31646i) {
                return;
            }
            kVar.f31648k = z11;
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.r.f36140a)) {
            if (Intrinsics.e(((f1) q0Var.getValue()).b, d1Var)) {
                f1 f1Var7 = (f1) q0Var.getValue();
                f1 f1VarA = f1.a(f1Var7, null, null, false, null, null, null, null, null, null, f1Var7.f36106l + 1, null, null, false, 30719);
                q0Var.getClass();
                q0Var.l(null, f1VarA);
                return;
            }
            v9 v9Var = this.r;
            try {
                kotlin.k kVar2 = Result.b;
                failure = v9Var.a();
            } catch (Throwable th) {
                kotlin.k kVar3 = Result.b;
                failure = new Result.Failure(th);
            }
            Object zVar = new in.swiggy.android.compose.search.suggestion.z(false, false, false);
            if (failure instanceof Result.Failure) {
                failure = zVar;
            }
            in.swiggy.android.compose.search.suggestion.z zVar2 = (in.swiggy.android.compose.search.suggestion.z) failure;
            boolean z12 = zVar2.b;
            if (uVar.A || uVar.t == null || !zVar2.f37617a || z12) {
                z0 z0Var3 = ((f1) q0Var.getValue()).f36096a;
                String str7 = z0Var3.b;
                if (StringsKt.T(str7)) {
                    uVar.c();
                    e4(false);
                    return;
                }
                in.swiggy.android.compose.search.result.f0 f0Var3 = ((f1) q0Var.getValue()).f36101g;
                if (f0Var3 != null) {
                    if (f0Var3.f36595f && Intrinsics.e(f0Var3.b.b, str7)) {
                        f0Var2 = f0Var3;
                    }
                    if (f0Var2 != null) {
                        return;
                    }
                }
                n4(new in.swiggy.android.compose.search.contract.b(str7, Y3()));
                uVar.c();
                e4(false);
                if (zVar2.f37618c) {
                    s4(new a1(z0Var3.f36156a, z0Var3.b, SearchSubmitSource.Ime, Y3(), true));
                    return;
                } else {
                    if (z12 && uVar.q()) {
                        return;
                    }
                    s4(new a1(z0Var3.f36156a, z0Var3.b, SearchSubmitSource.Ime, Y3(), false));
                    return;
                }
            }
            return;
        }
        if (o0Var.equals(s.f36142a)) {
            f1 f1Var8 = (f1) q0Var.getValue();
            if (!uVar.A) {
                uVar.d();
            }
            e4(false);
            n4(new in.swiggy.android.compose.search.contract.k(in.swiggy.android.foodcartcommons.services.c.c(f1Var8.b), f1Var8.f36096a.b));
            this.x1.g(s0.f36143a);
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.n0) {
            in.swiggy.android.compose.search.core.n0 n0Var = (in.swiggy.android.compose.search.core.n0) o0Var;
            String str8 = n0Var.f36123a;
            if (!uVar.A) {
                uVar.d();
            }
            String strL2 = in.swiggy.android.widget.grid.meals.view.di.a.L(str8);
            String string = StringsKt.u0(str8).toString();
            if (StringsKt.T(string)) {
                o4();
                return;
            }
            this.v++;
            String str9 = n0Var.b;
            if (StringsKt.T(str9)) {
                str9 = null;
            }
            if (str9 != null) {
                q4(str9);
            }
            q0Var.l(null, f1.a((f1) q0Var.getValue(), z0.a(((f1) q0Var.getValue()).f36096a, strL2, StringsKt.u0(strL2).toString(), false, false, strL2.length() > 0, this.v, ((f1) q0Var.getValue()).f36096a.f36161g + 1, 12), null, false, null, null, null, null, null, null, 0L, null, null, false, 32766));
            gVar.i(((f1) q0Var.getValue()).b);
            e4(false);
            String str10 = n0Var.b;
            long j4 = ((f1) q0Var.getValue()).f36096a.f36161g;
            if (!((Boolean) this.f37522j.f31572f.invoke()).booleanValue()) {
                s4(new a1(strL2, string, SearchSubmitSource.Voice, str10, false));
                return;
            }
            S3();
            q0Var.l(null, f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, true, 16383));
            this.U = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchComposeViewModel$submitVoiceResult$1(this, string, str10, j4, strL2, null), 3);
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.i0) {
            in.swiggy.android.compose.search.core.i0 i0Var = (in.swiggy.android.compose.search.core.i0) o0Var;
            mVar.s(i0Var.f36113a, i0Var.b);
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.f0) {
            in.swiggy.android.compose.search.core.f0 f0Var4 = (in.swiggy.android.compose.search.core.f0) o0Var;
            f1 f1Var9 = (f1) q0Var.getValue();
            in.swiggy.android.compose.search.result.f0 f0Var5 = f1Var9.f36101g;
            z0 z0Var4 = f1Var9.f36096a;
            if (f0Var5 != null && Intrinsics.e(f1Var9.b, c1Var) && Intrinsics.e(f1Var9.f36103i, f0Var4.f36095a) && f0Var5.f36591a == f0Var4.b) {
                g0 g0Var = f0Var5.b;
                if (Intrinsics.e(z0Var4.f36156a, g0Var.f36864a)) {
                    return;
                }
                this.v++;
                z0 z0Var5 = f1Var9.f36096a;
                String str11 = g0Var.f36864a;
                q0Var.l(null, f1.a(f1Var9, z0.a(z0Var5, str11, g0Var.b, false, false, str11.length() > 0, this.v, z0Var4.f36161g + 1, 12), null, false, null, null, null, null, null, null, 0L, null, null, false, 32766));
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.e0) {
            in.swiggy.android.compose.search.core.e0 e0Var = (in.swiggy.android.compose.search.core.e0) o0Var;
            b0 b0Var = e0Var.f36090a;
            mVar.c(b0Var, e0Var.b, e0Var.f36091c);
            if (this.C) {
                mVar.u(b0Var, e0Var.f36093e);
                mVar.A(b0Var, e0Var.f36092d, e0Var.f36094f);
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.h) {
            if (this.C) {
                mVar.t(((in.swiggy.android.compose.search.core.h) o0Var).f36110a);
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.k0) {
            if (this.C) {
                mVar.i(((in.swiggy.android.compose.search.core.k0) o0Var).f36117a);
                return;
            }
            return;
        }
        if (o0Var instanceof l0) {
            if (this.C) {
                mVar.k(((l0) o0Var).f36119a);
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.b0) {
            in.swiggy.android.compose.search.core.b0 b0Var2 = (in.swiggy.android.compose.search.core.b0) o0Var;
            mVar.M(b0Var2.f36081a, b0Var2.b);
            return;
        }
        if (o0Var instanceof j0) {
            in.swiggy.android.widget.compose.kit.h0 h0Var = ((j0) o0Var).f36115a;
            mVar.getClass();
            h0Var.getClass();
            q0 q0Var5 = mVar.c0;
            if (q0Var5.getValue() == h0Var) {
                q0Var5.k(null);
                return;
            }
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.g0) {
            mVar.Q((in.swiggy.android.compose.search.core.g0) o0Var);
            return;
        }
        if (o0Var instanceof c0) {
            c0 c0Var = (c0) o0Var;
            mVar.w(c0Var.f36084a, c0Var.b);
            return;
        }
        if (o0Var instanceof in.swiggy.android.compose.search.core.d0) {
            in.swiggy.android.compose.search.core.d0 d0Var = (in.swiggy.android.compose.search.core.d0) o0Var;
            mVar.x(d0Var.f36087a, d0Var.b);
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.m0.f36121a)) {
            i4(SearchBackSource.Toolbar);
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.q.f36138a)) {
            i4(SearchBackSource.Hardware);
            return;
        }
        if (o0Var.equals(in.swiggy.android.compose.search.core.u.f36146a)) {
            e4(true);
            return;
        }
        if (!o0Var.equals(in.swiggy.android.compose.search.core.i.f36112a)) {
            if (!o0Var.equals(in.swiggy.android.compose.search.core.o.f36124a)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                if (((f1) q0Var.getValue()).f36100f) {
                    q0Var.l(null, f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 32735));
                    return;
                }
                return;
            }
        }
        f1 f1Var10 = (f1) q0Var.getValue();
        SearchRoute searchRoute = this.t;
        if (nh.b(searchRoute) && searchRoute.f34588e && !searchRoute.f34594k) {
            e1 e1Var5 = f1Var10.b;
            z0 z0Var6 = f1Var10.f36096a;
            if (Intrinsics.e(e1Var5, e1Var2) && StringsKt.T(z0Var6.f36156a)) {
                SearchBackSource searchBackSource = SearchBackSource.Backdrop;
                SearchAnalyticsScreen searchAnalyticsScreen = SearchAnalyticsScreen.PreSearch;
                String str12 = z0Var6.b;
                String strY3 = Y3();
                String lowerCase = this.t.b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                n4(new in.swiggy.android.compose.search.contract.a(searchBackSource, searchAnalyticsScreen, str12, strY3, lowerCase));
                X3();
            }
        }
    }

    public final void l4(String str) {
        if (this.x) {
            return;
        }
        q0 q0Var = this.Z;
        if (Intrinsics.e(((f1) q0Var.getValue()).f36096a.b, str)) {
            if (str.length() != 0 || !Intrinsics.e(((f1) q0Var.getValue()).b, c1.f36085a)) {
                f4();
            } else if (this.s == SearchStackBehaviour.Default) {
                r4();
            }
        }
    }

    public final void m4() throws Throwable {
        q0 q0Var = this.Z;
        f1 f1Var = (f1) q0Var.getValue();
        this.u = false;
        this.Y = null;
        this.U1.e();
        long j2 = this.v + 1;
        this.v = j2;
        z0 z0Var = f1Var.f36096a;
        z0 z0VarA = z0.a(z0Var, "", "", false, false, false, j2, z0Var.f36161g + 1, 12);
        b1 b1Var = b1.f36082a;
        f1 f1VarA = f1.a(f1Var, z0VarA, b1Var, false, null, null, null, null, null, null, 0L, null, null, false, 32700);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
        this.C1.i(b1Var);
        q4(j4());
        e4(false);
    }

    public final void n4(in.swiggy.android.compose.search.contract.m mVar) {
        if (nh.b(this.t)) {
            try {
                kotlin.k kVar = Result.b;
                this.f37521i.b(mVar);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
    }

    public final void o4() {
        this.A = false;
        q0 q0Var = this.Z;
        f1 f1VarA = f1.a((f1) q0Var.getValue(), z0.a(((f1) q0Var.getValue()).f36096a, null, null, false, true, false, 0L, 0L, 119), null, false, null, null, null, null, null, null, 0L, null, null, false, 32766);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        long j2 = this.w + 1;
        this.w = j2;
        w0 w0Var = new w0(j2);
        kotlinx.coroutines.channels.b bVar = this.x1;
        bVar.g(w0Var);
        bVar.g(new x0(j2));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        io.reactivex.disposables.b bVar;
        in.swiggy.android.commonapp.search.compose.result.d0 d0Var = this.f37523k;
        in.swiggy.android.compose.search.presearch.g gVar = this.C1;
        u uVar = this.U1;
        S3();
        q0 q0Var = this.Z;
        f1 f1VarA = f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 32703);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        try {
            this.p0.K();
            try {
                io.reactivex.internal.disposables.a aVar = d0Var.n;
                bVar = aVar instanceof io.reactivex.disposables.b ? (io.reactivex.disposables.b) aVar : null;
                if (bVar != null) {
                    bVar.dispose();
                }
            } finally {
                uVar.r();
                gVar.l();
                super.onCleared();
            }
        } catch (Throwable th) {
            try {
                io.reactivex.internal.disposables.a aVar2 = d0Var.n;
                bVar = aVar2 instanceof io.reactivex.disposables.b ? (io.reactivex.disposables.b) aVar2 : null;
                if (bVar != null) {
                    bVar.dispose();
                }
                throw th;
            } finally {
                uVar.r();
                gVar.l();
                super.onCleared();
            }
        }
    }

    public final boolean p4(f1 f1Var) {
        if (!nh.b(this.t)) {
            return false;
        }
        in.swiggy.android.compose.search.result.f0 f0Var = f1Var.f36101g;
        e1 e1Var = f1Var.b;
        if (f0Var == null) {
            return false;
        }
        if (Intrinsics.e(e1Var, c1.f36085a)) {
            return true;
        }
        return Intrinsics.e(e1Var, d1.f36088a) && this.s == SearchStackBehaviour.Default;
    }

    public final void q4(String str) {
        q0 q0Var = this.Z;
        f1 f1VarA = f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, str, null, 0L, null, null, false, 32255);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
    }

    public final void r4() {
        in.swiggy.android.compose.search.result.f0 f0Var;
        b0 b0Var;
        RequestContextMetadata contextMetadata;
        if (!this.C || this.x) {
            return;
        }
        q0 q0Var = this.Z;
        e1 e1Var = ((f1) q0Var.getValue()).b;
        c1 c1Var = c1.f36085a;
        if (!Intrinsics.e(e1Var, c1Var) || this.s != SearchStackBehaviour.Default || (f0Var = ((f1) q0Var.getValue()).f36101g) == null || (b0Var = f0Var.f36592c) == null) {
            return;
        }
        o oVar = this.f37524l;
        in.swiggy.android.compose.search.result.overlays.r0 r0Var = (in.swiggy.android.compose.search.result.overlays.r0) oVar.f31663k.f87960a.getValue();
        if (r0Var == null) {
            return;
        }
        oVar.getClass();
        if (oVar.d(r0Var) && oVar.f31655c.a() && !oVar.f31660h.isEmpty()) {
            AnalyticsData analyticsData = ((in.swiggy.android.feature.search.presearchquery.h) CollectionsKt.U(oVar.f31660h)).f79579f;
            String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
            if (analyticsData != null && impressionObjectName != null) {
                in.swiggy.android.analytics.interfaces.a aVar = oVar.b;
                String screenName = analyticsData.getScreenName();
                String strB0 = CollectionsKt.b0(oVar.f31660h, "~", null, null, new in.swiggy.android.analytics.thirdparty.moengage.a(26), 30);
                String context = analyticsData.getContext();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = oVar.f31659g;
                String requestId = (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null) ? null : contextMetadata.getRequestId();
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = oVar.f31659g;
                String widgetId = bVar2 != null ? bVar2.getWidgetId() : null;
                aVar2.getClass();
                aVar.a(aVar.s(screenName, impressionObjectName, strB0, 9999, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
            }
            if (this.x || !this.C) {
                return;
            }
            in.swiggy.android.compose.search.result.f0 f0Var2 = ((f1) q0Var.getValue()).f36101g;
            if ((f0Var2 != null ? f0Var2.f36592c : null) == b0Var && Intrinsics.e(((f1) q0Var.getValue()).b, c1Var) && oVar.f31663k.f87960a.getValue() == r0Var) {
                q0 q0Var2 = this.J;
                if (q0Var2.getValue() != null) {
                    return;
                }
                this.N = b0Var;
                q0Var2.getClass();
                q0Var2.l(null, r0Var);
                Boolean bool = Boolean.TRUE;
                q0 q0Var3 = this.L;
                q0Var3.getClass();
                q0Var3.l(null, bool);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    public final void s4(a1 a1Var) throws Throwable {
        if (a1Var.f36077c != SearchSubmitSource.Voice) {
            S3();
        }
        if (a1Var.f36077c == SearchSubmitSource.Route || StringsKt.T(a1Var.b)) {
            return;
        }
        long j2 = this.B + 1;
        this.B = j2;
        String strY3 = a1Var.f36078d;
        if (strY3 == null) {
            strY3 = Y3();
        } else {
            if (StringsKt.T(strY3)) {
                strY3 = null;
            }
            if (strY3 == null) {
                strY3 = Y3();
            }
        }
        String str = strY3;
        q0 q0Var = this.Z;
        g0 g0Var = new g0(((f1) q0Var.getValue()).f36096a.f36156a, a1Var.b, str, a1Var.f36077c, null, a1Var.f36079e, 16);
        b0 b0VarA = this.f37522j.a(g0Var, null);
        if (b0VarA == null) {
            return;
        }
        f1 f1Var = (f1) q0Var.getValue();
        String strY4 = Y3();
        e1 e1Var = f1Var.b;
        c1 c1Var = c1.f36085a;
        if (!Intrinsics.e(e1Var, c1Var)) {
            this.Y = new m(f1Var, strY4);
            this.U1.p();
        }
        q4(str);
        this.p0.h();
        f1 f1VarA = f1.a((f1) q0Var.getValue(), null, c1Var, false, null, null, new in.swiggy.android.compose.search.result.f0(j2, g0Var, b0VarA), null, null, null, 0L, null, null, false, 30653);
        q0Var.getClass();
        q0Var.l(null, f1VarA);
        in.swiggy.android.compose.search.result.m.d(this.p0, false, false, false, false, 31);
        this.C1.i(c1Var);
    }

    public final void t4(a1 a1Var) throws Throwable {
        boolean z;
        boolean z2;
        if (this.x) {
            return;
        }
        SearchSubmitSource searchSubmitSource = a1Var.f36077c;
        if ((searchSubmitSource == SearchSubmitSource.Suggestion || searchSubmitSource == SearchSubmitSource.Ime) && !StringsKt.T(a1Var.b)) {
            String strL = in.swiggy.android.widget.grid.meals.view.di.a.L(a1Var.f36076a);
            this.v++;
            String str = a1Var.f36078d;
            if (str != null) {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str != null) {
                    q4(str);
                }
            }
            q0 q0Var = this.Z;
            f1 f1Var = (f1) q0Var.getValue();
            z0 z0Var = ((f1) q0Var.getValue()).f36096a;
            String string = StringsKt.u0(strL).toString();
            if (strL.length() > 0) {
                z = true;
                z2 = false;
            } else {
                z = false;
                z2 = false;
            }
            q0Var.l(null, f1.a(f1Var, z0.a(z0Var, strL, string, false, false, z, this.v, ((f1) q0Var.getValue()).f36096a.f36161g + 1, 12), null, false, null, null, null, null, null, null, 0L, null, null, false, 32766));
            this.C1.i(((f1) q0Var.getValue()).b);
            f4();
            e4(false);
            s4(a1Var);
        }
    }

    public final void u4() {
        f1 f1Var = (f1) this.Z.getValue();
        this.p0.B(this.C && !this.x && Intrinsics.e(f1Var.b, c1.f36085a) && f1Var.f36101g != null);
    }
}
