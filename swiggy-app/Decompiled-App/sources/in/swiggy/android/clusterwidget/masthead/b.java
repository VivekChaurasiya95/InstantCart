package in.swiggy.android.clusterwidget.masthead;

import android.content.SharedPreferences;
import android.net.Uri;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31233a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f31234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f31235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f31236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f31237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DiscoveryType f31238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f31240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f31241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f31242k;

    public b(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, c0 c0Var, BusinessLine businessLine, SharedPreferences sharedPreferences, DiscoveryType discoveryType, boolean z, Boolean bool, in.swiggy.android.commons.utils.a aVar, d dVar) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        c0Var.getClass();
        businessLine.getClass();
        sharedPreferences.getClass();
        discoveryType.getClass();
        aVar.getClass();
        this.f31233a = cVar;
        this.b = kVar;
        this.f31234c = bVar;
        this.f31235d = c0Var;
        this.f31236e = businessLine;
        this.f31237f = sharedPreferences;
        this.f31238g = discoveryType;
        this.f31239h = z;
        this.f31240i = bool;
        this.f31241j = aVar;
        this.f31242k = dVar;
    }

    public final int a() {
        BusinessLine businessLine;
        String str;
        int i2 = a.f31231a[this.f31238g.ordinal()];
        if (i2 != 1) {
            return (i2 == 2 || i2 == 3) ? 1 : 0;
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f31233a;
        Integer numZ = bVar.u().z();
        numZ.getClass();
        int iIntValue = numZ.intValue();
        int i3 = this.f31235d.d() ? in.swiggy.dls.componentkit.e.dls_ck_dimen_43dp : in.swiggy.dls.componentkit.e.dls_ck_address_selector_item_height;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        int iN = kVar.n(i3) + iIntValue;
        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) this.f31234c;
        boolean zU = cVar.u();
        d dVar = this.f31242k;
        BusinessLine businessLine2 = this.f31236e;
        if (zU && this.f31239h) {
            ArrayList arrayListH = cVar.h();
            if ((arrayListH != null ? arrayListH.size() : 0) > 1 && ((businessLine2 == (businessLine = BusinessLine.Events) && !Intrinsics.e(this.f31240i, Boolean.TRUE)) || businessLine2 != businessLine)) {
                iN += cVar.e();
                if (dVar == null || (str = dVar.f31249g) == null) {
                    str = "";
                }
                String host = Uri.parse(str).getHost();
                if (host == null || host.equals("restaurantList")) {
                    iN += kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
                }
            }
        }
        int iN2 = kVar.n(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.C(businessLine2)) + kVar.n(in.swiggy.android.dls.h.spacing_medium) + com.google.android.play.core.appupdate.b.Q(c(), bVar.f31949a) + iN;
        int iB = dVar != null ? dVar.b() : 0;
        return (iB > 0 ? iB - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_1dp) : 0) + iN2;
    }

    public final int b() {
        BusinessLine businessLine;
        BusinessLine businessLine2;
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) this.f31233a).u().z();
        numZ.getClass();
        int iIntValue = numZ.intValue();
        int i2 = in.swiggy.dls.componentkit.e.dls_ck_address_selector_item_height;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        int iN = kVar.n(i2) + iIntValue;
        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) this.f31234c;
        if (cVar.u() && this.f31239h) {
            ArrayList arrayListH = cVar.h();
            if ((arrayListH != null ? arrayListH.size() : 0) > 1 && (((businessLine2 = this.f31236e) == (businessLine = BusinessLine.Events) && !Intrinsics.e(this.f31240i, Boolean.TRUE)) || businessLine2 != businessLine)) {
                iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp) + cVar.e() + iN;
            }
        }
        d dVar = this.f31242k;
        int iB = dVar != null ? dVar.b() : 0;
        return (iB > 0 ? iB - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_1dp) : 0) + iN;
    }

    public final float c() {
        SearchBarItem searchBarItem;
        Float height;
        int i2 = a.b[this.f31236e.ordinal()];
        SharedPreferences sharedPreferences = this.f31237f;
        if (i2 == 1) {
            if (a.f31232c[((in.swiggy.android.dependencyconfig.d) this.f31241j).a().ordinal()] == 1) {
                return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.r(com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_config_toing_v2", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Burger'\",\"'Pizza'\",\"'Fries'\"]},\"height\":52,\"searchLink\":\"toing://explore?keyboard=true\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Burger'\",\"'Pizza'\",\"'Fries'\"]},\"height\":52,\"searchLink\":\"toing://explore?keyboard=true\"}")).getHeight();
            }
            Pair pairL = ((in.swiggy.android.discovery.datamanager.c) this.f31234c).l();
            return (pairL == null || (searchBarItem = (SearchBarItem) pairL.f87263a) == null || (height = searchBarItem.getHeight()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : height.floatValue();
        }
        if (i2 == 2) {
            return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.r(com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_item_dineout", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"restaurants\",\"localities\",\"malls & landmarks\",\"cuisines\"],\"staticPlaceholder\":\"Search for restaurant, area, vibe...\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=dineout\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"restaurants\",\"localities\",\"malls & landmarks\",\"cuisines\"],\"staticPlaceholder\":\"Search for restaurant, area, vibe...\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=dineout\"}")).getHeight();
        }
        if (i2 == 3) {
            return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.r(com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_item_instamart_v2", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Cakes'\",\"'Notebooks'\",\"'Lassi'\",\"'Mango'\",\"'Biscuits'\",\"'Namkeens'\",\"'Tea'\",\"'Pasta'\"],\"staticPlaceholder\":\"Search for 'Atta, Curd, Earphones and more'\"},\"height\":50,\"searchLink\":\"swiggy://stores/instamart/search\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Cakes'\",\"'Notebooks'\",\"'Lassi'\",\"'Mango'\",\"'Biscuits'\",\"'Namkeens'\",\"'Tea'\",\"'Pasta'\"],\"staticPlaceholder\":\"Search for 'Atta, Curd, Earphones and more'\"},\"height\":50,\"searchLink\":\"swiggy://stores/instamart/search\"}")).getHeight() - 8.0f;
        }
        if (i2 != 4) {
            return i2 != 5 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.r(com.facebook.appevents.j.T(sharedPreferences.getString("android_gifting_search_bar_config", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Gifts'\",\"'Occasions'\",\"'Cakes'\",\"'Beauty'\",\"'Clothing'\"],\"staticPlaceholder\":\"Let's find a gift they'll love…\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=gifting\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Gifts'\",\"'Occasions'\",\"'Cakes'\",\"'Beauty'\",\"'Clothing'\"],\"staticPlaceholder\":\"Let's find a gift they'll love…\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=gifting\"}")).getHeight();
        }
        return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.r(com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_item_events", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Party'\",\"'Live events'\",\"'Workshop'\",\"'Comedy'\",\"Venues\"],\"staticPlaceholder\":\"Search for Scenes around you\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=events\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Party'\",\"'Live events'\",\"'Workshop'\",\"'Comedy'\",\"Venues\"],\"staticPlaceholder\":\"Search for Scenes around you\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=events\"}")).getHeight();
    }
}
