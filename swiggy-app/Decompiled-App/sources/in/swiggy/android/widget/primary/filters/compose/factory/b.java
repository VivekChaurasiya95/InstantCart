package in.swiggy.android.widget.primary.filters.compose.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q1;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterFacetBehavior;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterLoadingBehavior;
import in.swiggy.android.widget.primary.filters.compose.kit.e;
import in.swiggy.android.widget.primary.filters.compose.kit.f;
import in.swiggy.android.widget.primary.filters.compose.kit.g;
import in.swiggy.android.widget.primary.filters.compose.kit.h;
import in.swiggy.android.widget.primary.filters.compose.kit.j;
import in.swiggy.android.widget.primary.filters.compose.kit.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76309a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f76310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f76311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f76312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f76313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f76314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f76315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f76316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f76317j;

    public b(l lVar, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, HashMap map, Function0 function0) {
        aVar.getClass();
        b2Var.getClass();
        function0.getClass();
        this.f76309a = aVar;
        this.b = b2Var;
        this.f76310c = map;
        this.f76311d = function0;
        q0 q0VarA = i.a(new j());
        this.f76312e = q0VarA;
        e0 e0VarD = i.d(q0VarA);
        this.f76313f = e0VarD;
        q0 q0VarA2 = i.a(l.n(lVar, null, e0VarD, null, 0, 65279));
        this.f76314g = q0VarA2;
        this.f76315h = i.d(q0VarA2);
        this.f76317j = new LinkedHashSet();
    }

    public static LinkedHashMap g(in.swiggy.android.widget.primary.filters.compose.kit.b bVar) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVar.w.f76355g);
        int i2 = a.f76308a[bVar.f76365k.ordinal()];
        if (i2 == 1) {
            str = "filter";
        } else if (i2 == 2) {
            str = "halfcard";
        } else {
            if (i2 != 3) {
                p.j();
                return null;
            }
            str = "new-page";
        }
        linkedHashMap.put("chicklet_type", str);
        in.swiggy.android.widget.primary.filters.compose.kit.d dVar = bVar.v;
        if (dVar != null) {
            String str2 = dVar.f76370a;
            String str3 = StringsKt.T(str2) ? null : str2;
            if (str3 != null) {
                linkedHashMap.put("badge_title", str3);
            }
        }
        return linkedHashMap;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76315h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        e eVar;
        Object next;
        boolean z;
        bVar.getClass();
        boolean z2 = bVar instanceof f;
        q0 q0Var = this.f76314g;
        Object obj = null;
        if (!z2) {
            if (bVar instanceof h) {
                h hVar = (h) bVar;
                int i2 = hVar.f76379a;
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = hVar.b;
                j jVar = new j(i2, i3 >= 0 ? i3 : 0, hVar.f76380c, hVar.f76381d);
                q0 q0Var2 = this.f76312e;
                if (Intrinsics.e(q0Var2.getValue(), jVar)) {
                    return;
                }
                q0Var2.l(null, jVar);
                return;
            }
            if (bVar.equals(in.swiggy.android.widget.primary.filters.compose.kit.i.f76382a)) {
                Object value = q0Var.getValue();
                l lVar = value instanceof l ? (l) value : null;
                if (lVar == null || (eVar = lVar.f76395i) == null) {
                    return;
                }
                in.swiggy.android.widget.primary.filters.compose.kit.a aVar = eVar.f76376f;
                i(aVar, aVar.f76355g);
                h(aVar, eVar.f76374d, eVar.f76375e);
                return;
            }
            if (bVar instanceof g) {
                g gVar = (g) bVar;
                Object value2 = q0Var.getValue();
                l lVar2 = value2 instanceof l ? (l) value2 : null;
                if (lVar2 == null) {
                    return;
                }
                String str = gVar.f76378a;
                if (this.f76317j.add(str)) {
                    e eVar2 = lVar2.f76395i;
                    if (eVar2 != null && Intrinsics.e(eVar2.f76372a, str)) {
                        in.swiggy.android.widget.primary.filters.compose.kit.a aVar2 = eVar2.f76376f;
                        o(aVar2, aVar2.f76355g);
                        return;
                    }
                    for (Object obj2 : lVar2.f76394h) {
                        if (Intrinsics.e(((in.swiggy.android.widget.primary.filters.compose.kit.b) obj2).f76356a, str)) {
                            obj = obj2;
                            break;
                        }
                    }
                    in.swiggy.android.widget.primary.filters.compose.kit.b bVar2 = (in.swiggy.android.widget.primary.filters.compose.kit.b) obj;
                    if (bVar2 != null) {
                        o(bVar2.w, g(bVar2));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        f fVar = (f) bVar;
        String str2 = fVar.f76377a;
        boolean z3 = fVar.b;
        Object value3 = q0Var.getValue();
        l lVar3 = value3 instanceof l ? (l) value3 : null;
        if (lVar3 == null) {
            return;
        }
        ?? arrayList = lVar3.f76394h;
        Iterable<in.swiggy.android.widget.primary.filters.compose.kit.b> iterable = (Iterable) arrayList;
        Iterator it = iterable.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.widget.primary.filters.compose.kit.b) next).f76356a, str2));
        in.swiggy.android.widget.primary.filters.compose.kit.b bVar3 = (in.swiggy.android.widget.primary.filters.compose.kit.b) next;
        if (bVar3 == null) {
            return;
        }
        String str3 = bVar3.f76356a;
        boolean z4 = bVar3.f76364j;
        in.swiggy.android.widget.primary.filters.compose.kit.a aVar3 = bVar3.w;
        boolean z5 = bVar3.f76361g;
        i(aVar3, g(bVar3));
        h(aVar3, bVar3.s, bVar3.t);
        PrimaryFilterFacetBehavior primaryFilterFacetBehavior = bVar3.f76365k;
        PrimaryFilterFacetBehavior primaryFilterFacetBehavior2 = PrimaryFilterFacetBehavior.Filter;
        b2 b2Var = this.b;
        if (primaryFilterFacetBehavior != primaryFilterFacetBehavior2) {
            if (StringsKt.T(bVar3.f76359e)) {
                return;
            }
            b2Var.f69854a.a(new h1("deeplink", bVar3.f76359e, null, (ArrayList) this.f76311d.invoke(), this.f76310c, null, null, null, 228));
            return;
        }
        if (z5 && z4) {
            return;
        }
        if (!z5 || !z4) {
            arrayList = new ArrayList(b0.q(iterable, 10));
            for (in.swiggy.android.widget.primary.filters.compose.kit.b bVarA : iterable) {
                if (Intrinsics.e(bVarA.f76356a, str3)) {
                    bVarA = in.swiggy.android.widget.primary.filters.compose.kit.b.a(bVarA, !z5);
                } else if (bVar3.f76363i) {
                    bVarA = in.swiggy.android.widget.primary.filters.compose.kit.b.a(bVarA, false);
                }
                arrayList.add(bVarA);
            }
        }
        ?? r5 = arrayList;
        boolean z6 = !z5;
        q0Var.l(null, l.n(lVar3, r5, null, !z5 ? str3 : null, lVar3.n + 1, 62431));
        Iterable iterable2 = (Iterable) r5;
        ArrayList<in.swiggy.android.widget.primary.filters.compose.kit.b> arrayList2 = new ArrayList();
        for (Object obj3 : iterable2) {
            if (((in.swiggy.android.widget.primary.filters.compose.kit.b) obj3).f76361g) {
                arrayList2.add(obj3);
            }
        }
        int iA = o0.a(b0.q(arrayList2, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (in.swiggy.android.widget.primary.filters.compose.kit.b bVar4 : arrayList2) {
            linkedHashMap.put(bVar4.f76356a, bVar4.f76357c);
        }
        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
            Iterator it2 = iterable2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                in.swiggy.android.widget.primary.filters.compose.kit.b bVar5 = (in.swiggy.android.widget.primary.filters.compose.kit.b) it2.next();
                if (bVar5.f76361g && bVar5.f76362h) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        PrimaryFilterLoadingBehavior primaryFilterLoadingBehavior = lVar3.f76398l;
        b2Var.f69854a.a(new q1(linkedHashMap, z, primaryFilterLoadingBehavior != PrimaryFilterLoadingBehavior.ShowShimmer, z6, primaryFilterLoadingBehavior == PrimaryFilterLoadingBehavior.HideShimmerWithFacetAnimationScrollToTop, bVar3.f76356a, z3));
    }

    public final void h(in.swiggy.android.widget.primary.filters.compose.kit.a aVar, String str, String str2) {
        HashMap map = aVar.f76355g;
        int iIntValue = aVar.f76353e.intValue() + 1;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        String str3 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
        String str4 = str3 == null ? "null" : str3;
        String str5 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        String str6 = str5 == null ? "null" : str5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.f76309a.k(new in.swiggy.android.analytics.attribution.b(aVar.f76350a, "collection", str2, "image_card", new in.swiggy.android.analytics.attribution.a(null, null, numValueOf, numValueOf2, null, str, "image_card", null, null, str4, str6, null, null, _COROUTINE.a.M(linkedHashMap), 6547), (String) null));
    }

    public final void i(in.swiggy.android.widget.primary.filters.compose.kit.a aVar, HashMap map) {
        String str = aVar.f76350a;
        String str2 = aVar.f76351c;
        String str3 = aVar.f76352d;
        int iIntValue = aVar.f76353e.intValue() + 1;
        String str4 = aVar.f76354f;
        if (str4 == null) {
            str4 = "-";
        }
        this.f76309a.d(this.f76309a.s(str, str2, str3, iIntValue, str4, map));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        Object value = this.f76314g.getValue();
        l lVar = value instanceof l ? (l) value : null;
        if (lVar == null || this.f76316i) {
            return;
        }
        in.swiggy.android.widget.primary.filters.compose.kit.a aVar = lVar.f76396j;
        if (aVar != null) {
            String str = aVar.f76350a;
            String str2 = aVar.b;
            String str3 = aVar.f76352d;
            int iIntValue = aVar.f76353e.intValue();
            String str4 = aVar.f76354f;
            if (str4 == null) {
                str4 = "-";
            }
            this.f76309a.a(this.f76309a.s(str, str2, str3, iIntValue, str4, aVar.f76355g));
        }
        this.f76316i = true;
    }

    public final void o(in.swiggy.android.widget.primary.filters.compose.kit.a aVar, Map map) {
        String str = aVar.f76350a;
        String str2 = aVar.b;
        String str3 = aVar.f76352d;
        int iIntValue = aVar.f76353e.intValue() + 1;
        String str4 = aVar.f76354f;
        if (str4 == null) {
            str4 = "-";
        }
        this.f76309a.a(this.f76309a.s(str, str2, str3, iIntValue, str4, map));
    }
}
