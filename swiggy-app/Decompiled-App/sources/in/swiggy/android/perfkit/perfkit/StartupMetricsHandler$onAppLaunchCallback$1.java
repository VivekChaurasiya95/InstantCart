package in.swiggy.android.perfkit.perfkit;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.perfkit.startup.internal.data.AppLaunchType;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfkit.perfkit.StartupMetricsHandler$onAppLaunchCallback$1", f = "StartupMetricsHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StartupMetricsHandler$onAppLaunchCallback$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f61939a;
    public final /* synthetic */ in.swiggy.android.perfkit.d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartupMetricsHandler$onAppLaunchCallback$1(e eVar, in.swiggy.android.perfkit.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f61939a = eVar;
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StartupMetricsHandler$onAppLaunchCallback$1(this.f61939a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StartupMetricsHandler$onAppLaunchCallback$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        LinkedHashMap linkedHashMap;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        e eVar2 = this.f61939a;
        if (((Boolean) eVar2.f61950c.getF87262a()).booleanValue()) {
            ((in.swiggy.android.perfkit.startup.c) eVar2.f61951d.getF87262a()).getClass();
            in.swiggy.android.perfkit.d dVar = this.b;
            dVar.getClass();
            if (dVar instanceof in.swiggy.android.perfkit.b) {
                eVar = eVar2;
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                if (dVar instanceof in.swiggy.android.perfkit.a) {
                    linkedHashMap.put("appLaunchType", AppLaunchType.COLD.toString());
                    in.swiggy.android.perfkit.a aVar = (in.swiggy.android.perfkit.a) dVar;
                    in.swiggy.android.perfkit.startup.internal.data.a aVar2 = aVar.b;
                    in.swiggy.android.perfkit.startup.internal.data.b bVar = aVar2.f62091k;
                    in.swiggy.android.perfkit.startup.b bVar2 = aVar.f61831a;
                    eVar = eVar2;
                    String str = aVar.f61832c;
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put("launchActivityName", str);
                    String str2 = aVar.f61833d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("launchActivityReferrer", str2);
                    linkedHashMap.put("launchActivityIntent", in.swiggy.android.perfkit.startup.c.a(aVar.f61834e));
                    linkedHashMap.put("totalDuration", Long.valueOf(bVar2.f62041a));
                    linkedHashMap.put("tbStartToResume", Long.valueOf(bVar2.f62049j));
                    linkedHashMap.put("tbResumeToFirstDraw", Long.valueOf(bVar2.f62047h));
                    linkedHashMap.put("tbCreatedToResume", Long.valueOf(bVar2.f62045f));
                    linkedHashMap.put("processForkToContentProvider", Long.valueOf(bVar2.b));
                    linkedHashMap.put("contentProviderToAppStart", Long.valueOf(bVar2.f62042c));
                    linkedHashMap.put("applicationOnCreateTime", Long.valueOf(bVar2.f62043d));
                    linkedHashMap.put("appOnCreateEndToFirstActivityCreate", Long.valueOf(bVar2.f62044e));
                    linkedHashMap.put("tbCreateToFirstDraw", Long.valueOf(bVar2.f62046g));
                    linkedHashMap.put("appOnCreateEndToFirstDraw", Long.valueOf(bVar2.f62048i));
                    linkedHashMap.put("lastExitInformation", bVar.f62093a);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("lastExitReason", bVar.f62093a);
                    linkedHashMap2.put("lastExitLikelyLmk", Boolean.valueOf(bVar.b));
                    linkedHashMap2.put("lastExitMemoryLimiterHit", Boolean.valueOf(bVar.f62094c));
                    linkedHashMap2.put("lastExitMemoryLimiterType", bVar.f62095d);
                    linkedHashMap2.put("lastExitWasBackground", Boolean.valueOf(bVar.f62096e));
                    linkedHashMap2.put("lastExitIsNew", Boolean.valueOf(bVar.f62097f));
                    linkedHashMap2.put("lastExitAgeMs", Long.valueOf(bVar.f62098g));
                    Long l2 = bVar.f62099h;
                    if (l2 != null) {
                        linkedHashMap2.put("lastExitPssMb", Long.valueOf(l2.longValue()));
                    }
                    linkedHashMap2.put("lastExitImportance", bVar.f62100i);
                    linkedHashMap2.put("lowMemoryKillReportSupported", Boolean.valueOf(bVar.f62101j));
                    linkedHashMap.putAll(linkedHashMap2);
                    in.swiggy.android.perfkit.memory.a aVar3 = aVar2.f62092l;
                    if (aVar3 != null) {
                        linkedHashMap.putAll(aVar3.a());
                    }
                    linkedHashMap.putAll(new LinkedHashMap());
                    linkedHashMap.put(AnalyticsAttribute.APP_EXIT_IMPORTANCE_ATTRIBUTE, "100");
                } else {
                    eVar = eVar2;
                    if (dVar instanceof in.swiggy.android.perfkit.c) {
                        in.swiggy.android.perfkit.c cVar = (in.swiggy.android.perfkit.c) dVar;
                        AppLaunchType appLaunchTypeH = cVar.h();
                        linkedHashMap.put("appLaunchType", appLaunchTypeH.toString());
                        if (appLaunchTypeH == AppLaunchType.HOT) {
                            linkedHashMap.put("totalDuration", Long.valueOf(cVar.i().c() + cVar.i().d().longValue()));
                        } else {
                            linkedHashMap.put("totalDuration", Long.valueOf(cVar.i().a()));
                        }
                        String strE = cVar.e();
                        if (strE == null) {
                            strE = "";
                        }
                        linkedHashMap.put("launchActivityName", strE);
                        String strF = cVar.f();
                        if (strF == null) {
                            strF = "";
                        }
                        linkedHashMap.put("launchActivityReferrer", strF);
                        linkedHashMap.put("launchActivityIntent", in.swiggy.android.perfkit.startup.c.a(cVar.d()));
                        linkedHashMap.put("tbCreateToFirstDraw", Long.valueOf(cVar.i().a()));
                        linkedHashMap.put("tbStartToResume", Long.valueOf(cVar.i().d().longValue()));
                        linkedHashMap.put("tbResumeToFirstDraw", Long.valueOf(cVar.i().c()));
                        linkedHashMap.put("tbCreatedToResume", Long.valueOf(cVar.i().b().longValue()));
                        linkedHashMap.put("lastExitInformation", cVar.b().f62091k.f62093a);
                        in.swiggy.android.perfkit.memory.a aVar4 = cVar.b().f62092l;
                        if (aVar4 != null) {
                            linkedHashMap.putAll(aVar4.a());
                        }
                        linkedHashMap.put(AnalyticsAttribute.APP_EXIT_IMPORTANCE_ATTRIBUTE, String.valueOf(cVar.c()));
                        linkedHashMap.put("appStartType", cVar.b().f62082a.toString());
                        linkedHashMap.put("activityState", cVar.a().toString());
                        String strG = cVar.g();
                        linkedHashMap.put("resumeFragmentName", strG == null ? "" : strG);
                        linkedHashMap.putAll(new LinkedHashMap());
                    }
                }
            }
            w.e("AppStartUpTracer", String.valueOf(linkedHashMap));
            ((in.swiggy.android.analytics.newrelic.b) eVar.f61949a.get()).l(linkedHashMap);
        }
        return Unit.f87273a;
    }
}
