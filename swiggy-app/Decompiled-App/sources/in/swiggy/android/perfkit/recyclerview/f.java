package in.swiggy.android.perfkit.recyclerview;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.l;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.perfkit.jankstats.i;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final in.swiggy.android.apps.swiggy.a o = new in.swiggy.android.apps.swiggy.a(12);
    public static volatile f p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f62034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f62035j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f62037l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f62027a = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(14));
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f62028c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f62029d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f62030e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f62031f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f62032g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f62036k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap f62038m = new ConcurrentHashMap();
    public final ConcurrentHashMap n = new ConcurrentHashMap();

    public static String f(RecyclerView recyclerView) {
        return androidx.compose.ui.unit.a.i(System.identityHashCode(recyclerView), recyclerView.getClass().getName(), "@");
    }

    public static void g(String str, String str2, Map map) {
        in.swiggy.android.perfkit.logging.a aVar = new in.swiggy.android.perfkit.logging.a("recyclerview", str, PerfkitLogLevel.WARN, str2, map, null, 32);
        in.swiggy.android.perfkit.utils.b bVar = com.facebook.appevents.c.f15951c;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    public static void l(f fVar, int i2, long j2, long j3, RecyclerView recyclerView) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        if (fVar.f62036k) {
            b bVar = fVar.f62035j;
            if (recyclerView != null) {
                String strF = f(recyclerView);
                b bVar2 = (b) fVar.f62032g.get(strF);
                if (bVar2 != null) {
                    bVar = bVar2;
                } else if (bVar == null) {
                    return;
                }
                fVar.f62032g.putIfAbsent(strF, bVar);
                ConcurrentHashMap concurrentHashMap = fVar.f62031f;
                Object objNewKeySet = concurrentHashMap.get(bVar);
                if (objNewKeySet == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(bVar, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
                    objNewKeySet = objPutIfAbsent2;
                }
                ((Set) objNewKeySet).add(strF);
                String strB = fVar.b(i2);
                long j4 = j3 - j2;
                if (j4 < 0) {
                    j4 = 0;
                }
                long j5 = j4 / Constants.Network.MAX_PAYLOAD_SIZE;
                ConcurrentHashMap concurrentHashMap2 = fVar.b;
                Object obj = concurrentHashMap2.get(strF);
                if (obj == null) {
                    a aVar = new a(bVar.b(), bVar.a(), 16777212, null, false);
                    Object objPutIfAbsent3 = concurrentHashMap2.putIfAbsent(strF, aVar);
                    obj = objPutIfAbsent3 == null ? aVar : objPutIfAbsent3;
                }
                a aVar2 = (a) obj;
                aVar2.t(aVar2.g() + 1);
                aVar2.s(aVar2.f() + j4);
                aVar2.n(aVar2.b() + 1);
                ConcurrentHashMap concurrentHashMap3 = fVar.f62029d;
                d dVar = new d(bVar, i2);
                Object eVar = concurrentHashMap3.get(dVar);
                if (eVar == null && (objPutIfAbsent = concurrentHashMap3.putIfAbsent(dVar, (eVar = new e()))) != null) {
                    eVar = objPutIfAbsent;
                }
                e eVar2 = (e) eVar;
                eVar2.g(eVar2.a() + 1);
                eVar2.k(eVar2.e() + j4);
                eVar2.i(Math.max(eVar2.c(), j4));
                c cVarD = fVar.d(bVar, i2);
                long jA = cVarD.a();
                int iC = cVarD.c();
                cVarD.i(iC == 0 ? j4 : ((j4 - jA) / ((long) (iC + 1))) + jA);
                cVarD.k(cVarD.c() + 1);
                cVarD.m(Math.max(cVarD.e(), j4));
                if (j5 > 8) {
                    g("slow_viewholder_binding", "Slow ViewHolder binding detected", p0.g(new Pair("durationMs", Long.valueOf(j5)), new Pair("layout", strB), new Pair("recyclerView", strF)));
                }
            }
        }
    }

    public static void m(f fVar, int i2, long j2, long j3, RecyclerView recyclerView) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        if (fVar.f62036k) {
            b bVar = fVar.f62035j;
            if (recyclerView != null) {
                String strF = f(recyclerView);
                b bVar2 = (b) fVar.f62032g.get(strF);
                if (bVar2 != null) {
                    bVar = bVar2;
                } else if (bVar == null) {
                    return;
                }
                fVar.f62032g.putIfAbsent(strF, bVar);
                ConcurrentHashMap concurrentHashMap = fVar.f62031f;
                Object objNewKeySet = concurrentHashMap.get(bVar);
                if (objNewKeySet == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(bVar, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
                    objNewKeySet = objPutIfAbsent2;
                }
                ((Set) objNewKeySet).add(strF);
                String strB = fVar.b(i2);
                long j4 = j3 - j2;
                if (j4 < 0) {
                    j4 = 0;
                }
                long j5 = j4 / Constants.Network.MAX_PAYLOAD_SIZE;
                ConcurrentHashMap concurrentHashMap2 = fVar.b;
                Object obj = concurrentHashMap2.get(strF);
                if (obj == null) {
                    a aVar = new a(bVar.b(), bVar.a(), 16777212, null, false);
                    Object objPutIfAbsent3 = concurrentHashMap2.putIfAbsent(strF, aVar);
                    obj = objPutIfAbsent3 == null ? aVar : objPutIfAbsent3;
                }
                a aVar2 = (a) obj;
                aVar2.v(aVar2.i() + 1);
                aVar2.u(aVar2.h() + j4);
                aVar2.o(aVar2.c() + 1);
                aVar2.w(aVar2.j() + 1);
                ConcurrentHashMap concurrentHashMap3 = fVar.f62029d;
                d dVar = new d(bVar, i2);
                Object eVar = concurrentHashMap3.get(dVar);
                if (eVar == null && (objPutIfAbsent = concurrentHashMap3.putIfAbsent(dVar, (eVar = new e()))) != null) {
                    eVar = objPutIfAbsent;
                }
                e eVar2 = (e) eVar;
                eVar2.h(eVar2.b() + 1);
                eVar2.l(eVar2.f() + j4);
                eVar2.j(Math.max(eVar2.d(), j4));
                c cVarD = fVar.d(bVar, i2);
                long jB = cVarD.b();
                int iD = cVarD.d();
                cVarD.j(iD == 0 ? j4 : ((j4 - jB) / ((long) (iD + 1))) + jB);
                cVarD.l(cVarD.d() + 1);
                cVarD.n(Math.max(cVarD.f(), j4));
                if (j5 > 16) {
                    g("slow_viewholder_creation", "Slow ViewHolder creation detected", p0.g(new Pair("durationMs", Long.valueOf(j5)), new Pair("layout", strB), new Pair("recyclerView", strF)));
                }
            }
        }
    }

    public static void n(f fVar, int i2, boolean z) {
        if (fVar.f62036k) {
            String str = fVar.f62033h;
            if (str == null) {
                str = "UnknownScreen";
            }
            String str2 = fVar.f62034i;
            if (str2 == null) {
                str2 = "";
            }
            b bVar = new b(str, str2);
            String strB = fVar.b(i2);
            c cVarD = fVar.d(bVar, i2);
            if (z) {
                cVarD.p(cVarD.h() + 1);
            } else {
                cVarD.o(cVarD.g() + 1);
            }
            int iH = cVarD.h() + cVarD.d();
            float fH = iH > 0 ? cVarD.h() / iH : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (iH <= 10 || fH >= 0.5f) {
                return;
            }
            g("poor_viewholder_reuse", "Poor ViewHolder reuse rate detected", p0.g(new Pair("reuseRatePercent", Integer.valueOf((int) (fH * 100.0f))), new Pair("layout", strB), new Pair(PaymentConstants.Event.SCREEN, str)));
        }
    }

    public final void a(View view, String str, String str2) {
        boolean zK;
        Object objPutIfAbsent;
        if (this.f62036k) {
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                str.getClass();
                str2.getClass();
                if (this.f62036k && this.f62036k) {
                    b bVar = new b(str, str2);
                    String strF = f(recyclerView);
                    b bVar2 = (b) this.f62032g.put(strF, bVar);
                    if (bVar2 != null && !bVar2.equals(bVar)) {
                        Set set = (Set) this.f62031f.get(bVar2);
                        if (set != null) {
                            set.remove(strF);
                            if (set.isEmpty()) {
                                this.f62031f.remove(bVar2, set);
                            }
                        }
                        this.b.remove(strF);
                        this.f62030e.remove(strF);
                        this.n.remove(strF);
                    }
                    v0 adapter = recyclerView.getAdapter();
                    String simpleName = adapter != null ? adapter.getClass().getSimpleName() : "NoAdapter";
                    if (adapter != null) {
                        try {
                            zK = StringsKt.K(adapter.getClass().getName(), "ThemeableAdapter", false);
                        } catch (Exception unused) {
                            zK = StringsKt.K(adapter.getClass().getSimpleName(), "ThemeableAdapter", false);
                        }
                    } else {
                        zK = false;
                    }
                    ConcurrentHashMap concurrentHashMap = this.b;
                    Object obj = concurrentHashMap.get(strF);
                    if (obj == null) {
                        a aVar = new a(null, null, 16777215, null, false);
                        aVar.r(str);
                        aVar.l(simpleName);
                        aVar.x(zK);
                        Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(strF, aVar);
                        obj = objPutIfAbsent2 == null ? aVar : objPutIfAbsent2;
                    }
                    a aVar2 = (a) obj;
                    aVar2.r(str);
                    aVar2.l(simpleName);
                    aVar2.m(str2);
                    aVar2.x(zK);
                    ConcurrentHashMap concurrentHashMap2 = this.f62031f;
                    Object objNewKeySet = concurrentHashMap2.get(bVar);
                    if (objNewKeySet == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(bVar, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
                        objNewKeySet = objPutIfAbsent;
                    }
                    ((Set) objNewKeySet).add(strF);
                    this.n.put(strF, Boolean.TRUE);
                    c().c(x0.n(w.w("Started monitoring RecyclerView: ", strF, " on screen: ", str, " (Adapter: "), simpleName, ", ThemeableAdapter: ", zK, ")"));
                }
                in.swiggy.android.perfkit.perfprofiling.utils.a aVarC = c();
                String simpleName2 = view.getClass().getSimpleName();
                String strB = b(recyclerView.getId());
                StringBuilder sbW = w.w("Auto-discovered RecyclerView in ", str, ComposeSessionReplayConstants.Formats.COLON_SPACE, simpleName2, "_");
                sbW.append(strB);
                aVarC.c(sbW.toString());
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.getClass();
                    a(childAt, str, str2);
                }
            }
        }
    }

    public final String b(int i2) {
        String strI;
        Resources resources;
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = this.f62038m;
        Object obj = concurrentHashMap.get(numValueOf);
        if (obj == null) {
            try {
                Context context = this.f62037l;
                if (context == null || (resources = context.getResources()) == null || (strI = resources.getResourceEntryName(i2)) == null) {
                    strI = "layout_" + i2;
                }
            } catch (Resources.NotFoundException unused) {
                strI = l.i(i2, "unknown_layout_");
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, strI);
            obj = objPutIfAbsent == null ? strI : objPutIfAbsent;
        }
        return (String) obj;
    }

    public final in.swiggy.android.perfkit.perfprofiling.utils.a c() {
        return (in.swiggy.android.perfkit.perfprofiling.utils.a) this.f62027a.getF87262a();
    }

    public final c d(b bVar, int i2) {
        Object objPutIfAbsent;
        d dVar = new d(bVar, i2);
        ConcurrentHashMap concurrentHashMap = this.f62028c;
        Object cVar = concurrentHashMap.get(dVar);
        if (cVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(dVar, (cVar = new c(i2, bVar.b(), bVar.a())))) != null) {
            cVar = objPutIfAbsent;
        }
        return (c) cVar;
    }

    public final MapBuilder e(String str, String str2) {
        Object next;
        int length = str.length();
        ConcurrentHashMap concurrentHashMap = this.b;
        Map map = concurrentHashMap;
        if (length != 0) {
            Set set = (Set) this.f62031f.get(new b(str, str2));
            if (set == null) {
                set = EmptySet.f87282a;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (set.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            map = linkedHashMap;
        }
        Iterator it = map.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((a) it.next()).i();
        }
        Iterator it2 = map.values().iterator();
        int iG = 0;
        while (it2.hasNext()) {
            iG += ((a) it2.next()).g();
        }
        Iterator it3 = map.values().iterator();
        long jF = 0;
        long jH = 0;
        while (it3.hasNext()) {
            jH += ((a) it3.next()).h();
        }
        Iterator it4 = map.values().iterator();
        while (it4.hasNext()) {
            jF += ((a) it4.next()).f();
        }
        Iterator it5 = map.values().iterator();
        int iE = 0;
        while (it5.hasNext()) {
            iE += ((a) it5.next()).e();
        }
        Iterator it6 = map.values().iterator();
        int iD = 0;
        while (it6.hasNext()) {
            iD += ((a) it6.next()).d();
        }
        b bVar = new b(str, str2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : this.f62029d.entrySet()) {
            if (((d) entry2.getKey()).b().equals(bVar)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        kotlin.sequences.f fVar = (kotlin.sequences.f) s.f(CollectionsKt.L(linkedHashMap2.entrySet()), new i(9)).iterator();
        Object next2 = null;
        if (fVar.hasNext()) {
            next = fVar.next();
            if (fVar.hasNext()) {
                long jD = ((e) ((Map.Entry) next).getValue()).d();
                do {
                    Object next3 = fVar.next();
                    long jD2 = ((e) ((Map.Entry) next3).getValue()).d();
                    if (jD < jD2) {
                        next = next3;
                        jD = jD2;
                    }
                } while (fVar.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry3 = (Map.Entry) next;
        kotlin.sequences.f fVar2 = (kotlin.sequences.f) s.f(CollectionsKt.L(linkedHashMap2.entrySet()), new i(10)).iterator();
        if (fVar2.hasNext()) {
            next2 = fVar2.next();
            if (fVar2.hasNext()) {
                long jC = ((e) ((Map.Entry) next2).getValue()).c();
                do {
                    Object next4 = fVar2.next();
                    long jC2 = ((e) ((Map.Entry) next4).getValue()).c();
                    if (jC < jC2) {
                        next2 = next4;
                        jC = jC2;
                    }
                } while (fVar2.hasNext());
            }
        }
        Map.Entry entry4 = (Map.Entry) next2;
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("screen_name", str);
        mapBuilder.put("total_recyclerviews", Integer.valueOf(map.size()));
        mapBuilder.put("total_inflations", Integer.valueOf(i2));
        mapBuilder.put("total_bindings", Integer.valueOf(iG));
        mapBuilder.put("avg_inflation_time_ms", Double.valueOf(i2 > 0 ? Math.rint(((jH / ((double) i2)) / 1000000.0d) * 100.0d) / 100.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        mapBuilder.put("avg_binding_time_ms", Double.valueOf(iG > 0 ? Math.rint(((jF / ((double) iG)) / 1000000.0d) * 100.0d) / 100.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        if (iG > 0) {
            int i3 = iG - i2;
            mapBuilder.put("viewholder_creation_avoidance_rate", Double.valueOf(Math.rint((((double) (i3 < 0 ? 0 : i3)) / ((double) iG)) * 100.0d) / 100.0d));
        }
        if (iE > 0) {
            mapBuilder.put("precache_hit_rate", Double.valueOf(Math.rint((((double) iD) / ((double) iE)) * 100.0d) / 100.0d));
        }
        if (entry3 != null) {
            d dVar = (d) entry3.getKey();
            e eVar = (e) entry3.getValue();
            mapBuilder.put("slowest_inflation_widget", b(dVar.a()));
            mapBuilder.put("slowest_inflation_ms", Double.valueOf(Math.rint((eVar.d() / 1000000.0d) * 100.0d) / 100.0d));
        }
        if (entry4 != null) {
            d dVar2 = (d) entry4.getKey();
            e eVar2 = (e) entry4.getValue();
            mapBuilder.put("slowest_binding_widget", b(dVar2.a()));
            mapBuilder.put("slowest_binding_ms", Double.valueOf(Math.rint((eVar2.c() / 1000000.0d) * 100.0d) / 100.0d));
        }
        return mapBuilder.b();
    }

    public final void h(Fragment fragment, String str) {
        fragment.getClass();
        if (this.f62036k && this.f62036k) {
            c().c("Screen stopped: ".concat(str));
        }
    }

    public final void i(Fragment fragment, String str, String str2) {
        if (this.f62036k) {
            if (this.f62036k) {
                if (this.f62036k) {
                    this.f62033h = str;
                    this.f62034i = str2;
                    this.f62035j = new b(str, str2);
                    c().c("Current screen set to: ".concat(str));
                }
                b bVar = new b(str, str2);
                ConcurrentHashMap concurrentHashMap = this.b;
                Set<String> set = (Set) this.f62031f.get(bVar);
                if (set != null) {
                    for (String str3 : set) {
                        a aVar = (a) concurrentHashMap.get(str3);
                        concurrentHashMap.put(str3, new a(bVar.b(), bVar.a(), 4194300, aVar != null ? aVar.a() : "Unknown", aVar != null ? aVar.k() : false));
                        this.f62030e.remove(str3);
                        this.n.put(str3, Boolean.TRUE);
                    }
                }
                Set setKeySet = this.f62028c.keySet();
                setKeySet.getClass();
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    dVar.getClass();
                    if (dVar.f62021a.equals(bVar)) {
                        it.remove();
                    }
                }
                Set setKeySet2 = this.f62029d.keySet();
                setKeySet2.getClass();
                Iterator it2 = setKeySet2.iterator();
                while (it2.hasNext()) {
                    d dVar2 = (d) it2.next();
                    dVar2.getClass();
                    if (dVar2.f62021a.equals(bVar)) {
                        it2.remove();
                    }
                }
                c().c("Screen started: ".concat(str));
            }
            View view = fragment.getView();
            if (view != null) {
                a(view, str, str2);
            }
        }
    }

    public final void j(String str, String str2) {
        Set<String> setI0;
        if (this.f62036k) {
            c().c("Screen destroyed: " + str + " - clearing metrics");
            if (this.f62036k) {
                c().c("Clearing metrics for screen: ".concat(str));
                b bVar = new b(str, str2);
                Set set = (Set) this.f62031f.get(bVar);
                if (set == null || (setI0 = CollectionsKt.I0(set)) == null) {
                    setI0 = EmptySet.f87282a;
                }
                for (String str3 : setI0) {
                    if (Intrinsics.e(this.f62032g.get(str3), bVar)) {
                        this.b.remove(str3);
                        this.f62030e.remove(str3);
                        this.f62032g.remove(str3, bVar);
                        this.n.remove(str3);
                    }
                }
                Set setKeySet = this.f62028c.keySet();
                setKeySet.getClass();
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    dVar.getClass();
                    if (dVar.f62021a.equals(bVar)) {
                        it.remove();
                    }
                }
                Set setKeySet2 = this.f62029d.keySet();
                setKeySet2.getClass();
                Iterator it2 = setKeySet2.iterator();
                while (it2.hasNext()) {
                    d dVar2 = (d) it2.next();
                    dVar2.getClass();
                    if (dVar2.f62021a.equals(bVar)) {
                        it2.remove();
                    }
                }
                this.f62031f.remove(bVar);
                c().c(androidx.compose.ui.unit.a.j(setI0.size(), "Cleared metrics for ", str, ComposeSessionReplayConstants.Formats.COLON_SPACE, " RecyclerViews"));
            }
        }
    }

    public final void k(RecyclerView recyclerView, boolean z) {
        Object objPutIfAbsent;
        if (this.f62036k && recyclerView != null) {
            String strF = f(recyclerView);
            b bVar = (b) this.f62032g.get(strF);
            if (bVar == null && (bVar = this.f62035j) == null) {
                return;
            }
            this.f62032g.putIfAbsent(strF, bVar);
            ConcurrentHashMap concurrentHashMap = this.f62031f;
            Object objNewKeySet = concurrentHashMap.get(bVar);
            if (objNewKeySet == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(bVar, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
                objNewKeySet = objPutIfAbsent;
            }
            ((Set) objNewKeySet).add(strF);
            ConcurrentHashMap concurrentHashMap2 = this.b;
            Object obj = concurrentHashMap2.get(strF);
            if (obj == null) {
                a aVar = new a(bVar.b(), bVar.a(), 16777212, null, false);
                Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(strF, aVar);
                obj = objPutIfAbsent2 == null ? aVar : objPutIfAbsent2;
            }
            a aVar2 = (a) obj;
            aVar2.q(aVar2.e() + 1);
            if (z) {
                aVar2.p(aVar2.d() + 1);
            }
        }
    }

    public final void o(boolean z) {
        this.f62036k = z;
        if (z) {
            return;
        }
        this.b.clear();
        this.f62028c.clear();
        this.f62029d.clear();
        this.f62030e.clear();
        this.f62031f.clear();
        this.f62032g.clear();
        this.n.clear();
        this.f62033h = null;
        this.f62034i = null;
        this.f62035j = null;
    }
}
