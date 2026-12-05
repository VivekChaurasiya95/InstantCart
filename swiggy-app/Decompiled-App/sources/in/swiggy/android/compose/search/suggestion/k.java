package in.swiggy.android.compose.search.suggestion;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonapp.search.compose.suggestion.f0;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.nh;
import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.compose.search.core.a1;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.compose.search.core.z0;
import in.swiggy.android.dagger.t9;
import in.swiggy.android.dagger.u9;
import in.swiggy.android.dagger.v9;
import in.swiggy.android.dagger.w9;
import in.swiggy.android.widget.compose.kit.b2;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w9 f37581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.analytics.c f37582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v9 f37583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SearchRoute f37584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p0 f37585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f37586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f37587j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f37588k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f37589l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Long f37590m;
    public long n;
    public boolean o;
    public j p;
    public final q0 q;
    public final kotlinx.coroutines.channels.b r;
    public final kotlinx.coroutines.flow.b s;
    public final kotlinx.coroutines.flow.d0 t;
    public final u u;
    public final e0 v;

    public k(in.swiggy.android.commonapp.search.compose.suggestion.e0 e0Var, f0 f0Var, in.swiggy.android.commonapp.search.compose.suggestion.g gVar, w9 w9Var, in.swiggy.android.commonapp.search.compose.suggestion.f fVar, in.swiggy.android.commonapp.search.compose.suggestion.d dVar, u9 u9Var, t9 t9Var, in.swiggy.android.commonapp.search.compose.analytics.c cVar, in.swiggy.android.commonapp.search.compose.location.a aVar, v9 v9Var, b2 b2Var) {
        e0Var.getClass();
        f0Var.getClass();
        gVar.getClass();
        w9Var.getClass();
        fVar.getClass();
        dVar.getClass();
        u9Var.getClass();
        t9Var.getClass();
        cVar.getClass();
        aVar.getClass();
        v9Var.getClass();
        b2Var.getClass();
        this.f37581d = w9Var;
        this.f37582e = cVar;
        this.f37583f = v9Var;
        this.q = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(-2, 6, null);
        this.r = bVarA;
        this.s = kotlinx.coroutines.flow.i.r(bVarA);
        this.t = b2Var.b;
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        final int i2 = 0;
        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.compose.search.suggestion.g
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                k kVar = this.b;
                switch (i3) {
                    case 0:
                        SearchRoute searchRoute = kVar.f37584g;
                        String str = searchRoute != null ? searchRoute.f34586c : null;
                        return str == null ? "" : str;
                    default:
                        SearchRoute searchRoute2 = kVar.f37584g;
                        if (searchRoute2 != null) {
                            return searchRoute2.f34596m;
                        }
                        return null;
                }
            }
        };
        Function1 function1 = new Function1(this) { // from class: in.swiggy.android.compose.search.suggestion.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                k kVar = this.b;
                switch (i3) {
                    case 0:
                        a1 a1Var = (a1) obj;
                        a1Var.getClass();
                        kVar.T3(new d(a1Var));
                        break;
                    case 1:
                        ((String) obj).getClass();
                        kVar.f37587j = kVar.f37586i;
                        break;
                    default:
                        String str = (String) obj;
                        str.getClass();
                        kVar.T3(new c(str));
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i3 = 1;
        final int i4 = 2;
        u uVar = new u(viewModelScope, e0Var, f0Var, gVar, w9Var, fVar, dVar, u9Var, t9Var, cVar, function0, function1, new Function1(this) { // from class: in.swiggy.android.compose.search.suggestion.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i3;
                k kVar = this.b;
                switch (i5) {
                    case 0:
                        a1 a1Var = (a1) obj;
                        a1Var.getClass();
                        kVar.T3(new d(a1Var));
                        break;
                    case 1:
                        ((String) obj).getClass();
                        kVar.f37587j = kVar.f37586i;
                        break;
                    default:
                        String str = (String) obj;
                        str.getClass();
                        kVar.T3(new c(str));
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(this) { // from class: in.swiggy.android.compose.search.suggestion.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                k kVar = this.b;
                switch (i5) {
                    case 0:
                        a1 a1Var = (a1) obj;
                        a1Var.getClass();
                        kVar.T3(new d(a1Var));
                        break;
                    case 1:
                        ((String) obj).getClass();
                        kVar.f37587j = kVar.f37586i;
                        break;
                    default:
                        String str = (String) obj;
                        str.getClass();
                        kVar.T3(new c(str));
                        break;
                }
                return Unit.f87273a;
            }
        }, true, new Function0(this) { // from class: in.swiggy.android.compose.search.suggestion.g
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                k kVar = this.b;
                switch (i5) {
                    case 0:
                        SearchRoute searchRoute = kVar.f37584g;
                        String str = searchRoute != null ? searchRoute.f34586c : null;
                        return str == null ? "" : str;
                    default:
                        SearchRoute searchRoute2 = kVar.f37584g;
                        if (searchRoute2 != null) {
                            return searchRoute2.f34596m;
                        }
                        return null;
                }
            }
        });
        this.u = uVar;
        this.v = uVar.C;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchAutoSuggestViewModel$1(aVar, this, null), 3);
    }

    public final void R3() {
        u1 u1Var;
        j jVar = this.p;
        if (jVar != null && (u1Var = jVar.f37580e) != null) {
            u1Var.e(null);
        }
        this.p = null;
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.q;
        q0Var.getClass();
        q0Var.l(null, bool);
        if (jVar != null) {
            U3(jVar, false);
        }
    }

    public final void S3() {
        p0 p0Var;
        Object failure;
        p0 p0Var2 = this.f37585h;
        if (p0Var2 != null && this.f37588k && Intrinsics.e(p0Var2.b, d1.f36088a)) {
            long j2 = p0Var2.f36135k;
            long j3 = this.n;
            if (j2 <= j3) {
                if (j3 <= j2) {
                    j2 = j3;
                }
                this.n = j2;
                return;
            }
            this.n = j2;
            if (W3() && (p0Var = this.f37585h) != null) {
                String str = p0Var.f36133i;
                z0 z0Var = p0Var.f36126a;
                v9 v9Var = this.f37583f;
                try {
                    kotlin.k kVar = Result.b;
                    failure = v9Var.a();
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object zVar = new z(false, false, false);
                if (failure instanceof Result.Failure) {
                    failure = zVar;
                }
                z zVar2 = (z) failure;
                u uVar = this.u;
                r rVar = (r) uVar.C.f87960a.getValue();
                boolean z = zVar2.f37618c;
                boolean z2 = zVar2.b;
                boolean z3 = z && (rVar instanceof p);
                boolean z4 = z && uVar.y;
                if (uVar.A || uVar.t == null || !zVar2.f37617a || z2 || z4 || z3) {
                    String str2 = z0Var.b;
                    boolean zT = StringsKt.T(str2);
                    a aVar = a.f37554a;
                    if (zT) {
                        R3();
                        uVar.c();
                        T3(aVar);
                        return;
                    }
                    boolean z5 = rVar instanceof p;
                    in.swiggy.android.commonapp.search.compose.analytics.c cVar = this.f37582e;
                    if (!z5) {
                        try {
                            cVar.b(new in.swiggy.android.compose.search.contract.b(str2, str));
                        } catch (Throwable th2) {
                            kotlin.k kVar3 = Result.b;
                            new Result.Failure(th2);
                        }
                        uVar.c();
                        T3(aVar);
                        if (z4) {
                            V3(p0Var, true);
                            return;
                        } else {
                            if (z2 && uVar.q()) {
                                return;
                            }
                            V3(p0Var, false);
                            return;
                        }
                    }
                    if (this.p != null) {
                        return;
                    }
                    try {
                        cVar.b(new in.swiggy.android.compose.search.contract.b(str2, str));
                    } catch (Throwable th3) {
                        kotlin.k kVar4 = Result.b;
                        new Result.Failure(th3);
                    }
                    T3(aVar);
                    j jVar = new j(z0Var.f36161g, ((p) rVar).f37597a, z0Var.b, p0Var.f36132h);
                    this.p = jVar;
                    Boolean bool = Boolean.TRUE;
                    q0 q0Var = this.q;
                    q0Var.getClass();
                    q0Var.l(null, bool);
                    U3(jVar, true);
                    jVar.f37580e = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchAutoSuggestViewModel$onImeSearch$2(this, jVar, null), 3);
                }
            }
        }
    }

    public final void T3(e eVar) {
        p0 p0Var;
        if (W3() && (p0Var = this.f37585h) != null) {
            this.r.g(new f(p0Var.f36132h, p0Var.f36133i, p0Var.f36126a.f36161g, eVar));
        }
    }

    public final void U3(j jVar, boolean z) {
        p0 p0Var = this.f37585h;
        if (p0Var == null) {
            return;
        }
        this.r.g(new f(p0Var.f36132h, p0Var.f36133i, p0Var.f36126a.f36161g, new b(jVar.f37578c, jVar.b, z)));
    }

    public final void V3(p0 p0Var, boolean z) {
        this.u.c();
        z0 z0Var = p0Var.f36126a;
        T3(new d(new a1(z0Var.f36156a, z0Var.b, SearchSubmitSource.Ime, p0Var.f36133i, z)));
    }

    public final boolean W3() {
        SearchRoute searchRoute;
        if (this.o || !this.f37588k) {
            return false;
        }
        p0 p0Var = this.f37585h;
        if (!Intrinsics.e(p0Var != null ? p0Var.b : null, d1.f36088a) || (searchRoute = this.f37584g) == null) {
            return false;
        }
        Set set = nh.f35316a;
        return nh.a(searchRoute.b);
    }

    public final void X3(SearchRoute searchRoute, p0 p0Var) {
        searchRoute.getClass();
        String str = searchRoute.f34590g;
        p0Var.getClass();
        if (this.o || !Intrinsics.e(str, p0Var.f36132h)) {
            return;
        }
        SearchRoute searchRoute2 = this.f37584g;
        if (!Intrinsics.e(searchRoute2 != null ? searchRoute2.f34590g : null, str)) {
            R3();
            SearchRoute searchRoute3 = this.f37584g;
            if (searchRoute3 == null || !searchRoute.f34593j) {
                this.u.e();
                this.f37586i = null;
                this.f37587j = null;
                this.f37589l = false;
                this.f37590m = null;
                this.f37584g = searchRoute;
            } else {
                this.f37584g = SearchRoute.a(searchRoute3, null, searchRoute.f34590g, null, null, 16319);
            }
        }
        this.f37585h = p0Var;
        Y3();
        S3();
    }

    public final void Y3() {
        p0 p0Var;
        SearchRoute searchRoute;
        Object failure;
        String str;
        String str2;
        if (this.o || (p0Var = this.f37585h) == null) {
            return;
        }
        boolean zE = Intrinsics.e(p0Var.b, b1.f36082a);
        u uVar = this.u;
        if (!zE && (searchRoute = this.f37584g) != null) {
            Set set = nh.f35316a;
            if (nh.a(searchRoute.b)) {
                if (!W3()) {
                    R3();
                    Object value = uVar.C.f87960a.getValue();
                    p pVar = value instanceof p ? (p) value : null;
                    if (pVar != null) {
                        this.f37590m = Long.valueOf(pVar.f37597a);
                    }
                    uVar.p();
                    this.f37589l = false;
                    return;
                }
                String str3 = p0Var.f36126a.f36156a;
                String str4 = p0Var.f36133i;
                i iVar = new i(str3, str4);
                if (!iVar.equals(this.f37586i)) {
                    R3();
                    boolean z = this.f37589l;
                    this.f37586i = iVar;
                    this.f37590m = null;
                    if (z || !uVar.f(str3, str4)) {
                        uVar.n(str3, str4);
                    }
                } else if (!this.f37589l) {
                    Long l2 = this.f37590m;
                    this.f37590m = null;
                    if (!Intrinsics.e(this.f37587j, iVar) || uVar.A || uVar.t == null) {
                        uVar.n(str3, str4);
                    } else {
                        if (l2 != null) {
                            Object value2 = uVar.C.f87960a.getValue();
                            l lVar = value2 instanceof l ? (l) value2 : null;
                            if (lVar != null && lVar.f37591a == l2.longValue() && !uVar.A && (uVar.z instanceof l) && (str = uVar.t) != null && (str2 = uVar.u) != null) {
                                uVar.b(str, str2, null, false, SearchSuggestionRequestOrigin.Query);
                            }
                        }
                        w9 w9Var = this.f37581d;
                        try {
                            kotlin.k kVar = Result.b;
                            failure = w9Var.a();
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        in.swiggy.android.compose.search.contract.n nVar = (in.swiggy.android.compose.search.contract.n) (failure instanceof Result.Failure ? null : failure);
                        if (nVar != null) {
                            uVar.m(nVar);
                        }
                    }
                }
                this.f37589l = true;
                return;
            }
        }
        R3();
        uVar.e();
        this.f37586i = null;
        this.f37587j = null;
        this.f37589l = false;
        this.f37590m = null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        R3();
        this.o = true;
        this.u.r();
        this.r.f(null);
        super.onCleared();
    }
}
