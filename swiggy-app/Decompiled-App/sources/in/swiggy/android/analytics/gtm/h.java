package in.swiggy.android.analytics.gtm;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.klytics.model.output.n;
import in.swiggy.swiggylytics.Swiggylytics;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.impl.DefaultLogger;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import in.swiggy.swiggylytics.core.utils.NonConfigEventTransformer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static h f30042k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Swiggylytics f30043a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f30044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f30045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f30046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f30049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SwiggylyticsConfigManager f30050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f30051j;

    public h(Context context, in.swiggy.android.dependencyconfig.a aVar, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences, SwiggylyticsConfigManager swiggylyticsConfigManager, Set set) {
        HashMap map = new HashMap();
        this.b = map;
        HashMap map2 = new HashMap();
        this.f30044c = map2;
        HashMap map3 = new HashMap();
        this.f30045d = map3;
        HashMap map4 = new HashMap();
        this.f30046e = map4;
        new HashMap();
        this.f30050i = swiggylyticsConfigManager;
        this.f30051j = set;
        map.put("schemaVersion", swiggylyticsConfigManager.e());
        map.put("name", "GTMEventV2");
        map.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, "swiggy_consumer");
        map3.put("schemaVersion", swiggylyticsConfigManager.g());
        map3.put("name", "CartAttributionEvent");
        map3.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, "GOKU");
        map4.put("schemaVersion", swiggylyticsConfigManager.p());
        map4.put("name", "MenuAttributionEvent");
        map4.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, "GOKU");
        map2.put("schemaVersion", swiggylyticsConfigManager.b());
        map2.put("name", "LandingSourceEventV2");
        map2.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, "swiggy_consumer");
        this.f30049h = sharedPreferences;
        this.f30047f = v.t(aVar.f41462a, "android_swiggylytics", "true");
        boolean zEqualsIgnoreCase = IOUtils.a(context, "swiggylytics_migration_experiment", "true").equalsIgnoreCase("true");
        this.f30048g = zEqualsIgnoreCase;
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar2;
        NetworkConfig networkConfig = new NetworkConfig(dVar.d().d());
        BoundedSchedulers.b = v.t(aVar.f41462a, "should_use_bounded_pool", "true");
        ArrayList arrayListA = aVar.a();
        int i2 = in.swiggy.android.dependencyconfig.c.f41466a[dVar.a().ordinal()];
        in.swiggy.android.commoninterfaces.d dVar2 = dVar.f41467a;
        if (i2 == 1) {
            dVar2.getClass();
        } else {
            dVar2.getClass();
        }
        dVar.e();
        if (Swiggylytics.f85391g == null) {
            Swiggylytics.f85391g = new Swiggylytics(context, new DefaultLogger(), null, zEqualsIgnoreCase, networkConfig, set, arrayListA);
        }
        this.f30043a = Swiggylytics.f85391g;
    }

    public static h b(ContextWrapper contextWrapper, in.swiggy.android.dependencyconfig.a aVar, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences, SwiggylyticsConfigManager swiggylyticsConfigManager, Set set) {
        if (f30042k == null) {
            f30042k = new h(contextWrapper, aVar, aVar2, sharedPreferences, swiggylyticsConfigManager, set);
        }
        return f30042k;
    }

    public final HashMap a(Object obj) {
        HashMap map = new HashMap(this.b);
        map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        map.put("uuid", UUID.randomUUID().toString());
        map.put("eventId", obj);
        return map;
    }

    public final void c(c cVar, g gVar) {
        if (this.f30047f) {
            synchronized ("h") {
                try {
                    Map mapB = gVar.b(cVar);
                    if (!mapB.isEmpty()) {
                        mapB.put("user_agent", com.bumptech.glide.d.U(this.f30049h));
                        Long lValueOf = Long.valueOf(cVar.f30024j);
                        HashMap map = new HashMap(this.f30044c);
                        map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                        map.put("uuid", UUID.randomUUID().toString());
                        map.put("eventId", lValueOf);
                        Event event = new Event(map, mapB);
                        event.f85621g = EventType.Batched;
                        this.f30043a.h(event);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void d(c cVar, e eVar, CustomEventType customEventType) {
        Map mapA = eVar.a(cVar);
        if (mapA.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferences = this.f30049h;
        mapA.put("adId", sharedPreferences.getString("adId", ""));
        mapA.put(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, Boolean.valueOf(sharedPreferences.getBoolean(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, false)));
        mapA.put("userAgent", com.bumptech.glide.d.U(sharedPreferences));
        Event event = new Event(a(((LinkedHashMap) mapA).get("sqn")), mapA);
        event.f85622h = customEventType;
        for (EventHandler eventHandler : this.f30051j) {
            if (eventHandler.b(event)) {
                this.f30043a.h(eventHandler.f(event));
            }
        }
    }

    public final void e(c cVar, e eVar, boolean z, in.swiggy.android.analytics.newrelic.b bVar) {
        if (this.f30047f) {
            synchronized ("h") {
                try {
                    Map mapA = eVar.a(cVar);
                    if (!mapA.isEmpty()) {
                        mapA.put("adId", this.f30049h.getString("adId", ""));
                        mapA.put(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, Boolean.valueOf(this.f30049h.getBoolean(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, false)));
                        mapA.put("userAgent", com.bumptech.glide.d.U(this.f30049h));
                        HashMap mapA2 = a(((LinkedHashMap) mapA).get("sqn"));
                        Event event = new Event(mapA2, mapA);
                        if (this.f30043a.d(event) || this.f30048g) {
                            if (z && this.f30043a.c(event) == EventType.RealTime) {
                                HashMap map = new HashMap();
                                map.putAll(mapA2);
                                map.putAll(mapA);
                                bVar.a("swiggylytics_click", map);
                            }
                            if (this.f30049h.getString("android_enable_ads_impression_logging", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true") && cVar.f30019e.equals("impression") && this.f30043a.c(event) == EventType.RealTime) {
                                HashMap map2 = new HashMap();
                                map2.putAll(mapA2);
                                map2.putAll(mapA);
                                bVar.a("ads_event_impression", map2);
                            }
                            if (this.f30048g && this.f30043a.c(event) == EventType.RealTime) {
                                this.f30043a.h(NonConfigEventTransformer.a(event));
                            }
                            this.f30043a.h(event);
                            for (EventHandler eventHandler : this.f30051j) {
                                if (eventHandler.b(event)) {
                                    this.f30043a.h(eventHandler.f(event));
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void f(in.swiggy.klytics.model.output.g gVar, in.swiggy.android.analytics.newrelic.b bVar) {
        Map map;
        HashMap map2;
        if (this.f30047f) {
            boolean zEquals = gVar.a().equals("click");
            boolean zEquals2 = gVar.a().equals("impression");
            synchronized ("h") {
                try {
                    n nVarB = gVar.b();
                    if (nVarB != null) {
                        map = nVarB.a();
                        map2 = nVarB.b();
                    } else {
                        map = new HashMap();
                        map2 = new HashMap();
                    }
                    Event event = new Event(map2, map);
                    if (this.f30043a.d(event) || this.f30048g) {
                        if (zEquals && this.f30043a.c(event) == EventType.RealTime) {
                            HashMap map3 = new HashMap();
                            map3.putAll(map2);
                            map3.putAll(map);
                            bVar.a("swiggylytics_click", map3);
                        }
                        if (this.f30049h.getString("android_enable_ads_impression_logging", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true") && zEquals2 && this.f30043a.c(event) == EventType.RealTime) {
                            HashMap map4 = new HashMap();
                            map4.putAll(map2);
                            map4.putAll(map);
                            bVar.a("ads_event_impression", map4);
                        }
                        if (this.f30048g && this.f30043a.c(event) == EventType.RealTime) {
                            this.f30043a.h(NonConfigEventTransformer.a(event));
                        }
                        this.f30043a.h(event);
                        for (EventHandler eventHandler : this.f30051j) {
                            if (eventHandler.b(event)) {
                                this.f30043a.h(eventHandler.f(event));
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
