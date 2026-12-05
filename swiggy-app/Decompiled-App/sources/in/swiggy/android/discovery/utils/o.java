package in.swiggy.android.discovery.utils;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.commoninterfaces.e f43217a;
    public static in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f43218c = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(28));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f43219d = new ArrayList();

    public static void a(in.swiggy.android.widget.list.unserviceable.restaurant.di.b bVar) {
        Long lValueOf;
        boolean z = bVar instanceof m;
        ArrayList arrayList = f43219d;
        if (z) {
            m mVar = (m) bVar;
            arrayList.add(new Pair(new n(mVar.f43213c, mVar.f43214d), Long.valueOf(mVar.f43215e)));
            return;
        }
        if (!(bVar instanceof l)) {
            androidx.work.impl.model.p.j();
            return;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                lValueOf = null;
                break;
            }
            Pair pair = (Pair) arrayList.get(size);
            n nVar = (n) pair.f87263a;
            long jLongValue = ((Number) pair.b).longValue();
            l lVar = (l) bVar;
            if (nVar.f43216a.equals(lVar.f43210c) && nVar.b.equals(lVar.f43211d)) {
                lValueOf = Long.valueOf(jLongValue);
                arrayList.remove(size);
                break;
            }
        }
        l lVar2 = (l) bVar;
        long j2 = lVar2.f43212e;
        HashMap mapE = p0.e(new Pair("discoveryScreenName", lVar2.f43210c), new Pair("stage", lVar2.f43211d), new Pair("discoveryEndTimeMs", Long.valueOf(j2)));
        if (lValueOf != null) {
            mapE.put("discoveryStartTimeMs", lValueOf);
            mapE.put("discoveryTotalTimeMs", Long.valueOf(j2 - lValueOf.longValue()));
            in.swiggy.android.analytics.newrelic.b bVar2 = b;
            if (bVar2 != null) {
                bVar2.a("PageLoadTrace", mapE);
            }
        }
    }

    public static void b(in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commoninterfaces.e eVar) {
        eVar.getClass();
        bVar.getClass();
        f43217a = eVar;
        b = bVar;
    }

    public static void c(String str, String str2) {
        str.getClass();
        if (((Boolean) f43218c.getF87262a()).booleanValue()) {
            a(new l(str, str2, System.currentTimeMillis()));
        }
    }

    public static void d(String str, String str2) {
        if (((Boolean) f43218c.getF87262a()).booleanValue()) {
            a(new m(str, str2, System.currentTimeMillis()));
        }
    }
}
