package in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import defpackage.w;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.g;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.menu.header.model.FasterOutletNudgeBundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f56599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f56600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f56601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f56602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f56603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f56604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f56605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f56606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f56607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f56608m;
    public Restaurant n;
    public FasterOutletBanner o;
    public final ObservableBoolean p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableInt s;
    public final ObservableField t;
    public boolean u;
    public final ObservableField v;
    public final ObservableField w;
    public in.swiggy.android.mvvm.services.k x;
    public in.swiggy.android.analytics.interfaces.a y;
    public c z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(a.class, "bundle", "getBundle()Lin/swiggy/android/tejas/feature/menu/header/model/FasterOutletNudgeBundle;", 0);
        q.f87457a.getClass();
        A = new k[]{mutablePropertyReference1Impl};
    }

    public a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f56599d = iFeatureFlags;
        this.f56600e = new e(28);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f56601f = mutableLiveData;
        this.f56602g = mutableLiveData;
        this.f56603h = new ObservableField();
        this.f56604i = new ObservableField();
        this.f56605j = new ObservableField();
        this.f56606k = new ObservableField();
        this.f56607l = new ObservableField();
        this.f56608m = new ObservableField();
        this.p = new ObservableBoolean(false);
        this.q = new ObservableField();
        this.r = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.s = new ObservableInt(0);
        this.t = new ObservableField();
        this.v = new ObservableField(Boolean.FALSE);
        this.w = new ObservableField(TextStyle.SUBHEADER1_REGULAR);
    }

    public final String R3() {
        String siblingOutletId;
        String str;
        Float f2;
        Restaurant restaurant = this.n;
        if (restaurant == null) {
            return "{}";
        }
        FasterOutletBanner fasterOutletBanner = this.o;
        if (fasterOutletBanner == null || (siblingOutletId = fasterOutletBanner.getSiblingOutletId()) == null) {
            siblingOutletId = "";
        }
        String strB = in.swiggy.android.searchutils.c.b("{}", "nudge_restaurant_id", siblingOutletId);
        RestaurantSla restaurantSla = restaurant.sla;
        int i2 = restaurantSla != null ? restaurantSla.deliveryTime : 0;
        FasterOutletBanner fasterOutletBanner2 = this.o;
        String strD = in.swiggy.android.searchutils.c.d(strB, "faster_outlet_sla_diff", String.valueOf(i2 - (fasterOutletBanner2 != null ? fasterOutletBanner2.getDeliveryTime() : 0)));
        RestaurantSla restaurantSla2 = restaurant.sla;
        float lm_distance = b.DEFAULT_ASPECT_RATIO;
        float fFloatValue = (restaurantSla2 == null || (f2 = restaurantSla2.lastMileTravel) == null) ? 0.0f : f2.floatValue();
        FasterOutletBanner fasterOutletBanner3 = this.o;
        if (fasterOutletBanner3 != null) {
            lm_distance = fasterOutletBanner3.getLm_distance();
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "faster_outlet_lm_distance_diff", String.valueOf(fFloatValue - lm_distance));
        RestaurantSla restaurantSla3 = restaurant.sla;
        if (restaurantSla3 == null || (str = restaurantSla3.serviceability) == null) {
            str = "-";
        }
        return in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strD2, "restaurant_serviceability", str), "restaurant_availability", String.valueOf(restaurant.q()));
    }

    public final in.swiggy.android.mvvm.services.k S3() {
        in.swiggy.android.mvvm.services.k kVar = this.x;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String text;
        TextMessage title;
        String value;
        String slaString;
        String strO;
        TextMessage subTitle;
        String text2;
        String text3;
        String text4;
        TextMessage subTitle2;
        TextMessage title2;
        TextMessage subTitle3;
        k[] kVarArr = A;
        boolean z = false;
        k kVar = kVarArr[0];
        e eVar = this.f56600e;
        FasterOutletNudgeBundle fasterOutletNudgeBundle = (FasterOutletNudgeBundle) eVar.getValue(this, kVar);
        String strO2 = null;
        this.n = fasterOutletNudgeBundle != null ? fasterOutletNudgeBundle.getRestaurant() : null;
        FasterOutletNudgeBundle fasterOutletNudgeBundle2 = (FasterOutletNudgeBundle) eVar.getValue(this, kVarArr[0]);
        this.o = fasterOutletNudgeBundle2 != null ? fasterOutletNudgeBundle2.getFasterOutletBanner() : null;
        Restaurant restaurant = this.n;
        if (restaurant != null && restaurant.q()) {
            z = true;
        }
        ObservableBoolean observableBoolean = this.p;
        observableBoolean.f(z);
        boolean z2 = observableBoolean.b;
        IFeatureFlags iFeatureFlags = this.f56599d;
        ObservableField observableField = this.w;
        ObservableInt observableInt = this.s;
        ObservableField observableField2 = this.r;
        ObservableField observableField3 = this.q;
        ObservableField observableField4 = this.f56603h;
        String str = "";
        if (z2) {
            FasterOutletBanner fasterOutletBanner = this.o;
            String text5 = (fasterOutletBanner == null || (subTitle3 = fasterOutletBanner.getSubTitle()) == null) ? null : subTitle3.getText();
            FasterOutletBanner fasterOutletBanner2 = this.o;
            if (fasterOutletBanner2 == null || (title2 = fasterOutletBanner2.getTitle()) == null || (text3 = title2.getText()) == null) {
                text3 = "";
            }
            SpannableString spannableString = new SpannableString(w.m(text5, " ", text3));
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(S3().a(g.green1));
            FasterOutletBanner fasterOutletBanner3 = this.o;
            if (fasterOutletBanner3 == null || (subTitle2 = fasterOutletBanner3.getSubTitle()) == null || (text4 = subTitle2.getText()) == null) {
                text4 = "";
            }
            spannableString.setSpan(foregroundColorSpan, text4.length() + 1, spannableString.length(), 18);
            observableField4.f(spannableString);
            observableField3.f(S3().getString(in.swiggy.android.menupage.k.current_text));
            observableField2.f(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            observableInt.f(S3().n(h.spacing_large));
            observableField.f(TextStyle.HEADER4);
        } else {
            FasterOutletBanner fasterOutletBanner4 = this.o;
            if (fasterOutletBanner4 == null || (title = fasterOutletBanner4.getTitle()) == null || (text = title.getText()) == null) {
                text = "";
            }
            observableField4.f(new SpannableString(text));
            String value2 = iFeatureFlags.getValue("faster_outlet_card_wrap_title");
            if (value2 == null) {
                value2 = "Same Restaurant, Another Outlet";
            }
            observableField3.f(value2);
            observableField2.f(TextColor.COLOR_POSITIVE);
            observableField.f(TextStyle.BODY2_REGULAR);
            observableInt.f(S3().n(in.swiggy.android.commonsui.ui.g.dimen_28dp));
        }
        FasterOutletBanner fasterOutletBanner5 = this.o;
        if (fasterOutletBanner5 != null && (subTitle = fasterOutletBanner5.getSubTitle()) != null && (text2 = subTitle.getText()) != null) {
            str = text2;
        }
        this.f56604i.f(str);
        Restaurant restaurant2 = this.n;
        this.f56605j.f(restaurant2 != null ? restaurant2.b() : null);
        Restaurant restaurant3 = this.n;
        this.f56606k.f((restaurant3 == null || (strO = restaurant3.o()) == null) ? null : o6.o(strO));
        FasterOutletBanner fasterOutletBanner6 = this.o;
        this.f56607l.f(fasterOutletBanner6 != null ? fasterOutletBanner6.getAreaName() : null);
        FasterOutletBanner fasterOutletBanner7 = this.o;
        if (fasterOutletBanner7 != null && (slaString = fasterOutletBanner7.getSlaString()) != null) {
            strO2 = o6.o(slaString);
        }
        this.f56608m.f(strO2);
        if (observableBoolean.b) {
            value = iFeatureFlags.getValue("faster_outlet_serviceable_btn_label");
            if (value == null) {
                value = "Switch to faster outlet now";
            }
        } else {
            value = iFeatureFlags.getValue("faster_outlet_unserviceable_btn_label");
            if (value == null) {
                value = "Switch to this outlet now";
            }
        }
        this.t.f(new in.swiggy.android.dls.button.c(ButtonType.Tertiary, value, null, Integer.valueOf(i.dls_ic_forward_arrow_20dp), true, null, 224));
        Restaurant restaurant4 = this.n;
        if (restaurant4 != null) {
            k().a(k().q("menu", "impression-nudge-change-outlet", restaurant4.mId, "", R3()));
        }
        this.v.z(new androidx.databinding.b(this, 27));
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }
}
