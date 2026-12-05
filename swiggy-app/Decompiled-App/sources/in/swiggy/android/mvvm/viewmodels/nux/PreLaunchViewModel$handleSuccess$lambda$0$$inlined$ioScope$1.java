package in.swiggy.android.mvvm.viewmodels.nux;

import android.app.Application;
import android.content.SharedPreferences;
import com.facebook.appevents.j;
import defpackage.e;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.oldapi.network.responses.w;
import in.swiggy.android.utils.k;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.nux.PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1", f = "PreLaunchViewModel.kt", l = {168}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58142a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f58143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a f58144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f58145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1(d dVar, b bVar, in.swiggy.android.tejas.commons.api.models.a aVar, w wVar) {
        super(2, dVar);
        this.f58143c = bVar;
        this.f58144d = aVar;
        this.f58145e = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1 preLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1 = new PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1(dVar, this.f58143c, this.f58144d, this.f58145e);
        preLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1.b = obj;
        return preLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CharSequence charSequence;
        CharSequence charSequence2;
        w wVar = this.f58145e;
        b bVar = this.f58143c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58142a;
        if (i2 == 0) {
            l.b(obj);
            dagger.a aVar = bVar.t;
            if (aVar == null) {
                Intrinsics.l("appConfigProcessorUseCase");
                throw null;
            }
            in.swiggy.android.feature.featureFlags.v2.usecase.a aVar2 = (in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar.get();
            HashMap appConfigList = this.f58144d.getAppConfigList();
            ConfigSource configSource = ConfigSource.PRE_LAUNCH;
            LinkedHashMap linkedHashMapC = aVar2.c(appConfigList, configSource);
            dagger.a aVar3 = bVar.u;
            if (aVar3 == null) {
                Intrinsics.l("featureFlagConflictDetector");
                throw null;
            }
            ((in.swiggy.android.feature.featureFlags.v2.conflict.b) aVar3.get()).a(wVar.getMSettingsList(), linkedHashMapC, configSource);
            Map mSettingsList = wVar.getMSettingsList();
            if (mSettingsList == null) {
                mSettingsList = p0.c();
            }
            Map xpConfigMap = wVar.getXpConfigMap();
            if (xpConfigMap == null) {
                xpConfigMap = p0.c();
            }
            LinkedHashMap linkedHashMapK = p0.k(p0.k(mSettingsList, xpConfigMap), linkedHashMapC);
            this.b = null;
            this.f58142a = 1;
            if (bVar.T3(linkedHashMapK, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.repositories.interfaces.b bVar2 = bVar.f58162i;
        if (bVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        ((h) bVar2).f(wVar.getXpConfigMap());
        HashMap mSettingsList2 = wVar.getMSettingsList();
        HashMap xpConfigMap2 = wVar.getXpConfigMap();
        if (mSettingsList2 != null) {
            if (mSettingsList2.containsKey("android_non_config_event_properties") && (charSequence2 = (CharSequence) mSettingsList2.get("android_non_config_event_properties")) != null && !StringsKt.T(charSequence2)) {
                in.swiggy.android.commons.utils.contextservice.c cVarR3 = bVar.R3();
                String str = (String) mSettingsList2.get("android_non_config_event_properties");
                if (str == null) {
                    str = "";
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVarR3).p("android_non_config_event_properties", str);
            }
            if (mSettingsList2.containsKey("swiggylytics_migration_experiment")) {
                in.swiggy.android.commons.utils.contextservice.c cVarR4 = bVar.R3();
                String str2 = (String) mSettingsList2.get("swiggylytics_migration_experiment");
                if (str2 == null) {
                    str2 = "";
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVarR4).p("swiggylytics_migration_experiment", str2);
            }
            if (mSettingsList2.containsKey("enable_gzip_analytics") && (charSequence = (CharSequence) mSettingsList2.get("enable_gzip_analytics")) != null && !StringsKt.T(charSequence)) {
                in.swiggy.android.commons.utils.contextservice.c cVarR5 = bVar.R3();
                String str3 = (String) mSettingsList2.get("enable_gzip_analytics");
                if (str3 == null) {
                    str3 = "";
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVarR5).p("enable_gzip_analytics", str3);
            }
        }
        if (xpConfigMap2 != null && xpConfigMap2.containsKey("swiggylytics_migration_experiment")) {
            in.swiggy.android.commons.utils.contextservice.c cVarR6 = bVar.R3();
            String str4 = (String) xpConfigMap2.get("swiggylytics_migration_experiment");
            if (str4 == null) {
                str4 = "";
            }
            ((in.swiggy.android.commons.utils.contextservice.b) cVarR6).p("swiggylytics_migration_experiment", str4);
        }
        Application application = bVar.f58159f;
        dagger.a aVar4 = bVar.p;
        if (aVar4 == null) {
            Intrinsics.l("analyticsFeatureGate");
            throw null;
        }
        dagger.a aVar5 = bVar.q;
        if (aVar5 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Object obj2 = aVar5.get();
        obj2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) obj2;
        IFeatureFlags iFeatureFlags = bVar.f58164k;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        dagger.a aVar7 = bVar.f58163j;
        if (aVar7 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        Object obj3 = aVar7.get();
        obj3.getClass();
        in.swiggy.android.feature.moengage.b.c(application, aVar4, aVar6, iFeatureFlags, (in.swiggy.android.commoninterfaces.d) obj3);
        dagger.a aVar8 = in.swiggy.android.feature.moengage.b.f49623a;
        dagger.a aVar9 = bVar.p;
        if (aVar9 == null) {
            Intrinsics.l("analyticsFeatureGate");
            throw null;
        }
        dagger.a aVar10 = bVar.r;
        if (aVar10 == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        Application application2 = bVar.f58159f;
        SharedPreferences sharedPreferences = bVar.f58161h;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        in.swiggy.android.dataencryption.userdetails.a aVar11 = (in.swiggy.android.dataencryption.userdetails.a) bVar.x.getF87262a();
        in.swiggy.android.commons.utils.a aVar12 = bVar.v;
        if (aVar12 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar12).a();
        dagger.a aVar13 = bVar.f58163j;
        if (aVar13 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        Object obj4 = aVar13.get();
        obj4.getClass();
        in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) obj4;
        dagger.a aVar14 = bVar.q;
        if (aVar14 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        in.swiggy.android.feature.moengage.b.d(aVar9, aVar10, application2, sharedPreferences, aVar11, appTypeA, dVar, (in.swiggy.android.analytics.interfaces.a) aVar14.get());
        IFeatureFlags iFeatureFlags2 = bVar.f58164k;
        if (iFeatureFlags2 == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        in.swiggy.android.analytics.newrelic.b bVar3 = bVar.n;
        if (bVar3 == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        in.swiggy.android.commons.utils.contextservice.c cVarR7 = bVar.R3();
        in.swiggy.android.commons.utils.a aVar15 = bVar.v;
        if (aVar15 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        k.r(iFeatureFlags2, bVar3, cVarR7, ((in.swiggy.android.dependencyconfig.d) aVar15).a());
        HashMap mSettingsList3 = wVar.getMSettingsList();
        HashMap xpConfigMap3 = wVar.getXpConfigMap();
        if (mSettingsList3 == null || mSettingsList3.isEmpty()) {
            in.swiggy.android.analytics.newrelic.b bVar4 = bVar.n;
            if (bVar4 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            HashMap map = new HashMap();
            map.put("error_type", "pre_launch_api_empty_settings");
            bVar4.a("app_launch_apis_call_event", map);
        }
        if (xpConfigMap3 == null || xpConfigMap3.isEmpty()) {
            in.swiggy.android.analytics.newrelic.b bVar5 = bVar.n;
            if (bVar5 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            HashMap map2 = new HashMap();
            map2.put("error_type", "pre_launch_api_empty_xp");
            bVar5.a("app_launch_apis_call_event", map2);
        }
        dagger.a aVar16 = bVar.w;
        if (aVar16 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        if (j.O(((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar16.get())).c("android_cp_migration_enabled"), true)) {
            SharedPreferences sharedPreferences2 = bVar.f58161h;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = sharedPreferences2.getString("pre_launch_feature_flag", "preLaunchAppDefault");
            String str5 = string != null ? string : "";
            in.swiggy.android.analytics.newrelic.b bVar6 = bVar.n;
            if (bVar6 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            bVar6.j("cp_test", null, o0.b(new Pair("pre_launch_test_value", str5)));
        }
        return Unit.f87273a;
    }
}
