package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction;
import in.swiggy.android.widget.menu.header.compose.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class j implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.menucommons.intefaces.f, in.swiggy.android.repositories.cart.interfaces.a, in.swiggy.swiggy.mxn_kit.interfaces.b {
    public String A;
    public final RestaurantEntity B;
    public final ArrayList C;
    public in.swiggy.android.widget.restaurant.commons.k D;
    public int E;
    public int F;
    public final ObservableFloat G;
    public boolean H;
    public final ObservableInt I;
    public final Lazy J;
    public boolean K;
    public final in.swiggy.android.dash.tracking.m L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.rdg.model.a f78031a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f78033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f78036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.rxcards.dependencies.a f78037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f78038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f78039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f78041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f78042m;
    public final in.swiggy.android.listingkit.interfaces.k n;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b o;
    public final in.swiggy.android.repositories.interfaces.b p;
    public final SharedPreferences q;
    public final ICartService r;
    public final in.swiggy.android.commonsui.utils.dls.i s;
    public final in.swiggy.android.commonsui.utils.dls.j t;
    public final IFeatureFlags u;
    public final in.swiggy.android.apputils.configurablerating.b v;
    public final in.swiggy.android.listingkit.handlers.a w;
    public final in.swiggy.android.apputils.usecase.d x;
    public Map y;
    public final in.swiggy.android.dishkit.interfaces.a z;

    public j(in.swiggy.android.tejas.feature.listing.rdg.model.a aVar, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar2, String str, in.swiggy.android.analytics.attribution.b bVar, HashMap map, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        aVar3.getClass();
        this.f78031a = aVar;
        this.b = analyticsData;
        this.f78032c = aVar2;
        this.f78033d = null;
        this.f78034e = str;
        this.f78035f = bVar;
        this.f78036g = map;
        this.f78037h = aVar3;
        this.f78038i = aVar3.f72927a;
        this.f78039j = aVar3.b;
        this.f78040k = aVar3.f72930e;
        this.f78041l = aVar3.q;
        this.f78042m = aVar3.f72931f;
        this.n = aVar3.f72932g;
        this.o = aVar3.f72933h;
        this.p = aVar3.f72934i;
        this.q = aVar3.f72935j;
        ICartServiceProvider iCartServiceProvider = aVar3.f72937l;
        String str2 = aVar.a().a().getRestaurant().mId;
        str2.getClass();
        this.r = iCartServiceProvider.getCartService(new CartServiceProviderContext(str2, null, 2, null));
        this.s = aVar3.f72929d;
        this.t = aVar3.f72928c;
        this.u = aVar3.f72938m;
        this.v = aVar3.f72936k;
        this.w = aVar3.n;
        this.x = aVar3.p;
        this.z = aVar3.o;
        this.B = new RestaurantEntity(aVar.a().a().getRestaurant(), null, aVar.a().a().getCta(), null, null, null, false, null, null, 506, null);
        this.C = new ArrayList();
        this.G = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.I = new ObservableInt(0);
        this.J = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 15));
        this.L = new in.swiggy.android.dash.tracking.m(this, 4);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        this.y = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public void B3(Map map) {
        this.f78033d = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        return this.n;
    }

    public Map a() {
        return (Map) this.J.getF87262a();
    }

    public in.swiggy.android.analytics.gtm.c b(String str) {
        String context;
        String strC;
        if (h()) {
            strC = s().adTrackingID;
        } else {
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
            strC = in.swiggy.android.searchutils.c.c(this.f78031a.a().a().getMenuItems().size(), in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b(str2, "rest_id", str4), "verticalTiles", this.f78034e), "horizontalTiles");
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f78040k.i(d(), str, s().mId, this.f78034e, strC, a());
        cVarI.getClass();
        return cVarI;
    }

    public in.swiggy.android.widget.restaurant.commons.model.a c() {
        return null;
    }

    public String d() {
        return "affordable-meals";
    }

    public final void e() {
        this.f78040k.a(b(h() ? "impression-item-collection-item-ad" : "impression-item-collection-item"));
    }

    public final void f() {
        Restaurant restaurantS = s();
        RDGViewModel$initDataModel$1 rDGViewModel$initDataModel$1 = new RDGViewModel$initDataModel$1(0, this, j.class, "openUpsellPage", "openUpsellPage()V", 0);
        HeaderAction headerAction = this.f78031a.a().a().getHeaderAction();
        in.swiggy.android.widget.restaurant.commons.model.a aVarC = c();
        in.swiggy.dls.componentkit.slot.b bVarJ = j();
        this.D = new in.swiggy.android.widget.restaurant.commons.k(restaurantS, rDGViewModel$initDataModel$1, this.f78039j, this.f78038i, this.o, this.p, this.q, this.v, false, null, this.u, this.t, this.s, false, null, headerAction, aVarC, new a0(this, 9), bVarJ, 50688);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        return this.y;
    }

    public final void g() {
        this.G.f(this.f78038i.s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_6dp));
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        return this.B;
    }

    public boolean h() {
        String str = s().adTrackingID;
        return (str == null || StringsKt.T(str) || !s().isPromoted) ? false : true;
    }

    public void i() {
        String type;
        this.f78040k.d(b(h() ? "click-item-collection-item-ad" : "click-item-collection-item"));
        Object obj = s().requestContexts;
        if (obj == null) {
            obj = EmptyList.f87280a;
        }
        HashMap mapE = p0.e(new Pair("restaurant_request_context", obj));
        RestaurantEntity restaurantEntity = this.B;
        CTA cta = restaurantEntity.getCta();
        CTA cta2 = restaurantEntity.getCta();
        if (cta2 == null || (type = cta2.getType()) == null) {
            type = "deeplink";
        }
        MenuScrollConfig menuScrollConfig = restaurantEntity.getData().menuScrollConfigItem;
        String strU = "";
        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
            String scrollIdentifier = restaurantEntity.getData().menuScrollConfigItem.getScrollIdentifier();
            if (scrollIdentifier == null) {
                scrollIdentifier = "";
            }
            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
        }
        String link = cta != null ? cta.getLink() : null;
        String str = s().mId;
        str.getClass();
        if (link != null && !StringsKt.T(link)) {
            strU = in.swiggy.android.instamart_widgets.di.a.U(link, str, "layout_VALUE_MEALS_RESTAURANT_MENU", null);
        }
        this.n.c(mapE, type, strU);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        int i2 = 0;
        this.I.f(0);
        this.r.setOnCartChangedListener(this);
        int i3 = in.swiggy.android.widget.rxcards.b.shadow_ambient_2;
        in.swiggy.android.mvvm.services.k kVar = this.f78038i;
        this.E = kVar.a(i3);
        this.F = kVar.a(in.swiggy.android.widget.rxcards.b.shadow_spot_2);
        g();
        boolean z = this.K;
        RestaurantEntity restaurantEntity = this.B;
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar = this.f78031a;
        if (!z) {
            f();
            ArrayList arrayList = this.C;
            arrayList.clear();
            for (ListingMenuItem listingMenuItem : aVar.a().a().getMenuItems()) {
                int i4 = i2 + 1;
                AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
                if (itemAnalyticsData != null) {
                    AnalyticsData analyticsData = this.b;
                    itemAnalyticsData.setPosition(analyticsData != null ? analyticsData.getPosition() : null);
                }
                if (itemAnalyticsData != null) {
                    Map mapA = a();
                    itemAnalyticsData.setExtraData(mapA != null ? p0.o(mapA) : null);
                }
                i iVar = new i(listingMenuItem, aVar.a().a().getRestaurant(), itemAnalyticsData, this.f78032c, this.f78042m, this.z, this.n, i4, this.f78034e, restaurantEntity.getCta(), aVar.a().a().getMenuItems().size(), this.w, this.f78035f, this.A, aVar.a().a().getSupportsMetaInfo(), this.f78036g, this.f78037h, "click-item-add");
                iVar.init();
                arrayList.add(iVar);
                i2 = i4;
            }
            this.K = true;
        }
        e();
        restaurantEntity.setContextMetadata(aVar.getContextMetadata());
    }

    public in.swiggy.dls.componentkit.slot.b j() {
        return null;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public Map j2() {
        return this.f78033d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f78040k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }

    public void m(int i2, String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarS;
        str.getClass();
        if (i2 >= 0) {
            ArrayList arrayList = this.C;
            if (i2 < arrayList.size()) {
                Object obj = arrayList.get(i2);
                i iVar = obj instanceof i ? (i) obj : null;
                if (iVar == null) {
                    return;
                }
                ListingMenuItem listingMenuItem = iVar.f78019a;
                Restaurant data = this.B.getData();
                MenuItem menuItem = listingMenuItem.getMenuItem();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ICartService iCartService = this.r;
                IFeatureFlags iFeatureFlags = this.u;
                LinkedHashMap linkedHashMapE = h0.E(data, linkedHashMap, menuItem, iCartService, iFeatureFlags);
                String str4 = data.adTrackingID;
                boolean z = false;
                if (com.facebook.appevents.j.O(iFeatureFlags.getValue("fmp_rdg_collection_ads"), false) && str4 != null && !StringsKt.T(str4)) {
                    z = true;
                }
                String strF = iVar.f(str, String.valueOf(i2), str2);
                if (z) {
                    String str5 = data.adTrackingID;
                    str5.getClass();
                    strF.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject(strF);
                        jSONObject.put("adTrackingId", str5);
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        strF = string;
                    } catch (JSONException e2) {
                        w.l("SearchUtils", e2);
                    }
                    str3 = "impression_mux_widget_item-ad";
                } else {
                    str3 = "impression_mux_widget_item";
                }
                String str6 = str3;
                String str7 = strF;
                boolean zIsEmpty = linkedHashMapE.isEmpty();
                in.swiggy.android.analytics.interfaces.a aVar = this.f78040k;
                if (zIsEmpty) {
                    cVarS = aVar.f(i2 + 1, d(), str6, defpackage.w.m(data.mId, "~", listingMenuItem.getMenuItem().mId), str7);
                    cVarS.getClass();
                } else {
                    cVarS = aVar.s(d(), str6, defpackage.w.m(data.mId, "~", listingMenuItem.getMenuItem().mId), i2 + 1, str7, linkedHashMapE);
                    cVarS.getClass();
                }
                this.f78040k.a(cVarS);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        this.r.removeOnCartChangedListener(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.C) {
            if (obj instanceof in.swiggy.swiggy.mxn_kit.interfaces.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.swiggy.mxn_kit.interfaces.b) it.next()).onDestroy();
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.r.removeOnCartChangedListener(this);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        return this.w;
    }
}
