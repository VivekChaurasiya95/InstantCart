package in.swiggy.android.splashrevamped;

import androidx.appcompat.widget.a1;
import in.swiggy.android.commoninterfaces.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f64612a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f64613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f64614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f64615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f64616f;

    public b(dagger.a aVar, dagger.a aVar2, d dVar) {
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        this.f64612a = aVar;
        this.b = aVar2;
        this.f64613c = dVar;
        this.f64614d = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 7));
        this.f64615e = new HashMap();
        this.f64616f = new HashMap();
    }

    public static void a(b bVar, SplashInstrumentationEvent splashInstrumentationEvent) {
        Map mapC = p0.c();
        bVar.getClass();
        splashInstrumentationEvent.getClass();
        HashMap map = bVar.f64615e;
        Object obj = map.get(splashInstrumentationEvent);
        if (obj == null) {
            obj = 0L;
        }
        long jLongValue = ((Number) obj).longValue();
        if (jLongValue == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        bVar.f64616f.put(splashInstrumentationEvent, Long.valueOf(jCurrentTimeMillis));
        HashMap mapR = a1.r(mapC);
        mapR.put("duration_of_event", Long.valueOf(jCurrentTimeMillis - jLongValue));
        mapR.put("event_name", in.swiggy.android.commons.utils.c.b0(splashInstrumentationEvent));
        map.put(splashInstrumentationEvent, 0L);
        if (((Boolean) bVar.f64614d.getF87262a()).booleanValue()) {
            bVar.f64613c.getClass();
            ((in.swiggy.android.analytics.newrelic.b) bVar.f64612a.get()).a("splash_metrics", mapR);
        }
    }

    public final void b(SplashInstrumentationEvent splashInstrumentationEvent, Map map) {
        splashInstrumentationEvent.getClass();
        map.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f64616f.put(splashInstrumentationEvent, Long.valueOf(jCurrentTimeMillis));
        Object obj = this.f64615e.get(splashInstrumentationEvent);
        if (obj == null) {
            obj = 0L;
        }
        long jLongValue = jCurrentTimeMillis - ((Number) obj).longValue();
        HashMap mapR = a1.r(map);
        mapR.put("duration_of_event", Long.valueOf(jLongValue));
        mapR.put("event_name", in.swiggy.android.commons.utils.c.b0(splashInstrumentationEvent));
        if (((Boolean) this.f64614d.getF87262a()).booleanValue()) {
            this.f64613c.getClass();
            ((in.swiggy.android.analytics.newrelic.b) this.f64612a.get()).a("splash_metrics", mapR);
        }
    }

    public final long d(SplashInstrumentationEvent splashInstrumentationEvent) {
        splashInstrumentationEvent.getClass();
        Long l2 = (Long) this.f64616f.get(splashInstrumentationEvent);
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        Long l3 = (Long) this.f64615e.get(splashInstrumentationEvent);
        return jLongValue - (l3 != null ? l3.longValue() : 0L);
    }

    public final void e(SplashInstrumentationEvent splashInstrumentationEvent) {
        splashInstrumentationEvent.getClass();
        this.f64615e.put(splashInstrumentationEvent, Long.valueOf(System.currentTimeMillis()));
    }
}
