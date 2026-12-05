package in.swiggy.android.commonapp.search.compose.analytics;

import android.content.SharedPreferences;
import androidx.appcompat.widget.a1;
import androidx.work.impl.model.p;
import com.appsflyer.internal.k;
import com.google.android.gms.measurement.internal.v;
import com.moengage.pushbase.model.e;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.compose.search.contract.SearchAnalyticsScreen;
import in.swiggy.android.compose.search.contract.d;
import in.swiggy.android.compose.search.contract.f;
import in.swiggy.android.compose.search.contract.g;
import in.swiggy.android.compose.search.contract.h;
import in.swiggy.android.compose.search.contract.i;
import in.swiggy.android.compose.search.contract.j;
import in.swiggy.android.compose.search.contract.l;
import in.swiggy.android.compose.search.contract.m;
import in.swiggy.android.compose.search.result.i0;
import in.swiggy.android.compose.search.result.j0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31380a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f31381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f31382d;

    public c(in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, c0 c0Var, in.swiggy.android.analytics.impl.a aVar2) {
        aVar.getClass();
        sharedPreferences.getClass();
        c0Var.getClass();
        aVar2.getClass();
        this.f31380a = aVar;
        this.b = sharedPreferences;
        this.f31381c = c0Var;
        this.f31382d = aVar2;
    }

    public static String a(SearchAnalyticsScreen searchAnalyticsScreen) {
        int i2 = b.b[searchAnalyticsScreen.ordinal()];
        if (i2 == 1) {
            return "presearch";
        }
        if (i2 == 2) {
            return "explore";
        }
        p.j();
        return null;
    }

    public static String c(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObjectP = k.p("query", str);
        if (str2 != null) {
            jSONObjectP.put("grid", str2);
        }
        jSONObjectP.put("currentTab", str3);
        return a1.o(jSONObjectP, jSONObjectP, "queryUniqueId", str4);
    }

    public final void b(m mVar) throws JSONException {
        BackSource backSource;
        String str;
        mVar.getClass();
        boolean z = mVar instanceof d;
        in.swiggy.android.analytics.interfaces.a aVar = this.f31380a;
        if (z) {
            aVar.d(aVar.t(a(((d) mVar).f36048a), "click-search", "-", 9999));
            return;
        }
        if (mVar instanceof in.swiggy.android.compose.search.contract.c) {
            in.swiggy.android.compose.search.contract.c cVar = (in.swiggy.android.compose.search.contract.c) mVar;
            aVar.d(this.f31380a.f(9999, a(cVar.f36047a), "click-cross-button", "-", in.swiggy.android.searchutils.c.k(null, new e("", cVar.b, "food", 2))));
            return;
        }
        if (mVar instanceof l) {
            aVar.a(this.f31380a.f(9999, a(((l) mVar).f36072a), "impression-voice-search-mic", "-", in.swiggy.android.searchutils.c.k(null, null)));
            return;
        }
        if (mVar instanceof in.swiggy.android.compose.search.contract.k) {
            in.swiggy.android.compose.search.contract.k kVar = (in.swiggy.android.compose.search.contract.k) mVar;
            aVar.d(this.f31380a.f(9999, a(kVar.f36071a), "click-voice-search-mic", kVar.b, in.swiggy.android.searchutils.c.k(null, null)));
            return;
        }
        boolean z2 = mVar instanceof in.swiggy.android.compose.search.contract.b;
        SharedPreferences sharedPreferences = this.b;
        if (z2) {
            in.swiggy.android.compose.search.contract.b bVar = (in.swiggy.android.compose.search.contract.b) mVar;
            com.facebook.appevents.internal.e.P(sharedPreferences, "SEARCH_TYPE", "Default");
            aVar.d(this.f31380a.f(-1, "explore", "click-auto-suggest-result", bVar.f36046a, bVar.b));
            return;
        }
        if (mVar instanceof j) {
            j jVar = (j) mVar;
            aVar.a(this.f31380a.s("presearch", "impression-auto-suggest", jVar.f36069c, 9999, h0.q(new in.swiggy.android.searchsuggestion.commons.e(jVar.b, jVar.f36068a, null, "FOOD", "primary", jVar.f36070d, null, null, null, "", 448)), null));
            return;
        }
        if (mVar instanceof h) {
            j0 j0Var = ((h) mVar).f36061a;
            String str2 = j0Var.f36894d;
            if (str2 == null) {
                return;
            }
            String str3 = j0Var.f36892a;
            String str4 = j0Var.b;
            String str5 = str4 == null ? "-" : str4;
            int i2 = j0Var.f36896f;
            String str6 = j0Var.f36893c;
            String str7 = str6 == null ? "-" : str6;
            Map mapC = j0Var.f36897g;
            if (mapC == null) {
                mapC = p0.c();
            }
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f31380a;
            aVar2.a(aVar2.s(str3, str2, str5, i2, str7, mapC));
            return;
        }
        if (mVar instanceof g) {
            j0 j0Var2 = ((g) mVar).f36060a;
            String str8 = j0Var2.f36895e;
            if (str8 == null) {
                return;
            }
            String str9 = j0Var2.f36892a;
            String str10 = j0Var2.b;
            String str11 = str10 == null ? "-" : str10;
            int i3 = j0Var2.f36896f;
            String str12 = j0Var2.f36893c;
            String str13 = str12 == null ? "-" : str12;
            Map mapC2 = j0Var2.f36897g;
            if (mapC2 == null) {
                mapC2 = p0.c();
            }
            in.swiggy.android.analytics.interfaces.a aVar3 = this.f31380a;
            aVar3.d(aVar3.s(str9, str8, str11, i3, str13, mapC2));
            return;
        }
        if (mVar instanceof in.swiggy.android.compose.search.contract.e) {
            in.swiggy.android.compose.search.contract.e eVar = (in.swiggy.android.compose.search.contract.e) mVar;
            String string = sharedPreferences.getString("SEARCH_TYPE", "NULL");
            String str14 = eVar.b;
            boolean zE = Intrinsics.e(str14, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID);
            in.swiggy.android.analytics.impl.a aVar4 = this.f31382d;
            if (zE) {
                aVar4.o(eVar.f36049a, eVar.f36050c, string, "Resto", eVar.f36051d, null, null);
                return;
            } else {
                if (Intrinsics.e(str14, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                    aVar4.o(eVar.f36049a, eVar.f36050c, string, "Dish", null, eVar.f36052e, eVar.f36053f);
                    return;
                }
                return;
            }
        }
        if (!(mVar instanceof i)) {
            if (mVar instanceof f) {
                f fVar = (f) mVar;
                String str15 = fVar.f36056d;
                String strC = c(fVar.f36054a, fVar.f36057e, fVar.f36055c, fVar.b);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str16 = fVar.f36058f;
                String str17 = fVar.f36059g;
                aVar5.getClass();
                aVar.d(this.f31380a.s("explore", "search-tab-click", str15, 9999, strC, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str16, str17)));
                return;
            }
            if (!(mVar instanceof in.swiggy.android.compose.search.contract.a)) {
                p.j();
                return;
            }
            in.swiggy.android.compose.search.contract.a aVar6 = (in.swiggy.android.compose.search.contract.a) mVar;
            int i4 = b.f31379a[aVar6.f36042a.ordinal()];
            if (i4 == 1) {
                backSource = BackSource.ButtonClick;
            } else if (i4 == 2) {
                backSource = BackSource.HardwareBack;
            } else {
                if (i4 != 3) {
                    p.j();
                    return;
                }
                backSource = BackSource.Overlay;
            }
            aVar.d(this.f31380a.f(9999, a(aVar6.b), "click-back-button", in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.Q(backSource), in.swiggy.android.searchutils.c.k(null, new e(aVar6.f36044d, aVar6.f36043c, aVar6.f36045e, 2))));
            return;
        }
        i iVar = (i) mVar;
        String str18 = iVar.f36062a;
        String str19 = iVar.f36064d;
        String str20 = iVar.f36067g;
        String str21 = iVar.b;
        String strC2 = c(str18, str19, str20, str21);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str22 = iVar.f36065e;
        aVar7.getClass();
        in.swiggy.android.analytics.gtm.c cVarS = this.f31380a.s("explore", "search-tab-impression", str18, 9999, strC2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str19, str22));
        aVar.a(cVarS);
        if (this.f31381c.e()) {
            cVarS.getClass();
            i0 i0Var = iVar.f36066f;
            Map mapC3 = i0Var != null ? i0Var.f36889a : null;
            if (mapC3 == null) {
                mapC3 = p0.c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(mapC3);
            linkedHashMap.put("query", iVar.f36062a);
            linkedHashMap.put("queryUniqueId", str21);
            linkedHashMap.put("currentTab", iVar.f36063c);
            Map mapC4 = i0Var != null ? i0Var.b : null;
            if (mapC4 == null) {
                mapC4 = p0.c();
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapC4);
            if (i0Var != null && (str = i0Var.f36890c) != null) {
            }
            EmptyList.f87280a.getClass();
            linkedHashMap2.put("facet_enabled", APIConstants.AUTHENTICATION_INFO_VALUE);
            aVar.r(v.n(cVarS, new HighPriorityMetaData(linkedHashMap, linkedHashMap2), null));
        }
    }
}
