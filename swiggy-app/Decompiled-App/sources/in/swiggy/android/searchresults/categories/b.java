package in.swiggy.android.searchresults.categories;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import androidx.compose.ui.text.android.style.l;
import androidx.databinding.ObservableField;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.instamart.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchcommons.f;
import in.swiggy.android.searchresults.m;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f63970a;
    public final ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchEntryPoint f63971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f63972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f63973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f63975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f63976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f63977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.feature.search.modular.provider.a f63978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AnalyticsData f63979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f63980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.navigation.model.a f63981m;
    public List n;
    public final ObservableField o;
    public e p;
    public boolean q;

    public b(Function1 function1, ThemeType themeType, SearchEntryPoint searchEntryPoint, boolean z, Function1 function2) {
        themeType.getClass();
        searchEntryPoint.getClass();
        this.f63970a = function1;
        this.b = themeType;
        this.f63971c = searchEntryPoint;
        this.f63972d = z;
        this.f63973e = function2;
        this.f63980l = new ObservableField();
        this.o = new ObservableField(1);
    }

    public static /* synthetic */ void i(b bVar, List list, boolean z, int i2) {
        boolean z2 = (i2 & 2) != 0;
        if ((i2 & 4) != 0) {
            z = false;
        }
        bVar.h(list, z2, z);
    }

    public final void a(String str, Font font, int i2, SpannableString spannableString) {
        int i3;
        in.swiggy.android.commonsui.view.fonts.d dVar = this.f63976h;
        if (dVar == null) {
            Intrinsics.l("fontService");
            throw null;
        }
        spannableString.setSpan(new l(dVar.a(font), 2), i2, str.length() + i2, 18);
        spannableString.setSpan(new AbsoluteSizeSpan(d().n(g.font_size_14sp)), i2, str.length() + i2, 18);
        ThemeType themeType = this.b;
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i3 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = q.Theme_Swiggy_Dineout_Light;
        }
        spannableString.setSpan(new ForegroundColorSpan(d().t(in.swiggy.android.dls.f.textColorHighEmphasis, i3)), i2, str.length() + i2, 18);
    }

    public final String b() {
        String context;
        String context2;
        AnalyticsData analyticsData = this.f63979k;
        if (analyticsData == null || (context2 = analyticsData.getContext()) == null || StringsKt.K(context2, "categoryPage", false)) {
            AnalyticsData analyticsData2 = this.f63979k;
            context = analyticsData2 != null ? analyticsData2.getContext() : null;
        } else {
            AnalyticsData analyticsData3 = this.f63979k;
            if (analyticsData3 == null || (context = analyticsData3.getContext()) == null) {
                context = "{}";
            }
            String lowerCase = this.f63971c.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.remove("categoryPage");
                jSONObject.put("categoryPage", lowerCase);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                context = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        if (this.f63978j != null) {
            return in.swiggy.android.searchutils.c.g(null, context);
        }
        Intrinsics.l("modularSearchDataProvider");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a c() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63974f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final k d() {
        k kVar = this.f63975g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final ObservableField e() {
        return this.f63980l;
    }

    public final ObservableField f() {
        return this.o;
    }

    public final void g() {
        RequestContextMetadata contextMetadata;
        List list = this.n;
        if (list == null || !j.C(Boolean.valueOf(this.q))) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MarketPlace marketPlaceD = ((in.swiggy.android.tejas.feature.listing.navigation.model.b) next).a().d();
            if (!Intrinsics.e(marketPlaceD != null ? marketPlaceD.getBusinessLineId() : null, MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId())) {
                arrayList.add(next);
            }
        }
        this.f63970a.invoke(arrayList);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = (in.swiggy.android.tejas.feature.listing.navigation.model.b) CollectionsKt.firstOrNull(list);
        HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar, (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null) ? null : contextMetadata.getRequestId(), null, 2);
        String strB = b();
        in.swiggy.android.analytics.interfaces.a aVarC = c();
        f fVar = this.f63977i;
        if (fVar == null) {
            Intrinsics.l("screenNameProvider");
            throw null;
        }
        String strJ = fVar.j();
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar2 = this.f63981m;
        c().d(aVarC.s(strJ, "click-category-dropdown-selector", aVar2 != null ? aVar2.g() : null, 9999, strB, mapF));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    public final void h(List list, boolean z, boolean z2) {
        Object next;
        AnalyticsData analyticsData;
        HashMap mapF;
        String strJ;
        in.swiggy.android.analytics.gtm.c cVarF;
        Object next2;
        this.q = z2;
        this.n = list;
        if (list == null) {
            this.f63981m = null;
            j(null);
            return;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.tejas.feature.listing.navigation.model.b) it.next()).a());
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((in.swiggy.android.tejas.feature.listing.navigation.model.a) next).e());
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = (in.swiggy.android.tejas.feature.listing.navigation.model.a) next;
        this.f63981m = aVar;
        if (aVar != null) {
            this.f63973e.invoke(aVar);
        }
        j(this.n);
        if (z) {
            List list3 = this.n;
            if (list3 != null) {
                Iterator it3 = list3.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!((in.swiggy.android.tejas.feature.listing.navigation.model.b) next2).a().e());
                in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = (in.swiggy.android.tejas.feature.listing.navigation.model.b) next2;
                if (bVar != null) {
                    analyticsData = bVar.getAnalyticsData();
                } else {
                    analyticsData = null;
                }
            } else {
                analyticsData = null;
            }
            this.f63979k = analyticsData;
            if (list.isEmpty()) {
                mapF = null;
            } else {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = ((in.swiggy.android.tejas.feature.listing.navigation.model.b) list.get(0)).getContextMetadata();
                mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar2, contextMetadata != null ? contextMetadata.getRequestId() : null, null, 2);
            }
            String strB = b();
            e eVar = this.p;
            if (Intrinsics.e(eVar != null ? (Boolean) eVar.invoke() : null, Boolean.TRUE)) {
                strJ = "store-menu-search-instamart";
            } else {
                f fVar = this.f63977i;
                if (fVar == null) {
                    Intrinsics.l("screenNameProvider");
                    throw null;
                }
                strJ = fVar.j();
            }
            String str = strJ;
            if (mapF == null || mapF.isEmpty()) {
                in.swiggy.android.analytics.interfaces.a aVarC = c();
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar3 = this.f63981m;
                cVarF = aVarC.f(9999, str, "impression-category-dropdown-selector", aVar3 != null ? aVar3.g() : null, strB);
            } else {
                in.swiggy.android.analytics.interfaces.a aVarC2 = c();
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar4 = this.f63981m;
                cVarF = aVarC2.s(str, "impression-category-dropdown-selector", aVar4 != null ? aVar4.g() : null, 9999, strB, mapF);
            }
            c().a(cVarF);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final void j(List list) {
        SpannableString spannableString;
        String strG;
        String string = "";
        new SpannableString("");
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.DINEOUT;
        ObservableField observableField = this.o;
        SearchEntryPoint searchEntryPoint2 = this.f63971c;
        if (searchEntryPoint2 == searchEntryPoint || searchEntryPoint2 == SearchEntryPoint.EVENTS) {
            String string2 = d().getString(searchEntryPoint2 == searchEntryPoint ? m.search_header_dineout : m.search_header_events);
            spannableString = new SpannableString(string2);
            a(string2, Font.DLSGilroyRegular, 0, spannableString);
            observableField.f(2);
        } else {
            boolean z = this.f63972d;
            if (list != null && in.swiggy.android.accounts.utils.b.f29710f && j.C(Boolean.valueOf(this.q))) {
                String string3 = d().getString(m.showing_results);
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = this.f63981m;
                if (aVar == null || (strG = aVar.g()) == null) {
                    strG = "Food";
                }
                spannableString = new SpannableString(androidx.camera.camera2.internal.l.p(string3, " ", strG, "  "));
                a(string3, Font.DLSGilroyRegular, 0, spannableString);
                a(strG, Font.DLSGilroyBold, string3.length() + 1, spannableString);
                if (list.size() > 1) {
                    if (z) {
                        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar2 = this.f63981m;
                        MarketPlace marketPlaceD = aVar2 != null ? aVar2.d() : null;
                        MarketPlaces marketPlaces = MarketPlaces.INSTAMART;
                        int color = Intrinsics.e(marketPlaceD, marketPlaces.getMarketplace()) ? Color.parseColor("#9E1E62") : Color.parseColor("#FF5200");
                        int iN = d().n(g.dimen_20dp);
                        int iN2 = d().n(g.dimen_8dp);
                        int iN3 = d().n(g.dimen_3dp);
                        Drawable drawableF = d().f(h.inverted_triangle_outlet);
                        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar3 = this.f63981m;
                        if (Intrinsics.e(aVar3 != null ? aVar3.d() : null, marketPlaces.getMarketplace())) {
                            drawableF.setTint(d().a(in.swiggy.android.dls.g.brightBlue));
                        } else {
                            drawableF.setTint(d().a(in.swiggy.android.dls.g.orange1));
                        }
                        drawableF.setBounds(0, 0, d().n(g.dimen_7dp), d().n(in.swiggy.android.searchresults.h.dimen_4_5dp));
                        spannableString.setSpan(new in.swiggy.android.searchresults.utils.a(color, iN, iN2, drawableF, iN3, d().n(g.dimen_13dp), d().n(in.swiggy.android.searchresults.h.dimen_4_5dp), d().n(g.dimen_7dp), d().n(g.dimen_2dp)), string3.length() + 1, strG.length() + string3.length() + 1, 33);
                    } else {
                        int length = spannableString.length();
                        int i2 = length - 1;
                        Drawable drawableF2 = d().f(h.inverted_triangle_outlet);
                        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar4 = this.f63981m;
                        if (Intrinsics.e(aVar4 != null ? aVar4.d() : null, MarketPlaces.INSTAMART.getMarketplace())) {
                            drawableF2.setTint(d().a(in.swiggy.android.dls.g.brightBlue));
                        } else {
                            drawableF2.setTint(d().a(in.swiggy.android.dls.g.orange1));
                        }
                        drawableF2.setBounds(0, 0, d().n(g.dimen_11dp), d().n(g.dimen_6dp));
                        spannableString.setSpan(new in.swiggy.android.commonsui.ui.view.f(drawableF2, 1), i2, length, 18);
                    }
                }
                observableField.f(1);
            } else {
                String strName = searchEntryPoint2.name();
                Locale locale = Locale.ROOT;
                String lowerCase = strName.toLowerCase(locale);
                lowerCase.getClass();
                if (!lowerCase.equals("home") || !in.swiggy.android.accounts.utils.b.f29710f) {
                    String lowerCase2 = searchEntryPoint2.name().toLowerCase(locale);
                    lowerCase2.getClass();
                    String lowerCase3 = "GIFTING".toLowerCase(locale);
                    lowerCase3.getClass();
                    string = lowerCase2.equals(lowerCase3) ? d().getString(m.search_header_gifting) : d().getString(m.search_header_food);
                } else if (!z) {
                    string = d().getString(m.search_header_home);
                }
                spannableString = new SpannableString(string);
                a(string, Font.DLSGilroyRegular, 0, spannableString);
                observableField.f(2);
            }
        }
        this.f63980l.f(spannableString);
    }
}
