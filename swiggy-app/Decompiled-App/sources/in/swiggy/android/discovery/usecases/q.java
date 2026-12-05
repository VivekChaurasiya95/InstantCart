package in.swiggy.android.discovery.usecases;

import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f42935a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WidgetVariant f42936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DiscoveryType f42938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CollectionType f42939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LayoutType f42940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f42941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f42942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42945l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f42946m;
    public ArrayList n;
    public String o;

    static {
        kotlin.collections.x.U(new String[]{"voucherhome", "collectionvouchers"});
    }

    public q(Bundle bundle, boolean z) {
        this.f42935a = bundle;
        this.b = z;
        Serializable serializable = bundle != null ? bundle.getSerializable("parentData") : null;
        this.n = serializable instanceof ArrayList ? (ArrayList) serializable : null;
    }

    public static Map a(String str) {
        try {
            return (Map) kotlin.jvm.internal.m.t().b(JSONObjectInstrumentation.toString(new JSONObject(Uri.decode(str))), new DiscoveryData$decodeAndConstructMetaMap$1().getType());
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DiscoveryData", e2);
            return null;
        }
    }

    public final boolean A() {
        if (o() == LayoutType.INSTAMART && j().equals("im_collection")) {
            return u().equals("instamart/collection-listing-subpage") || u().equals("instamart/wishlist-collection-subpage");
        }
        return false;
    }

    public final boolean B() {
        return o() == LayoutType.INSTAMART && j().equals("im_collection") && u().equals("instamart/campaign-collection/mxn-subpage");
    }

    public final boolean C() {
        Bundle bundle = this.f42935a;
        return o() == LayoutType.INSTAMART && k() == DiscoveryType.COLLECTION && Intrinsics.e(bundle != null ? bundle.getString("tags", "") : null, CollectionType.SPLITPAGE.getValue()) && u().equals("");
    }

    public final boolean D() {
        return (o() == LayoutType.INSTAMART && j().equals("im_collection") && Intrinsics.e(h(), "item_pass")) || u().equals("instamart/item-pass-selection-page");
    }

    public final boolean E() {
        Bundle bundle = this.f42935a;
        if (bundle != null) {
            return bundle.getBoolean("is_launched_from_business_line_bottom_bar");
        }
        return false;
    }

    public final boolean F() {
        Bundle bundle = this.f42935a;
        if (bundle != null) {
            return bundle.getBoolean("IS_LAUNCHED_FROM_HOME");
        }
        return false;
    }

    public final boolean G() {
        return u().equals("instamart/wishlist-collection-subpage") & (o() == LayoutType.INSTAMART);
    }

    public final void H() {
        String strR;
        String string;
        String strR2 = r("extraQueryParams");
        if (strR2 != null && strR2.length() != 0) {
            this.o = strR2;
        }
        if (!this.b || (strR = r(LandingCollectionDeeplinkProcessor.COLLECTION_COMPARISON_FIXTURE_FILE)) == null || (string = StringsKt.u0(strR).toString()) == null) {
            return;
        }
        if (StringsKt.T(string)) {
            string = null;
        }
        if (string != null) {
            this.o = CollectionsKt.b0(kotlin.collections.x.v(new String[]{this.o, "collectionComparisonFixtureFile=".concat(string)}), "&", null, null, null, 62);
        }
    }

    public final boolean b() {
        Bundle bundle = this.f42935a;
        return (bundle != null ? bundle.getBoolean("excludePageTabs") : false) && F();
    }

    public final BusinessLine c() {
        int i2 = p.f42920c[o().ordinal()];
        if (i2 == 1) {
            return BusinessLine.Dineout;
        }
        if (i2 == 2) {
            return BusinessLine.Food;
        }
        if (i2 == 3) {
            return BusinessLine.Instamart;
        }
        if (i2 != 4) {
            return i2 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
        }
        return BusinessLine.Events;
    }

    public final String d() {
        String string;
        Bundle bundle = this.f42935a;
        if (bundle != null && (string = bundle.getString("category")) != null) {
            return string;
        }
        String strI = i();
        if (strI == null) {
            return null;
        }
        try {
            return Uri.parse(strI).getQueryParameter("categoryName");
        } catch (Exception unused) {
            return null;
        }
    }

    public final String e() {
        String string;
        String str = this.f42937d;
        String str2 = "";
        if (str != null) {
            return str == null ? "" : str;
        }
        Bundle bundle = this.f42935a;
        if (bundle != null && (string = bundle.getString("collection_id")) != null) {
            str2 = string;
        }
        this.f42937d = str2;
        return str2;
    }

    public final String f() {
        if (A()) {
            return Uri.parse(i()).getQueryParameter("collectionId");
        }
        return null;
    }

    public final CollectionType g() {
        CollectionType collectionType = this.f42939f;
        if (collectionType != null) {
            return collectionType == null ? CollectionType.INVALID : collectionType;
        }
        Bundle bundle = this.f42935a;
        String string = bundle != null ? bundle.getString("tags") : null;
        CollectionType collectionType2 = CollectionType.QUICKS;
        if (!Intrinsics.e(string, collectionType2.getValue())) {
            collectionType2 = CollectionType.QUICKS_OFFERZONE;
            if (!Intrinsics.e(string, collectionType2.getValue())) {
                collectionType2 = CollectionType.CATEGORY;
                if (!Intrinsics.e(string, collectionType2.getValue())) {
                    collectionType2 = CollectionType.COLLECTION;
                    if (!Intrinsics.e(string, collectionType2.getValue())) {
                        collectionType2 = CollectionType.INVALID;
                    }
                }
            }
        }
        this.f42939f = collectionType2;
        return collectionType2 == null ? CollectionType.INVALID : collectionType2;
    }

    public final String h() {
        try {
            Uri uri = Uri.parse(i());
            uri.getClass();
            return uri.getQueryParameter("customerPage");
        } catch (Exception unused) {
            return null;
        }
    }

    public final String i() {
        Bundle bundle = this.f42935a;
        if (bundle != null) {
            return bundle.getString("deeplink");
        }
        return null;
    }

    public final String j() {
        String string;
        String str = this.f42942i;
        String str2 = "";
        if (str != null) {
            return str == null ? "" : str;
        }
        Bundle bundle = this.f42935a;
        if (bundle != null && (string = bundle.getString("tags")) != null) {
            str2 = string;
        }
        this.f42942i = str2;
        return str2;
    }

    public final DiscoveryType k() {
        DiscoveryType discoveryType = this.f42938e;
        if (discoveryType != null) {
            return discoveryType == null ? DiscoveryType.INVALID : discoveryType;
        }
        Bundle bundle = this.f42935a;
        String string = bundle != null ? bundle.getString("screen_type") : null;
        DiscoveryType discoveryType2 = DiscoveryType.COLLECTION;
        if (!Intrinsics.e(string, discoveryType2.getValue())) {
            discoveryType2 = DiscoveryType.LANDING;
            if (!Intrinsics.e(string, discoveryType2.getValue())) {
                discoveryType2 = DiscoveryType.INVALID;
            }
        }
        this.f42938e = discoveryType2;
        return discoveryType2 == null ? DiscoveryType.INVALID : discoveryType2;
    }

    public final HashMap l() {
        HashMap map = new HashMap();
        try {
            String str = this.o;
            if (str != null) {
                Iterator it = StringsKt.d0(str, new char[]{'&'}).iterator();
                while (it.hasNext()) {
                    List listD0 = StringsKt.d0((String) it.next(), new char[]{'='});
                    Object objW = CollectionsKt.W(0, listD0);
                    Object objW2 = CollectionsKt.W(1, listD0);
                    if (objW != null && objW2 != null) {
                        String str2 = (String) objW;
                        String strDecode = (String) objW2;
                        if (str2.equals("collection.brand")) {
                            strDecode = Uri.decode(strDecode);
                        }
                        map.put(str2, strDecode);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    public final in.swiggy.android.instamart.models.g m() {
        String string = null;
        try {
            Uri uri = Uri.parse(i());
            uri.getClass();
            String queryParameter = uri.getQueryParameter("storeId");
            if (queryParameter == null) {
                Bundle bundle = this.f42935a;
                if (bundle != null) {
                    string = bundle.getString("storeId");
                }
            } else {
                string = queryParameter;
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.instamart.models.g(string, h(), n(), this.f42946m, new in.swiggy.android.instamart.models.d(r("entryId"), r("entryName"), r("entryContext"), r(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION), r(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)), l(), null);
    }

    public final String n() {
        String str = this.o;
        if (str != null && StringsKt.K(str, "layout_id", false)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(i());
            uri.getClass();
            return uri.getQueryParameter("layoutId");
        } catch (Exception unused) {
            return null;
        }
    }

    public final LayoutType o() {
        LayoutType layoutType = this.f42940g;
        if (layoutType != null) {
            return layoutType == null ? LayoutType.INVALID : layoutType;
        }
        if (in.swiggy.android.dish.dishviewmodels.s.S(this)) {
            LayoutType layoutType2 = LayoutType.FOOD;
            this.f42940g = layoutType2;
            return layoutType2 == null ? LayoutType.INVALID : layoutType2;
        }
        Bundle bundle = this.f42935a;
        String string = bundle != null ? bundle.getString("layout_type") : null;
        LayoutType layoutType3 = LayoutType.FOOD;
        if (!Intrinsics.e(string, layoutType3.getValue())) {
            layoutType3 = LayoutType.DINEOUT;
            if (!Intrinsics.e(string, layoutType3.getValue())) {
                layoutType3 = LayoutType.INSTAMART;
                if (!Intrinsics.e(string, layoutType3.getValue())) {
                    layoutType3 = LayoutType.EVENTS;
                    if (!Intrinsics.e(string, layoutType3.getValue())) {
                        layoutType3 = LayoutType.GIFTING;
                        if (!Intrinsics.e(string, layoutType3.getValue())) {
                            layoutType3 = LayoutType.INVALID;
                        }
                    }
                }
            }
        }
        this.f42940g = layoutType3;
        return layoutType3 == null ? LayoutType.INVALID : layoutType3;
    }

    public final Map p() {
        String string;
        Bundle bundle = this.f42935a;
        String string2 = bundle != null ? bundle.getString("metaMap") : null;
        if (string2 != null && string2.length() != 0) {
            if (bundle == null || (string = bundle.getString("metaMap")) == null) {
                return null;
            }
            return a(string);
        }
        try {
            HashMap map = new HashMap();
            Uri uri = Uri.parse(i());
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            for (String str : queryParameterNames) {
                if (!Intrinsics.e(str, "sourceHost")) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    map.put(str, queryParameter);
                }
            }
            return map;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DiscoveryData", e2);
            return null;
        }
    }

    public final ArrayList q() {
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            return new ArrayList(arrayList);
        }
        return null;
    }

    public final String r(String str) {
        try {
            String queryParameter = Uri.parse(i()).getQueryParameter(str);
            if (queryParameter != null) {
                return queryParameter;
            }
            Bundle bundle = this.f42935a;
            if (bundle != null) {
                return bundle.getString(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String s() {
        String string;
        String string2;
        String str = this.f42941h;
        if (str != null) {
            return str;
        }
        Bundle bundle = this.f42935a;
        if (bundle == null || (string = bundle.getString("screen_type", "")) == null) {
            string = "";
        }
        if (bundle == null || (string2 = bundle.getString("layout_type", "")) == null) {
            string2 = "";
        }
        String strA = in.swiggy.android.discovery.f.a(string, bundle != null ? bundle.getString("tags", "") : null, string2, u());
        this.f42941h = strA;
        return strA;
    }

    public final String t() {
        String host;
        String strR = r("sourceHost");
        if (strR != null && !StringsKt.T(strR)) {
            return strR;
        }
        try {
            String strI = i();
            return (strI == null || (host = Uri.parse(strI).getHost()) == null) ? "" : host;
        } catch (Exception unused) {
        }
    }

    public final String u() {
        String string;
        Bundle bundle = this.f42935a;
        return (bundle == null || (string = bundle.getString("subPage", "")) == null) ? "" : string;
    }

    public final WidgetVariant v() {
        WidgetVariant widgetVariant;
        WidgetVariant widgetVariant2 = this.f42936c;
        if (widgetVariant2 != null) {
            return widgetVariant2;
        }
        DiscoveryType discoveryTypeK = k();
        DiscoveryType discoveryType = DiscoveryType.LANDING;
        if (discoveryTypeK == discoveryType) {
            widgetVariant = WidgetVariant.VARIANT_FOOD;
        } else {
            DiscoveryType discoveryTypeK2 = k();
            DiscoveryType discoveryType2 = DiscoveryType.COLLECTION;
            if (discoveryTypeK2 == discoveryType2 && g() == CollectionType.QUICKS) {
                widgetVariant = WidgetVariant.VARIANT_COLLECTION_QUICKS;
            } else if (k() == discoveryType2 && o() == LayoutType.EVENTS) {
                widgetVariant = WidgetVariant.EVENTS;
            } else if (k() == discoveryType && o() == LayoutType.EVENTS) {
                widgetVariant = WidgetVariant.EVENTS;
            } else {
                widgetVariant = C() ? WidgetVariant.VARIANT_DISCOVERY_COLLECTION : WidgetVariant.DEFAULT;
            }
        }
        this.f42936c = widgetVariant;
        return widgetVariant == null ? WidgetVariant.DEFAULT : widgetVariant;
    }

    public final boolean w() {
        Map mapP = p();
        return com.facebook.appevents.j.O(mapP != null ? (String) mapP.get("hasHeaderConfig") : null, true);
    }

    public final boolean x() {
        return u().equals("DINECASH_DEAL_COLLECTION") || u().equals("DINECASH_DEAL_COLLECTION_FILTERED");
    }

    public final boolean y() {
        return Intrinsics.e(t(), "couponshome") || u().equals("USER_DINECASH_COUPONS");
    }

    public final boolean z() {
        return u().equals("VOUCHER_HOME") || u().equals("VOUCHER_COLLECTION") || u().equals("DINECASH_STORE_HOME");
    }
}
