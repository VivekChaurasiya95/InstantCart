package in.swiggy.android.discovery.contextualtrigger.triggers;

import in.swiggy.android.tejas.commons.feature.home.model.CTType;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f41710a;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.trackers.a f41711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.trackers.b f41712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f41713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f41714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f41715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f41716h;

    public c(f fVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, in.swiggy.android.discovery.trackers.a aVar2, in.swiggy.android.discovery.trackers.b bVar, l lVar) {
        fVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        lVar.getClass();
        this.f41710a = fVar;
        this.b = jVar;
        this.f41711c = aVar2;
        this.f41712d = bVar;
        this.f41713e = lVar;
    }

    public static String c(List list) {
        ContextualTrigger contextualTrigger;
        if (list == null || (contextualTrigger = (ContextualTrigger) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return contextualTrigger.getId();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    public final boolean a(List list) {
        ?? arrayList;
        Boolean bool = (Boolean) this.f41713e.f41757d.getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String strC = c(list);
        if (strC == null) {
            strC = "";
        }
        boolean zA = this.f41710a.a(strC);
        if (!zBooleanValue && !zA) {
            WeakReference weakReference = this.f41716h;
            in.swiggy.matchhours_kit.domain.a aVar = weakReference != null ? (in.swiggy.matchhours_kit.domain.a) weakReference.get() : null;
            if (!Intrinsics.e(aVar != null ? Boolean.valueOf(aVar.a()) : null, Boolean.TRUE)) {
                if (list != null) {
                    List<ContextualTrigger> list2 = list;
                    arrayList = new ArrayList(b0.q(list2, 10));
                    for (ContextualTrigger contextualTrigger : list2) {
                        int i2 = b.f41709a[contextualTrigger.getCondition().ordinal()];
                        boolean zD = true;
                        if (i2 == 1) {
                            zD = d(((long) contextualTrigger.getShowAfterTime()) * 1000);
                        } else if (i2 == 2) {
                            if (this.f41712d.f42624a < contextualTrigger.getNumberOfSearches()) {
                                zD = false;
                            }
                        } else if (i2 != 3) {
                            zD = false;
                        } else if (this.f41711c.f42623a < contextualTrigger.getMenuVisits()) {
                            zD = false;
                        }
                        arrayList.add(Boolean.valueOf(zD));
                    }
                } else {
                    arrayList = EmptyList.f87280a;
                }
                return arrayList.contains(Boolean.TRUE);
            }
        }
        return false;
    }

    public final ContextualTrigger b(List list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            ContextualTrigger contextualTrigger = (ContextualTrigger) obj2;
            boolean z = false;
            boolean z2 = d(((long) contextualTrigger.getShowAfterTime()) * 1000) && contextualTrigger.getCondition() == CTType.TimeBased;
            boolean z3 = this.f41711c.f42623a >= contextualTrigger.getMenuVisits() && contextualTrigger.getCondition() == CTType.MenuVisits;
            if (this.f41712d.f42624a >= contextualTrigger.getNumberOfSearches() && contextualTrigger.getCondition() == CTType.Searches) {
                z = true;
            }
            if (z2 || z3 || z) {
                obj = obj2;
                break;
            }
        }
        return (ContextualTrigger) obj;
    }

    public final boolean d(long j2) {
        long jLongValue;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.b;
        long j3 = 0;
        for (String str : (List) jVar.f69783c) {
            in.swiggy.android.discovery.timetracker.a aVar = (in.swiggy.android.discovery.timetracker.a) jVar.b;
            HashMap map = aVar.b;
            str.getClass();
            Long l2 = (Long) aVar.f42622a.get(str);
            long jLongValue2 = l2 != null ? l2.longValue() : 0L;
            if (map.containsKey(str)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = map.get(str);
                obj.getClass();
                jLongValue = jCurrentTimeMillis - ((Number) obj).longValue();
            } else {
                jLongValue = 0;
            }
            j3 += jLongValue2 + jLongValue;
        }
        return j3 >= j2;
    }
}
