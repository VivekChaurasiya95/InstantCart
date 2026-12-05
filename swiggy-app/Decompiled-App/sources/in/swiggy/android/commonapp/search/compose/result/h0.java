package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.lottieloader.ScreenName;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.lottieloader.k f31562a;
    public final in.swiggy.android.widget.searchlanding.loading.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FilterUiType f31563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.searchresults.aisearchloader.f f31564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.searchresults.aisearchloader.g f31565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f31566f;

    public h0(in.swiggy.android.lottieloader.k kVar, in.swiggy.android.widget.searchlanding.loading.compose.factory.a aVar, FilterUiType filterUiType, in.swiggy.android.searchresults.aisearchloader.f fVar, in.swiggy.android.searchresults.aisearchloader.g gVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        kVar.getClass();
        gVar.getClass();
        jVar.getClass();
        this.f31562a = kVar;
        this.b = aVar;
        this.f31563c = filterUiType;
        this.f31564d = fVar;
        this.f31565e = gVar;
        this.f31566f = jVar;
    }

    public static void c(in.swiggy.android.mvvm.base.a aVar) {
        if (aVar instanceof in.swiggy.android.lottieloader.l) {
            in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) aVar;
            try {
                kotlin.k kVar = Result.b;
                lVar.onDestroy();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        try {
            kotlin.k kVar3 = Result.b;
            aVar.onRelease();
        } catch (Throwable th2) {
            kotlin.k kVar4 = Result.b;
            new Result.Failure(th2);
        }
    }

    public final in.swiggy.android.compose.search.result.loading.g a(boolean z) throws Throwable {
        String str;
        in.swiggy.android.widget.searchlanding.loading.compose.d dVar;
        boolean z2 = true;
        boolean z3 = false;
        in.swiggy.android.compose.search.result.loading.f fVar = new in.swiggy.android.compose.search.result.loading.f(this.f31563c == FilterUiType.Old || !z);
        try {
            in.swiggy.android.mvvm.base.a aVarA = this.f31562a.a(ScreenName.SEARCH_RESULT_FOOD, -1, new in.swiggy.android.accounts.components.ui.header.c(fVar, 15));
            try {
                try {
                    if (!(aVarA instanceof in.swiggy.android.lottieloader.l)) {
                        c(aVarA);
                        return fVar;
                    }
                    ((in.swiggy.android.lottieloader.l) aVarA).init();
                    String str2 = (String) ((in.swiggy.android.lottieloader.l) aVarA).f55617g.b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    Integer num = (Integer) ((in.swiggy.android.lottieloader.l) aVarA).f55618h.b;
                    int iIntValue = num != null ? num.intValue() : 0;
                    Integer num2 = (Integer) ((in.swiggy.android.lottieloader.l) aVarA).f55619i.b;
                    int iIntValue2 = num2 != null ? num2.intValue() : -1;
                    if (((in.swiggy.android.lottieloader.l) aVarA).f55622l.b) {
                        str = (String) ((in.swiggy.android.lottieloader.l) aVarA).q.b;
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = null;
                    }
                    if (((in.swiggy.android.lottieloader.l) aVarA).f55620j.b && !StringsKt.T(str2)) {
                        dVar = new in.swiggy.android.widget.searchlanding.loading.compose.d(str2, 0, iIntValue2, str);
                    } else {
                        if (!((in.swiggy.android.lottieloader.l) aVarA).f55621k.b || iIntValue == 0) {
                            c(aVarA);
                            return fVar;
                        }
                        dVar = new in.swiggy.android.widget.searchlanding.loading.compose.d("", iIntValue, iIntValue2, str);
                    }
                    in.swiggy.android.widget.compose.kit.h0 h0VarA = this.b.a(dVar, new in.swiggy.android.analytics.thirdparty.moengage.a(22));
                    if (str != null) {
                        h0VarA = d((in.swiggy.android.lottieloader.l) aVarA, dVar, h0VarA);
                    } else {
                        z2 = false;
                    }
                    try {
                        in.swiggy.android.compose.search.result.loading.e eVar = new in.swiggy.android.compose.search.result.loading.e(h0VarA);
                        if (!z2) {
                            c(aVarA);
                        }
                        return eVar;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception e3) {
                        e = e3;
                        z3 = z2;
                        in.swiggy.android.commons.utils.w.l("LottieLoaderViewModel", e);
                        if (!z3) {
                            c(aVarA);
                        }
                        return fVar;
                    } catch (Throwable th) {
                        th = th;
                        z3 = z2;
                        if (!z3) {
                            c(aVarA);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (CancellationException e4) {
                throw e4;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (CancellationException e6) {
            throw e6;
        } catch (Exception e7) {
            in.swiggy.android.commons.utils.w.l("LottieLoaderViewModel", e7);
            return fVar;
        }
    }

    public final in.swiggy.android.compose.search.result.loading.g b(boolean z, boolean z2) {
        if (!z2) {
            return a(z);
        }
        this.f31565e.a();
        return new in.swiggy.android.compose.search.result.loading.d(new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new d(this.f31564d.a(), this.f31566f))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534));
    }

    public final in.swiggy.android.widget.compose.kit.h0 d(in.swiggy.android.lottieloader.l lVar, in.swiggy.android.widget.searchlanding.loading.compose.d dVar, in.swiggy.android.widget.compose.kit.h0 h0Var) {
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.searchlanding.loading.compose.f(dVar));
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        g0 g0Var = new g0(ref$BooleanRef, q0VarA, dVar, lVar);
        in.swiggy.android.widget.compose.kit.h0 h0Var2 = new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(q0VarA), h0Var.t, h0Var.u, null, null, null, false, null, null, null, null, null, new androidx.compose.animation.core.j0(ref$BooleanRef, this, h0Var, lVar, g0Var), null, null, null, 61432);
        lVar.q.z(g0Var);
        return h0Var2;
    }
}
