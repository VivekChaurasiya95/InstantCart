package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.graphics.drawable.GradientDrawable;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f72001a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f72003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f72004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f72005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f72006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t0 f72007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f72008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f72009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f72010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f72011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f72012m;
    public final Integer n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final Integer t;
    public final Integer u;
    public final String v;
    public boolean w;
    public final String x;
    public final String y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:132:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:155:0x0212  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0125  */
    public p(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Integer num, e2 e2Var, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.accounts.fragmentservices.impl.e eVar, a aVar3, boolean z, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar4, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, t0 t0Var) {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        String strD;
        boolean z2;
        boolean z3;
        boolean z4;
        String strM;
        String strM2;
        String strM3;
        LinearGradientWithOrientation bgGradient;
        GradientDrawable.Orientation gradientDirection;
        LinearGradientWithOrientation bgGradient2;
        aVar2.getClass();
        function1.getClass();
        this.f72001a = aVar;
        this.b = analyticsData;
        this.f72002c = aVar2;
        this.f72003d = eVar;
        this.f72004e = aVar3;
        this.f72005f = function1;
        this.f72006g = uVar;
        this.f72007h = t0Var;
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.f72008i = q0VarA;
        String str = restaurant.mId;
        str = str == null ? "" : str;
        String str2 = menuItem.mId;
        String strM4 = defpackage.w.m(str, "_", str2 == null ? "" : str2);
        String str3 = menuItem.mName;
        String strM5 = str3 != null ? str3 : "";
        if (strM5.length() > 10 && !StringsKt.L(kotlin.text.b0.I(10, strM5), SafeJsonPrimitive.NULL_CHAR)) {
            strM5 = defpackage.w.m(kotlin.text.b0.I(10, strM5), " ", kotlin.text.b0.D(10, strM5));
        }
        String str4 = strM5;
        String strF = menuItem.u() ? menuItem.f() : menuItem.h();
        String strH = menuItem.u() ? menuItem.h() : null;
        String strR = menuItem.r();
        if (strR == null) {
            gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
        } else {
            int iHashCode = strR.hashCode();
            if (iHashCode != -1986526805) {
                if (iHashCode != 68581) {
                    if (iHashCode == 84856 && strR.equals(MenuItem.VEG)) {
                        gridDishFirstDietaryType = GridDishFirstDietaryType.VEG;
                    } else {
                        gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                    }
                } else if (strR.equals(MenuItem.EGG)) {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.EGG;
                } else {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                }
            } else if (strR.equals(MenuItem.NON_VEG)) {
                gridDishFirstDietaryType = GridDishFirstDietaryType.NON_VEG;
            } else {
                gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
            }
        }
        GridDishFirstDietaryType gridDishFirstDietaryType2 = gridDishFirstDietaryType;
        String str5 = menuItem.mImagePath;
        String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
        String str7 = menuItem.imageOverlayText;
        String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
        String str9 = menuItem.rating;
        String str10 = (str9 == null || StringsKt.T(str9)) ? null : str9;
        String str11 = menuItem.ratingCountV2;
        if (str11 == null) {
            strD = null;
        } else {
            str11 = StringsKt.T(str11) ? null : str11;
            if (str11 != null) {
                strD = defpackage.w.D("(", str11, ")");
            } else {
                strD = null;
            }
        }
        String strG = menuItem.u() ? menuItem.g() : menuItem.i();
        RatingsPresentationConfig ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
        List colors = (ratingsPresentationConfig == null || (bgGradient2 = ratingsPresentationConfig.getBgGradient()) == null) ? null : bgGradient2.getColors();
        List list = colors == null ? EmptyList.f87280a : colors;
        RatingsPresentationConfig ratingsPresentationConfig2 = menuItem.ratingsPresentationConfig;
        GradientDrawable.Orientation orientation = (ratingsPresentationConfig2 == null || (bgGradient = ratingsPresentationConfig2.getBgGradient()) == null || (gradientDirection = bgGradient.getGradientDirection()) == null) ? GradientDrawable.Orientation.TOP_BOTTOM : gradientDirection;
        RatingsPresentationConfig ratingsPresentationConfig3 = menuItem.ratingsPresentationConfig;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig3 != null ? ratingsPresentationConfig3.getRatingIconColor() : null, "color_positive");
        RatingsPresentationConfig ratingsPresentationConfig4 = menuItem.ratingsPresentationConfig;
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig4 != null ? ratingsPresentationConfig4.getRatingTextColor() : null, "text_color_high_emphasis");
        RatingsPresentationConfig ratingsPresentationConfig5 = menuItem.ratingsPresentationConfig;
        TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig5 != null ? ratingsPresentationConfig5.getRatingCountTextColor() : null, "text_color_high_emphasis");
        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
        TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        boolean z5 = menuItem.ratingsPresentationConfig != null;
        String str12 = restaurant.mName;
        String str13 = (str12 == null || StringsKt.T(str12) || aVar.getHideRestaurantDetails()) ? null : str12;
        if (restaurant.q()) {
            if (((menuItem.mIsInStock || (strM3 = menuItem.m()) == null || StringsKt.T(strM3)) ? null : strM3) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        if (restaurant.q()) {
            if (((menuItem.mIsInStock || (strM2 = menuItem.m()) == null || StringsKt.T(strM2)) ? null : strM2) != null) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = true;
        }
        boolean z6 = !z3;
        AddButtonConfiguration addButtonConfiguration = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration != null) {
            Integer icon = addButtonConfiguration.getIcon();
            int i2 = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE.f27073a;
            if (icon != null && icon.intValue() == i2) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        this.f72009j = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.grid.dish.first.compose.kit.n(strM4, e2Var, new in.swiggy.android.widget.grid.dish.first.compose.kit.m(str4, strF, strG, strH, gridDishFirstDietaryType2, str6, str8, str10, strD, list, orientation, textColorC, textColorC2, textColorC3, textStyleV2, textStyleV3, z5, str13, z, z2, z6, z4, (menuItem.mIsInStock || (strM = menuItem.m()) == null || StringsKt.T(strM)) ? null : strM, kotlinx.coroutines.flow.i.d(q0VarA), 0))));
        this.f72012m = analyticsData.getScreenName();
        this.n = analyticsData.getPosition();
        this.o = analyticsData.getClickObjectName();
        this.p = analyticsData.getValue();
        this.q = analyticsData.getContext();
        this.r = analyticsData.getAttributionContext();
        this.s = restaurant.mId;
        this.t = num;
        this.u = analyticsData.getPosition();
        this.v = "restaurant";
        this.x = analyticsData.getImpressionObjectName();
        this.y = analyticsData.getValue();
        this.z = analyticsData.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.w;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.x;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.u;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f72009j;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        Function1 function1 = this.f72005f;
        in.swiggy.android.widget.dish.compose.kit.u uVar = this.f72006g;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72001a;
        a aVar2 = this.f72004e;
        if (zEquals) {
            aVar2.f();
            in.swiggy.android.mxn.feature.floatingwidget.view.a.Q(aVar, aVar2.b(true), uVar, function1);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.i("click-item-image");
            aVar2.f();
            in.swiggy.android.mxn.feature.floatingwidget.view.a.Q(aVar, aVar2.b(true), uVar, function1);
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a);
        int i2 = 0;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f72003d;
        q0 q0Var = this.f72008i;
        if (zEquals2) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar, q0Var, new o(this, 2), new o(this, 3), null, ((Number) q0Var.getValue()).intValue() == 0, this.f72005f, null, 16);
        } else if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            aVar2.e();
            in.swiggy.android.accounts.fragmentservices.impl.e.l(eVar, aVar, q0Var, new o(this, i2), null, this.f72005f, 8);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        f fVar = new f(this, 1);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f72003d;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72001a;
        in.swiggy.android.accounts.fragmentservices.impl.e.I(eVar, aVar, this.f72008i, null, fVar, 4);
        eVar.G(aVar, new o(this, 1));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f72012m;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.w = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f72002c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f72004e.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.s;
    }
}
