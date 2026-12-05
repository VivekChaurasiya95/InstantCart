package in.swiggy.android.menupage.analytics;

import androidx.work.impl.model.p;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56188a;
    public final k b;

    public b(in.swiggy.android.analytics.interfaces.a aVar, k kVar) {
        this.f56188a = aVar;
        this.b = kVar;
    }

    public static String b(String str, String str2, String str3, ArrayList arrayList) {
        try {
            String strC = m.t().c(p0.g(new Pair("filter_name", str), new Pair("filter_id", str2), new Pair("dropdown_value", arrayList), new Pair("select_value", str3)));
            strC.getClass();
            return strC;
        } catch (JSONException e2) {
            w.l("b", e2);
            return "-";
        }
    }

    public final String a(List list) {
        String strM;
        String strM2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.menu.filter.model.a aVar = (in.swiggy.android.tejas.feature.menu.filter.model.a) it.next();
            String strO = null;
            switch (a.f56187a[aVar.e().ordinal()]) {
                case 1:
                    String strG = aVar.g();
                    if (strG != null && (strM = com.airbnb.lottie.compose.a.m("\\s", strG, "-")) != null) {
                        strO = o6.o(strM);
                    }
                    String strK = defpackage.w.k("select-", strO);
                    String strM3 = com.airbnb.lottie.compose.a.m("\\s", aVar.d(), "-");
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String lowerCase = strM3.toLowerCase(locale);
                    lowerCase.getClass();
                    arrayList.add(b(strK, "select-".concat(lowerCase), x0.k(String.valueOf(aVar.j())), new ArrayList()));
                    break;
                case 2:
                    String strO2 = o6.o(defpackage.w.k("toggle-", aVar.d()));
                    String strK2 = x0.k(String.valueOf(aVar.j()));
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.j()) {
                        boolean zE = Intrinsics.e(aVar.d(), MenuItem.VEG);
                        k kVar = this.b;
                        if (zE) {
                            arrayList2.add(kVar.getString(in.swiggy.android.menupage.k.menu_pure_veg_items));
                        } else if (Intrinsics.e(aVar.d(), MenuItem.EGG)) {
                            arrayList2.add(kVar.getString(in.swiggy.android.menupage.k.menu_pure_veg_items));
                            arrayList2.add(kVar.getString(in.swiggy.android.menupage.k.menu_toggle_include_eggs));
                        }
                    }
                    arrayList.add(b("toggle-veg", strO2, strK2, arrayList2));
                    break;
                case 3:
                    arrayList.add(b("toggle-non-veg", o6.o(defpackage.w.k("toggle-", aVar.d())), x0.k(String.valueOf(aVar.j())), new ArrayList()));
                    break;
                case 4:
                case 5:
                    String strG2 = aVar.g();
                    if (strG2 != null && (strM2 = com.airbnb.lottie.compose.a.m("\\s", strG2, "-")) != null) {
                        strO = o6.o(strM2);
                    }
                    String strK3 = defpackage.w.k("select-", strO);
                    String strM4 = com.airbnb.lottie.compose.a.m("\\s", aVar.d(), "-");
                    Locale locale2 = Locale.getDefault();
                    locale2.getClass();
                    String lowerCase2 = strM4.toLowerCase(locale2);
                    lowerCase2.getClass();
                    arrayList.add(b(strK3, "select-".concat(lowerCase2), x0.k(String.valueOf(aVar.j())), new ArrayList()));
                    break;
                case 6:
                    break;
                default:
                    p.j();
                    return null;
            }
        }
        return defpackage.w.D("{\"filters\":", CollectionsKt.b0(arrayList, null, "[", "]", null, 57), "}");
    }

    public final void c(int i2, String str, List list, Map map) {
        list.getClass();
        map.getClass();
        String strA = a(list);
        in.swiggy.android.analytics.interfaces.a aVar = this.f56188a;
        aVar.d(aVar.s("menu", "click-filter-apply", str, i2, strA, map));
    }
}
