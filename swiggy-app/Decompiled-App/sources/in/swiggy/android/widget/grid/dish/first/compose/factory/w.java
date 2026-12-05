package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.dish.compose.kit.r0;
import in.swiggy.android.widget.dish.compose.kit.s0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
    public final String A;
    public final String B;
    public final Integer C;
    public final Integer D;
    public final String E;
    public boolean F;
    public final String G;
    public final String H;
    public final String I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f72041a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f72044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f72046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f72047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f72048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f72049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t0 f72050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IFeatureFlags f72051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f72052m;
    public final MenuItem n;
    public final Restaurant o;
    public final q0 p;
    public final q0 q;
    public final q0 r;
    public final kotlinx.coroutines.flow.e0 s;
    public boolean t;
    public boolean u;
    public final String v;
    public final Integer w;
    public final String x;
    public final String y;
    public final String z;

    public w(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Integer num, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3, in.swiggy.android.dls.imageloading.a aVar4, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar5, in.swiggy.android.accounts.fragmentservices.impl.e eVar, a aVar6, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar7, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, t0 t0Var, IFeatureFlags iFeatureFlags, boolean z) {
        aVar5.getClass();
        function1.getClass();
        this.f72041a = aVar;
        this.b = aVar2;
        this.f72042c = aVar3;
        this.f72043d = aVar4;
        this.f72044e = analyticsData;
        this.f72045f = aVar5;
        this.f72046g = eVar;
        this.f72047h = aVar6;
        this.f72048i = function1;
        this.f72049j = uVar;
        this.f72050k = t0Var;
        this.f72051l = iFeatureFlags;
        this.f72052m = z;
        this.n = aVar.getMenuItem().getMenuItem();
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.o = restaurant;
        this.p = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.q = kotlinx.coroutines.flow.i.a(Boolean.valueOf(iFeatureFlags != null ? in.swiggy.android.dish.dishviewmodels.h0.u(aVar.getMenuItem().getRestaurant(), eVar.d(aVar), iFeatureFlags) : false));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(g());
        this.r = q0VarA;
        this.s = kotlinx.coroutines.flow.i.d(q0VarA);
        this.v = analyticsData.getScreenName();
        this.w = analyticsData.getPosition();
        this.x = analyticsData.getClickObjectName();
        this.y = analyticsData.getValue();
        this.z = analyticsData.getContext();
        this.A = analyticsData.getAttributionContext();
        this.B = restaurant.mId;
        this.C = num;
        this.D = analyticsData.getPosition();
        this.E = "restaurant";
        this.G = analyticsData.getImpressionObjectName();
        this.H = analyticsData.getValue();
        this.I = analyticsData.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.C;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.A;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.x;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.F;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.H;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.G;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.E;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.D;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.s;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        boolean z = false;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72041a;
        Function1 function1 = this.f72048i;
        a aVar2 = this.f72047h;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.f();
            in.swiggy.android.mxn.feature.floatingwidget.view.a.Q(aVar, aVar2.b(false), this.f72049j, function1);
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f72046g;
        q0 q0Var = this.p;
        if (zEquals2) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar, q0Var, new v(this, 2), new v(this, 3), null, false, this.f72048i, null, 112);
            return;
        }
        int i2 = 1;
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            aVar2.e();
            in.swiggy.android.accounts.fragmentservices.impl.e.l(eVar, aVar, q0Var, new v(this, i2), null, this.f72048i, 8);
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.k) {
            in.swiggy.android.widget.grid.dish.first.compose.kit.k kVar = (in.swiggy.android.widget.grid.dish.first.compose.kit.k) bVar;
            if (this.f72051l == null) {
                return;
            }
            Restaurant restaurant = this.o;
            Double dF = restaurant.f();
            String strValueOf = dF != null ? String.valueOf((int) dF.doubleValue()) : null;
            String str = strValueOf == null ? "" : strValueOf;
            boolean zBooleanValue = ((Boolean) this.q.getValue()).booleanValue();
            MenuItem menuItem = this.n;
            if (!zBooleanValue && restaurant.q() && menuItem.mIsInStock && !StringsKt.T(str)) {
                z = true;
            }
            String str2 = restaurant.mId;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = menuItem.mId;
            if (str3 == null) {
                str3 = "";
            }
            String strM = defpackage.w.m(str2, "_", str3);
            String str4 = menuItem.mId;
            String str5 = str4 == null ? "" : str4;
            in.swiggy.android.widget.compose.kit.c cVar = z ? kVar.f72200a : null;
            AnalyticsData analyticsData = this.f72044e;
            String screenName = analyticsData.getScreenName();
            String value = analyticsData.getValue();
            if (value == null) {
                value = "-";
            }
            function1.invoke(new r0(new s0(strM, str5, cVar, str, this.f72052m, screenName, value)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x013f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0146  */
    /* JADX WARN: Code duplicated, block: B:116:0x014d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:120:0x015c  */
    /* JADX WARN: Code duplicated, block: B:121:0x015f  */
    /* JADX WARN: Code duplicated, block: B:123:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170  */
    /* JADX WARN: Code duplicated, block: B:126:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x0176  */
    /* JADX WARN: Code duplicated, block: B:129:0x017a  */
    /* JADX WARN: Code duplicated, block: B:130:0x017f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0182  */
    /* JADX WARN: Code duplicated, block: B:133:0x0185  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.q g() {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        String imageId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        AddButtonConfiguration addButtonConfiguration;
        String text;
        String str7;
        RestaurantItemNudge restaurantItemNudgeM;
        m0 m0Var;
        String lockedMessage;
        String str8;
        String unlockedMessage;
        String str9;
        String strM;
        String str10;
        Restaurant restaurant = this.o;
        String str11 = restaurant.mId;
        if (str11 == null) {
            str11 = "";
        }
        MenuItem menuItem = this.n;
        String str12 = menuItem.mId;
        if (str12 == null) {
            str12 = "";
        }
        String strM2 = defpackage.w.m(str11, "_", str12);
        String str13 = menuItem.mName;
        String str14 = str13 == null ? "" : str13;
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
        int i2 = menuItem.itemLevelDiscount;
        if (i2 == 1) {
            imageId = "Menu_Top_Picks/dls_ck_b1g1.png";
        } else if (i2 != 3) {
            List list = menuItem.itemOverlayTags;
            if (list == null) {
                list = EmptyList.f87280a;
            }
            DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
            if (dishImageBadge != null) {
                imageId = dishImageBadge.getImageId();
            } else {
                RibbonData ribbonData = menuItem.ribbonData;
                boolean z = false;
                if (ribbonData != null && (str10 = ribbonData.mText) != null && str10.equalsIgnoreCase("bestseller")) {
                    z = true;
                }
                Boolean bool = menuItem.isBestSeller;
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.e(bool, bool2) && !z) {
                    imageId = menuItem.boltImageId;
                    if (!Intrinsics.e(menuItem.isBolt, bool2)) {
                        str = null;
                    }
                    str2 = menuItem.mImagePath;
                    if (str2 != null || StringsKt.T(str2)) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    str4 = menuItem.rating;
                    if (str4 != null || StringsKt.T(str4)) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    str6 = menuItem.mDescription;
                    in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72041a;
                    if (str6 != null || StringsKt.T(str6) || Intrinsics.e(menuItem.hideDescription, Boolean.TRUE) || !aVar.getShowMetaInfo()) {
                        str6 = null;
                    }
                    boolean zH = h();
                    boolean z2 = !h();
                    addButtonConfiguration = aVar.getMenuItem().getAddButtonConfiguration();
                    if (addButtonConfiguration != null || (text = addButtonConfiguration.getText()) == null) {
                        text = "ADD";
                    } else {
                        if (StringsKt.T(text)) {
                            text = null;
                        }
                        if (text == null) {
                            text = "ADD";
                        }
                    }
                    String str15 = text;
                    if (h()) {
                        strM = menuItem.m();
                        if (strM == null) {
                            strM = "Unavailable";
                        } else {
                            if (StringsKt.T(strM)) {
                                strM = null;
                            }
                            if (strM == null) {
                                strM = "Unavailable";
                            }
                        }
                        str7 = strM;
                    } else {
                        str7 = null;
                    }
                    kotlinx.coroutines.flow.e0 e0VarD = kotlinx.coroutines.flow.i.d(this.p);
                    if (this.f72051l == null) {
                        m0Var = null;
                    } else {
                        restaurantItemNudgeM = restaurant.m();
                        String strJ = menuItem.j();
                        if (restaurantItemNudgeM != null) {
                            lockedMessage = restaurantItemNudgeM.getLockedMessage();
                        } else {
                            lockedMessage = null;
                        }
                        if (lockedMessage == null) {
                            str8 = "";
                        } else {
                            str8 = lockedMessage;
                        }
                        if (restaurantItemNudgeM != null) {
                            unlockedMessage = restaurantItemNudgeM.getUnlockedMessage();
                        } else {
                            unlockedMessage = null;
                        }
                        if (unlockedMessage == null) {
                            str9 = "";
                        } else {
                            str9 = unlockedMessage;
                        }
                        m0Var = new m0(strJ, str8, str9, ((Boolean) this.q.getValue()).booleanValue(), null, null, this.f72052m, 261936);
                    }
                    return new in.swiggy.android.widget.grid.dish.first.compose.kit.q(strM2, this.b, this.f72042c, this.f72043d, new in.swiggy.android.widget.grid.dish.first.compose.kit.j0(str14, strF, strH, gridDishFirstDietaryType2, str3, str5, str6, zH, z2, str15, str7, e0VarD, str, m0Var, 16703488));
                }
                imageId = "Menu_Top_Picks/dls_ck_bestseller.png";
            }
        } else {
            imageId = "Menu_Top_Picks/dls_ck_b2g1.png";
        }
        str = imageId;
        str2 = menuItem.mImagePath;
        if (str2 != null) {
            str3 = null;
        } else {
            str3 = null;
        }
        str4 = menuItem.rating;
        if (str4 != null) {
            str5 = null;
        } else {
            str5 = null;
        }
        str6 = menuItem.mDescription;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = this.f72041a;
        if (str6 != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        boolean zH2 = h();
        boolean z3 = !h();
        addButtonConfiguration = aVar2.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration != null) {
            text = "ADD";
        } else {
            text = "ADD";
        }
        String str16 = text;
        if (h()) {
            strM = menuItem.m();
            if (strM == null) {
                strM = "Unavailable";
            } else {
                if (StringsKt.T(strM)) {
                    strM = null;
                }
                if (strM == null) {
                    strM = "Unavailable";
                }
            }
            str7 = strM;
        } else {
            str7 = null;
        }
        kotlinx.coroutines.flow.e0 e0VarD2 = kotlinx.coroutines.flow.i.d(this.p);
        if (this.f72051l == null) {
            m0Var = null;
        } else {
            restaurantItemNudgeM = restaurant.m();
            String strJ2 = menuItem.j();
            if (restaurantItemNudgeM != null) {
                lockedMessage = restaurantItemNudgeM.getLockedMessage();
            } else {
                lockedMessage = null;
            }
            if (lockedMessage == null) {
                str8 = "";
            } else {
                str8 = lockedMessage;
            }
            if (restaurantItemNudgeM != null) {
                unlockedMessage = restaurantItemNudgeM.getUnlockedMessage();
            } else {
                unlockedMessage = null;
            }
            if (unlockedMessage == null) {
                str9 = "";
            } else {
                str9 = unlockedMessage;
            }
            m0Var = new m0(strJ2, str8, str9, ((Boolean) this.q.getValue()).booleanValue(), null, null, this.f72052m, 261936);
        }
        return new in.swiggy.android.widget.grid.dish.first.compose.kit.q(strM2, this.b, this.f72042c, this.f72043d, new in.swiggy.android.widget.grid.dish.first.compose.kit.j0(str14, strF, strH, gridDishFirstDietaryType2, str3, str5, str6, zH2, z3, str16, str7, e0VarD2, str, m0Var, 16703488));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.w;
    }

    public final boolean h() {
        return (this.o.q() && this.n.mIsInStock) ? false : true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        f fVar = new f(this, 3);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f72046g;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72041a;
        in.swiggy.android.accounts.fragmentservices.impl.e.I(eVar, aVar, this.p, null, fVar, 4);
        eVar.G(aVar, new v(this, 0));
        IFeatureFlags iFeatureFlags = this.f72051l;
        if (iFeatureFlags != null) {
            eVar.J(aVar, iFeatureFlags, new b(this, 1));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.F = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f72045f;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f72047h.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.B;
    }
}
