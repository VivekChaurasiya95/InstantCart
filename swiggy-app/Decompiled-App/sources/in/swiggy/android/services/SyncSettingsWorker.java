package in.swiggy.android.services;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.WorkerParameters;
import androidx.work.p;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.apputils.services.worker.AbstractWorker;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.network.requests.u;
import in.swiggy.android.utils.k;
import in.swiggy.android.utils.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB{\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\b\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/services/SyncSettingsWorker;", "Lin/swiggy/android/apputils/services/worker/AbstractWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/repositories/interfaces/b;", "xpExperimentContext", "Lin/swiggy/android/analytics/newrelic/b;", "newrelicPerformanceUtils", "Lin/swiggy/android/tejas/network/b;", "apiGeneratedService", "Lin/swiggy/android/tejas/feature/settings/repository/a;", "settingsRepository", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/commoninterfaces/e;", PaymentConstants.Category.CONFIG, "Lin/swiggy/android/feature/featureFlags/v2/d;", "appConfigProvider", "Lin/swiggy/android/feature/featureFlags/v2/usecase/a;", "appConfigProcessorUseCase", "Lin/swiggy/android/feature/featureFlags/v2/conflict/b;", "featureFlagConflictDetector", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Landroid/content/SharedPreferences;Lin/swiggy/android/repositories/interfaces/b;Lin/swiggy/android/analytics/newrelic/b;Lin/swiggy/android/tejas/network/b;Lin/swiggy/android/tejas/feature/settings/repository/a;Ldagger/a;Ldagger/a;Lin/swiggy/android/feature/featureFlags/v2/d;Lin/swiggy/android/feature/featureFlags/v2/usecase/a;Lin/swiggy/android/feature/featureFlags/v2/conflict/b;)V", "com/google/android/play/core/splitinstall/o", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SyncSettingsWorker extends AbstractWorker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f64311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f64312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f64313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.settings.repository.a f64314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.a f64315m;
    public final dagger.a n;
    public final in.swiggy.android.feature.featureFlags.v2.usecase.a o;
    public final in.swiggy.android.feature.featureFlags.v2.conflict.b p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSettingsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.repositories.interfaces.b bVar, @NotNull in.swiggy.android.analytics.newrelic.b bVar2, @NotNull in.swiggy.android.tejas.network.b bVar3, @NotNull in.swiggy.android.tejas.feature.settings.repository.a aVar, @NotNull dagger.a aVar2, @NotNull dagger.a aVar3, @NotNull in.swiggy.android.feature.featureFlags.v2.d dVar, @NotNull in.swiggy.android.feature.featureFlags.v2.usecase.a aVar4, @NotNull in.swiggy.android.feature.featureFlags.v2.conflict.b bVar4) {
        super(context, workerParameters, bVar3);
        context.getClass();
        workerParameters.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        dVar.getClass();
        aVar4.getClass();
        bVar4.getClass();
        this.f64311i = sharedPreferences;
        this.f64312j = bVar;
        this.f64313k = bVar2;
        this.f64314l = aVar;
        this.f64315m = aVar2;
        this.n = aVar3;
        this.o = aVar4;
        this.p = bVar4;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        Collection collectionL;
        Set setKeySet;
        w.e("SyncSettingsWorker", "SyncSettingsWorker initiated");
        String strB = getInputData().b("setting_api_business_line");
        if (strB == null) {
            strB = LayoutType.FOOD.getValue();
        }
        String string = this.f64311i.getString("swiggy_stringsVersion", "0");
        LinkedHashMap linkedHashMapT = Intrinsics.e(strB, LayoutType.INSTAMART.getValue()) ? com.airbnb.lottie.compose.a.t("im_home_hide_bottombar_onscroll", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : k.g();
        dagger.a aVar = this.n;
        Object obj = aVar.get();
        obj.getClass();
        if (m.f((in.swiggy.android.commoninterfaces.e) obj).b() && (setKeySet = linkedHashMapT.keySet()) != null) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                linkedHashMapT.put((String) it.next(), "");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapT.entrySet()) {
            String str = (String) entry.getKey();
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (Character.isUpperCase(str.charAt(i2))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                    break;
                }
            }
        }
        u uVar = new u(string, linkedHashMap);
        LayoutType layoutType = LayoutType.INSTAMART;
        if (Intrinsics.e(strB, layoutType.getValue())) {
            LinkedList linkedList = new LinkedList();
            linkedList.add("im_home_hide_bottombar_onscroll");
            collectionL = linkedList;
        } else {
            collectionL = a0.l("enable_address_revamp", "food_similar_rest_cache_enabled");
        }
        ArrayList arrayList = new ArrayList(collectionL);
        ConfigSource configSource = ConfigSource.SETTINGS;
        in.swiggy.android.feature.featureFlags.v2.usecase.a aVar2 = this.o;
        List listB = aVar2.b(configSource);
        if (listB != null) {
            arrayList.addAll(listB);
        }
        uVar.b(CollectionsKt.E0(CollectionsKt.H0(arrayList)));
        uVar.a(aVar2.a(configSource));
        in.swiggy.android.tejas.apiServices.f fVar = (in.swiggy.android.tejas.apiServices.f) this.f30399g.getF87262a();
        String str2 = Intrinsics.e(strB, layoutType.getValue()) ? "instamart" : "app_launch";
        in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new g(this, strB), null);
        in.swiggy.android.perfkit.perfprofiling.network.a aVar3 = new in.swiggy.android.perfkit.perfprofiling.network.a(10);
        Object obj2 = this.f64315m.get();
        obj2.getClass();
        Object obj3 = aVar.get();
        obj3.getClass();
        fVar.h(uVar, str2, cVar, aVar3, io.reactivex.internal.functions.c.f86441c, this.f64314l, Boolean.valueOf(in.swiggy.android.swiggylynx.utils.f.x((IFeatureFlags) obj2, (in.swiggy.android.commoninterfaces.e) obj3)));
        return p.b();
    }
}
