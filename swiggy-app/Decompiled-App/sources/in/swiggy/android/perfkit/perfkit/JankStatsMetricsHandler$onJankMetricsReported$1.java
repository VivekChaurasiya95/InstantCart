package in.swiggy.android.perfkit.perfkit;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.perfkit.jankstats.h;
import in.swiggy.android.perfkit.jankstats.i;
import in.swiggy.android.perfkit.jankstats.j;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfkit.perfkit.JankStatsMetricsHandler$onJankMetricsReported$1", f = "JankStatsMetricsHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class JankStatsMetricsHandler$onJankMetricsReported$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61935a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f61936c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JankStatsMetricsHandler$onJankMetricsReported$1(b bVar, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f61936c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        JankStatsMetricsHandler$onJankMetricsReported$1 jankStatsMetricsHandler$onJankMetricsReported$1 = new JankStatsMetricsHandler$onJankMetricsReported$1(this.b, this.f61936c, dVar);
        jankStatsMetricsHandler$onJankMetricsReported$1.f61935a = obj;
        return jankStatsMetricsHandler$onJankMetricsReported$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JankStatsMetricsHandler$onJankMetricsReported$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object failure;
        Object failure2;
        String name;
        d0 d0Var = (d0) this.f61935a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.b;
        if (!bVar.b) {
            return Unit.f87273a;
        }
        h hVar = this.f61936c;
        hVar.getClass();
        int iA = b.a("jank_total_frames", hVar.b);
        int iA2 = b.a("jank_slow_frames", hVar.b);
        int iA3 = b.a("jank_frozen_frames", hVar.b);
        Object obj3 = hVar.b.get("surface_type");
        String str = obj3 instanceof String ? (String) obj3 : null;
        if (str == null) {
            str = "view";
        } else {
            if (!str.equals("compose")) {
                str = null;
            }
            if (str == null) {
                str = "view";
            }
        }
        Pair pair = new Pair("screenKey", hVar.f61874a);
        Object obj4 = hVar.b.get("screen_owner");
        if (obj4 == null) {
            obj4 = "unknown";
            obj2 = obj4;
        } else {
            obj2 = "unknown";
        }
        Pair pair2 = new Pair("screenOwner", obj4);
        Object obj5 = hVar.b.get("screen_key_source");
        if (obj5 == null) {
            obj5 = obj2;
        }
        Pair pair3 = new Pair("screenKeySource", obj5);
        Pair pair4 = new Pair("surfaceType", str);
        Object obj6 = hVar.b.get("render_phase");
        if (obj6 == null) {
            obj6 = FirebaseAnalytics.Param.CONTENT;
        }
        Pair pair5 = new Pair("renderPhase", obj6);
        Pair pair6 = new Pair("trackingStatus", iA > 0 ? "valid" : "no_frames");
        Object obj7 = hVar.b.get("screen_duration_ms");
        Number number = obj7 instanceof Number ? (Number) obj7 : null;
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, pair3, pair4, pair5, pair6, new Pair("screenDurationMs", Long.valueOf(number != null ? number.longValue() : 0L)), new Pair("totalFrames", Integer.valueOf(iA)), new Pair("slowFrames", Integer.valueOf(iA2)), new Pair("frozenFrames", Integer.valueOf(iA3)));
        b.c(hVar.b.get("screen_instance_key"), "screenInstanceKey", linkedHashMapI);
        if (iA2 > 0 || iA3 > 0) {
            b.c(hVar.b.get("repro_deeplink"), "reproDeeplink", linkedHashMapI);
        }
        if (str.equals("compose")) {
            Object obj8 = hVar.b.get("compose_show_chrome");
            Boolean bool = obj8 instanceof Boolean ? (Boolean) obj8 : null;
            if (bool != null) {
                linkedHashMapI.put("composeShowChrome", bool);
            }
        } else {
            for (String str2 : b.f61943f) {
                Object obj9 = hVar.b.get(str2);
                Number number2 = obj9 instanceof Number ? (Number) obj9 : null;
                if (number2 != null) {
                    linkedHashMapI.put(str2, number2);
                }
            }
            boolean z = iA2 > 0 || iA3 > 0;
            b.d(linkedHashMapI, hVar.b, z, "slowest_inflation_widget", "slowest_inflation_ms", 16.0d);
            b.d(linkedHashMapI, hVar.b, z, "slowest_binding_widget", "slowest_binding_ms", 8.0d);
        }
        Object obj10 = hVar.b.get("javaHeapDeltaMb");
        Number number3 = obj10 instanceof Number ? (Number) obj10 : null;
        if (number3 != null) {
            linkedHashMapI.put("javaHeapDeltaMb", Long.valueOf(number3.longValue()));
        }
        b.c(hVar.b.get("deviceMemoryTier"), "deviceMemoryTier", linkedHashMapI);
        b.c(hVar.b.get("recentMemoryPressure"), "recentMemoryPressure", linkedHashMapI);
        Object obj11 = hVar.b.get("jank_screen_attributes");
        Map map = obj11 instanceof Map ? (Map) obj11 : null;
        if (map != null) {
            linkedHashMapI.putAll(j.a(map));
        }
        linkedHashMapI.putAll(bVar.f61945c);
        in.swiggy.android.nux.feature.fraudDetection.a aVar = bVar.f61946d;
        try {
            k kVar = Result.b;
            failure = aVar.invoke();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        PerformanceLevel performanceLevel = PerformanceLevel.UNKNOWN;
        if (failure instanceof Result.Failure) {
            failure = performanceLevel;
        }
        linkedHashMapI.put("framePerformanceLevel", ((PerformanceLevel) failure).name());
        try {
            in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
            failure2 = Boolean.valueOf(in.swiggy.android.commons.liteListing.g.f31891a.b);
        } catch (Throwable th2) {
            k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        Object obj12 = Boolean.FALSE;
        if (failure2 instanceof Result.Failure) {
            failure2 = obj12;
        }
        linkedHashMapI.put("lite_listing_enabled", failure2);
        if (d0Var.getClass().isAnonymousClass()) {
            name = d0Var.getClass().getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = d0Var.getClass().getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        w.e(name, "attrs: ".concat(CollectionsKt.a0(linkedHashMapI.entrySet(), ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "[", "]", 60, "…", new i(4))));
        Object obj13 = this.b.f61944a.get();
        obj13.getClass();
        ((in.swiggy.android.analytics.newrelic.b) obj13).j("swiggy_screen_jank", null, linkedHashMapI);
        return Unit.f87273a;
    }
}
