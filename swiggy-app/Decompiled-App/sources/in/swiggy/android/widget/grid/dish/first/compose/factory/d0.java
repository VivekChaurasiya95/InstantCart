package in.swiggy.android.widget.grid.dish.first.compose.factory;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
    public final Integer A;
    public final Integer B;
    public final String C;
    public boolean D;
    public final String E;
    public final String F;
    public final String G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f71933a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f71934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f71936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f71937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ICartService f71938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b2 f71939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.a f71940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f71941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f71942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f71943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71944m;
    public final String n;
    public final MenuItem o;
    public final Restaurant p;
    public final q0 q;
    public final q0 r;
    public final kotlinx.coroutines.flow.e0 s;
    public final String t;
    public final Integer u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x0181  */
    public d0(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Integer num, boolean z, WidgetType widgetType, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, float f2, Float f3, boolean z2, in.swiggy.android.dls.imageloading.a aVar3, boolean z3, boolean z4, boolean z5, boolean z6, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar4, a aVar5, in.swiggy.android.accounts.fragmentservices.impl.e eVar, ICartService iCartService, b2 b2Var, in.swiggy.android.dish.impl.a aVar6, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, String str, String str2, String str3) {
        in.swiggy.android.widget.grid.dish.first.compose.kit.p pVar;
        String strM;
        Float fG;
        float fFloatValue;
        DishImageBadge dishImageBadge;
        String imageId;
        widgetType.getClass();
        aVar4.getClass();
        b2Var.getClass();
        function1.getClass();
        str.getClass();
        str2.getClass();
        this.f71933a = aVar;
        this.b = z;
        this.f71934c = analyticsData;
        this.f71935d = aVar4;
        this.f71936e = aVar5;
        this.f71937f = eVar;
        this.f71938g = iCartService;
        this.f71939h = b2Var;
        this.f71940i = aVar6;
        this.f71941j = function1;
        this.f71942k = uVar;
        this.f71943l = str;
        this.f71944m = str2;
        this.n = str3;
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        this.o = menuItem;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.p = restaurant;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.q = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(g());
        this.r = q0VarA2;
        String str4 = restaurant.mId;
        String strD = "";
        str4 = str4 == null ? "" : str4;
        String str5 = menuItem.mId;
        String strP = androidx.camera.camera2.internal.l.p(str4, "_", str5 == null ? "" : str5, "_toing");
        String str6 = menuItem.mName;
        String str7 = str6 == null ? "" : str6;
        String strR = menuItem.r();
        GridDishFirstDietaryType gridDishFirstDietaryType = Intrinsics.e(strR, MenuItem.VEG) ? GridDishFirstDietaryType.VEG : Intrinsics.e(strR, MenuItem.NOT_APPLICABLE) ? GridDishFirstDietaryType.NONE : GridDishFirstDietaryType.NON_VEG;
        String str8 = menuItem.mImagePath;
        String str9 = (str8 == null || StringsKt.T(str8)) ? null : str8;
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        String str10 = (list == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list)) == null || (imageId = dishImageBadge.getImageId()) == null || StringsKt.T(imageId)) ? null : imageId;
        List<DishImageBadge> list2 = menuItem.imageBadges;
        if (list2 == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list2)) == null) {
            pVar = null;
        } else {
            DishImageBadge dishImageBadge2 = StringsKt.T(dishImageBadge2.getImageId()) ? null : dishImageBadge2;
            if (dishImageBadge2 != null) {
                String imageId2 = dishImageBadge2.getImageId();
                float width = dishImageBadge2.getSize().getWidth();
                Float fValueOf = width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(width);
                float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 0.3f;
                float height = dishImageBadge2.getSize().getHeight();
                Float fValueOf2 = height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(height);
                float fFloatValue3 = fValueOf2 != null ? fValueOf2.floatValue() : 1.0f;
                Padding padding = dishImageBadge2.getPadding();
                float fFloatValue4 = 8.0f;
                if (padding != null) {
                    float top = padding.getTop();
                    Float fValueOf3 = top <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(top);
                    if (fValueOf3 != null) {
                        fFloatValue = fValueOf3.floatValue();
                    } else {
                        fFloatValue = 8.0f;
                    }
                } else {
                    fFloatValue = 8.0f;
                }
                Padding padding2 = dishImageBadge2.getPadding();
                if (padding2 != null) {
                    float right = padding2.getRight();
                    Float fValueOf4 = right <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(right);
                    if (fValueOf4 != null) {
                        fFloatValue4 = fValueOf4.floatValue();
                    }
                }
                pVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.p(imageId2, fFloatValue2, fFloatValue3, fFloatValue, fFloatValue4);
            } else {
                pVar = null;
            }
        }
        String str11 = menuItem.rating;
        Float f4 = (str11 == null || (fG = kotlin.text.w.g(str11)) == null || fG.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? null : fG;
        String str12 = menuItem.ratingCountV2;
        if (str12 != null && !StringsKt.T(str12)) {
            strD = defpackage.w.D("(", str12, ")");
        }
        String str13 = !StringsKt.T(strD) ? strD : null;
        String str14 = restaurant.mName;
        String str15 = (str14 == null || StringsKt.T(str14) || aVar.getHideRestaurantDetails()) ? null : str14;
        String strO = restaurant.o();
        String str16 = (strO == null || StringsKt.T(strO) || aVar.getHideRestaurantDetails()) ? null : strO;
        boolean z7 = widgetType == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD;
        String strH = menuItem.u() ? menuItem.h() : null;
        this.s = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.grid.dish.first.compose.kit.d0(strP, aVar2, aVar3, new in.swiggy.android.widget.grid.dish.first.compose.kit.c0(str7, gridDishFirstDietaryType, str9, str10, pVar, f2, f3, z2, f4, str13, str15, str16, z3, z7, z4, z5, z6, !(strH == null || StringsKt.T(strH)), h(), (!h() || (strM = menuItem.m()) == null || StringsKt.T(strM)) ? null : strM, kotlinx.coroutines.flow.i.d(q0VarA), kotlinx.coroutines.flow.i.d(q0VarA2)))));
        this.t = analyticsData.getScreenName();
        this.u = analyticsData.getPosition();
        this.v = analyticsData.getClickObjectName();
        this.w = analyticsData.getValue();
        this.x = analyticsData.getContext();
        this.y = analyticsData.getAttributionContext();
        this.z = restaurant.mId;
        this.A = num;
        this.B = analyticsData.getPosition();
        this.C = "restaurant";
        this.E = analyticsData.getImpressionObjectName();
        this.F = analyticsData.getValue();
        this.G = analyticsData.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.G;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.A;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.w;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.D;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.F;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.E;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.C;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.B;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.s;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String link;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71933a;
        a aVar2 = this.f71936e;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.f();
            List comboItems = aVar.getComboItems();
            if (comboItems == null || comboItems.isEmpty()) {
                this.f71941j.invoke(new n0(this.o, this.p, aVar2.b(false), (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, this.f71942k, 24));
                return;
            }
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            if (menuComboEntity != null) {
                this.f71940i.d(menuComboEntity);
                return;
            }
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.j.f72187a);
        b2 b2Var = this.f71939h;
        if (zEquals2) {
            aVar2.j();
            if (this.b) {
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.z(this, aVar, this.f71934c, this.f71943l, this.f71944m);
            }
            CTA redirectionCta = aVar.getRedirectionCta();
            if (redirectionCta == null || (link = redirectionCta.getLink()) == null) {
                return;
            }
            if (StringsKt.T(link)) {
                link = null;
            }
            if (link != null) {
                b2Var.f69854a.a(new n1(link));
                return;
            }
            return;
        }
        boolean zEquals3 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a);
        String str = this.n;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71937f;
        q0 q0Var = this.q;
        if (zEquals3) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar, q0Var, new y(((Number) q0Var.getValue()).intValue() > 0, this), new b0(this, 0), str, false, this.f71941j, null, 736);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.e.f72154a)) {
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.u(b2Var);
        } else if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            aVar2.e();
            in.swiggy.android.accounts.fragmentservices.impl.e.l(eVar, aVar, q0Var, null, str, this.f71941j, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.b0 g() {
        c0 c0Var;
        String strF;
        String variantGroupId;
        MenuItemInCart menuItemInCartV;
        Map<String, Variation> map;
        Variation variation;
        Object next;
        MenuItem menuItem = this.o;
        ServeSize serveSize = menuItem.serveSize;
        String strH = "";
        if (serveSize == null || (variantGroupId = serveSize.getVariantGroupId()) == null) {
            c0Var = null;
        } else {
            if (StringsKt.T(variantGroupId)) {
                variantGroupId = null;
            }
            if (variantGroupId == null || (menuItemInCartV = this.f71938g.getCart().v(menuItem)) == null || (map = menuItemInCartV.mVariants) == null || (variation = map.get(variantGroupId)) == null) {
                c0Var = null;
            } else {
                List<CombinationalPricingModel> list = menuItem.mVariantsV2.mPricingList;
                list.getClass();
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    List<VariationIdentifier> list2 = ((CombinationalPricingModel) next).mVariationList;
                    list2.getClass();
                    List<VariationIdentifier> list3 = list2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            String strB = ((VariationIdentifier) it2.next()).b();
                            String str = variation.mId;
                            if (str == null) {
                                str = "";
                            }
                            if (strB.equals(variantGroupId + "&" + str)) {
                                break loop0;
                            }
                        }
                    }
                }
                c0Var = new c0((CombinationalPricingModel) next);
            }
        }
        if (c0Var != null) {
            CombinationalPricingModel combinationalPricingModel = c0Var.f71927a;
            if (combinationalPricingModel == null) {
                strF = "";
            } else {
                double d2 = combinationalPricingModel.mFinalPrice;
                if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d2 = combinationalPricingModel.mPrice;
                }
                if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strF = in.swiggy.android.dish.dishviewmodels.s.y(d2 / 100.0d);
                } else {
                    strF = "";
                }
            }
        } else {
            strF = menuItem.u() ? menuItem.f() : menuItem.h();
        }
        String str2 = strF;
        if (c0Var != null) {
            CombinationalPricingModel combinationalPricingModel2 = c0Var.f71927a;
            if (combinationalPricingModel2 != null && combinationalPricingModel2.mFinalPrice > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d3 = combinationalPricingModel2.mPrice;
                if (d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strH = in.swiggy.android.dish.dishviewmodels.s.y(d3 / 100.0d);
                }
            }
        } else {
            strH = menuItem.u() ? menuItem.h() : null;
        }
        String str3 = strH;
        boolean z = menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH;
        String str4 = menuItem.offerHeader;
        String str5 = (str4 == null || StringsKt.T(str4)) ? null : str4;
        String str6 = menuItem.offerSubHeader;
        return new in.swiggy.android.widget.grid.dish.first.compose.kit.b0(str2, str3, str5, z, (str6 == null || StringsKt.T(str6)) ? null : str6);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.u;
    }

    public final boolean h() {
        String strM;
        if (!this.p.q()) {
            return true;
        }
        MenuItem menuItem = this.o;
        return (menuItem.mIsInStock || (strM = menuItem.m()) == null || strM.length() == 0) ? false : true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        in.swiggy.android.accounts.fragmentservices.impl.e.I(this.f71937f, this.f71933a, this.q, new b0(this, 1), null, 8);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.D = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f71935d;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f71936e.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.x;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.z;
    }
}
