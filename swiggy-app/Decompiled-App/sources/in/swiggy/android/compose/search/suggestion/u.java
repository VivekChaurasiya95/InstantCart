package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.commonapp.search.compose.suggestion.f0;
import in.swiggy.android.dagger.t9;
import in.swiggy.android.dagger.u9;
import in.swiggy.android.dagger.w9;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class u {
    public boolean A;
    public final q0 B;
    public final e0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f37602a;
    public final in.swiggy.android.commonapp.search.compose.suggestion.e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f37603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.suggestion.g f37604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w9 f37605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.suggestion.f f37606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.suggestion.d f37607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u9 f37608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t9 f37609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.analytics.c f37610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f37611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f37612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f37613m;
    public final Function1 n;
    public final boolean o;
    public final Function0 p;
    public long q;
    public g1 r;
    public g1 s;
    public String t;
    public String u;
    public in.swiggy.android.compose.search.contract.n v;
    public boolean w;
    public t x;
    public boolean y;
    public r z;

    public u(kotlinx.coroutines.d0 d0Var, in.swiggy.android.commonapp.search.compose.suggestion.e0 e0Var, f0 f0Var, in.swiggy.android.commonapp.search.compose.suggestion.g gVar, w9 w9Var, in.swiggy.android.commonapp.search.compose.suggestion.f fVar, in.swiggy.android.commonapp.search.compose.suggestion.d dVar, u9 u9Var, t9 t9Var, in.swiggy.android.commonapp.search.compose.analytics.c cVar, Function0 function0, Function1 function1, Function1 function2, Function1 function3, boolean z, Function0 function4) {
        d0Var.getClass();
        e0Var.getClass();
        f0Var.getClass();
        gVar.getClass();
        w9Var.getClass();
        fVar.getClass();
        dVar.getClass();
        u9Var.getClass();
        t9Var.getClass();
        function4.getClass();
        this.f37602a = d0Var;
        this.b = e0Var;
        this.f37603c = f0Var;
        this.f37604d = gVar;
        this.f37605e = w9Var;
        this.f37606f = fVar;
        this.f37607g = dVar;
        this.f37608h = u9Var;
        this.f37609i = t9Var;
        this.f37610j = cVar;
        this.f37611k = function0;
        this.f37612l = function1;
        this.f37613m = function2;
        this.n = function3;
        this.o = z;
        this.p = function4;
        this.w = true;
        n nVar = n.f37594a;
        this.z = nVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(nVar);
        this.B = q0VarA;
        this.C = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(u uVar, c0 c0Var, ContinuationImpl continuationImpl) {
        SearchSuggestionDelegate$requestSuggestions$1 searchSuggestionDelegate$requestSuggestions$1;
        if (continuationImpl instanceof SearchSuggestionDelegate$requestSuggestions$1) {
            searchSuggestionDelegate$requestSuggestions$1 = (SearchSuggestionDelegate$requestSuggestions$1) continuationImpl;
            int i2 = searchSuggestionDelegate$requestSuggestions$1.f37544c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchSuggestionDelegate$requestSuggestions$1.f37544c = i2 - Integer.MIN_VALUE;
            } else {
                searchSuggestionDelegate$requestSuggestions$1 = new SearchSuggestionDelegate$requestSuggestions$1(uVar, continuationImpl);
            }
        } else {
            searchSuggestionDelegate$requestSuggestions$1 = new SearchSuggestionDelegate$requestSuggestions$1(uVar, continuationImpl);
        }
        Object objG = searchSuggestionDelegate$requestSuggestions$1.f37543a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchSuggestionDelegate$requestSuggestions$1.f37544c;
        try {
            try {
                if (i3 == 0) {
                    kotlin.l.b(objG);
                    SearchSuggestionDelegate$requestSuggestions$2 searchSuggestionDelegate$requestSuggestions$2 = new SearchSuggestionDelegate$requestSuggestions$2(uVar, c0Var, null);
                    searchSuggestionDelegate$requestSuggestions$1.f37544c = 1;
                    objG = kotlinx.coroutines.f0.g(5000L, searchSuggestionDelegate$requestSuggestions$2, searchSuggestionDelegate$requestSuggestions$1);
                    if (objG == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i3 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(objG);
                }
                return (y) objG;
            } catch (TimeoutCancellationException | Exception unused) {
                return w.f37615a;
            }
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    public static void s(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = ((h0) it.next()).w;
            try {
                kotlin.k kVar = Result.b;
                g0Var.invoke();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
    }

    public static List v(r rVar) {
        if (rVar instanceof m) {
            return ((m) rVar).b;
        }
        if (rVar instanceof o) {
            return kotlin.collections.z.c(((o) rVar).b);
        }
        if (rVar instanceof p) {
            return kotlin.collections.z.c(((p) rVar).b);
        }
        if (Intrinsics.e(rVar, n.f37594a) || (rVar instanceof l)) {
            return EmptyList.f87280a;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public final void b(String str, String str2, in.swiggy.android.compose.search.contract.n nVar, boolean z, SearchSuggestionRequestOrigin searchSuggestionRequestOrigin) {
        q qVarI;
        in.swiggy.android.compose.search.contract.n nVarA;
        if (this.A) {
            return;
        }
        long j2 = this.q + 1;
        this.q = j2;
        this.t = str;
        this.u = str2;
        this.x = null;
        this.y = false;
        g1 g1Var = this.s;
        this.s = null;
        boolean z2 = this.o;
        Function1 function1 = this.f37613m;
        if (!z2) {
            t(n.f37594a);
            if (g1Var != null) {
                g1Var.e(null);
            }
            if (z) {
                function1.invoke(str);
                return;
            }
            return;
        }
        if (!l()) {
            t(i(j2, searchSuggestionRequestOrigin));
            if (g1Var != null) {
                g1Var.e(null);
            }
            if (z) {
                function1.invoke(str);
                return;
            }
            return;
        }
        try {
            in.swiggy.android.commonapp.search.compose.suggestion.f fVar = this.f37606f;
            boolean zH = h();
            fVar.getClass();
            qVarI = new p(j2, fVar.b.a(new in.swiggy.android.widget.searchsuggestion.loading.compose.j("search-suggestion-loading-" + j2, (in.swiggy.android.widget.searchsuggestion.loading.compose.i) fVar.f31772c.getF87262a(), zH, new in.swiggy.android.analytics.thirdparty.moengage.a(27))));
        } catch (Exception unused) {
            qVarI = i(j2, searchSuggestionRequestOrigin);
        }
        t(qVarI);
        if (g1Var != null) {
            g1Var.e(null);
        }
        if (z) {
            function1.invoke(str);
        }
        if (o(j2, str) && (qVarI instanceof p)) {
            if (nVar == null) {
                try {
                    nVarA = this.f37605e.a();
                } catch (Exception unused2) {
                    t(i(j2, searchSuggestionRequestOrigin));
                    return;
                }
            } else {
                nVarA = nVar;
            }
            this.v = nVarA;
            c0 c0Var = new c0(str, str2, nVarA, (String) this.p.invoke());
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            u1 u1VarW = kotlinx.coroutines.n.w(this.f37602a, null, CoroutineStart.LAZY, new SearchSuggestionDelegate$launchRequest$1(this, c0Var, ref$ObjectRef, j2, searchSuggestionRequestOrigin, null), 1);
            ref$ObjectRef.f87429a = u1VarW;
            this.s = u1VarW;
            u1VarW.start();
        }
    }

    public final void c() {
        if (this.A) {
            return;
        }
        d();
        g1 g1Var = this.s;
        this.s = null;
        if (g1Var != null) {
            g1Var.e(null);
        }
    }

    public final void d() {
        g1 g1Var = this.r;
        this.r = null;
        if (g1Var != null) {
            g1Var.e(null);
        }
    }

    public final void e() {
        if (this.A) {
            return;
        }
        j();
    }

    public final boolean f(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (this.A) {
            return false;
        }
        String string = StringsKt.u0(str).toString();
        if (string.length() == 0 || !this.f37604d.a(string)) {
            return false;
        }
        d();
        this.t = string;
        this.u = str2;
        b(string, str2, null, true, SearchSuggestionRequestOrigin.Query);
        return true;
    }

    public final void g(g1 g1Var, long j2, String str, String str2, SearchSuggestionRequestOrigin searchSuggestionRequestOrigin, boolean z) {
        if (k(g1Var, j2, str)) {
            this.x = null;
            this.y = false;
            q qVarI = i(j2, searchSuggestionRequestOrigin);
            if (!k(g1Var, j2, str)) {
                s(v(qVarI));
                return;
            }
            if (z) {
                u(str, str2, "", "");
            }
            this.s = null;
            t(qVarI);
        }
    }

    public final boolean h() {
        Object failure;
        if (this.w) {
            t9 t9Var = this.f37609i;
            try {
                kotlin.k kVar = Result.b;
                failure = Boolean.valueOf(t9Var.a());
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            if (((Boolean) failure).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final q i(long j2, SearchSuggestionRequestOrigin searchSuggestionRequestOrigin) {
        Object failure;
        try {
            in.swiggy.android.commonapp.search.compose.suggestion.d dVar = this.f37607g;
            String str = "search-suggestion-error-" + j2;
            Function0 function0 = this.f37611k;
            try {
                kotlin.k kVar = Result.b;
                failure = function0.invoke();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = "";
            }
            return new o(j2, dVar.a(str, searchSuggestionRequestOrigin, (String) failure, new s(this, j2, 0)), h());
        } catch (Exception unused) {
            return new l(j2);
        }
    }

    public final void j() {
        this.q++;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = true;
        this.x = null;
        this.y = false;
        g1 g1Var = this.r;
        this.r = null;
        g1 g1Var2 = this.s;
        this.s = null;
        t(n.f37594a);
        if (g1Var != null) {
            g1Var.e(null);
        }
        if (g1Var2 != null) {
            g1Var2.e(null);
        }
    }

    public final boolean k(g1 g1Var, long j2, String str) {
        return this.s == g1Var && o(j2, str);
    }

    public final boolean l() {
        Object failure;
        u9 u9Var = this.f37608h;
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(u9Var.a());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public final void m(in.swiggy.android.compose.search.contract.n nVar) {
        String str;
        String str2;
        nVar.getClass();
        if (!this.o || this.A || nVar.equals(this.v) || (str = this.t) == null || (str2 = this.u) == null) {
            return;
        }
        b(str, str2, nVar, false, SearchSuggestionRequestOrigin.LocationChange);
    }

    public final void n(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (this.A) {
            return;
        }
        d();
        String string = StringsKt.u0(str).toString();
        if (string.length() == 0) {
            e();
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        u1 u1VarW = kotlinx.coroutines.n.w(this.f37602a, null, CoroutineStart.LAZY, new SearchSuggestionDelegate$launchDebounce$1(this, ref$ObjectRef, string, str2, null), 1);
        ref$ObjectRef.f87429a = u1VarW;
        this.r = u1VarW;
        u1VarW.start();
    }

    public final boolean o(long j2, String str) {
        return !this.A && this.q == j2 && Intrinsics.e(this.t, str);
    }

    public final void p() {
        if (this.A) {
            return;
        }
        d();
        g1 g1Var = this.s;
        this.s = null;
        if (g1Var != null) {
            g1Var.e(null);
        }
        if (this.z instanceof p) {
            t(new l(this.q));
        }
    }

    public final boolean q() {
        t tVar = this.x;
        if (tVar == null || !o(tVar.f37600a, tVar.b)) {
            return false;
        }
        tVar.f37601c.invoke();
        return true;
    }

    public final void r() {
        if (this.A) {
            return;
        }
        this.A = true;
        j();
    }

    public final void t(r rVar) {
        g0 g0Var;
        List<h0> listV = v(this.z);
        List listV2 = v(rVar);
        this.z = rVar;
        q0 q0Var = this.B;
        q0Var.getClass();
        q0Var.l(null, rVar);
        for (h0 h0Var : listV) {
            List list = listV2;
            try {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((h0) it.next()) == h0Var) {
                            }
                        }
                    }
                }
                kotlin.k kVar = Result.b;
                g0Var.invoke();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
            g0Var = h0Var.w;
        }
    }

    public final void u(String str, String str2, String str3, String str4) {
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.commonapp.search.compose.analytics.c cVar = this.f37610j;
            if (cVar != null) {
                cVar.b(new in.swiggy.android.compose.search.contract.j(str, str2, str3, str4));
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }
}
