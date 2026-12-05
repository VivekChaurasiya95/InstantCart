package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.k0;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
    public final String A;
    public final String B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f72014a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f72015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f72017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f72018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f72019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t0 f72020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MenuItem f72021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Restaurant f72022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f72023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f72024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f72025m;
    public boolean n;
    public final String o;
    public final Integer p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final Integer v;
    public final Integer w;
    public final String x;
    public boolean y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:87:0x0143  */
    public r(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Integer num, e2 e2Var, e2 e2Var2, a aVar2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar4, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, t0 t0Var) {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        String text;
        String str;
        String str2;
        aVar3.getClass();
        function1.getClass();
        this.f72014a = aVar;
        this.b = aVar2;
        this.f72015c = analyticsData;
        this.f72016d = aVar3;
        this.f72017e = eVar;
        this.f72018f = function1;
        this.f72019g = uVar;
        this.f72020h = t0Var;
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        this.f72021i = menuItem;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.f72022j = restaurant;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.f72023k = q0VarA;
        String str3 = restaurant.mId;
        str3 = str3 == null ? "" : str3;
        String str4 = menuItem.mId;
        String strM = defpackage.w.m(str3, "_", str4 == null ? "" : str4);
        String str5 = menuItem.mName;
        String str6 = str5 == null ? "" : str5;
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
        String str7 = menuItem.mImagePath;
        String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
        String str9 = menuItem.rating;
        String str10 = (str9 == null || StringsKt.T(str9)) ? null : str9;
        String str11 = menuItem.mDescription;
        String str12 = (str11 == null || StringsKt.T(str11) || Intrinsics.e(menuItem.hideDescription, Boolean.TRUE) || !aVar.getShowMetaInfo()) ? null : str11;
        boolean zG = g();
        boolean z = !g();
        AddButtonConfiguration addButtonConfiguration = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration != null && (text = addButtonConfiguration.getText()) != null) {
            text = StringsKt.T(text) ? null : text;
            text = text == null ? "ADD" : text;
        }
        String str13 = text;
        if (g()) {
            String strM2 = menuItem.m();
            if (strM2 != null) {
                str2 = !StringsKt.T(strM2) ? strM2 : null;
                str2 = str2 == null ? "Unavailable" : str2;
            }
            str = str2;
        } else {
            str = null;
        }
        this.f72024l = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new k0(strM, e2Var, e2Var2, new in.swiggy.android.widget.grid.dish.first.compose.kit.j0(str6, strF, strH, gridDishFirstDietaryType2, str8, str10, str12, zG, z, str13, str, kotlinx.coroutines.flow.i.d(q0VarA), null, null, 16773120))));
        this.o = analyticsData.getScreenName();
        this.p = analyticsData.getPosition();
        this.q = analyticsData.getClickObjectName();
        this.r = analyticsData.getValue();
        this.s = analyticsData.getContext();
        this.t = analyticsData.getAttributionContext();
        this.u = restaurant.mId;
        this.v = num;
        this.w = analyticsData.getPosition();
        this.x = "restaurant";
        this.z = analyticsData.getImpressionObjectName();
        this.A = analyticsData.getValue();
        this.B = analyticsData.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.A;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.x;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.w;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f72024l;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        int i2 = 0;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72014a;
        a aVar2 = this.b;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.f();
            in.swiggy.android.mxn.feature.floatingwidget.view.a.Q(aVar, aVar2.b(false), this.f72019g, this.f72018f);
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f72017e;
        q0 q0Var = this.f72023k;
        if (zEquals2) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar, q0Var, new q(this, 2), new q(this, 3), null, false, this.f72018f, null, 112);
        } else if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            aVar2.e();
            in.swiggy.android.accounts.fragmentservices.impl.e.l(eVar, aVar, q0Var, new q(this, i2), null, this.f72018f, 8);
        }
    }

    public final boolean g() {
        return (this.f72022j.q() && this.f72021i.mIsInStock) ? false : true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        f fVar = new f(this, 2);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f72017e;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f72014a;
        in.swiggy.android.accounts.fragmentservices.impl.e.I(eVar, aVar, this.f72023k, null, fVar, 4);
        eVar.G(aVar, new q(this, 1));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.y = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f72016d;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.b.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.s;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.u;
    }
}
