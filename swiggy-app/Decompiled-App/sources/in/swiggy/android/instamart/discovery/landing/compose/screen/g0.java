package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartDiscoveryLandingEntity f53701a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f53702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f53703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f53704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f53706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f53707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f53708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f53709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f53710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnalyticsData f53711l;

    public g0(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, e0 e0Var, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.imCart.y yVar, IFeatureFlags iFeatureFlags) {
        instamartDiscoveryLandingEntity.getClass();
        cVar.getClass();
        yVar.getClass();
        iFeatureFlags.getClass();
        this.f53701a = instamartDiscoveryLandingEntity;
        this.b = e0Var;
        this.f53702c = cVar;
        this.f53703d = yVar;
        this.f53704e = iFeatureFlags;
        this.f53705f = Intrinsics.e(instamartDiscoveryLandingEntity.f33948k, "category-listing");
        this.f53706g = EmptyList.f87280a;
        this.f53707h = -1;
    }

    public static ArrayList c(f0 f0Var) {
        Map mapC = f0Var.f53683i;
        if (mapC == null) {
            mapC = kotlin.collections.p0.c();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = mapC.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((in.swiggy.android.widget.compose.kit.i1) it2.next()).f69908a));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            in.swiggy.android.tejas.feature.search.request.srp.b bVar = arrayList2 != null ? new in.swiggy.android.tejas.feature.search.request.srp.b(str, arrayList2, null) : null;
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        Pair pair = f0Var.f53686l;
        if (pair != null) {
            arrayList3.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair.f87263a, null, (in.swiggy.android.tejas.feature.search.request.srp.f) pair.b));
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    public final boolean a() {
        return !this.f53706g.isEmpty();
    }

    public final boolean b() {
        IFeatureFlags iFeatureFlags = this.f53704e;
        String value = iFeatureFlags.getValue("filters_revamp_kill_switch");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO = com.facebook.appevents.j.O(value, true);
        String value2 = iFeatureFlags.getValue("enable_filters_revamp");
        if (value2 == null) {
            value2 = "true";
        }
        return !zO && com.facebook.appevents.j.O(value2, false);
    }

    public final com.payu.crashlogger.e d(a aVar, in.swiggy.android.tejas.f fVar) {
        String strA;
        fVar.getClass();
        int i2 = aVar.f53622e;
        int i3 = this.f53708i;
        i iVar = i.f53742a;
        if (i2 == i3) {
            f0 f0Var = (f0) CollectionsKt.W(aVar.f53619a, this.f53706g);
            if (f0Var != null && (fVar instanceof in.swiggy.android.tejas.h)) {
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                if (listI.isEmpty()) {
                    f0Var.f53682h = null;
                    return iVar;
                }
                f0Var.f53679e = CollectionsKt.j0(listI, f0Var.f53679e);
                f0Var.f53681g = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h();
                in.swiggy.android.tejas.feature.home.model.m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
                if (mVarG == null || (strA = mVarG.a()) == null || StringsKt.T(strA) || strA.equals(aVar.b)) {
                    strA = null;
                }
                f0Var.f53682h = strA;
                this.b.d(this.f53711l, listI);
                return new h(e(null, false, false), (in.swiggy.android.tejas.feature.listing.l) hVar.c());
            }
        }
        return iVar;
    }

    public final j e(List list, boolean z, boolean z2) {
        String str;
        f0 f0Var = (f0) CollectionsKt.W(this.f53707h, this.f53706g);
        if (z || f0Var == null) {
            list = EmptyList.f87280a;
        } else if (list == null) {
            list = f0Var.f53679e;
        }
        List list2 = list;
        List<f0> list3 = this.f53706g;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
        for (f0 f0Var2 : list3) {
            arrayList.add(new e(f0Var2.f53676a, f0Var2.b));
        }
        int i2 = this.f53707h;
        String str2 = f0Var != null ? f0Var.f53681g : null;
        String str3 = f0Var != null ? f0Var.f53676a : null;
        if (str3 == null) {
            str3 = "";
        }
        return new j(arrayList, i2, list2, str2, str3, z, this.f53709j, z2 && !z, (z || f0Var == null || (str = f0Var.f53682h) == null || !(StringsKt.T(str) ^ true)) ? false : true);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    public final d0 f(in.swiggy.android.widget.compose.kit.j1 j1Var, Pair pair, boolean z) {
        j jVarE;
        j1Var.getClass();
        int i2 = this.f53707h;
        f0 f0Var = (f0) CollectionsKt.W(i2, this.f53706g);
        if (f0Var == null) {
            return m.f53794c;
        }
        LinkedHashMap linkedHashMap = j1Var.f69910a;
        f0Var.f53683i = linkedHashMap;
        f0Var.f53684j = j1Var.f69911c;
        f0Var.f53685k = true;
        if (z) {
            f0Var.f53686l = pair;
        } else {
            Pair pair2 = f0Var.f53686l;
            if (pair2 != null && !linkedHashMap.containsKey(pair2.f87263a)) {
                f0Var.f53686l = null;
            }
        }
        f0Var.f53682h = null;
        this.f53709j++;
        String str = f0Var.f53678d;
        if (str == null) {
            str = f0Var.f53677c;
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = f0Var.f53677c;
            }
        }
        String str2 = str;
        if (str2 == null || StringsKt.T(str2)) {
            return new k(i2, new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30));
        }
        boolean zB = b();
        if (!zB) {
            EmptyList emptyList = EmptyList.f87280a;
            emptyList.getClass();
            f0Var.f53679e = emptyList;
        }
        int i3 = this.f53708i + 1;
        this.f53708i = i3;
        if (zB) {
            List list = f0Var.f53679e;
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (((ListingCardEntity) it.next()) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    break;
                }
                i4++;
            }
            jVarE = e(i4 < 0 ? EmptyList.f87280a : list.subList(0, i4 + 1), false, true);
        } else {
            jVarE = e(null, false, false);
        }
        return new l(jVarE, new a(i2, str2, c(f0Var), f0Var.f53684j, i3));
    }

    public final com.payu.otpparser.d g(int i2, boolean z) {
        f0 f0Var;
        e0 e0Var = this.b;
        boolean z2 = e0Var.f53662h;
        if (this.f53705f && (f0Var = (f0) CollectionsKt.W(i2, this.f53706g)) != null) {
            String str = f0Var.f53676a;
            if (z) {
                AnalyticsData analyticsData = this.f53711l;
                in.swiggy.android.instamart_base.store.m mVarG = this.f53703d.G();
                String strC = mVarG != null ? mVarG.c(StoreType.PRIMARY) : null;
                if (strC == null) {
                    strC = "";
                }
                String str2 = strC;
                str.getClass();
                if (z2) {
                    e0Var.f(analyticsData, "click-l2-node", str, i2 + 1, str2, true);
                }
            }
            int i3 = this.f53707h;
            boolean z3 = i2 != i3;
            if (i2 != i3 || f0Var.f53679e.isEmpty()) {
                if (z3) {
                    AnalyticsData analyticsData2 = this.f53711l;
                    str.getClass();
                    if (z2) {
                        e0Var.e(str, analyticsData2);
                    }
                }
                this.f53707h = i2;
                this.f53710k = null;
                this.f53709j++;
                if (!f0Var.f53679e.isEmpty()) {
                    this.f53708i++;
                    e0Var.d(this.f53711l, f0Var.f53679e);
                    return new v(e(null, false, false));
                }
                String str3 = f0Var.f53677c;
                if (str3 == null || StringsKt.T(str3)) {
                    return new s(i2, new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30));
                }
                f0Var.f53682h = null;
                int i4 = this.f53708i + 1;
                this.f53708i = i4;
                return new t(e(null, false, false), new a(i2, str3, c(f0Var), f0Var.f53684j, i4));
            }
        }
        return u.f53897d;
    }
}
