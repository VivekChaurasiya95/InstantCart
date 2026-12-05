package in.swiggy.android.mvvm.viewmodels.nux;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moengage.core.internal.utils.f;
import in.swiggy.android.apputils.x;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.d;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.network.requests.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {
    public final Lazy A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f58157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f58158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Application f58159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.launch.prelaunch.c f58160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SharedPreferences f58161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f58162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f58163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IFeatureFlags f58164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f58165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.eventMigration.b f58166m;
    public in.swiggy.android.analytics.newrelic.b n;
    public Set o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public in.swiggy.android.commons.utils.a v;
    public dagger.a w;
    public final Lazy x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    public b(dagger.a aVar, in.swiggy.android.mvvm.home.viewmodel.b bVar, Application application) {
        aVar.getClass();
        bVar.getClass();
        application.getClass();
        this.f58157d = aVar;
        this.f58158e = bVar;
        this.f58159f = application;
        final int i2 = 0;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.viewmodels.nux.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar2 = bVar2.s;
                        if (aVar2 != null) {
                            return new in.swiggy.android.dataencryption.userdetails.a(aVar2);
                        }
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    default:
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        map.putAll(x.d());
                        f fVar = d.f48706a;
                        map.putAll(fVar.g());
                        HashMap map2 = new HashMap();
                        map2.put("whatsapp_default_otp_v2", "variant1");
                        map2.put("show_home_page_onboarding", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        map2.put("ux4_media_platform_v2", "imagekit");
                        arrayList.addAll(new ArrayList(map2.keySet()));
                        arrayList.addAll(fVar.h().keySet());
                        dagger.a aVar3 = bVar2.t;
                        if (aVar3 == null) {
                            Intrinsics.l("appConfigProcessorUseCase");
                            throw null;
                        }
                        List listB = ((in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar3.get()).b(ConfigSource.PRE_LAUNCH);
                        if (listB != null) {
                            arrayList.addAll(listB);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            for (int i4 = 0; i4 < str.length(); i4++) {
                                if (Character.isUpperCase(str.charAt(i4))) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                                break;
                            }
                        }
                        List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
                        dagger.a aVar4 = bVar2.t;
                        if (aVar4 != null) {
                            return new s(linkedHashMap, listE0, ((in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar4.get()).a(ConfigSource.PRE_LAUNCH));
                        }
                        Intrinsics.l("appConfigProcessorUseCase");
                        throw null;
                }
            }
        });
        MutableLiveData mutableLiveData = new MutableLiveData(in.swiggy.android.tejas.feature.launch.prelaunch.a.b.INSTANCE);
        this.y = mutableLiveData;
        this.z = mutableLiveData;
        final int i3 = 1;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.viewmodels.nux.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = bVar2.s;
                        if (aVar2 != null) {
                            return new in.swiggy.android.dataencryption.userdetails.a(aVar2);
                        }
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    default:
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        map.putAll(x.d());
                        f fVar = d.f48706a;
                        map.putAll(fVar.g());
                        HashMap map2 = new HashMap();
                        map2.put("whatsapp_default_otp_v2", "variant1");
                        map2.put("show_home_page_onboarding", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        map2.put("ux4_media_platform_v2", "imagekit");
                        arrayList.addAll(new ArrayList(map2.keySet()));
                        arrayList.addAll(fVar.h().keySet());
                        dagger.a aVar3 = bVar2.t;
                        if (aVar3 == null) {
                            Intrinsics.l("appConfigProcessorUseCase");
                            throw null;
                        }
                        List listB = ((in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar3.get()).b(ConfigSource.PRE_LAUNCH);
                        if (listB != null) {
                            arrayList.addAll(listB);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            for (int i5 = 0; i5 < str.length(); i5++) {
                                if (Character.isUpperCase(str.charAt(i5))) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                                break;
                            }
                        }
                        List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
                        dagger.a aVar4 = bVar2.t;
                        if (aVar4 != null) {
                            return new s(linkedHashMap, listE0, ((in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar4.get()).a(ConfigSource.PRE_LAUNCH));
                        }
                        Intrinsics.l("appConfigProcessorUseCase");
                        throw null;
                }
            }
        });
    }

    public final in.swiggy.android.commons.utils.contextservice.c R3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f58165l;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("mContextService");
        throw null;
    }

    public final void S3() {
        in.swiggy.android.tejas.feature.launch.prelaunch.c cVar = this.f58160g;
        if (cVar != null) {
            i.o(new q(new n(cVar.b((s) this.A.getF87262a()), new PreLaunchViewModel$makeApiCall$1(this, null), 1), new PreLaunchViewModel$makeApiCall$2(this, null), 3), ViewModelKt.getViewModelScope(this));
        } else {
            Intrinsics.l("preLaunchUseCase");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:37:0x00a8->B:49:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T3(LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) throws Throwable {
        PreLaunchViewModel$saveToFeatureFlags$1 preLaunchViewModel$saveToFeatureFlags$1;
        int i2;
        int i3;
        Map<String, String> map;
        Iterator it;
        IFeatureFlags iFeatureFlags;
        if (continuationImpl instanceof PreLaunchViewModel$saveToFeatureFlags$1) {
            preLaunchViewModel$saveToFeatureFlags$1 = (PreLaunchViewModel$saveToFeatureFlags$1) continuationImpl;
            int i4 = preLaunchViewModel$saveToFeatureFlags$1.f58155h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                preLaunchViewModel$saveToFeatureFlags$1.f58155h = i4 - Integer.MIN_VALUE;
            } else {
                preLaunchViewModel$saveToFeatureFlags$1 = new PreLaunchViewModel$saveToFeatureFlags$1(this, continuationImpl);
            }
        } else {
            preLaunchViewModel$saveToFeatureFlags$1 = new PreLaunchViewModel$saveToFeatureFlags$1(this, continuationImpl);
        }
        Object obj = preLaunchViewModel$saveToFeatureFlags$1.f58153f;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = preLaunchViewModel$saveToFeatureFlags$1.f58155h;
        int i6 = 0;
        if (i5 == 0) {
            l.b(obj);
            if (linkedHashMap != null) {
                preLaunchViewModel$saveToFeatureFlags$1.f58149a = linkedHashMap;
                preLaunchViewModel$saveToFeatureFlags$1.f58151d = 0;
                preLaunchViewModel$saveToFeatureFlags$1.f58155h = 1;
                e eVar = o0.f88175a;
                Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new PreLaunchViewModel$saveStartUpTrackerFlag$2(this, linkedHashMap, null), preLaunchViewModel$saveToFeatureFlags$1);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
                if (objD != obj2) {
                    i2 = 0;
                }
                return obj2;
            }
            return Unit.f87273a;
        }
        if (i5 == 1) {
            int i7 = preLaunchViewModel$saveToFeatureFlags$1.f58151d;
            LinkedHashMap linkedHashMap2 = preLaunchViewModel$saveToFeatureFlags$1.f58149a;
            l.b(obj);
            i2 = i7;
            linkedHashMap = linkedHashMap2;
        } else {
            if (i5 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i8 = preLaunchViewModel$saveToFeatureFlags$1.f58152e;
            i3 = preLaunchViewModel$saveToFeatureFlags$1.f58151d;
            it = preLaunchViewModel$saveToFeatureFlags$1.f58150c;
            map = preLaunchViewModel$saveToFeatureFlags$1.b;
            l.b(obj);
            i6 = i8;
        }
        while (it.hasNext()) {
            iFeatureFlags = (IFeatureFlags) it.next();
            preLaunchViewModel$saveToFeatureFlags$1.f58149a = null;
            preLaunchViewModel$saveToFeatureFlags$1.b = map;
            preLaunchViewModel$saveToFeatureFlags$1.f58150c = it;
            preLaunchViewModel$saveToFeatureFlags$1.f58151d = i3;
            preLaunchViewModel$saveToFeatureFlags$1.f58152e = i6;
            preLaunchViewModel$saveToFeatureFlags$1.f58155h = 2;
            if (iFeatureFlags.setValues(map, preLaunchViewModel$saveToFeatureFlags$1) == obj2) {
                return obj2;
            }
        }
        return Unit.f87273a;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null && !StringsKt.T(str2)) {
                linkedHashMap3.put(str, str2);
            }
        }
        Set set = this.o;
        if (set == null) {
            Intrinsics.l("runningFeatureFlags");
            throw null;
        }
        i3 = i2;
        map = linkedHashMap3;
        it = set.iterator();
        while (it.hasNext()) {
            iFeatureFlags = (IFeatureFlags) it.next();
            preLaunchViewModel$saveToFeatureFlags$1.f58149a = null;
            preLaunchViewModel$saveToFeatureFlags$1.b = map;
            preLaunchViewModel$saveToFeatureFlags$1.f58150c = it;
            preLaunchViewModel$saveToFeatureFlags$1.f58151d = i3;
            preLaunchViewModel$saveToFeatureFlags$1.f58152e = i6;
            preLaunchViewModel$saveToFeatureFlags$1.f58155h = 2;
            if (iFeatureFlags.setValues(map, preLaunchViewModel$saveToFeatureFlags$1) == obj2) {
                return obj2;
            }
        }
        return Unit.f87273a;
    }
}
