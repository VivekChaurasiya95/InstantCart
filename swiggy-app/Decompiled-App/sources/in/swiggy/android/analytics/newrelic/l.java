package in.swiggy.android.analytics.newrelic;

import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.SwiggyApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadPoolExecutor f30103e = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(500), new com.appsflyer.internal.g(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30104a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f30106d;

    public l(SwiggyApplication swiggyApplication, boolean z) {
        swiggyApplication.getClass();
        this.f30104a = z;
        this.b = new ArrayList();
        this.f30105c = true;
        this.f30106d = new HashMap();
    }

    public static void p(Function0 function0) {
        f30103e.execute(new androidx.compose.ui.platform.l(2, function0));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void a(String str, Map map) {
        if (str == null || str.length() == 0) {
            return;
        }
        in.swiggy.android.analytics.newrelic.models.b bVar = in.swiggy.android.feature.logout.a.f49545c;
        if (in.swiggy.android.feature.logout.a.M(bVar != null ? bVar.getGenericEvents() : null, str)) {
            return;
        }
        p(new androidx.compose.foundation.relocation.f(3, this, str, map != null ? new HashMap(map) : p0.c()));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void b(String str, Map map) {
        if (str.length() == 0) {
            return;
        }
        in.swiggy.android.analytics.newrelic.models.b bVar = in.swiggy.android.feature.logout.a.f49545c;
        if (in.swiggy.android.feature.logout.a.M(bVar != null ? bVar.getApiEvents() : null, str)) {
            return;
        }
        p(new i(this, str, new HashMap(map), 0));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final synchronized void c(String str, HashMap map) {
        n(str, map);
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void d(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        in.swiggy.android.analytics.newrelic.models.b bVar = in.swiggy.android.feature.logout.a.f49545c;
        if (in.swiggy.android.feature.logout.a.M(bVar != null ? bVar.getStatusCodeEvents() : null, "error-track-view-shown")) {
            return;
        }
        p(new g(this, str, androidx.compose.ui.unit.a.p("status", "error-track-view-shown"), 2));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final synchronized void e(String str, long j2, Map map) {
        str.getClass();
        map.getClass();
        o(str, j2, map);
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final synchronized void f(String str) {
        r(str, new LinkedHashMap());
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final synchronized void g(String str) {
        n(str, new HashMap());
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void h(String str, Map map) {
        if (str.length() == 0) {
            return;
        }
        in.swiggy.android.analytics.newrelic.models.b bVar = in.swiggy.android.feature.logout.a.f49545c;
        if (in.swiggy.android.feature.logout.a.M(bVar != null ? bVar.getErrorEvents() : null, str)) {
            return;
        }
        p(new i(this, str, map != null ? new HashMap(map) : p0.c(), 1));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void i(HashMap map, String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return;
        }
        in.swiggy.android.analytics.newrelic.models.b bVar = in.swiggy.android.feature.logout.a.f49545c;
        if (in.swiggy.android.feature.logout.a.M(bVar != null ? bVar.getStatusCodeEvents() : null, str2)) {
            return;
        }
        HashMap mapP = androidx.compose.ui.unit.a.p("status", str2);
        for (Map.Entry entry : map.entrySet()) {
            mapP.put((String) entry.getKey(), entry.getValue());
        }
        p(new g(this, str, mapP, 1));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void j(final String str, final String str2, Map map) {
        final Map map2 = map != null ? new HashMap(map) : p0.c();
        p(new Function0() { // from class: in.swiggy.android.analytics.newrelic.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.f30099a.q(str, str2, map2);
                return Unit.f87273a;
            }
        });
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final synchronized void k(String str, LinkedHashMap linkedHashMap) {
        r(str, linkedHashMap);
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final void l(LinkedHashMap linkedHashMap) {
        p(new androidx.compose.animation.core.d(13, this, linkedHashMap != null ? new HashMap(linkedHashMap) : p0.c()));
    }

    @Override // in.swiggy.android.analytics.newrelic.b
    public final synchronized void m(String str) {
        n(str, new HashMap());
    }

    public final void n(String str, HashMap map) {
        Object failure;
        if (com.bumptech.glide.d.e0(str) && this.f30106d.containsKey(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            k kVar = (k) this.f30106d.get(str);
            Long lValueOf = kVar != null ? Long.valueOf(kVar.b()) : null;
            k kVar2 = (k) this.f30106d.get(str);
            Map mapA = kVar2 != null ? kVar2.a() : null;
            lValueOf.getClass();
            if (jCurrentTimeMillis - lValueOf.longValue() > 0 && jCurrentTimeMillis - lValueOf.longValue() <= 30000) {
                HashMap map2 = new HashMap(map);
                map2.put("time_in_millis", Long.valueOf(jCurrentTimeMillis - lValueOf.longValue()));
                if (mapA != null) {
                    map2.putAll(mapA);
                }
                try {
                    kotlin.k kVar3 = Result.b;
                    in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                    failure = Boolean.valueOf(in.swiggy.android.commons.liteListing.g.f31891a.b);
                } catch (Throwable th) {
                    kotlin.k kVar4 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object obj = Boolean.FALSE;
                if (failure instanceof Result.Failure) {
                    failure = obj;
                }
                map2.put("lite_listing_enabled", failure);
                p(new g(this, str, map2, 0));
            }
            u.k(this.f30106d).remove(str);
        }
    }

    public final void o(String str, long j2, Map map) {
        Object failure;
        if (!com.bumptech.glide.d.d0(str) || 1 > j2 || j2 >= 30001) {
            return;
        }
        HashMap map2 = new HashMap(map);
        map2.put("time_in_millis", Long.valueOf(j2));
        map2.put("duration", Long.valueOf(j2));
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
            failure = Boolean.valueOf(in.swiggy.android.commons.liteListing.g.f31891a.b);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        map2.put("lite_listing_enabled", failure);
        p(new androidx.compose.foundation.relocation.f(4, this, str, map2));
    }

    public final void q(String str, String str2, Map map) {
        Set setEntrySet;
        String strA0 = (map == null || (setEntrySet = map.entrySet()) == null) ? null : CollectionsKt.a0(setEntrySet, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "[", "]", 60, "…", new h(0));
        StringBuilder sbW = w.w("NR recordCustomEvent | type=", str, " | name=", str2, " |  | attrs=");
        sbW.append(strA0);
        in.swiggy.android.commons.utils.w.j("NewrelicPerformanceUtils", sbW.toString());
        boolean zIsStarted = NewRelic.isStarted();
        if (this.f30104a && !zIsStarted) {
            in.swiggy.android.commons.utils.w.e("NewrelicPerformanceUtils", "NewRelic not started. Queuing event: type=" + str + ", name=" + str2);
            synchronized (this.b) {
                this.b.add(new e(str, str2, map));
            }
            return;
        }
        if (NewRelic.recordCustomEvent(str, str2, map) && this.f30104a) {
            synchronized (this.b) {
                try {
                    if (this.f30105c && !this.b.isEmpty()) {
                        this.f30105c = false;
                        for (e eVar : this.b) {
                            if (!NewRelic.recordCustomEvent(eVar.c(), eVar.b(), eVar.a())) {
                                in.swiggy.android.commons.utils.w.l("NewrelicPerformanceUtils", new Throwable("Failed to trigger queued event: type=" + eVar.c()));
                            }
                        }
                        this.b.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void r(String str, LinkedHashMap linkedHashMap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m.c();
        if (str == null || str.length() == 0) {
            return;
        }
        HashMap map = this.f30106d;
        map.remove(str);
        map.put(str, new k(jCurrentTimeMillis, new HashMap(linkedHashMap)));
    }
}
