package in.swiggy.android.imCart;

import android.content.Context;
import android.webkit.WebView;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.HashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static dagger.a f52491a;
    public static dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.analytics.newrelic.b f52492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static dagger.a f52493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f52494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.concurrent.futures.q f52495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlinx.coroutines.sync.c f52496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f52497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile long f52498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static u1 f52499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static WebView f52500k;

    static {
        androidx.compose.ui.text.font.n nVar = new androidx.compose.ui.text.font.n(kotlinx.coroutines.a0.f87708a, 5);
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        f52495f = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a).plus(nVar));
        f52496g = kotlinx.coroutines.sync.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0092 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:40:0x008c, B:42:0x0092, B:39:0x0084), top: B:54:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ContinuationImpl continuationImpl) throws Throwable {
        UrlPreheatingObject$internalCleanup$1 urlPreheatingObject$internalCleanup$1;
        kotlinx.coroutines.sync.a aVar;
        int i2;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        Object failure;
        Throwable thA;
        if (continuationImpl instanceof UrlPreheatingObject$internalCleanup$1) {
            urlPreheatingObject$internalCleanup$1 = (UrlPreheatingObject$internalCleanup$1) continuationImpl;
            int i3 = urlPreheatingObject$internalCleanup$1.f51994d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                urlPreheatingObject$internalCleanup$1.f51994d = i3 - Integer.MIN_VALUE;
            } else {
                urlPreheatingObject$internalCleanup$1 = new UrlPreheatingObject$internalCleanup$1(continuationImpl);
            }
        } else {
            urlPreheatingObject$internalCleanup$1 = new UrlPreheatingObject$internalCleanup$1(continuationImpl);
        }
        Object obj = urlPreheatingObject$internalCleanup$1.f51993c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = urlPreheatingObject$internalCleanup$1.f51994d;
        try {
            if (i4 == 0) {
                kotlin.l.b(obj);
                aVar = f52496g;
                urlPreheatingObject$internalCleanup$1.f51992a = aVar;
                urlPreheatingObject$internalCleanup$1.b = 0;
                urlPreheatingObject$internalCleanup$1.f51994d = 1;
                if (aVar.a(urlPreheatingObject$internalCleanup$1) != coroutineSingletons) {
                    i2 = 0;
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = urlPreheatingObject$internalCleanup$1.f51992a;
                try {
                    kotlin.l.b(obj);
                    failure = Unit.f87273a;
                    kotlin.k kVar = Result.b;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    } catch (Throwable th3) {
                        kotlinx.coroutines.sync.a aVar3 = aVar2;
                        th = th3;
                        aVar = aVar3;
                        aVar.e(null);
                        throw th;
                    }
                }
                thA = Result.a(failure);
                if (thA != null) {
                    in.swiggy.android.commons.utils.w.l("UrlPreheatingManager", thA);
                }
                aVar = aVar2;
                f52500k = null;
                f52497h = false;
                f52498i = 0L;
                Unit unit = Unit.f87273a;
                aVar.e(null);
                return unit;
            }
            i2 = urlPreheatingObject$internalCleanup$1.b;
            kotlinx.coroutines.sync.a aVar4 = urlPreheatingObject$internalCleanup$1.f51992a;
            kotlin.l.b(obj);
            aVar = aVar4;
            u1 u1Var = f52499j;
            if (u1Var != null) {
                u1Var.e(null);
            }
            f52499j = null;
            WebView webView = f52500k;
            if (webView != null) {
                try {
                    kotlin.k kVar3 = Result.b;
                    kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                    kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                    UrlPreheatingObject$internalCleanup$2$1$1$1 urlPreheatingObject$internalCleanup$2$1$1$1 = new UrlPreheatingObject$internalCleanup$2$1$1$1(webView, null);
                    urlPreheatingObject$internalCleanup$1.f51992a = aVar;
                    urlPreheatingObject$internalCleanup$1.b = i2;
                    urlPreheatingObject$internalCleanup$1.f51994d = 2;
                    if (kotlinx.coroutines.n.D(dVar, urlPreheatingObject$internalCleanup$2$1$1$1, urlPreheatingObject$internalCleanup$1) != coroutineSingletons) {
                        aVar2 = aVar;
                        failure = Unit.f87273a;
                        kotlin.k kVar4 = Result.b;
                        thA = Result.a(failure);
                        if (thA != null) {
                            in.swiggy.android.commons.utils.w.l("UrlPreheatingManager", thA);
                        }
                        aVar = aVar2;
                    }
                    return coroutineSingletons;
                } catch (Throwable th4) {
                    aVar2 = aVar;
                    th = th4;
                    kotlin.k kVar5 = Result.b;
                    failure = new Result.Failure(th);
                }
            }
            f52500k = null;
            f52497h = false;
            f52498i = 0L;
            Unit unit2 = Unit.f87273a;
            aVar.e(null);
            return unit2;
        } catch (Throwable th5) {
            th = th5;
            aVar.e(null);
            throw th;
        }
    }

    public static final boolean b() {
        dagger.a aVar = f52491a;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        t0 t0VarN = in.swiggy.android.widget.grid.meals.view.di.a.n((IFeatureFlags) obj);
        dagger.a aVar2 = f52493d;
        if (aVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        return t0VarN.a() && in.swiggy.android.widget.grid.meals.view.di.a.o((in.swiggy.android.repositories.interfaces.b) obj2).equalsIgnoreCase("true");
    }

    public static void c() {
        kotlinx.coroutines.n.w(f52495f, null, null, new UrlPreheatingObject$preheatUrl$1(null), 3);
    }

    public static void d(String str, String str2, String str3) {
        HashMap mapP = androidx.compose.ui.unit.a.p("im_cart_preheat_nr_event_type", str);
        if (str2 != null) {
            mapP.put("im_cart_preheat_nr_event_description", str2);
        }
        if (str3 != null) {
            mapP.put("im_cart_preheat_nr_event_error_code", str3);
        }
        in.swiggy.android.analytics.newrelic.b bVar = f52492c;
        if (bVar != null) {
            bVar.a("im_cart_preheat_nr", mapP);
        } else {
            Intrinsics.l("newRelicPerformanceUtils");
            throw null;
        }
    }

    public static u1 e() {
        return kotlinx.coroutines.n.w(f52495f, null, null, new UrlPreheatingObject$safeCleanup$1(), 3);
    }
}
