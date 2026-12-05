package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.menu.header.compose.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class r implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.menucommons.intefaces.f, in.swiggy.android.repositories.cart.interfaces.a, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.widget.rxcards.kit.contracts.c {
    public in.swiggy.android.dishkit.interfaces.a A;
    public final in.swiggy.android.apputils.usecase.d B;
    public final in.swiggy.android.repositories.interfaces.a C;
    public final RestaurantEntity D;
    public final ArrayList E;
    public in.swiggy.android.widget.restaurant.commons.k F;
    public int G;
    public int H;
    public final ObservableFloat I;
    public in.swiggy.android.widget.restaurant.commons.model.a J;
    public final TextStyleV2 K;
    public final TextColor L;
    public final TextColor M;
    public boolean N;
    public final ObservableInt O;
    public final Lazy P;
    public boolean Q;
    public final MenuItem R;
    public int S;
    public final ObservableField T;
    public final com.google.android.gms.measurement.internal.v U;
    public final in.swiggy.android.dash.tracking.m V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RIGEntity f78101a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f78104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f78105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Restaurant f78106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.rxcards.dependencies.a f78107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f78108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f78109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f78110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f78111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f78112m;
    public final in.swiggy.android.commonsui.utils.dls.j n;
    public final in.swiggy.android.commonsui.utils.dls.i o;
    public final in.swiggy.android.analytics.interfaces.a p;
    public final in.swiggy.android.cartkit.interfaces.a q;
    public final in.swiggy.android.listingkit.interfaces.k r;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b s;
    public final in.swiggy.android.repositories.interfaces.b t;
    public final SharedPreferences u;
    public final in.swiggy.android.apputils.configurablerating.b v;
    public final ICartService w;
    public final IFeatureFlags x;
    public final in.swiggy.android.listingkit.handlers.a y;
    public Map z;

    public r(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, Map map, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2, boolean z, boolean z2, BusinessLine businessLine, int i2) {
        MenuItem menuItem = null;
        Map map2 = (i2 & 16) != 0 ? null : map;
        boolean z3 = (i2 & 64) == 0;
        Restaurant restaurant = rIGEntity.getData().getRestaurant();
        BusinessLine businessLine2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? BusinessLine.Invalid : businessLine;
        rIGEntity.getClass();
        aVar.getClass();
        restaurant.getClass();
        aVar2.getClass();
        this.f78101a = rIGEntity;
        this.b = analyticsData;
        this.f78102c = bVar;
        this.f78103d = aVar;
        this.f78104e = map2;
        this.f78105f = z3;
        this.f78106g = restaurant;
        this.f78107h = aVar2;
        this.f78108i = z;
        this.f78109j = z2;
        this.f78110k = businessLine2;
        this.f78111l = aVar2.f72927a;
        this.f78112m = aVar2.b;
        this.n = aVar2.f72928c;
        this.o = aVar2.f72929d;
        this.p = aVar2.f72930e;
        this.q = aVar2.f72931f;
        this.r = aVar2.f72932g;
        this.s = aVar2.f72933h;
        this.t = aVar2.f72934i;
        this.u = aVar2.f72935j;
        this.v = aVar2.f72936k;
        ICartServiceProvider iCartServiceProvider = aVar2.f72937l;
        String str = restaurant.mId;
        str.getClass();
        this.w = iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
        this.x = aVar2.f72938m;
        this.y = aVar2.n;
        this.A = aVar2.o;
        this.B = aVar2.p;
        this.C = aVar2.K;
        this.D = new RestaurantEntity(rIGEntity.getData().getRestaurant(), null, rIGEntity.getData().getCta(), null, null, null, false, null, null, 506, null);
        this.E = new ArrayList();
        this.I = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.K = TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
        this.L = TextColor.TEXT_COLOR_MED_EMPHASIS;
        this.M = z3 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.O = new ObservableInt(0);
        this.P = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 16));
        if (!rIGEntity.getData().getMenuItems().isEmpty()) {
            List menuItems = rIGEntity.getData().getMenuItems();
            menuItems.getClass();
            menuItem = ((ListingMenuItem) menuItems.get(0)).getMenuItem();
        }
        this.R = menuItem;
        this.T = new ObservableField();
        this.U = new com.google.android.gms.measurement.internal.v(28);
        this.V = new in.swiggy.android.dash.tracking.m(this, 5);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        this.z = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public void B3(Map map) {
        this.f78104e = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final boolean N0() {
        return this.f78108i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c Y1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        RIGEntity rIGEntity = this.f78101a;
        RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        Restaurant restaurant = rIGEntity.getData().getRestaurant();
        this.U.getClass();
        return com.google.android.gms.measurement.internal.v.n(cVar, highPriorityMetaData, restaurant);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        Restaurant restaurant = this.f78106g;
        if (!restaurant.q() || this.Q || (orderabilityCommunication = restaurant.orderabilityCommunication) == null || (title = orderabilityCommunication.getTitle()) == null) {
            return;
        }
        AnalyticsData analyticsDataL = l();
        this.p.a(this.p.i(analyticsDataL != null ? analyticsDataL.getScreenName() : null, "impression-dish-preorder-comm", restaurant.mId, null, title.getText(), androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()))));
        this.Q = true;
    }

    public final String b(String str) {
        String str2;
        if (str == null) {
            str = "{}";
        }
        String strJ = in.swiggy.android.searchutils.c.j(in.swiggy.android.searchutils.c.b(str, "adFlag", String.valueOf(this.f78106g.isPromoted)));
        RIGEntity rIGEntity = this.f78101a;
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        String strB = in.swiggy.android.searchutils.c.b(strJ, "widget_name", id);
        Map mapJ2 = j2();
        if (mapJ2 != null && (str2 = (String) mapJ2.get("tab_name")) != null) {
            strB = in.swiggy.android.searchutils.c.d(strB, "tab_name", str2);
        }
        return in.swiggy.android.searchutils.c.d(strB, "rig_title", rIGEntity.getData().getDishGroupTitle());
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    public in.swiggy.android.mvvm.base.a d(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, int i2, HashMap map) {
        i iVar;
        RIGEntity rIGEntity = this.f78101a;
        if (rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_REVAMPED) {
            RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
            String id = rIGEntity.getData().getId();
            AnalyticsData analyticsDataL = l();
            iVar = new j(listingMenuItem, rIGEntity.getData().getRestaurant(), analyticsData, this.f78102c, this.f78103d, this.q, this.y, this.A, this.r, i2 + 1, map, contextMetadata, id, this.f78107h, this.f78108i, this.f78109j, analyticsDataL);
        } else {
            RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
            String id2 = rIGEntity.getData().getId();
            AnalyticsData analyticsDataL2 = l();
            iVar = new i(listingMenuItem, rIGEntity.getData().getRestaurant(), analyticsData, this.f78102c, this.f78103d, this.q, this.y, this.A, this.r, i2 + 1, map, contextMetadata2, id2, this.f78107h, this.f78108i, this.f78109j, analyticsDataL2);
        }
        iVar.init();
        return iVar;
    }

    public TextColor f() {
        return this.L;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        return this.z;
    }

    public TextStyleV2 g() {
        return this.K;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        return this.D;
    }

    public Map h(ListingMenuItem listingMenuItem) {
        listingMenuItem.getClass();
        return null;
    }

    public final in.swiggy.android.widget.restaurant.commons.k i() {
        in.swiggy.android.widget.restaurant.commons.k kVar = this.F;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("restaurantDetailsDataModel");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        String screenName;
        this.O.f(0);
        this.w.setOnCartChangedListener(this);
        ArrayList arrayList = this.E;
        arrayList.clear();
        RIGEntity rIGEntity = this.f78101a;
        if (rIGEntity.getIsPartOfRdgCollection()) {
            this.G = 0;
            this.H = 0;
        } else {
            int i2 = in.swiggy.android.widget.rxcards.b.shadow_ambient_2;
            in.swiggy.android.mvvm.services.k kVar = this.f78111l;
            this.G = kVar.a(i2);
            this.H = kVar.a(in.swiggy.android.widget.rxcards.b.shadow_spot_2);
        }
        m();
        this.F = new in.swiggy.android.widget.restaurant.commons.k(this.f78106g, new RIGViewModel$initDataModel$1(0, this, r.class, "onClick", "onClick()V", 0), this.f78112m, this.f78111l, this.s, this.t, this.u, this.v, false, rIGEntity.getData().getDishSrpOfferVariantType(), this.x, this.n, this.o, this.f78105f, j(), rIGEntity.getData().getHeaderAction(), this.J, new a0(this, 15), o(), 512);
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null) {
            AnalyticsData analyticsDataL2 = l();
            analyticsDataL.setContext(b(analyticsDataL2 != null ? analyticsDataL2.getContext() : null));
        }
        int i3 = 0;
        for (ListingMenuItem listingMenuItem : rIGEntity.getData().getMenuItems()) {
            int i4 = i3 + 1;
            Map<? extends String, ? extends String> mapH = h(listingMenuItem);
            LinkedHashMap linkedHashMapS = p0.s((Map) this.P.getF87262a());
            if (mapH != null && !mapH.isEmpty()) {
                linkedHashMapS.putAll(mapH);
            }
            AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
            if (itemAnalyticsData == null) {
                AnalyticsData analyticsDataL3 = l();
                if (analyticsDataL3 == null || (screenName = analyticsDataL3.getScreenName()) == null) {
                    screenName = "explore";
                }
                itemAnalyticsData = new AnalyticsData(screenName, defpackage.w.m(listingMenuItem.getRestaurant().mId, "~", listingMenuItem.getMenuItem().mId), "{}", "impression_horizontal_end", "click-item", null, null, null, 224, null);
            }
            AnalyticsData analyticsDataCopyWithExtraParams = itemAnalyticsData.copyWithExtraParams(linkedHashMapS);
            AnalyticsData analyticsDataL4 = l();
            analyticsDataCopyWithExtraParams.setPosition(analyticsDataL4 != null ? analyticsDataL4.getPosition() : null);
            analyticsDataCopyWithExtraParams.setContext(b(analyticsDataCopyWithExtraParams.getContext()));
            Map mapJ2 = j2();
            arrayList.add(d(listingMenuItem, analyticsDataCopyWithExtraParams, i3, mapJ2 != null ? new HashMap(mapJ2) : null));
            i3 = i4;
        }
        int i5 = this.S;
        ObservableField observableField = this.T;
        if (i5 != 0) {
            observableField.f(Float.valueOf(i5));
        } else {
            observableField.f(null);
        }
        this.D.setContextMetadata(rIGEntity.getContextMetadata());
    }

    public TextColor j() {
        return this.M;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public Map j2() {
        return this.f78104e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public AnalyticsData l() {
        return this.b;
    }

    public void m() {
        float fS;
        if (this.f78101a.getIsPartOfRdgCollection()) {
            fS = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            fS = this.f78111l.s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_6dp);
        }
        this.I.f(fS);
    }

    public in.swiggy.dls.componentkit.slot.b o() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        SharedPreferences sharedPreferences = this.u;
        boolean zBooleanValue = Boolean.valueOf(sharedPreferences.getBoolean("IS_MENU_ON_PAUSE", true)).booleanValue();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("CART_CHANGED", true);
        editorEdit.putBoolean("IS_CART_CHANGED_FROM_MENU", true ^ zBooleanValue);
        editorEdit.apply();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.analytics.attribution.b bVar;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        Restaurant restaurant = this.f78106g;
        boolean zQ = restaurant.q();
        in.swiggy.android.analytics.interfaces.a aVar = this.p;
        if (zQ && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && orderabilityCommunication.getTitle() != null) {
            AnalyticsData analyticsDataL = l();
            String screenName = analyticsDataL != null ? analyticsDataL.getScreenName() : null;
            OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
            if (orderabilityCommunication2 != null && (title = orderabilityCommunication2.getTitle()) != null) {
                aVar.d(this.p.i(screenName, "click-dish-preorder-comm", restaurant.mId, null, title.getText(), androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()))));
            }
        }
        super.onClick();
        super.onClick();
        if (this.f78101a.getData().getCta() != null || (bVar = this.f78102c) == null) {
            return;
        }
        aVar.k(bVar);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void onRelease() {
        this.w.removeOnCartChangedListener(this);
        this.A = null;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Restaurant s() {
        return this.f78106g;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        return this.y;
    }
}
