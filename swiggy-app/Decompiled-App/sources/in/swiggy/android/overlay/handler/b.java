package in.swiggy.android.overlay.handler;

import android.content.SharedPreferences;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.appevents.j;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.overlay.data.g;
import in.swiggy.android.overlay.data.h;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements LifecycleObserver {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f61314k = q.a(b.class).f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f61315a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f61316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f61317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f61318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f61319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u1 f61320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f61321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f61322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f61323j;

    public b(SharedPreferences sharedPreferences, k kVar, dagger.a aVar) {
        sharedPreferences.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f61315a = sharedPreferences;
        this.b = kVar;
        this.f61316c = aVar;
        final int i2 = 0;
        this.f61317d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.overlay.handler.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        String value = ((IFeatureFlags) bVar.f61316c.get()).getValue("overlay_config");
                        if (value == null || value.length() == 0) {
                            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                            cVarT.getClass();
                            return (Map) cVarT.b(bVar.b.c(in.swiggy.android.overlay.a.overlay_config), new TypeToken<Map<String, ? extends Integer>>() { // from class: in.swiggy.android.overlay.handler.OverlayUseCase$overlayConfig_delegate$lambda$0$$inlined$fromJson$1
                            }.getType());
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                        cVarT2.getClass();
                        return (Map) cVarT2.b(value, new TypeToken<Map<String, ? extends Integer>>() { // from class: in.swiggy.android.overlay.handler.OverlayUseCase$overlayConfig_delegate$lambda$0$$inlined$fromJson$2
                        }.getType());
                    case 1:
                        return bVar.d().f61334i;
                    default:
                        dagger.a aVar2 = bVar.f61316c;
                        return Boolean.valueOf(j.O(((IFeatureFlags) aVar2.get()).getValue("enable_overlays_android_v4"), false) || j.O(((IFeatureFlags) aVar2.get()).getValue("overlay_framework_experiment"), false));
                }
            }
        });
        this.f61318e = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(3));
        this.f61319f = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(4));
        this.f61321h = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(5));
        final int i3 = 1;
        this.f61322i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.overlay.handler.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        String value = ((IFeatureFlags) bVar.f61316c.get()).getValue("overlay_config");
                        if (value == null || value.length() == 0) {
                            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                            cVarT.getClass();
                            return (Map) cVarT.b(bVar.b.c(in.swiggy.android.overlay.a.overlay_config), new TypeToken<Map<String, ? extends Integer>>() { // from class: in.swiggy.android.overlay.handler.OverlayUseCase$overlayConfig_delegate$lambda$0$$inlined$fromJson$1
                            }.getType());
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                        cVarT2.getClass();
                        return (Map) cVarT2.b(value, new TypeToken<Map<String, ? extends Integer>>() { // from class: in.swiggy.android.overlay.handler.OverlayUseCase$overlayConfig_delegate$lambda$0$$inlined$fromJson$2
                        }.getType());
                    case 1:
                        return bVar.d().f61334i;
                    default:
                        dagger.a aVar2 = bVar.f61316c;
                        return Boolean.valueOf(j.O(((IFeatureFlags) aVar2.get()).getValue("enable_overlays_android_v4"), false) || j.O(((IFeatureFlags) aVar2.get()).getValue("overlay_framework_experiment"), false));
                }
            }
        });
        final int i4 = 2;
        this.f61323j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.overlay.handler.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        String value = ((IFeatureFlags) bVar.f61316c.get()).getValue("overlay_config");
                        if (value == null || value.length() == 0) {
                            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                            cVarT.getClass();
                            return (Map) cVarT.b(bVar.b.c(in.swiggy.android.overlay.a.overlay_config), new TypeToken<Map<String, ? extends Integer>>() { // from class: in.swiggy.android.overlay.handler.OverlayUseCase$overlayConfig_delegate$lambda$0$$inlined$fromJson$1
                            }.getType());
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                        cVarT2.getClass();
                        return (Map) cVarT2.b(value, new TypeToken<Map<String, ? extends Integer>>() { // from class: in.swiggy.android.overlay.handler.OverlayUseCase$overlayConfig_delegate$lambda$0$$inlined$fromJson$2
                        }.getType());
                    case 1:
                        return bVar.d().f61334i;
                    default:
                        dagger.a aVar2 = bVar.f61316c;
                        return Boolean.valueOf(j.O(((IFeatureFlags) aVar2.get()).getValue("enable_overlays_android_v4"), false) || j.O(((IFeatureFlags) aVar2.get()).getValue("overlay_framework_experiment"), false));
                }
            }
        });
    }

    public final void a(h hVar, boolean z) {
        in.swiggy.android.overlay.data.e eVar = hVar instanceof in.swiggy.android.overlay.data.e ? (in.swiggy.android.overlay.data.e) hVar : null;
        if (eVar == null || eVar.a() != d().f61331f || z) {
            this.f61320g = n.w((d0) this.f61319f.getF87262a(), null, null, new OverlayUseCase$dispatchOverlayIntent$1(hVar, this, null), 3);
        }
    }

    public final void b(g gVar) {
        n.w((d0) this.f61319f.getF87262a(), null, null, new OverlayUseCase$dispatchOverlayIntentWithDelay$1(gVar, this, null), 3);
    }

    public final int c(OverlayType overlayType) {
        Integer num;
        Lazy lazy = this.f61317d;
        overlayType.getClass();
        try {
            Map map = (Map) lazy.getF87262a();
            if (map != null && (num = (Integer) map.get(overlayType.name())) != null) {
                return num.intValue();
            }
            Map map2 = (Map) lazy.getF87262a();
            return (map2 != null ? map2.size() : -1) + 1;
        } catch (JSONException unused) {
            Map map3 = (Map) lazy.getF87262a();
            return (map3 != null ? map3.size() : -1) + 1;
        }
    }

    public final e d() {
        return (e) this.f61321h.getF87262a();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroyDismissOverlayJob() {
    }

    public final boolean e() {
        return ((Boolean) this.f61323j.getF87262a()).booleanValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void stopListeningOverlayUseCase() {
        w.e(f61314k, "ON_STOP-triggered-" + Thread.currentThread().getName());
        e eVarD = d();
        long jCurrentTimeMillis = System.currentTimeMillis();
        eVarD.getClass();
        in.swiggy.android.overlay.data.a aVar = new in.swiggy.android.overlay.data.a("ON_STOP-triggered", jCurrentTimeMillis, null, null);
        ArrayList arrayList = eVarD.f61328c;
        String strC = m.t().c(aVar);
        strC.getClass();
        arrayList.add(strC);
        u1 u1Var = this.f61320g;
        if (u1Var != null) {
            u1Var.e(null);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(d().f61328c);
        d().f61328c.clear();
        n.w((d0) this.f61318e.getF87262a(), null, null, new OverlayUseCase$logOverlaysData$1(this, arrayList2, null), 3);
    }
}
