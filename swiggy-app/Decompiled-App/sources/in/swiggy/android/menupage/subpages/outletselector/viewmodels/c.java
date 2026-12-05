package in.swiggy.android.menupage.subpages.outletselector.viewmodels;

import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.d;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantChain;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public final TextColor A;
    public final IconColor B;
    public final boolean C;
    public final TextColor D;
    public final TextColor E;
    public final Lazy F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RestaurantChain f56641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f56644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f56646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f56647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f56648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f56649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f56650m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean q;
    public final String r;
    public final boolean s;
    public final ObservableInt t;
    public final ObservableInt u;
    public final boolean v;
    public final boolean w;
    public final ObservableInt x;
    public final ObservableInt y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    public c(RestaurantChain restaurantChain, int i2, boolean z, MutableLiveData mutableLiveData, k kVar, boolean z2, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, in.swiggy.android.apputils.configurablerating.b bVar, AppType appType, Map map) {
        String strA;
        TextMessage message;
        String text;
        Float f2;
        int i3;
        restaurantChain.getClass();
        mutableLiveData.getClass();
        str2.getClass();
        appType.getClass();
        this.f56641d = restaurantChain;
        this.f56642e = i2;
        this.f56643f = z;
        this.f56644g = mutableLiveData;
        this.f56645h = aVar;
        this.f56646i = str;
        this.f56647j = str2;
        this.f56648k = bVar;
        this.f56649l = map;
        String str3 = "";
        if (restaurantChain.a() != null) {
            strA = restaurantChain.a();
            strA.getClass();
        } else {
            strA = "";
        }
        this.f56650m = strA;
        String strC = restaurantChain.c();
        this.n = strC == null ? "--" : strC;
        if (restaurantChain.c() != null) {
            restaurantChain.c();
        }
        RestaurantSla restaurantSla = restaurantChain.mSla;
        String lowerCase = (restaurantSla == null || !d.e0(restaurantSla.slaString)) ? "" : restaurantChain.mSla.slaString.toLowerCase();
        if (d.a0(lowerCase) && d.e0(restaurantChain.mSlaString)) {
            lowerCase = restaurantChain.mSlaString.toLowerCase();
        }
        if (d.a0(lowerCase)) {
            RestaurantSla restaurantSla2 = restaurantChain.mSla;
            if (restaurantSla2 != null) {
                boolean zE0 = d.e0(restaurantSla2.slaString);
                RestaurantSla restaurantSla3 = restaurantChain.mSla;
                if (zE0) {
                    lowerCase = restaurantSla3.slaString;
                } else {
                    int i4 = restaurantSla3.minDeliveryTime;
                    if (i4 > 0 && (i3 = restaurantSla3.maxDeliveryTime) > 0 && i3 > i4) {
                        lowerCase = String.valueOf(restaurantChain.mSla.minDeliveryTime) + "-" + String.valueOf(restaurantChain.mSla.maxDeliveryTime) + " mins";
                    } else if (restaurantSla3.deliveryTime > 0) {
                        lowerCase = String.valueOf(restaurantChain.mSla.deliveryTime) + " mins";
                    } else {
                        lowerCase = "";
                    }
                }
            } else {
                lowerCase = "";
            }
            if (d.a0(lowerCase)) {
                lowerCase = "-- mins";
            }
        }
        this.o = lowerCase;
        RestaurantSla restaurantSla4 = restaurantChain.mSla;
        String str4 = (restaurantSla4 == null || (str4 = restaurantSla4.lastMileDistanceString) == null) ? "" : str4;
        this.p = str4;
        boolean z3 = false;
        this.q = ((restaurantSla4 == null || (f2 = restaurantSla4.lastMileTravel) == null) ? 0.0f : f2.floatValue()) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && str4.length() > 0;
        OrderabilityCommunication orderabilityCommunication = restaurantChain.orderabilityCommunication;
        if (orderabilityCommunication != null && (message = orderabilityCommunication.getMessage()) != null && (text = message.getText()) != null) {
            str3 = text;
        }
        this.r = str3;
        this.s = str3.length() > 0;
        ObservableInt observableInt = new ObservableInt();
        this.t = observableInt;
        ObservableInt observableInt2 = new ObservableInt();
        this.u = observableInt2;
        boolean z4 = i2 == 0;
        this.v = z4;
        boolean z5 = restaurantChain.d() || z2;
        this.w = z5;
        ObservableInt observableInt3 = new ObservableInt();
        this.x = observableInt3;
        ObservableInt observableInt4 = new ObservableInt();
        this.y = observableInt4;
        if (z5 && lowerCase != null && lowerCase.length() > 0) {
            z3 = true;
        }
        this.z = z3;
        this.A = restaurantChain.showSwiggyBlackExpressColoredSla.booleanValue() ? TextColor.COLOR_SECONDARY_ONE_BLCK : restaurantChain.d() ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        this.B = restaurantChain.showSwiggyBlackExpressColoredSla.booleanValue() ? IconColor.COLOR_SECONDARY_ONE_BLCK : IconColor.TEXT_COLOR_MED_EMPHASIS;
        this.C = true;
        int iF = e.f("negative", "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.D = e.g(iF, textColor);
        if (!z5) {
            textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        } else if (d.h0(appType) && z4) {
            textColor = TextColor.COLOR_PRIMARY;
        }
        this.E = textColor;
        observableInt3.f(i2 == 0 ? kVar.n(g.dimen_1dp) : kVar.n(g.dimen_0dp));
        if (i2 == 0 && z5) {
            if (d.h0(appType)) {
                observableInt4.f(kVar.a(in.swiggy.android.dls.g.darkSpringGreen));
                observableInt.f(kVar.a(in.swiggy.android.dls.g.darkSpringGreen));
                observableInt2.f(kVar.a(f.white));
            } else {
                observableInt4.f(kVar.a(in.swiggy.android.dls.g.orange1));
                observableInt.f(kVar.a(in.swiggy.android.dls.g.orange1));
                observableInt2.f(kVar.a(in.swiggy.android.dls.g.orange2));
            }
        } else if (i2 != 0 || z5) {
            observableInt.f(kVar.a(f.white));
            observableInt2.f(kVar.a(f.white));
        } else {
            observableInt4.f(kVar.a(in.swiggy.android.dls.g.errorRed1));
            observableInt.f(kVar.a(in.swiggy.android.dls.g.errorRed1));
            observableInt2.f(kVar.a(in.swiggy.android.dls.g.errorRed2));
        }
        this.F = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 19));
    }

    public final String R3() {
        String str;
        RestaurantChain restaurantChain = this.f56641d;
        String str2 = restaurantChain.mId;
        str2.getClass();
        String strB = in.swiggy.android.searchutils.c.b("{}", "restaurantid", str2);
        RestaurantSla restaurantSla = restaurantChain.mSla;
        if (restaurantSla == null || (str = restaurantSla.serviceability) == null) {
            str = "-";
        }
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strB, "restaurant_serviceability", str), "restaurant_availability", String.valueOf(restaurantChain.d())), "restaurant_ratings", this.n);
        String str3 = this.o;
        if (str3 == null) {
            str3 = "--";
        }
        return in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strD, "restaurant_sla", str3), "restaurant_lm_distance", this.p);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public /* synthetic */ c(RestaurantChain restaurantChain, int i2, boolean z, MutableLiveData mutableLiveData, k kVar, boolean z2, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.apputils.configurablerating.b bVar, AppType appType, Map map) {
        this(restaurantChain, i2, z, mutableLiveData, kVar, z2, aVar, str, "menu", bVar, appType, map);
    }
}
