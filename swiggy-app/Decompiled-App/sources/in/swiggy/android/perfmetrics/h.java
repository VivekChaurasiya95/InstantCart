package in.swiggy.android.perfmetrics;

import android.os.SystemClock;
import androidx.work.impl.model.p;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dish.dishviewmodels.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f62120a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f62121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f62122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static j f62123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Long f62124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f62125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f62126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f62127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ArrayList f62128j = new ArrayList();

    static {
        new ArrayList();
    }

    public static Long a(String str) {
        ArrayList arrayList = f62128j;
        int size = arrayList.size();
        do {
            size--;
            if (-1 >= size) {
                return null;
            }
        } while (!Intrinsics.e(((g) ((Pair) arrayList.get(size)).f87263a).b, str));
        return (Long) ((Pair) arrayList.get(size)).b;
    }

    public static void b(u uVar) {
        Long l2;
        if (uVar instanceof b) {
            if (f62120a == null) {
                f62120a = (b) uVar;
                return;
            }
            return;
        }
        if (uVar instanceof a) {
            a aVar = (a) uVar;
            LinkedHashMap linkedHashMap = aVar.f62111c;
            if (f62120a == null || b) {
                return;
            }
            long jUptimeMillis = (SystemClock.uptimeMillis() - k.a()) - f62122d;
            f62122d = 0L;
            b bVar = f62120a;
            if (bVar == null) {
                Intrinsics.l("appLaunchEvent");
                throw null;
            }
            linkedHashMap.putAll(p0.i(new Pair(LogCategory.CONTEXT, bVar.f62112a.name()), new Pair("screen_name", aVar.f62110a), new Pair("gps", aVar.b ? "enabled" : "disabled"), new Pair("no_fragment_initialization_time", Long.valueOf(jUptimeMillis))));
            b = true;
            k.b(new in.swiggy.android.perfmetrics.model.a(k.a(), "app_launch", "", true, SystemClock.uptimeMillis(), linkedHashMap));
            return;
        }
        if (uVar instanceof e) {
            e eVar = (e) uVar;
            Map map = eVar.f62116c;
            boolean z = eVar.b;
            if (f62120a == null || f62121c) {
                return;
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            b bVar2 = f62120a;
            if (bVar2 == null) {
                Intrinsics.l("appLaunchEvent");
                throw null;
            }
            map.putAll(p0.i(new Pair(LogCategory.CONTEXT, bVar2.f62112a.name()), new Pair("screen_name", eVar.f62115a), new Pair("splash_shown", z ? "enabled" : "disabled")));
            if (z && (l2 = f62124f) != null) {
                map.put("splash_dismiss_duration", Long.valueOf(jUptimeMillis2 - l2.longValue()));
            }
            f62121c = true;
            if (!f62127i) {
                k.b(new in.swiggy.android.perfmetrics.model.a(k.a(), "l0_page_render_time", "", true, jUptimeMillis2, map));
                return;
            } else {
                ConcurrentLinkedQueue concurrentLinkedQueue = k.f62131a;
                k.b(new in.swiggy.android.perfmetrics.model.a(jUptimeMillis2, "l0_page_render_time", "", true, ((2 * jUptimeMillis2) + f62125g) - f62126h, map));
                return;
            }
        }
        if (!(uVar instanceof f)) {
            if (uVar instanceof g) {
                f62128j.add(new Pair(uVar, Long.valueOf(SystemClock.uptimeMillis())));
                return;
            }
            if (!(uVar instanceof c)) {
                if (uVar instanceof d) {
                    f62123e = new j(SystemClock.uptimeMillis(), (d) uVar);
                    return;
                } else {
                    p.j();
                    return;
                }
            }
            c cVar = (c) uVar;
            j jVar = f62123e;
            d dVar = jVar != null ? jVar.b : null;
            if (dVar == null) {
                ConcurrentLinkedQueue concurrentLinkedQueue2 = k.f62131a;
                k.b(new in.swiggy.android.perfmetrics.model.a(0L, "invalid_trace", "", false, 1000L, p0.i(new Pair("message", w.D("CustomEventEnd for ", cVar.f62113a, " without start")))));
                return;
            }
            String str = dVar.f62114a;
            if (!Intrinsics.e(str, cVar.f62113a)) {
                ConcurrentLinkedQueue concurrentLinkedQueue3 = k.f62131a;
                k.b(new in.swiggy.android.perfmetrics.model.a(0L, "invalid_trace", "", false, 1000L, p0.i(new Pair("message", w.n("CustomEventEnd for ", cVar.f62113a, " with different start event ", str)))));
                return;
            } else {
                ConcurrentLinkedQueue concurrentLinkedQueue4 = k.f62131a;
                k.b(new in.swiggy.android.perfmetrics.model.a(jVar.f62130a, dVar.f62114a, "", false, SystemClock.uptimeMillis(), dVar.b));
                f62123e = null;
                return;
            }
        }
        f fVar = (f) uVar;
        int size = f62128j.size() - 1;
        while (true) {
            if (-1 >= size) {
                size = -1;
                break;
            }
            ArrayList arrayList = f62128j;
            if (Intrinsics.e(((g) ((Pair) arrayList.get(size)).f87263a).b, fVar.f62117a)) {
                fVar.f62118c.putAll(p0.i(new Pair("source_screen_name", ((g) ((Pair) arrayList.get(size)).f87263a).f62119a), new Pair("screen_name", fVar.f62117a)));
                LinkedHashMap linkedHashMap2 = in.swiggy.android.perfmetrics.utils.a.f62144a;
                String str2 = fVar.f62117a;
                str2.getClass();
                Map map2 = (Map) in.swiggy.android.perfmetrics.utils.a.f62144a.remove(str2);
                if (map2 != null) {
                    fVar.f62118c.putAll(map2);
                }
                fVar.f62118c.putAll(in.swiggy.android.perfmetrics.utils.a.f62145c);
                fVar.f62118c.putAll(s.W());
                ConcurrentLinkedQueue concurrentLinkedQueue5 = k.f62131a;
                k.b(new in.swiggy.android.perfmetrics.model.a(((Number) ((Pair) arrayList.get(size)).b).longValue(), "page_load", fVar.f62117a, fVar.b, SystemClock.uptimeMillis(), fVar.f62118c));
                break;
            }
            size--;
        }
        if (size >= 0) {
            ArrayList arrayList2 = f62128j;
            if (size < arrayList2.size()) {
                arrayList2.remove(size);
            }
        }
    }

    public static in.swiggy.android.perfmetrics.model.a c(String str, HashMap map) {
        in.swiggy.android.perfmetrics.model.a aVar = (in.swiggy.android.perfmetrics.model.a) k.f62134e.getF87262a();
        aVar.getClass();
        in.swiggy.android.perfmetrics.model.a aVar2 = new in.swiggy.android.perfmetrics.model.a(str.concat("-screen-global"), map, aVar.f62139e, 0L, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : linkedHashMap.keySet()) {
            Object obj = linkedHashMap.get(str2);
            if (obj != null) {
                aVar2.f62137c.put(str2, obj);
            }
        }
        aVar2.f62139e = SystemClock.uptimeMillis();
        return k.b(aVar2);
    }
}
