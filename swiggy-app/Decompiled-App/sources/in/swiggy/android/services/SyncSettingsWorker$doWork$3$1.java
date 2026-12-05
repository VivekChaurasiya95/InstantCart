package in.swiggy.android.services;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.network.responses.g0;
import in.swiggy.android.utils.k;
import in.swiggy.android.utils.m;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.SyncSettingsWorker$doWork$3$1", f = "SyncSettingsWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SyncSettingsWorker$doWork$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SyncSettingsWorker f64316a;
    public final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSettingsWorker$doWork$3$1(SyncSettingsWorker syncSettingsWorker, in.swiggy.android.tejas.commons.api.models.a aVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64316a = syncSettingsWorker;
        this.b = aVar;
        this.f64317c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SyncSettingsWorker$doWork$3$1(this.f64316a, this.b, this.f64317c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SyncSettingsWorker$doWork$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<String, String> map;
        Map<String, String> map2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        SyncSettingsWorker syncSettingsWorker = this.f64316a;
        in.swiggy.android.analytics.newrelic.b bVar = syncSettingsWorker.f64313k;
        SharedPreferences sharedPreferences = syncSettingsWorker.f64311i;
        dagger.a aVar = syncSettingsWorker.n;
        Object obj2 = aVar.get();
        obj2.getClass();
        boolean z = m.f((in.swiggy.android.commoninterfaces.e) obj2).b;
        String str = this.f64317c;
        in.swiggy.android.tejas.commons.api.models.a aVar2 = this.b;
        if (z) {
            g0 g0Var = (g0) aVar2.getData();
            LinkedHashMap linkedHashMap = (g0Var == null || (map2 = g0Var.options) == null) ? new LinkedHashMap() : new LinkedHashMap(map2);
            LinkedHashMap linkedHashMapT = Intrinsics.e(str, LayoutType.INSTAMART.getValue()) ? com.airbnb.lottie.compose.a.t("im_home_hide_bottombar_onscroll", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : k.g();
            g0 g0Var2 = (g0) aVar2.getData();
            if (g0Var2 != null && (map = g0Var2.options) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (Intrinsics.e(entry.getValue(), "") && linkedHashMapT.containsKey(key)) {
                        linkedHashMap.put(key, linkedHashMapT.get(key));
                    }
                }
            }
            k.b(sharedPreferences, linkedHashMap);
        } else {
            g0 g0Var3 = (g0) aVar2.getData();
            Map<String, String> map3 = g0Var3 != null ? g0Var3.options : null;
            k.b(sharedPreferences, map3);
        }
        in.swiggy.android.feature.featureFlags.v2.usecase.a aVar3 = syncSettingsWorker.o;
        HashMap appConfigList = aVar2.getAppConfigList();
        ConfigSource configSource = ConfigSource.SETTINGS;
        LinkedHashMap linkedHashMapC = aVar3.c(appConfigList, configSource);
        in.swiggy.android.feature.featureFlags.v2.conflict.b bVar2 = syncSettingsWorker.p;
        g0 g0Var4 = (g0) aVar2.getData();
        bVar2.a(g0Var4 != null ? g0Var4.options : null, linkedHashMapC, configSource);
        k.b(sharedPreferences, linkedHashMapC);
        LayoutType layoutType = LayoutType.FOOD;
        if (Intrinsics.e(str, layoutType.getValue())) {
            g0 g0Var5 = (g0) aVar2.getData();
            k.a(sharedPreferences, g0Var5 != null ? g0Var5.messages : null);
        }
        in.swiggy.android.repositories.interfaces.b bVar3 = syncSettingsWorker.f64312j;
        g0 g0Var6 = (g0) aVar2.getData();
        ((in.swiggy.android.repositories.saveablecontexts.h) bVar3).f(g0Var6 != null ? g0Var6.xpConfigMap : null);
        if (Intrinsics.e(str, layoutType.getValue())) {
            sharedPreferences.edit().putLong("settings_api_call_time", System.currentTimeMillis()).apply();
            g0 g0Var7 = (g0) aVar2.getData();
            Map<String, String> map4 = g0Var7 != null ? g0Var7.options : null;
            g0 g0Var8 = (g0) aVar2.getData();
            HashMap<String, String> map5 = g0Var8 != null ? g0Var8.xpConfigMap : null;
            if (map4 == null || map4.isEmpty()) {
                bVar.getClass();
                HashMap map6 = new HashMap();
                map6.put("error_type", "settings_api_empty_settings");
                bVar.a("app_launch_apis_call_event", map6);
            }
            if (map5 == null || map5.isEmpty()) {
                bVar.getClass();
                HashMap map7 = new HashMap();
                map7.put("error_type", "settings_api_empty_xp");
                bVar.a("app_launch_apis_call_event", map7);
            }
        }
        if (j.O(((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).c("android_cp_migration_enabled"), true)) {
            String string = sharedPreferences.getString("settings_feature_flag", "settingsAppDefault");
            bVar.j("cp_test", null, o0.b(new Pair("settings_test_value", string != null ? string : "")));
        }
        return Unit.f87273a;
    }
}
