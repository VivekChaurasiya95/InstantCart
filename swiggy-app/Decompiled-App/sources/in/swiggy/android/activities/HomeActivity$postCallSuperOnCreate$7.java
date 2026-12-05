package in.swiggy.android.activities;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.NewRelic;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.home.j1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$postCallSuperOnCreate$7", f = "HomeActivity.kt", l = {599}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivity$postCallSuperOnCreate$7 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29787a;
    public final /* synthetic */ HomeActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29788c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$postCallSuperOnCreate$7(HomeActivity homeActivity, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = homeActivity;
        this.f29788c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivity$postCallSuperOnCreate$7(this.b, this.f29788c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$postCallSuperOnCreate$7) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.coroutines.d] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strG;
        String strU;
        String strL0;
        boolean z = this.f29788c;
        HomeActivity homeActivity = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29787a;
        ?? r16 = 0;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = in.swiggy.android.feature.moengage.b.f49623a;
            dagger.a aVar2 = homeActivity.L;
            if (aVar2 == null) {
                Intrinsics.l("analyticsFeatureGate");
                throw null;
            }
            dagger.a aVarZ1 = homeActivity.z1();
            Application application = homeActivity.getApplication();
            application.getClass();
            SharedPreferences sharedPreferencesD1 = homeActivity.D1();
            dagger.a aVar3 = homeActivity.Y;
            if (aVar3 == null) {
                Intrinsics.l("userData");
                throw null;
            }
            Object obj2 = aVar3.get();
            obj2.getClass();
            in.swiggy.android.feature.moengage.b.d(aVar2, aVarZ1, application, sharedPreferencesD1, (in.swiggy.android.dataencryption.userdetails.a) obj2, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) homeActivity.f1().get())).a(), ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).z4(), (in.swiggy.android.analytics.interfaces.a) homeActivity.y1().get());
            dagger.a aVar4 = homeActivity.R;
            if (aVar4 == null) {
                Intrinsics.l(PaymentConstants.Category.CONFIG);
                throw null;
            }
            boolean zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar4.get())).a("android_newrelic_enabled", true);
            boolean z2 = homeActivity.x1().getBoolean("newrelic_geekstats_enabled", false);
            in.swiggy.android.analytics.newrelic.f fVar = new in.swiggy.android.analytics.newrelic.f(homeActivity.D1(), new t(homeActivity, 0));
            boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) homeActivity.N0().get()).getValue("newrelic_remove_xp_keys_from_generic_event"), com.facebook.appevents.j.O("true", false));
            boolean zO2 = com.facebook.appevents.j.O(((IFeatureFlags) homeActivity.N0().get()).getValue("newrelic_http_header_tracking_enabled"), com.facebook.appevents.j.O("true", false));
            in.swiggy.android.repositories.interfaces.a aVar5 = (in.swiggy.android.repositories.interfaces.a) homeActivity.z1().get();
            boolean z3 = zA || z2;
            boolean zF = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) homeActivity.f1().get())).f();
            homeActivity.k1();
            in.swiggy.android.analytics.newrelic.m.b = z3;
            in.swiggy.android.analytics.newrelic.m.f30107a = zF;
            in.swiggy.android.analytics.newrelic.m.f30108c = new WeakReference(homeActivity);
            if (in.swiggy.android.analytics.newrelic.m.a()) {
                NewRelic.disableFeature(FeatureFlag.DefaultInteractions);
                NewRelic.disableFeature(FeatureFlag.InteractionTracing);
                NewRelic.disableFeature(FeatureFlag.AppStartMetrics);
                NewRelic.disableFeature(FeatureFlag.DistributedTracing);
                if (zF) {
                    NewRelic.withApplicationToken("AAb74f4db44fb501851c54472ffd2384d9765005da").withCrashReportingEnabled(false).withLoggingEnabled(true).withLogLevel(5).start(homeActivity);
                } else {
                    NewRelic.withApplicationToken("AAb74f4db44fb501851c54472ffd2384d9765005da").withCrashReportingEnabled(false).withLoggingEnabled(false).start(homeActivity);
                }
                if (zO2) {
                    NewRelic.addHTTPHeadersTrackingFor(kotlin.collections.a0.j("x-cart-type", "screen_name"));
                }
                NewRelic.removeAttribute("user_name");
                NewRelic.removeAttribute("user_email");
                NewRelic.removeAttribute("user_phone");
                NewRelic.removeAttribute("cbcc");
                if (aVar5 != null) {
                    in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar5;
                    if (fVar2.T()) {
                        NewRelic.setUserId(fVar2.t());
                        String strK = fVar2.K();
                        if (strK != null && strK.length() != 0 && (strL0 = com.google.android.play.core.appupdate.b.L0(fVar2.K())) != null) {
                            NewRelic.setAttribute("user_tid", strL0);
                        }
                    } else {
                        NewRelic.setUserId("0");
                    }
                } else {
                    NewRelic.setUserId("0");
                }
                String str = "-";
                if (aVar5 == null || (strG = ((in.swiggy.android.repositories.saveablecontexts.f) aVar5).G()) == null) {
                    strG = "-";
                }
                NewRelic.setAttribute("user_sid", strG);
                if (aVar5 != null && (strU = ((in.swiggy.android.repositories.saveablecontexts.f) aVar5).u()) != null) {
                    str = strU;
                }
                NewRelic.setAttribute("device_id", str);
                in.swiggy.android.analytics.newrelic.m.c();
                if (!zO) {
                    ?? r6 = (LinkedHashMap) fVar.a();
                    for (String str2 : r6.keySet()) {
                        NewRelic.setAttribute(str2, (String) r6.get(str2));
                    }
                }
            } else {
                r16 = 0;
            }
            dagger.a aVar6 = homeActivity.V;
            if (aVar6 == null) {
                Intrinsics.l("systemThemeTracker");
                throw r16;
            }
            ((in.swiggy.android.application.h) aVar6.get()).b(zA || z2);
            homeActivity.v1().U5();
            in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity.v1();
            Object obj3 = homeActivity.B1().get();
            obj3.getClass();
            wVarV1.c4((in.swiggy.android.payment.utility.placeorder.f) obj3);
            in.swiggy.android.perfmetrics.sinks.a aVar7 = new in.swiggy.android.perfmetrics.sinks.a(homeActivity.v1().e5());
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.k.f62131a.add(aVar7);
            ArrayList arrayList = in.swiggy.android.perfmetrics.k.f62132c;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.perfmetrics.k.c((in.swiggy.android.perfmetrics.model.a) it.next());
                }
                arrayList.clear();
            }
            in.swiggy.android.mvvm.home.viewmodel.w wVarV2 = homeActivity.v1();
            int i3 = wVarV2.Z4().getInt("newrelic_random_number", 0);
            if (i3 != 0) {
                HashMap map = new HashMap();
                map.put("number", Integer.valueOf(i3));
                wVarV2.e5().a("random_number_generation", map);
            }
            in.swiggy.android.mvvm.home.viewmodel.w wVarV3 = homeActivity.v1();
            wVarV3.getClass();
            if (com.facebook.appevents.cloudbridge.c.E(r16)) {
                in.swiggy.android.feature.moengage.b.f(wVarV3.e5(), "BackgroundThreadInitialisation");
            }
            if (z) {
                this.f29787a = 1;
                Object objM = homeActivity.v1().I5(Intrinsics.e(homeActivity.x1().getString("enable_juspay_init_while_oncreate", "true"), "true"), (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get(), new HomeActivity$initiateSequentialSdks$2(homeActivity, r16)).M(this);
                if (objM != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objM = Unit.f87273a;
                }
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (Intrinsics.e(homeActivity.x1().getString("enable_juspay_init_while_oncreate", "true"), "true")) {
                homeActivity.v1().a6((in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get());
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        dagger.a aVar8 = homeActivity.A0;
        if (aVar8 == null) {
            Intrinsics.l("rootTrackerHelper");
            throw null;
        }
        ((j1) aVar8.get()).b();
        dagger.a aVar9 = homeActivity.A0;
        if (aVar9 == null) {
            Intrinsics.l("rootTrackerHelper");
            throw null;
        }
        j1 j1Var = (j1) aVar9.get();
        Context applicationContext = homeActivity.getApplicationContext();
        applicationContext.getClass();
        j1Var.a(applicationContext);
        com.bumptech.glide.d.T(homeActivity, homeActivity.D1());
        in.swiggy.android.utils.b0.a();
        if (!z) {
            homeActivity.v1().d4();
        }
        in.swiggy.android.commoninterfaces.e eVar = in.swiggy.android.discovery.utils.o.f43217a;
        dagger.a aVar10 = homeActivity.R;
        if (aVar10 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        Object obj4 = aVar10.get();
        obj4.getClass();
        in.swiggy.android.commoninterfaces.e eVar2 = (in.swiggy.android.commoninterfaces.e) obj4;
        dagger.a aVar11 = homeActivity.x1;
        if (aVar11 == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        Object obj5 = aVar11.get();
        obj5.getClass();
        in.swiggy.android.discovery.utils.o.b((in.swiggy.android.analytics.newrelic.b) obj5, eVar2);
        return Unit.f87273a;
    }
}
