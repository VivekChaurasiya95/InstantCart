package in.swiggy.android.dodigitalmenu.model;

import androidx.appcompat.widget.a1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45963a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f45964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f45965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f45966e;

    public b(List list, List list2, Map map, Map map2, Map map3) {
        list.getClass();
        list2.getClass();
        map2.getClass();
        map3.getClass();
        this.f45963a = list;
        this.b = list2;
        this.f45964c = map;
        this.f45965d = map2;
        this.f45966e = map3;
    }

    public static b a(b bVar, List list) {
        List list2 = bVar.f45963a;
        Map map = bVar.f45964c;
        Map map2 = bVar.f45965d;
        Map map3 = bVar.f45966e;
        list2.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        return new b(list2, list, map, map2, map3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f45963a, bVar.f45963a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f45964c, bVar.f45964c) && Intrinsics.e(this.f45965d, bVar.f45965d) && Intrinsics.e(this.f45966e, bVar.f45966e);
    }

    public final int hashCode() {
        return this.f45966e.hashCode() + androidx.activity.a.d(this.f45965d, androidx.activity.a.d(this.f45964c, androidx.camera.camera2.internal.l.d(this.f45963a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f45963a, this.b, "CategoryItems(favMenuItemCategoryVM=", ", normalCategories=", ", anchorIdMap=");
        sbN.append(this.f45964c);
        sbN.append(", l3ToL2CategoryIdMap=");
        sbN.append(this.f45965d);
        sbN.append(", l3AnchorIdMap=");
        return a1.n(sbN, this.f45966e, ")");
    }

    public /* synthetic */ b(EmptyList emptyList, List list, LinkedHashMap linkedHashMap) {
        this(emptyList, list, linkedHashMap, p0.c(), p0.c());
    }
}
