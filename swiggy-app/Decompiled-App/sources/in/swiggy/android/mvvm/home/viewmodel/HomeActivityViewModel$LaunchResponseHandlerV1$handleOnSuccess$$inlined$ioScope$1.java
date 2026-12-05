package in.swiggy.android.mvvm.home.viewmodel;

import android.util.ArrayMap;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1", f = "HomeActivityViewModel.kt", l = {195}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57693a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f57694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a f57695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.responses.q f57696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f57697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1(kotlin.coroutines.d dVar, w wVar, in.swiggy.android.tejas.commons.api.models.a aVar, in.swiggy.android.tejas.oldapi.network.responses.q qVar, LinkedHashMap linkedHashMap) {
        super(2, dVar);
        this.f57694c = wVar;
        this.f57695d = aVar;
        this.f57696e = qVar;
        this.f57697f = linkedHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1 homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1 = new HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1(dVar, this.f57694c, this.f57695d, this.f57696e, this.f57697f);
        homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1.b = obj;
        return homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57693a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = this.f57694c.b3;
            if (aVar == null) {
                Intrinsics.l("appConfigProcessorUseCase");
                throw null;
            }
            in.swiggy.android.feature.featureFlags.v2.usecase.a aVar2 = (in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar.get();
            in.swiggy.android.tejas.oldapi.network.responses.r rVar = (in.swiggy.android.tejas.oldapi.network.responses.r) this.f57695d.getData();
            HashMap mapA = rVar != null ? rVar.a() : null;
            ConfigSource configSource = ConfigSource.LAUNCH;
            LinkedHashMap linkedHashMapC = aVar2.c(mapA, configSource);
            dagger.a aVar3 = this.f57694c.c3;
            if (aVar3 == null) {
                Intrinsics.l("featureFlagConflictDetector");
                throw null;
            }
            ((in.swiggy.android.feature.featureFlags.v2.conflict.b) aVar3.get()).a(this.f57696e.mSettingsList, linkedHashMapC, configSource);
            ArrayMap<String, String> arrayMap = this.f57696e.mSettingsList;
            Object obj2 = this.f57694c.C4().get();
            obj2.getClass();
            if (in.swiggy.android.utils.m.f((in.swiggy.android.commoninterfaces.e) obj2).f68023a) {
                LinkedHashMap linkedHashMapL5 = w.l5();
                ArrayMap<String, String> arrayMap2 = this.f57696e.mSettingsList;
                arrayMap2.getClass();
                for (Map.Entry<String, String> entry : arrayMap2.entrySet()) {
                    String key = entry.getKey();
                    if (Intrinsics.e(entry.getValue(), "") && linkedHashMapL5.containsKey(key)) {
                        arrayMap.getClass();
                        arrayMap.put(key, (String) linkedHashMapL5.get(key));
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (arrayMap != null) {
                linkedHashMap.putAll(arrayMap);
            }
            linkedHashMap.putAll(linkedHashMapC);
            ArrayMap<String, String> arrayMap3 = this.f57696e.xpConfigMap;
            if (arrayMap3 != null) {
                linkedHashMap.putAll(arrayMap3);
            }
            linkedHashMap.putAll(this.f57697f);
            ((in.swiggy.android.feature.featureFlags.v2.validation.a) this.f57694c.m2.getF87262a()).a("LAUNCH_API", p0.o(linkedHashMap));
            w wVar = this.f57694c;
            Map mapO = p0.o(linkedHashMap);
            this.b = null;
            this.f57693a = 1;
            if (w.Z3(wVar, mapO, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ((ICartOperationsService) this.f57694c.A4().get()).runCartMigrationIfNeeded();
        w wVar2 = this.f57694c;
        in.swiggy.android.tejas.oldapi.network.responses.q qVar = this.f57696e;
        ArrayMap<String, String> arrayMap4 = qVar.mSettingsList;
        ArrayMap<String, String> arrayMap5 = qVar.xpConfigMap;
        if (arrayMap4 != null) {
            if (arrayMap4.containsKey("android_non_config_event_properties") && (str2 = arrayMap4.get("android_non_config_event_properties")) != null && !StringsKt.T(str2)) {
                in.swiggy.android.commons.utils.contextservice.c cVarD4 = wVar2.D4();
                String str3 = arrayMap4.get("android_non_config_event_properties");
                if (str3 == null) {
                    str3 = "";
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVarD4).p("android_non_config_event_properties", str3);
            }
            if (arrayMap4.containsKey("swiggylytics_migration_experiment")) {
                in.swiggy.android.commons.utils.contextservice.c cVarD5 = wVar2.D4();
                String str4 = arrayMap4.get("swiggylytics_migration_experiment");
                if (str4 == null) {
                    str4 = "";
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVarD5).p("swiggylytics_migration_experiment", str4);
            }
            if (arrayMap4.containsKey("enable_gzip_analytics") && (str = arrayMap4.get("enable_gzip_analytics")) != null && !StringsKt.T(str)) {
                in.swiggy.android.commons.utils.contextservice.c cVarD6 = wVar2.D4();
                String str5 = arrayMap4.get("enable_gzip_analytics");
                if (str5 == null) {
                    str5 = "";
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVarD6).p("enable_gzip_analytics", str5);
            }
        }
        if (arrayMap5 != null && arrayMap5.containsKey("swiggylytics_migration_experiment")) {
            in.swiggy.android.commons.utils.contextservice.c cVarD7 = wVar2.D4();
            String str6 = arrayMap5.get("swiggylytics_migration_experiment");
            ((in.swiggy.android.commons.utils.contextservice.b) cVarD7).p("swiggylytics_migration_experiment", str6 != null ? str6 : "");
        }
        in.swiggy.android.utils.k.r(this.f57694c.L4(), this.f57694c.e5(), this.f57694c.D4(), ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f57694c.m4().get())).a());
        in.swiggy.android.splashrevamped.helper.d dVar = (in.swiggy.android.splashrevamped.helper.d) this.f57694c.p.get();
        in.swiggy.android.differentialapps.c cVar = (in.swiggy.android.differentialapps.c) dVar.f64637e;
        String value = cVar.b.getValue("enable_splash_revamp");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value, false)) {
            in.swiggy.android.splashcommon.models.d dVarA = in.swiggy.android.splashcommon.models.e.a(cVar.b());
            boolean z = dVarA.f64528e;
            String str7 = dVarA.b;
            String str8 = dVarA.f64525a;
            if (z) {
                long j2 = kotlin.time.l.f87583a.a().f87571a;
                long j3 = dVarA.f64527d;
                if (j2 <= dVarA.f64526c && j3 <= j2) {
                    if (!dVarA.f64530g.isEmpty()) {
                        for (in.swiggy.android.splashcommon.models.d dVar2 : dVarA.f64530g) {
                            String str9 = dVar2.b;
                            String str10 = dVar2.f64525a;
                            if (Intrinsics.e(str9, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE) && !StringsKt.T(str10)) {
                                dVar.a(str10);
                            } else if (Intrinsics.e(dVar2.b, "lottie") && !StringsKt.T(str10)) {
                                dVar.b(str10);
                            }
                        }
                    } else if (!StringsKt.T(str8)) {
                        if (Intrinsics.e(str7, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
                            dVar.a(str8);
                        } else if (Intrinsics.e(str7, "lottie")) {
                            dVar.b(str8);
                        }
                    }
                }
            }
        }
        w wVar3 = this.f57694c;
        com.facebook.appevents.c.f15950a = com.facebook.appevents.j.O(wVar3.L4().getValue("xp_foldables"), false);
        com.facebook.appevents.c.b = com.facebook.appevents.j.O(wVar3.L4().getValue("android_foldable_safe_area_removal"), true);
        w wVar4 = this.f57694c;
        if (com.facebook.appevents.j.O(((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) wVar4.C4().get())).c("android_cp_migration_enabled"), true)) {
            String value2 = wVar4.L4().getValue("launch_feature_flag");
            if (value2 == null || value2.length() == 0) {
                value2 = "launchAppDefault";
            }
            in.swiggy.android.analytics.newrelic.b bVar = wVar4.l2;
            if (bVar == null) {
                Intrinsics.l("newRelicPerformanceUtils");
                throw null;
            }
            bVar.j("cp_test", null, o0.b(new Pair("launch_test_value", value2)));
        }
        return Unit.f87273a;
    }
}
