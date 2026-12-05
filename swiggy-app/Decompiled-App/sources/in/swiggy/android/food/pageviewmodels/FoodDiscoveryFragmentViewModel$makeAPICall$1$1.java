package in.swiggy.android.food.pageviewmodels;

import android.os.SystemClock;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.mndutils.navigation.c0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$makeAPICall$1$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {2760, 2765, 2773}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$makeAPICall$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f50871a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f50872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f50873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.b f50874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f50875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f50876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ApiSource f50877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RequestMode f50878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Long f50879j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$makeAPICall$1$1(y yVar, in.swiggy.android.tejas.feature.listing.b bVar, boolean z, in.swiggy.koordinates.core.e eVar, ApiSource apiSource, RequestMode requestMode, Long l2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f50873d = yVar;
        this.f50874e = bVar;
        this.f50875f = z;
        this.f50876g = eVar;
        this.f50877h = apiSource;
        this.f50878i = requestMode;
        this.f50879j = l2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$makeAPICall$1$1(this.f50873d, this.f50874e, this.f50875f, this.f50876g, this.f50877h, this.f50878i, this.f50879j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$makeAPICall$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:43:0x0107  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:49:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0154  */
    /* JADX WARN: Code duplicated, block: B:56:0x0176  */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FoodDiscoveryFragmentViewModel$makeAPICall$1$1 foodDiscoveryFragmentViewModel$makeAPICall$1$1;
        boolean z;
        boolean z2;
        long j2;
        Long l2;
        HashMap map;
        boolean z3;
        Long l3;
        dagger.a aVar;
        y yVar = this.f50873d;
        in.swiggy.android.splashcommon.b bVar = yVar.s;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50872c;
        in.swiggy.android.tejas.feature.listing.b bVar2 = this.f50874e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.tejas.f fVarA = bVar2.a();
            int i3 = y.B6;
            if (!yVar.D4().a() || yVar.L4() || !(fVarA instanceof in.swiggy.android.tejas.h) || !com.facebook.appevents.j.C(Boolean.valueOf(yVar.w4().f43197a.f61614k))) {
                if (bVar.f64514f) {
                    kotlinx.coroutines.t tVar = bVar.f64511c;
                    this.f50872c = 1;
                    if (tVar.w(this) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                j2 = this.b;
                z2 = this.f50871a;
                kotlin.l.b(obj);
                foodDiscoveryFragmentViewModel$makeAPICall$1$1 = this;
                l2 = new Long(SystemClock.uptimeMillis() - j2);
                yVar.p4().f30530i = false;
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.a();
                if (yVar.L4()) {
                    in.swiggy.android.overlay.handler.b bVarW4 = yVar.W4();
                    String str = in.swiggy.android.overlay.handler.b.f61314k;
                    bVarW4.a(in.swiggy.android.overlay.data.d.f61262a, false);
                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new c0(new d(yVar, 14))));
                    aVar = yVar.L;
                    if (aVar != null) {
                        Intrinsics.l("interactivityTimeLogger");
                        throw null;
                    }
                    ((in.swiggy.android.feature.launch.b) aVar.get()).a(yVar.E);
                }
                yVar.D4().f43141d = null;
                if (!yVar.H3) {
                    String str2 = yVar.F5;
                    map = new HashMap();
                    yVar.D4();
                    Boolean bool = Boolean.FALSE;
                    map.put("is_from_splash", bool);
                    yVar.D4();
                    map.put("is_cached_from_splash", bool);
                    map.put("used_cached_response", Boolean.valueOf(z2));
                    ((in.swiggy.android.differentialapps.c) yVar.f50973l).getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                    if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.j()) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    map.put("precache_enabled", Boolean.valueOf(z3));
                    map.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.f());
                    map.put("is_external_flow", Boolean.valueOf(in.swiggy.android.widget.list.label.di.a.f74606a));
                    l3 = foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50879j;
                    if (l3 != null) {
                        map.put("food_page_load_prefetch_ms", Long.valueOf(l3.longValue()));
                    }
                    if (l2 != null) {
                        map.put("food_parse_response_ms", Long.valueOf(l2.longValue()));
                    }
                    str2.getClass();
                    in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("food-page", (Map) map, true));
                    yVar.H3 = true;
                    if (!yVar.C5) {
                        yVar.C5 = true;
                        in.swiggy.android.analytics.interfaces.a aVarQ4 = yVar.Q4();
                        kotlinx.serialization.json.r rVar = in.swiggy.android.apputils.n.f30370a;
                        aVarQ4.a(aVarQ4.g("food-page", "screen-rendered", String.valueOf(true), "-"));
                    }
                    in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", p0.e(new Pair("screen_name", "food")));
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(yVar.E, bVar.f64512d));
                    yVar.D4();
                }
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1(yVar, null), 2);
                yVar.y6 = false;
                return Unit.f87273a;
            }
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.f50871a;
            kotlin.l.b(obj);
            foodDiscoveryFragmentViewModel$makeAPICall$1$1 = this;
            z2 = z;
            l2 = null;
            yVar.p4().f30530i = false;
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.a();
            if (yVar.L4()) {
                in.swiggy.android.overlay.handler.b bVarW5 = yVar.W4();
                String str3 = in.swiggy.android.overlay.handler.b.f61314k;
                bVarW5.a(in.swiggy.android.overlay.data.d.f61262a, false);
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new c0(new d(yVar, 14))));
                aVar = yVar.L;
                if (aVar != null) {
                    Intrinsics.l("interactivityTimeLogger");
                    throw null;
                }
                ((in.swiggy.android.feature.launch.b) aVar.get()).a(yVar.E);
            }
            yVar.D4().f43141d = null;
            if (!yVar.H3) {
                String str4 = yVar.F5;
                map = new HashMap();
                yVar.D4();
                Boolean bool2 = Boolean.FALSE;
                map.put("is_from_splash", bool2);
                yVar.D4();
                map.put("is_cached_from_splash", bool2);
                map.put("used_cached_response", Boolean.valueOf(z2));
                ((in.swiggy.android.differentialapps.c) yVar.f50973l).getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.j() || in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.i()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                map.put("precache_enabled", Boolean.valueOf(z3));
                map.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.f());
                map.put("is_external_flow", Boolean.valueOf(in.swiggy.android.widget.list.label.di.a.f74606a));
                l3 = foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50879j;
                if (l3 != null) {
                    map.put("food_page_load_prefetch_ms", Long.valueOf(l3.longValue()));
                }
                if (l2 != null) {
                    map.put("food_parse_response_ms", Long.valueOf(l2.longValue()));
                }
                str4.getClass();
                in.swiggy.android.perfmetrics.b bVar4 = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("food-page", (Map) map, true));
                yVar.H3 = true;
                if (!yVar.C5) {
                    yVar.C5 = true;
                    in.swiggy.android.analytics.interfaces.a aVarQ5 = yVar.Q4();
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.apputils.n.f30370a;
                    aVarQ5.a(aVarQ5.g("food-page", "screen-rendered", String.valueOf(true), "-"));
                }
                in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", p0.e(new Pair("screen_name", "food")));
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(yVar.E, bVar.f64512d));
                yVar.D4();
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1(yVar, null), 2);
            yVar.y6 = false;
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
        boolean zB = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.b();
        if (this.f50875f) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            in.swiggy.android.tejas.f fVarA2 = bVar2.a();
            this.f50871a = zB;
            this.b = jUptimeMillis;
            this.f50872c = 2;
            foodDiscoveryFragmentViewModel$makeAPICall$1$1 = this;
            if (yVar.u6(fVarA2, this.f50876g, this.f50877h, this.f50878i, foodDiscoveryFragmentViewModel$makeAPICall$1$1) != coroutineSingletons) {
                z2 = zB;
                j2 = jUptimeMillis;
                l2 = new Long(SystemClock.uptimeMillis() - j2);
                yVar.p4().f30530i = false;
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.a();
                if (yVar.L4()) {
                    in.swiggy.android.overlay.handler.b bVarW6 = yVar.W4();
                    String str5 = in.swiggy.android.overlay.handler.b.f61314k;
                    bVarW6.a(in.swiggy.android.overlay.data.d.f61262a, false);
                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new c0(new d(yVar, 14))));
                    aVar = yVar.L;
                    if (aVar != null) {
                        Intrinsics.l("interactivityTimeLogger");
                        throw null;
                    }
                    ((in.swiggy.android.feature.launch.b) aVar.get()).a(yVar.E);
                }
                yVar.D4().f43141d = null;
                if (!yVar.H3) {
                    String str6 = yVar.F5;
                    map = new HashMap();
                    yVar.D4();
                    Boolean bool3 = Boolean.FALSE;
                    map.put("is_from_splash", bool3);
                    yVar.D4();
                    map.put("is_cached_from_splash", bool3);
                    map.put("used_cached_response", Boolean.valueOf(z2));
                    ((in.swiggy.android.differentialapps.c) yVar.f50973l).getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                    if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.j()) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    map.put("precache_enabled", Boolean.valueOf(z3));
                    map.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.f());
                    map.put("is_external_flow", Boolean.valueOf(in.swiggy.android.widget.list.label.di.a.f74606a));
                    l3 = foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50879j;
                    if (l3 != null) {
                        map.put("food_page_load_prefetch_ms", Long.valueOf(l3.longValue()));
                    }
                    if (l2 != null) {
                        map.put("food_parse_response_ms", Long.valueOf(l2.longValue()));
                    }
                    str6.getClass();
                    in.swiggy.android.perfmetrics.b bVar5 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("food-page", (Map) map, true));
                    yVar.H3 = true;
                    if (!yVar.C5) {
                        yVar.C5 = true;
                        in.swiggy.android.analytics.interfaces.a aVarQ6 = yVar.Q4();
                        kotlinx.serialization.json.r rVar3 = in.swiggy.android.apputils.n.f30370a;
                        aVarQ6.a(aVarQ6.g("food-page", "screen-rendered", String.valueOf(true), "-"));
                    }
                    in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", p0.e(new Pair("screen_name", "food")));
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(yVar.E, bVar.f64512d));
                    yVar.D4();
                }
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1(yVar, null), 2);
                yVar.y6 = false;
                return Unit.f87273a;
            }
        } else {
            foodDiscoveryFragmentViewModel$makeAPICall$1$1 = this;
            in.swiggy.android.tejas.f fVarA3 = bVar2.a();
            foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50871a = zB;
            foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50872c = 3;
            if (yVar.u6(fVarA3, foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50876g, foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50877h, foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50878i, foodDiscoveryFragmentViewModel$makeAPICall$1$1) != coroutineSingletons) {
                z = zB;
                z2 = z;
                l2 = null;
                yVar.p4().f30530i = false;
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.a();
                if (yVar.L4()) {
                    in.swiggy.android.overlay.handler.b bVarW7 = yVar.W4();
                    String str7 = in.swiggy.android.overlay.handler.b.f61314k;
                    bVarW7.a(in.swiggy.android.overlay.data.d.f61262a, false);
                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new c0(new d(yVar, 14))));
                    aVar = yVar.L;
                    if (aVar != null) {
                        Intrinsics.l("interactivityTimeLogger");
                        throw null;
                    }
                    ((in.swiggy.android.feature.launch.b) aVar.get()).a(yVar.E);
                }
                yVar.D4().f43141d = null;
                if (!yVar.H3) {
                    String str8 = yVar.F5;
                    map = new HashMap();
                    yVar.D4();
                    Boolean bool4 = Boolean.FALSE;
                    map.put("is_from_splash", bool4);
                    yVar.D4();
                    map.put("is_cached_from_splash", bool4);
                    map.put("used_cached_response", Boolean.valueOf(z2));
                    ((in.swiggy.android.differentialapps.c) yVar.f50973l).getClass();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                    if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.j()) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    map.put("precache_enabled", Boolean.valueOf(z3));
                    map.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.f());
                    map.put("is_external_flow", Boolean.valueOf(in.swiggy.android.widget.list.label.di.a.f74606a));
                    l3 = foodDiscoveryFragmentViewModel$makeAPICall$1$1.f50879j;
                    if (l3 != null) {
                        map.put("food_page_load_prefetch_ms", Long.valueOf(l3.longValue()));
                    }
                    if (l2 != null) {
                        map.put("food_parse_response_ms", Long.valueOf(l2.longValue()));
                    }
                    str8.getClass();
                    in.swiggy.android.perfmetrics.b bVar6 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("food-page", (Map) map, true));
                    yVar.H3 = true;
                    if (!yVar.C5) {
                        yVar.C5 = true;
                        in.swiggy.android.analytics.interfaces.a aVarQ7 = yVar.Q4();
                        kotlinx.serialization.json.r rVar4 = in.swiggy.android.apputils.n.f30370a;
                        aVarQ7.a(aVarQ7.g("food-page", "screen-rendered", String.valueOf(true), "-"));
                    }
                    in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", p0.e(new Pair("screen_name", "food")));
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(yVar.E, bVar.f64512d));
                    yVar.D4();
                }
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1(yVar, null), 2);
                yVar.y6 = false;
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}
