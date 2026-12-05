package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends j implements in.swiggy.android.listingkit.interfaces.m {
    public static final /* synthetic */ int c0 = 0;
    public final in.swiggy.android.tejas.feature.listing.rdg.model.a M;
    public final io.reactivex.internal.disposables.a N;
    public final String O;
    public final in.swiggy.android.analytics.attribution.b P;
    public Map Q;
    public final HashMap R;
    public final in.swiggy.android.mxn.feature.dynamicwidget.g S;
    public final ObservableField T;
    public final Lazy U;
    public final in.swiggy.android.dash.timeline.list.viewModel.l V;
    public final String W;
    public final Lazy X;
    public final Lazy Y;
    public final Lazy Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(in.swiggy.android.tejas.feature.listing.rdg.model.a aVar, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar2, String str, in.swiggy.android.analytics.attribution.b bVar, String str2, HashMap map, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3, in.swiggy.android.mxn.feature.dynamicwidget.g gVar) {
        super(aVar, analyticsData, aVar2, str, bVar, map, aVar3);
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        aVar3.getClass();
        this.M = aVar;
        this.N = aVar2;
        this.O = str;
        this.P = bVar;
        this.Q = null;
        this.R = map;
        this.S = gVar;
        final int i2 = 0;
        this.T = new ObservableField(0);
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.rdg.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                n nVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(nVar.f78038i.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                    case 1:
                        String str3 = nVar.s().adTrackingID;
                        return (str3 == null || StringsKt.T(str3)) ? "impression_mux_widget_item" : "impression_mux_widget_item-ad";
                    default:
                        String str4 = nVar.s().adTrackingID;
                        return (str4 == null || StringsKt.T(str4)) ? "click-item-add" : "click-item-add-ad";
                }
            }
        });
        this.V = new in.swiggy.android.dash.timeline.list.viewModel.l(this, 10);
        this.W = str2 == null ? "food-page" : str2;
        final int i3 = 1;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.rdg.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(nVar.f78038i.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                    case 1:
                        String str3 = nVar.s().adTrackingID;
                        return (str3 == null || StringsKt.T(str3)) ? "impression_mux_widget_item" : "impression_mux_widget_item-ad";
                    default:
                        String str4 = nVar.s().adTrackingID;
                        return (str4 == null || StringsKt.T(str4)) ? "click-item-add" : "click-item-add-ad";
                }
            }
        });
        this.Y = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(16));
        final int i4 = 2;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.rdg.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(nVar.f78038i.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                    case 1:
                        String str3 = nVar.s().adTrackingID;
                        return (str3 == null || StringsKt.T(str3)) ? "impression_mux_widget_item" : "impression_mux_widget_item-ad";
                    default:
                        String str4 = nVar.s().adTrackingID;
                        return (str4 == null || StringsKt.T(str4)) ? "click-item-add" : "click-item-add-ad";
                }
            }
        });
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j, in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.Q = map;
    }

    @Override // in.swiggy.android.listingkit.interfaces.m
    public final void O2(Function1 function1) {
        for (in.swiggy.android.mvvm.base.a aVar : this.C) {
            in.swiggy.android.listingkit.interfaces.n nVar = aVar instanceof in.swiggy.android.listingkit.interfaces.n ? (in.swiggy.android.listingkit.interfaces.n) aVar : null;
            if (nVar != null) {
                function1.invoke(nVar);
            }
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final Map a() {
        Map<String, String> metaData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar = this.M;
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        coil3.svg.internal.a.g(s(), linkedHashMap);
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, aVar.getWidgetId());
        Map mapC = this.R;
        if (mapC == null) {
            mapC = p0.c();
        }
        linkedHashMap.putAll(mapC);
        RequestContextMetadata contextMetadata2 = aVar.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            linkedHashMap.putAll(metaData);
        }
        return linkedHashMap;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final in.swiggy.android.analytics.gtm.c b(String str) {
        String context;
        AnalyticsData analyticsData = this.b;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String str2 = context;
        String str3 = this.A;
        if (str3 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("collid", str3);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                str2 = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        String str4 = s().mId;
        str4.getClass();
        String strC = in.swiggy.android.searchutils.c.c(this.M.a().a().getMenuItems().size(), in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b(str2, "rest_id", str4), "verticalTiles", this.O), "horizontalTiles");
        if (h()) {
            String str5 = s().adTrackingID;
            str5.getClass();
            strC = in.swiggy.android.searchutils.c.b(strC, "adTrackingId", str5);
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f78040k.i(d(), str, s().mId, this.O, strC, a());
        cVarI.getClass();
        return cVarI;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final in.swiggy.android.widget.restaurant.commons.model.a c() {
        return new in.swiggy.android.widget.restaurant.commons.model.a(TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.commonsui.ui.g.dimen_1dp, Integer.valueOf(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), Integer.valueOf(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_14dp));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final String d() {
        String screenName;
        AnalyticsData analyticsData = this.b;
        return (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "food-page" : screenName;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final boolean h() {
        String str = s().adTrackingID;
        return !(str == null || StringsKt.T(str));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final void i() {
        in.swiggy.android.analytics.attribution.b bVar = this.P;
        in.swiggy.android.analytics.attribution.b bVarA = bVar != null ? in.swiggy.android.analytics.attribution.b.a(bVar, null, 55) : null;
        if (bVarA != null) {
            this.f78040k.k(bVarA);
        }
        super.i();
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j, in.swiggy.android.mvvm.base.a
    public final void init() throws JSONException {
        int i2 = 0;
        this.I.f(0);
        this.r.setOnCartChangedListener(this);
        int i3 = in.swiggy.android.widget.rxcards.b.shadow_ambient_2;
        in.swiggy.android.mvvm.services.k kVar = this.f78038i;
        this.E = kVar.a(i3);
        this.F = kVar.a(in.swiggy.android.widget.rxcards.b.shadow_spot_2);
        g();
        f();
        e();
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar = this.M;
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        RestaurantEntity restaurantEntity = this.B;
        restaurantEntity.setContextMetadata(contextMetadata);
        com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, in.swiggy.android.commonsui.ui.g.dimen_20dp, this.T);
        ArrayList arrayList = this.C;
        if (arrayList.isEmpty()) {
            arrayList.clear();
            for (ListingMenuItem listingMenuItem : aVar.a().a().getMenuItems()) {
                int i4 = i2 + 1;
                AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
                Lazy lazy = this.Y;
                Lazy lazy2 = this.X;
                in.swiggy.android.analytics.attribution.b bVarA = null;
                if (itemAnalyticsData == null) {
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.f87429a = "{}";
                    MenuItemOfferCategory menuItemOfferCategory = listingMenuItem.getMenuItem().offerCategory;
                    in.swiggy.android.discovery.b.D(menuItemOfferCategory != null ? menuItemOfferCategory.name() : null, new in.swiggy.android.feature.dineout.loyalty.a(ref$ObjectRef, 2));
                    String str = s().adTrackingID;
                    if (str != null && !StringsKt.T(str)) {
                        String str2 = (String) ref$ObjectRef.f87429a;
                        str2.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            jSONObject.put("adTrackingId", str);
                            String string = JSONObjectInstrumentation.toString(jSONObject);
                            string.getClass();
                            str2 = string;
                        } catch (JSONException e2) {
                            w.l("SearchUtils", e2);
                        }
                        ref$ObjectRef.f87429a = str2;
                    }
                    String str3 = (String) lazy2.getF87262a();
                    itemAnalyticsData = new AnalyticsData(this.W, defpackage.w.m(listingMenuItem.getRestaurant().mId, "~", listingMenuItem.getMenuItem().mId), (String) ref$ObjectRef.f87429a, str3, (String) lazy.getF87262a(), null, null, null, 224, null);
                }
                AnalyticsData analyticsData = this.b;
                itemAnalyticsData.setPosition(analyticsData != null ? analyticsData.getPosition() : null);
                LinkedHashMap linkedHashMap = new LinkedHashMap(a());
                in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, listingMenuItem.getMenuItem().priceComparisonComms);
                AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(itemAnalyticsData, null, null, null, (String) lazy2.getF87262a(), (String) lazy.getF87262a(), null, null, p0.o(linkedHashMap), PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, null);
                Map map = this.Q;
                HashMap map2 = map != null ? new HashMap(map) : null;
                Restaurant restaurant = aVar.a().a().getRestaurant();
                CTA cta = restaurantEntity.getCta();
                int size = aVar.a().a().getMenuItems().size();
                in.swiggy.android.analytics.attribution.b bVar = this.P;
                if (bVar != null) {
                    bVarA = in.swiggy.android.analytics.attribution.b.a(bVar, null, 55);
                }
                e eVar = new e(listingMenuItem, restaurant, analyticsDataCopy$default, this.N, this.f78042m, this.z, this.n, i4, this.O, cta, size, this.w, bVarA, this.A, aVar.a().a().getSupportsMetaInfo(), this.R, map2, aVar.getContextMetadata(), this.f78037h, (String) this.Z.getF87262a());
                eVar.init();
                arrayList.add(eVar);
                i2 = i4;
            }
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final in.swiggy.dls.componentkit.slot.b j() {
        if (!s().enableWidgetBadges) {
            return null;
        }
        List list = s().widgetBadges;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        return new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(list, this.S);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j, in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.Q;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.j
    public final void m(int i2, String str, String str2) {
        str.getClass();
    }
}
