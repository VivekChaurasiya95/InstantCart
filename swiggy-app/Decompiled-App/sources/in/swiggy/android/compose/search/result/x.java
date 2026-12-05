package in.swiggy.android.compose.search.result;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f37205a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f37206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f37207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f37208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f37209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.e f37210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37211h;

    public x(List list, List list2, List list3, List list4, Map map, List list5, in.swiggy.android.compose.search.result.overlays.e eVar, boolean z) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        map.getClass();
        list5.getClass();
        this.f37205a = list;
        this.b = list2;
        this.f37206c = list3;
        this.f37207d = list4;
        this.f37208e = map;
        this.f37209f = list5;
        this.f37210g = eVar;
        this.f37211h = z;
    }

    public final in.swiggy.android.compose.search.result.overlays.e a() {
        return this.f37210g;
    }

    public final List b() {
        return this.f37207d;
    }

    public final List c() {
        return this.f37206c;
    }

    public final boolean d() {
        return this.f37211h;
    }

    public final Map e() {
        return this.f37208e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f37205a, xVar.f37205a) && Intrinsics.e(this.b, xVar.b) && Intrinsics.e(this.f37206c, xVar.f37206c) && Intrinsics.e(this.f37207d, xVar.f37207d) && Intrinsics.e(this.f37208e, xVar.f37208e) && Intrinsics.e(this.f37209f, xVar.f37209f) && Intrinsics.e(this.f37210g, xVar.f37210g) && this.f37211h == xVar.f37211h;
    }

    public final List f() {
        return this.f37209f;
    }

    public final List g() {
        return this.b;
    }

    public final List h() {
        return this.f37205a;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(androidx.activity.a.d(this.f37208e, androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(this.f37205a.hashCode() * 31, 31, this.b), 31, this.f37206c), 31, this.f37207d), 31), 31, this.f37209f);
        in.swiggy.android.compose.search.result.overlays.e eVar = this.f37210g;
        return Boolean.hashCode(this.f37211h) + ((iD + (eVar == null ? 0 : eVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f37205a, this.b, "SearchResultItems(slots=", ", restoIdList=", ", dishRestoIdList=");
        com.google.android.gms.internal.ads.a.y(sbN, this.f37206c, ", dishItemIdList=", this.f37207d, ", inlineFilters=");
        sbN.append(this.f37208e);
        sbN.append(", pmmQualifyingSlots=");
        sbN.append(this.f37209f);
        sbN.append(", backToTopStartPosition=");
        sbN.append(this.f37210g);
        sbN.append(", hideNavigationTabsFromRetainedPrimaryFacet=");
        sbN.append(this.f37211h);
        sbN.append(")");
        return sbN.toString();
    }
}
