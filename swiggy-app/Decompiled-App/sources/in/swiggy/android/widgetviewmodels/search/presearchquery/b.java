package in.swiggy.android.widgetviewmodels.search.presearchquery;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.fragmentservices.impl.l;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes8.dex */
public class b implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {
    public String A;
    public final ObservableField B;
    public final ObservableBoolean C;
    public int D;
    public final a E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PreSearchQueryItem f79575a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PreSearchQueryWidgetType f79576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f79579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.searchpagecommons.interfaces.a f79580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f79581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f79582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f79584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f79585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SharedPreferences f79586m;
    public in.swiggy.android.commonsui.view.fonts.d n;
    public j o;
    public i p;
    public in.swiggy.android.mvvm.services.k q;
    public d0 r;
    public final Lazy s;
    public final int t;
    public final ObservableInt u;
    public final ObservableField v;
    public boolean w;
    public final ObservableInt x;
    public final ObservableBoolean y;
    public String z;

    /* JADX WARN: Type inference failed for: r4v10, types: [in.swiggy.android.widgetviewmodels.search.presearchquery.a] */
    public b(PreSearchQueryItem preSearchQueryItem, k kVar, PreSearchQueryWidgetType preSearchQueryWidgetType, int i2, String str, AnalyticsData analyticsData, in.swiggy.android.searchpagecommons.interfaces.a aVar, boolean z, Function0 function0, String str2, BusinessLine businessLine, int i3) {
        aVar = (i3 & 64) != 0 ? null : aVar;
        final int i4 = 1;
        z = (i3 & 128) != 0 ? true : z;
        function0 = (i3 & 256) != 0 ? null : function0;
        kVar.getClass();
        preSearchQueryWidgetType.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        this.f79575a = preSearchQueryItem;
        this.b = kVar;
        this.f79576c = preSearchQueryWidgetType;
        this.f79577d = i2;
        this.f79578e = str;
        this.f79579f = analyticsData;
        this.f79580g = aVar;
        this.f79581h = z;
        this.f79582i = function0;
        this.f79583j = str2;
        this.f79584k = businessLine;
        final int i5 = 0;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetviewmodels.search.presearchquery.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        d0 d0Var = bVar.r;
                        if (d0Var != null) {
                            return d0Var.e(bVar.f79584k, null, bVar.f79583j);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        });
        this.t = g.dimen_15dp;
        this.u = new ObservableInt(0);
        this.v = new ObservableField(Integer.valueOf(in.swiggy.android.widgetviewmodels.b.item_pre_search_query_border));
        this.x = new ObservableInt(in.swiggy.android.widgetviewmodels.b.ic_trending_icon);
        this.y = new ObservableBoolean(true);
        this.z = "";
        this.A = "";
        this.B = new ObservableField("");
        this.C = new ObservableBoolean(false);
        this.E = new Function0(this) { // from class: in.swiggy.android.widgetviewmodels.search.presearchquery.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        d0 d0Var = bVar.r;
                        if (d0Var != null) {
                            return d0Var.e(bVar.f79584k, null, bVar.f79583j);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        in.swiggy.android.searchpagecommons.interfaces.a aVar = this.f79580g;
        if ((aVar != null ? ((l) aVar).K() : null) == SearchEntryPoint.INSTAMART) {
            Map map = cVar.o;
            map.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            Function0 function0 = this.f79582i;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.utils.a.a().c(arrayList));
            }
            cVar.o = linkedHashMap;
        }
        return cVar;
    }

    public int a() {
        String str = this.z;
        in.swiggy.android.commonsui.view.fonts.d dVar = this.n;
        if (dVar != null) {
            return f.x(this.f79576c, false) + f.z(str, 13.0f, dVar.a(Font.Medium), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        Intrinsics.l("fontService");
        throw null;
    }

    public int b() {
        return this.t;
    }

    public final in.swiggy.android.mvvm.services.k c() {
        in.swiggy.android.mvvm.services.k kVar = this.q;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        String strConcat;
        Map<String, String> extraData;
        String str;
        Map<String, String> extraData2;
        String str2;
        int i2;
        String link;
        String impressionObjectName;
        boolean z = this.w;
        PreSearchQueryWidgetType preSearchQueryWidgetType = this.f79576c;
        AnalyticsData analyticsData = this.f79579f;
        if (!z && preSearchQueryWidgetType == PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES) {
            if (analyticsData != null && (impressionObjectName = analyticsData.getImpressionObjectName()) != null) {
                f2(analyticsData, impressionObjectName, new PreSearchQueryItemViewModel$sendImpressionEvent$1$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
            }
            this.w = true;
        }
        SharedPreferences sharedPreferences = this.f79586m;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("pre_search_query_length", "15");
        if (string == null) {
            string = "";
        }
        int iS = com.facebook.appevents.j.S(15, string);
        PreSearchQueryItem preSearchQueryItem = this.f79575a;
        String query = preSearchQueryItem.getQuery();
        Integer maxCharLimit = preSearchQueryItem.getMaxCharLimit();
        boolean z2 = maxCharLimit != null && maxCharLimit.intValue() > 0;
        if (z2) {
            int length = query.length();
            maxCharLimit.getClass();
            if (length > maxCharLimit.intValue()) {
                int iIntValue = maxCharLimit.intValue();
                if (iIntValue > 0) {
                    strConcat = b0.I(iIntValue, query).concat("…");
                    query = strConcat;
                } else {
                    query = "";
                }
            } else if (!z2 && query.length() > iS) {
                if (iS > 0) {
                    strConcat = b0.I(iS, query).concat("…");
                    query = strConcat;
                } else {
                    query = "";
                }
            }
        } else if (!z2) {
            if (iS > 0) {
                strConcat = b0.I(iS, query).concat("…");
                query = strConcat;
            } else {
                query = "";
            }
        }
        this.z = query;
        CTA cta = preSearchQueryItem.getCta();
        if (cta != null && (link = cta.getLink()) != null) {
            String str3 = this.f79578e;
            str3.getClass();
            this.A = link.concat((StringsKt.K(link, "?", false) ? "&" : "?") + "randomTrackingId=" + str3);
        }
        PreSearchQueryWidgetType preSearchQueryWidgetType2 = PreSearchQueryWidgetType.WIDGET_TYPE_TRENDING_SEARCHES;
        ObservableInt observableInt = this.x;
        ObservableBoolean observableBoolean = this.y;
        if (preSearchQueryWidgetType == preSearchQueryWidgetType2) {
            observableInt.f(in.swiggy.android.widgetviewmodels.b.ic_trending_icon);
            observableBoolean.f(true);
            if (this.A.length() > 0) {
                this.A = androidx.camera.camera2.internal.l.o(this.A, "&submitAction=TRENDING_SEARCH");
            }
        } else if (preSearchQueryWidgetType == PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES) {
            Lazy lazy = this.s;
            if (s.w((ThemeType) lazy.getF87262a())) {
                observableInt.f(in.swiggy.android.widgetviewmodels.b.ic_recent_icon_dark);
                ThemeType themeType = (ThemeType) lazy.getF87262a();
                int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
                if (i3 == 1) {
                    i2 = q.Theme_Swiggy_Storefront_Dark;
                } else if (i3 != 2) {
                    i2 = i3 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i2 = q.Theme_Swiggy_Dineout_Light;
                }
                this.u.f(c().t(in.swiggy.android.dls.f.textColorMedEmphasis, i2));
            } else {
                observableInt.f(in.swiggy.android.widgetviewmodels.b.ic_recent_icon);
            }
            observableBoolean.f(this.f79581h);
            if (this.A.length() > 0) {
                this.A = androidx.camera.camera2.internal.l.o(this.A, "&submitAction=STORED_SEARCH");
            }
            new in.swiggy.android.analytics.attribution.b("presearch", (String) null, (String) null, "recent_search", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(this.f79577d), null, null, preSearchQueryItem.getQuery(), null, null, null, (analyticsData == null || (extraData2 = analyticsData.getExtraData()) == null || (str2 = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) ? "null" : str2, (analyticsData == null || (extraData = analyticsData.getExtraData()) == null || (str = extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) ? "null" : str, null, null, null, 14811), 38);
        } else if (preSearchQueryWidgetType == PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES) {
            observableInt.f(in.swiggy.android.widgetviewmodels.b.im_search_stroke);
            observableBoolean.f(true);
            if (this.A.length() > 0) {
                this.A = androidx.camera.camera2.internal.l.o(this.A, "&submitAction=SCROLLABLE_RECENT_SEARCHES");
            }
        } else if (preSearchQueryWidgetType == PreSearchQueryWidgetType.WIDGET_TYPE_FREQUENT_SEARCHES) {
            observableInt.f(in.swiggy.android.widgetviewmodels.b.ic_recent_icon);
            observableBoolean.f(true);
            if (this.A.length() > 0) {
                this.A = androidx.camera.camera2.internal.l.o(this.A, "&submitAction=FREQUENT_SEARCH");
            }
        } else {
            observableBoolean.f(false);
            if (this.A.length() > 0) {
                this.A = androidx.camera.camera2.internal.l.o(this.A, "&submitAction=PREDICTED_SEARCH");
            }
        }
        String iconId = preSearchQueryItem.getIconId();
        ObservableBoolean observableBoolean2 = this.C;
        if (iconId == null || StringsKt.T(iconId)) {
            observableBoolean2.f(false);
        } else {
            j jVar = this.o;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarB = j.b(jVar, false, null, null, false, false, 511);
            int iN = c().n(b());
            String iconId2 = preSearchQueryItem.getIconId();
            this.B.f(aVarB.b(iN, iN, iconId2 != null ? iconId2 : ""));
            observableBoolean2.f(true);
            observableBoolean.f(false);
        }
        this.D = a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f79585l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f79579f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        ArrayList arrayList;
        ArrayList arrayList2;
        super.onClick();
        if (this instanceof d) {
            arrayList = new ArrayList();
            Function0 function0 = ((d) this).F;
            if (function0 != null && (arrayList2 = (ArrayList) function0.invoke()) != null) {
                arrayList.addAll(arrayList2);
            }
            AnalyticsData analyticsData = this.f79579f;
            if (analyticsData != null) {
                HashMap map = new HashMap();
                map.put("screenName", analyticsData.getScreenName());
                if (analyticsData.getExtraData() != null) {
                    Map<String, String> extraData = analyticsData.getExtraData();
                    extraData.getClass();
                    map.putAll(extraData);
                }
                arrayList.add(map);
            }
        } else {
            arrayList = null;
        }
        k.q(this.b, "deeplink", this.A, null, arrayList, 4);
        in.swiggy.android.searchpagecommons.interfaces.a aVar = this.f79580g;
        if (aVar != null) {
            ((l) aVar).M();
        }
    }
}
