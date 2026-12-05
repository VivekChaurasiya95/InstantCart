package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.l0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
    public final Integer A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final Integer G;
    public final Integer H;
    public final String I;
    public boolean J;
    public final String K;
    public final String L;
    public final String M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f71984a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f71986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f71988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f71989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f71990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f71991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f71992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f71993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f71994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f71995m;
    public final b2 n;
    public final in.swiggy.android.dish.impl.a o;
    public final float p;
    public final t0 q;
    public final MenuItem r;
    public final Restaurant s;
    public final q0 t;
    public boolean u;
    public boolean v;
    public final q0 w;
    public final q0 x;
    public final kotlinx.coroutines.flow.e0 y;
    public final String z;

    public j0(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, boolean z, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.dls.imageloading.a aVar4, IFeatureFlags iFeatureFlags, a aVar5, boolean z2, Map map, int i2, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, b2 b2Var, in.swiggy.android.dish.impl.a aVar6, float f2, t0 t0Var) {
        aVar3.getClass();
        iFeatureFlags.getClass();
        function1.getClass();
        b2Var.getClass();
        this.f71984a = aVar;
        this.b = z;
        this.f71985c = aVar2;
        this.f71986d = analyticsData;
        this.f71987e = aVar3;
        this.f71988f = eVar;
        this.f71989g = aVar4;
        this.f71990h = iFeatureFlags;
        this.f71991i = aVar5;
        this.f71992j = z2;
        this.f71993k = map;
        this.f71994l = function1;
        this.f71995m = uVar;
        this.n = b2Var;
        this.o = aVar6;
        this.p = f2;
        this.q = t0Var;
        this.r = aVar.getMenuItem().getMenuItem();
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.s = restaurant;
        this.t = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.w = kotlinx.coroutines.flow.i.a(Boolean.valueOf(in.swiggy.android.dish.dishviewmodels.h0.u(aVar.getMenuItem().getRestaurant(), eVar.d(aVar), iFeatureFlags)));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(g());
        this.x = q0VarA;
        this.y = kotlinx.coroutines.flow.i.d(q0VarA);
        this.z = analyticsData.getScreenName();
        this.A = analyticsData.getPosition();
        this.B = analyticsData.getClickObjectName();
        this.C = analyticsData.getValue();
        this.D = analyticsData.getContext();
        this.E = analyticsData.getAttributionContext();
        this.F = restaurant.mId;
        this.G = Integer.valueOf(i2);
        this.H = analyticsData.getPosition();
        this.I = "restaurant";
        this.K = analyticsData.getImpressionObjectName();
        this.L = analyticsData.getValue();
        this.M = analyticsData.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.M;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.G;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.E;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.C;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.J;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.L;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.K;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.H;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.y;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        CTA cta;
        String link;
        String link2;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        int i2 = 0;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71984a;
        a aVar2 = this.f71991i;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.f();
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            List comboItems = aVar.getComboItems();
            if (comboItems == null || comboItems.isEmpty() || menuComboEntity == null) {
                this.f71994l.invoke(new n0(this.r, this.s, aVar2.b(false), new i0(this, 4), aVar, this.f71995m));
                return;
            } else {
                this.o.d(menuComboEntity);
                return;
            }
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71988f;
        q0 q0Var = this.t;
        if (zEquals2) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar, q0Var, new i0(this, 2), new i0(this, 3), null, false, this.f71994l, null, 112);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            aVar2.e();
            in.swiggy.android.accounts.fragmentservices.impl.e.l(eVar, aVar, q0Var, new i0(this, i2), null, this.f71994l, 24);
            return;
        }
        if (bVar.equals(l0.f72206a)) {
            in.swiggy.android.tejas.commons.listing.cta.model.CTA redirectionCta = aVar.getRedirectionCta();
            String str = null;
            if (redirectionCta == null || (link = redirectionCta.getLink()) == null) {
                cta = this.s.cta;
                if (cta != null && (link2 = cta.getLink()) != null && !StringsKt.T(link2)) {
                    str = link2;
                }
                if (str == null) {
                    return;
                } else {
                    link = str;
                }
            } else {
                if (StringsKt.T(link)) {
                    link = null;
                }
                if (link == null) {
                    cta = this.s.cta;
                    if (cta != null) {
                        str = link2;
                    }
                    if (str == null) {
                        return;
                    } else {
                        link = str;
                    }
                }
            }
            if (this.b) {
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(this, aVar, this.f71986d);
            }
            b2 b2Var = this.n;
            if (b2Var != null) {
                b2Var.f69854a.a(new n1(link));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0148  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.n0 g() {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        String strD;
        String text;
        boolean z;
        boolean z2;
        LinearGradientWithOrientation bgGradient;
        String strM;
        Restaurant restaurant = this.s;
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        String str = restaurant.mId;
        if (str == null) {
            str = "";
        }
        MenuItem menuItem = this.r;
        String str2 = menuItem.mId;
        if (str2 == null) {
            str2 = "";
        }
        String strM2 = defpackage.w.m(str, "_", str2);
        String str3 = menuItem.mName;
        String str4 = str3 == null ? "" : str3;
        String strF = menuItem.u() ? menuItem.f() : menuItem.h();
        List colors = null;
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
        String str7 = menuItem.rating;
        String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
        String str9 = menuItem.ratingCountV2;
        if (str9 == null) {
            strD = null;
        } else {
            if (StringsKt.T(str9)) {
                str9 = null;
            }
            if (str9 != null) {
                strD = defpackage.w.D("(", str9, ")");
            } else {
                strD = null;
            }
        }
        String str10 = restaurant.mName;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71984a;
        String str11 = (str10 == null || StringsKt.T(str10) || aVar.getHideRestaurantDetails()) ? null : str10;
        String strO = restaurant.o();
        String str12 = (strO == null || StringsKt.T(strO) || aVar.getHideRestaurantDetails()) ? null : strO;
        boolean zH = h();
        boolean z3 = !h();
        AddButtonConfiguration addButtonConfiguration = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration == null || (text = addButtonConfiguration.getText()) == null) {
            text = "ADD";
        } else {
            if (StringsKt.T(text)) {
                text = null;
            }
            if (text == null) {
                text = "ADD";
            }
        }
        String str13 = text;
        String str14 = (!h() || (strM = menuItem.m()) == null || StringsKt.T(strM)) ? null : strM;
        kotlinx.coroutines.flow.e0 e0VarD = kotlinx.coroutines.flow.i.d(this.t);
        if (restaurant.q()) {
            RestaurantSla restaurantSla = restaurant.sla;
            if ((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean zT = restaurant.t();
        AddButtonConfiguration addButtonConfiguration2 = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration2 != null) {
            Integer icon = addButtonConfiguration2.getIcon();
            int i2 = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE.f27073a;
            if (icon != null && icon.intValue() == i2) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar2 = new in.swiggy.android.widget.grid.dish.first.compose.kit.a(str4, this.p, strF, strH, gridDishFirstDietaryType2, str6, str8, strD, (List) null, (GradientDrawable.Orientation) null, (TextColor) null, (TextColor) null, (TextColor) null, false, str11, str12, z, zT, (List) null, (in.swiggy.android.widget.grid.dish.first.compose.kit.s) null, (in.swiggy.android.widget.grid.dish.first.compose.kit.o) null, (in.swiggy.android.widget.grid.dish.first.compose.kit.u) null, false, zH, z3, str13, str14, (p0) e0VarD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (String) null, z2, this.f71993k, 130284584, 3);
        String strJ = menuItem.j();
        String lockedMessage = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        String str15 = lockedMessage == null ? "" : lockedMessage;
        String unlockedMessage = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        String str16 = unlockedMessage == null ? "" : unlockedMessage;
        boolean zBooleanValue = ((Boolean) this.w.getValue()).booleanValue();
        RatingsPresentationConfig ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
        if (ratingsPresentationConfig != null && (bgGradient = ratingsPresentationConfig.getBgGradient()) != null) {
            colors = bgGradient.getColors();
        }
        if (colors == null) {
            colors = EmptyList.f87280a;
        }
        return new in.swiggy.android.widget.grid.dish.first.compose.kit.n0(strM2, this.f71985c, this.f71989g, aVar2, new m0(strJ, str15, str16, zBooleanValue, null, colors, this.f71992j, 261968));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.A;
    }

    public final boolean h() {
        return (this.s.q() && this.r.mIsInStock) ? false : true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        f fVar = new f(this, 4);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71988f;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71984a;
        in.swiggy.android.accounts.fragmentservices.impl.e.I(eVar, aVar, this.t, null, fVar, 4);
        eVar.G(aVar, new i0(this, 1));
        eVar.J(aVar, this.f71990h, new b(this, 2));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.J = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f71987e;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f71991i.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.D;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.F;
    }
}
