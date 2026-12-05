package in.swiggy.android.widget.grid.dish.first.compose.factory;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f71900a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ICartService f71904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f71906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g1 f71907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f71908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MenuItem f71909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Restaurant f71910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.menucommons.generator.b f71911m;
    public final RestaurantEntity n;

    public a(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, AnalyticsData analyticsData, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar2, ICartService iCartService, boolean z, Function0 function0, g1 g1Var, Map map) {
        aVar2.getClass();
        iCartService.getClass();
        map.getClass();
        this.f71900a = aVar;
        this.b = analyticsData;
        this.f71901c = i2;
        this.f71902d = i3;
        this.f71903e = aVar2;
        this.f71904f = iCartService;
        this.f71905g = z;
        this.f71906h = function0;
        this.f71907i = g1Var;
        this.f71908j = map;
        this.f71909k = aVar.getMenuItem().getMenuItem();
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.f71910l = restaurant;
        this.f71911m = new in.swiggy.android.menucommons.generator.b();
        this.n = new RestaurantEntity(restaurant, null, null, null, null, null, false, null, null, 510, null);
    }

    public final String a(String str) {
        if (this.f71905g) {
            String str2 = this.f71910l.adTrackingID;
            if (str2 == null) {
                str2 = "";
            }
            if (!StringsKt.T(str2) && !StringsKt.K(str, "-ad", false)) {
                return str.concat("-ad");
            }
        }
        return str;
    }

    public final AnalyticsData b(boolean z) {
        AnalyticsData analyticsData = this.b;
        if (z) {
            return analyticsData.copyWithModifiedContext(c());
        }
        return new AnalyticsData(analyticsData.getScreenName(), analyticsData.getValue(), c(), "impression_horizontal_end", "click-item", null, null, this.f71908j, 96, null);
    }

    public final String c() {
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        Restaurant restaurant = this.f71910l;
        Pair pair = new Pair("rest_id", restaurant.mId);
        MenuItem menuItem = this.f71909k;
        Pair pair2 = new Pair("item_id", menuItem.mId);
        String str = restaurant.adTrackingID;
        if (str == null) {
            str = "";
        }
        Pair pair3 = new Pair("adTrackingId", str);
        int i2 = this.f71901c;
        LinkedHashMap linkedHashMapF = p0.f(pair, pair2, pair3, new Pair("verticalTiles", String.valueOf(i2)), new Pair("horizontalTiles", String.valueOf(i2)), new Pair("horizontalPosition", String.valueOf(this.f71902d)), new Pair("actual_price", String.valueOf(menuItem.n())), new Pair("shown_price", String.valueOf(menuItem.e())), new Pair("journey_type", "DISH_FIRST"));
        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
        com.google.android.gms.common.api.internal.e0 e0Var = rVar2.b;
        kotlin.reflect.m mVar = KTypeProjection.f87500c;
        kotlin.jvm.internal.a0 a0VarC = kotlin.jvm.internal.q.c(String.class);
        mVar.getClass();
        KTypeProjection kTypeProjectionA = kotlin.reflect.m.a(a0VarC);
        kotlin.jvm.internal.a0 a0VarC2 = kotlin.jvm.internal.q.c(String.class);
        kotlin.jvm.internal.r rVar3 = kotlin.jvm.internal.q.f87457a;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(String.class);
        List list = Collections.EMPTY_LIST;
        rVar3.getClass();
        kotlin.jvm.internal.a0 a0VarB = kotlin.jvm.internal.r.b(fVarA, list, true);
        rVar3.getClass();
        return rVar2.d(okio.b0.f(e0Var, kotlin.jvm.internal.q.e(LinkedHashMap.class, kTypeProjectionA, kotlin.reflect.m.a(new kotlin.jvm.internal.a0(a0VarC2.f87432a, a0VarC2.b, a0VarB, a0VarC2.f87434d)))), linkedHashMapF);
    }

    public final void d() {
        i("click-item-add");
    }

    public final void e() {
        i("click-item-decrement");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004d A[PHI: r0
  0x004d: PHI (r0v5 java.lang.String) = (r0v1 java.lang.String), (r0v6 java.lang.String) binds: [B:27:0x004f, B:24:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    public final void f() {
        String str;
        AnalyticsData analyticsData = this.b;
        String clickObjectName = analyticsData.getClickObjectName();
        if (clickObjectName != null) {
            if (StringsKt.T(clickObjectName)) {
                clickObjectName = null;
            }
            if (clickObjectName != null) {
                String strA = a(clickObjectName);
                String screenName = analyticsData.getScreenName();
                String value = analyticsData.getValue();
                String str2 = value == null ? "-" : value;
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() + 1 : 9999;
                String context = analyticsData.getContext();
                if (this.f71905g) {
                    String str3 = this.f71910l.adTrackingID;
                    if (str3 == null) {
                        str3 = "";
                    }
                    context = in.swiggy.android.listingkit.analytics.a.b(str3, context);
                    if (context == null) {
                        str = "-";
                    } else {
                        str = context;
                    }
                } else if (context == null) {
                    str = "-";
                } else {
                    str = context;
                }
                this.f71903e.d(this.f71903e.s(screenName, strA, str2, iIntValue, str, (Map) this.f71906h.invoke()));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004d A[PHI: r0
  0x004d: PHI (r0v5 java.lang.String) = (r0v1 java.lang.String), (r0v6 java.lang.String) binds: [B:27:0x004f, B:24:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    public final void g() {
        String str;
        AnalyticsData analyticsData = this.b;
        String impressionObjectName = analyticsData.getImpressionObjectName();
        if (impressionObjectName != null) {
            if (StringsKt.T(impressionObjectName)) {
                impressionObjectName = null;
            }
            if (impressionObjectName != null) {
                String strA = a(impressionObjectName);
                String screenName = analyticsData.getScreenName();
                String value = analyticsData.getValue();
                String str2 = value == null ? "-" : value;
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() + 1 : 9999;
                String context = analyticsData.getContext();
                if (this.f71905g) {
                    String str3 = this.f71910l.adTrackingID;
                    if (str3 == null) {
                        str3 = "";
                    }
                    context = in.swiggy.android.listingkit.analytics.a.b(str3, context);
                    if (context == null) {
                        str = "-";
                    } else {
                        str = context;
                    }
                } else if (context == null) {
                    str = "-";
                } else {
                    str = context;
                }
                this.f71903e.a(this.f71903e.s(screenName, strA, str2, iIntValue, str, (Map) this.f71906h.invoke()));
            }
        }
    }

    public final void h() {
        i("click-item-increment");
    }

    public final void i(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        AnalyticsData analyticsData = this.b;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        String strSubstring = "";
        String str2 = value == null ? "" : value;
        int i2 = this.f71902d + 1;
        String strC = c();
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.f71907i.invoke());
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f71904f.getCart();
        cart.getClass();
        linkedHashMap.put("soft_cart_items", androidx.camera.core.impl.utils.executor.i.A(cart));
        MenuItem menuItem = this.f71909k;
        linkedHashMap.put("Badges", CollectionsKt.b0(androidx.camera.core.impl.utils.executor.i.t(menuItem), null, null, null, null, 63));
        String str3 = menuItem.mId;
        if (str3 == null) {
            str3 = "";
        }
        String strA = in.swiggy.android.menucommons.util.a.a(str3, menuItem.menuScrollConfig, this.f71900a.getCta(), this.f71911m, this.n, new LinkedHashMap());
        if (kotlin.text.x.x(strA, "swiggy://", false)) {
            strT = kotlin.text.x.t(strA, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(strA, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(strA, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(strA, "toing://", false)) {
            strT = kotlin.text.x.t(strA, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(strA, "instamart://", false) ? kotlin.text.x.t(strA, "instamart://", "https://www.swiggy.com/", false) : strA;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(strA, "swiggy://", false) || kotlin.text.x.x(strA, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strA, "instamart://", false) || kotlin.text.x.x(strA, "swiggydiners://", false) || kotlin.text.x.x(strA, "toing://", false)) {
            try {
                int length = strA.length();
                int iQ = StringsKt.Q(strA, ':', 0, 6);
                int i3 = iQ + 2;
                if (length > i3 && strA.charAt(iQ + 1) == '/' && strA.charAt(i3) == '/') {
                    int i4 = iQ + 3;
                    int i5 = i4;
                    while (i5 < length) {
                        char cCharAt = strA.charAt(i5);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    strSubstring = strA.substring(i4, i5);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
            strSubstring = host;
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        linkedHashMap.put("redirect", strSubstring);
        this.f71903e.d(this.f71903e.s(screenName, str, str2, i2, strC, linkedHashMap));
    }

    public final void j() {
        AnalyticsData analyticsData = this.b;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        String str = value == null ? "-" : value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() + 1 : 9999;
        String context = analyticsData.getContext();
        String str2 = context == null ? "-" : context;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = p0.c();
        }
        this.f71903e.d(this.f71903e.s(screenName, "click-favorite-dish-item-rx-name", str, iIntValue, str2, extraData));
    }
}
