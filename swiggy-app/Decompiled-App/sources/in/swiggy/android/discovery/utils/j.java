package in.swiggy.android.discovery.utils;

import in.swiggy.android.discovery.usecases.u1;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    public static String o = androidx.compose.ui.unit.a.g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.pagination.d f43197a;
    public final com.mixpanel.android.util.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1 f43198c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f43205j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.restaurant.model.f f43207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f43208m;
    public HashMap n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f43199d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f43200e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f43201f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f43202g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f43203h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mndutils.m f43204i = new in.swiggy.android.mndutils.m(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f43206k = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(27));

    public j(in.swiggy.android.pagination.d dVar, com.mixpanel.android.util.b bVar, u1 u1Var) {
        this.f43197a = dVar;
        this.b = bVar;
        this.f43198c = u1Var;
    }

    public final in.swiggy.android.tejas.feature.restaurant.model.d a(boolean z, boolean z2, in.swiggy.android.tejas.feature.restaurant.model.h hVar) {
        String str;
        HashMap map = this.f43203h;
        LinkedHashMap linkedHashMap = (map == null || map.isEmpty()) ? this.f43199d : new LinkedHashMap();
        HashMap map2 = this.f43200e;
        LinkedHashMap linkedHashMap2 = (map2 == null || map2.isEmpty()) ? this.f43202g : new LinkedHashMap();
        com.mixpanel.android.util.b bVar = this.b;
        boolean z3 = bVar.b;
        Map map3 = (Map) bVar.f23839e;
        String str2 = map3 != null ? (String) map3.get("hotelId") : null;
        boolean z4 = str2 == null || str2.length() == 0;
        String str3 = map3 != null ? (String) map3.get("roomNumber") : null;
        Map map4 = (!z3 || z4 || (str3 == null || str3.length() == 0)) ? null : (Map) bVar.f23839e;
        in.swiggy.android.pagination.d dVar = this.f43197a;
        String str4 = dVar.f61615l;
        String str5 = this.f43205j;
        Map map5 = !z2 ? dVar.n : null;
        HashMap mapA = in.swiggy.android.mxn.feature.filters.a.a(linkedHashMap);
        HashMap mapA2 = in.swiggy.android.mxn.feature.filters.a.a(linkedHashMap2);
        HashMap map6 = this.f43201f;
        if (map6.isEmpty()) {
            map6 = null;
        }
        String str6 = o;
        in.swiggy.android.mndutils.m mVar = this.f43204i;
        String str7 = z ? (String) mVar.f57184c : (String) mVar.b;
        Lazy lazy = this.f43206k;
        String strB = ((in.swiggy.android.clusterwidget.usecase.a) lazy.getF87262a()).b(z2);
        String strC = ((in.swiggy.android.clusterwidget.usecase.a) lazy.getF87262a()).c(z2);
        in.swiggy.android.clusterwidget.usecase.a aVar = (in.swiggy.android.clusterwidget.usecase.a) lazy.getF87262a();
        String str8 = aVar.f31295f;
        if (z2) {
            aVar.f31295f = null;
            str = str8;
        } else {
            str = null;
        }
        return new in.swiggy.android.tejas.feature.restaurant.model.d(str4, str5, map5, mapA, mapA2, map2, map6, z, str6, null, null, null, null, str7, null, null, null, null, (Map) bVar.f23838d, map4, null, null, strB, strC, str, map, this.f43198c.f42982e, this.f43207l, false, null, null, null, hVar, null, null, Boolean.valueOf(!in.swiggy.android.widget.list.label.di.a.f74606a), -265036800, 6);
    }
}
