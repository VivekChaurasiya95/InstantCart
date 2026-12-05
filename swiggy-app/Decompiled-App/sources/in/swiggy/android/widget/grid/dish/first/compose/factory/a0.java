package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.graphics.drawable.GradientDrawable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstGradientOrientation;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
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
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f71912a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f71914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f71916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f71917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b2 f71918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.a f71919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f71920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f71921k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f71922l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71923m;
    public final String n;
    public final int o;
    public final MenuItem p;
    public final Restaurant q;
    public final q0 r;
    public final n s;
    public final q0 t;
    public final kotlinx.coroutines.flow.e0 u;
    public final String v;
    public final Integer w;
    public final String x;
    public final String y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:77:0x018f  */
    public a0(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, boolean z, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, float f2, Float f3, in.swiggy.android.dls.imageloading.a aVar3, int i2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar4, a aVar5, in.swiggy.android.accounts.fragmentservices.impl.e eVar, b2 b2Var, in.swiggy.android.dish.impl.a aVar6, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, String str, String str2, String str3, boolean z2, int i3, Map map, t0 t0Var) {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        in.swiggy.android.widget.grid.dish.first.compose.kit.p pVar;
        GridDishFirstGradientOrientation gridDishFirstGradientOrientation;
        in.swiggy.android.widget.grid.dish.first.compose.kit.y yVar;
        LinearGradientWithOrientation bgGradient;
        LinearGradientWithOrientation bgGradient2;
        in.swiggy.android.widget.grid.dish.first.compose.kit.w wVar;
        boolean z3;
        LabelFont textFontName;
        String strM;
        Float fG;
        float fFloatValue;
        DishImageBadge dishImageBadge;
        String imageId;
        aVar4.getClass();
        b2Var.getClass();
        function1.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        this.f71912a = aVar;
        this.b = z;
        this.f71913c = i2;
        this.f71914d = analyticsData;
        this.f71915e = aVar4;
        this.f71916f = aVar5;
        this.f71917g = eVar;
        this.f71918h = b2Var;
        this.f71919i = aVar6;
        this.f71920j = function1;
        this.f71921k = uVar;
        this.f71922l = str;
        this.f71923m = str2;
        this.n = str3;
        this.o = i3;
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        this.p = menuItem;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.q = restaurant;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.r = q0VarA;
        this.s = new n(t0Var);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(g());
        this.t = q0VarA2;
        String str4 = restaurant.mId;
        str4 = str4 == null ? "" : str4;
        String str5 = menuItem.mId;
        String strP = androidx.camera.camera2.internal.l.p(str4, "_", str5 == null ? "" : str5, "_toing_bold_v2");
        String str6 = menuItem.mName;
        String str7 = str6 == null ? "" : str6;
        String strR = menuItem.r();
        if (Intrinsics.e(strR, MenuItem.VEG)) {
            gridDishFirstDietaryType = GridDishFirstDietaryType.VEG;
        } else {
            gridDishFirstDietaryType = Intrinsics.e(strR, MenuItem.NOT_APPLICABLE) ? GridDishFirstDietaryType.NONE : GridDishFirstDietaryType.NON_VEG;
        }
        GridDishFirstDietaryType gridDishFirstDietaryType2 = gridDishFirstDietaryType;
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
        if (((str11 == null || (fG = kotlin.text.w.g(str11)) == null) ? 0.0f : fG.floatValue()) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            q0VarA = q0VarA;
            q0VarA2 = q0VarA2;
            yVar = null;
        } else {
            RatingsPresentationConfig ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
            String str12 = menuItem.rating;
            str12 = str12 == null ? "" : str12;
            String str13 = menuItem.ratingCountV2;
            String strD = (str13 == null || StringsKt.T(str13)) ? "" : defpackage.w.D("(", str13, ")");
            strD = StringsKt.T(strD) ? null : strD;
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig != null ? ratingsPresentationConfig.getRatingIconColor() : null, "color_positive");
            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig != null ? ratingsPresentationConfig.getRatingTextColor() : null, "text_color_high_emphasis");
            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig != null ? ratingsPresentationConfig.getRatingCountTextColor() : null, "text_color_high_emphasis");
            List colors = (ratingsPresentationConfig == null || (bgGradient2 = ratingsPresentationConfig.getBgGradient()) == null) ? null : bgGradient2.getColors();
            colors = colors == null ? EmptyList.f87280a : colors;
            GradientDrawable.Orientation gradientDirection = (ratingsPresentationConfig == null || (bgGradient = ratingsPresentationConfig.getBgGradient()) == null) ? null : bgGradient.getGradientDirection();
            int i4 = gradientDirection == null ? -1 : z.f72056a[gradientDirection.ordinal()];
            if (i4 == 1) {
                gridDishFirstGradientOrientation = GridDishFirstGradientOrientation.RIGHT_LEFT;
            } else if (i4 != 2) {
                gridDishFirstGradientOrientation = i4 != 3 ? GridDishFirstGradientOrientation.LEFT_RIGHT : GridDishFirstGradientOrientation.BOTTOM_TOP;
            } else {
                gridDishFirstGradientOrientation = GridDishFirstGradientOrientation.TOP_BOTTOM;
            }
            yVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.y(str12, strD, textColorC, textColorC2, textColorC3, colors, gridDishFirstGradientOrientation);
        }
        String str14 = restaurant.mName;
        String str15 = (str14 == null || StringsKt.T(str14) || aVar.getHideRestaurantDetails()) ? null : str14;
        boolean zH = h();
        String str16 = (!h() || (strM = menuItem.m()) == null || StringsKt.T(strM)) ? null : strM;
        kotlinx.coroutines.flow.e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.e0 e0VarD2 = kotlinx.coroutines.flow.i.d(q0VarA2);
        PriceComparisonComms priceComparisonComms = menuItem.priceComparisonComms;
        if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
            wVar = null;
        } else {
            ArrayList data = priceComparisonComms.getData();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(data, 10));
            Iterator it = data.iterator();
            while (it.hasNext()) {
                PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) it.next();
                PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                String assetId = priceComparisonCommsItem.getAssetId();
                assetId = assetId == null ? "" : assetId;
                String assetType = priceComparisonCommsItem.getAssetType();
                PriceComparisonComms priceComparisonComms2 = priceComparisonComms;
                Iterator it2 = it;
                boolean zK = StringsKt.K(assetType == null ? "" : assetType, "LOTTIE", true);
                PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                String text = textbox2 != null ? textbox2.getText() : null;
                text = text == null ? "" : text;
                String textColor = headerStyling != null ? headerStyling.getTextColor() : null;
                TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(textColor == null ? "" : textColor, "text_color_high_emphasis");
                if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null) {
                    z3 = zK;
                } else {
                    z3 = zK;
                    DlsFontV2 dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular);
                    if (dlsFontV2B0 == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    }
                    arrayList.add(new in.swiggy.android.widget.grid.dish.first.compose.kit.v(assetId, z3, text, textColorC4, textStyleV2L0));
                    it = it2;
                    priceComparisonComms = priceComparisonComms2;
                }
                TextStyleV2 textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                arrayList.add(new in.swiggy.android.widget.grid.dish.first.compose.kit.v(assetId, z3, text, textColorC4, textStyleV2L0));
                it = it2;
                priceComparisonComms = priceComparisonComms2;
            }
            boolean z4 = priceComparisonComms.getIsAnimationEnabled() && arrayList.size() >= 2;
            int i5 = this.f71913c;
            wVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.w(arrayList, z4, i5 >= 0 ? i5 : 0);
        }
        this.u = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.grid.dish.first.compose.kit.a0(strP, aVar2, aVar3, new in.swiggy.android.widget.grid.dish.first.compose.kit.z(str7, gridDishFirstDietaryType2, z2, str9, str10, pVar, f2, f3, yVar, str15, zH, str16, e0VarD, e0VarD2, wVar))));
        this.v = this.f71914d.getScreenName();
        this.w = this.f71914d.getPosition();
        this.x = this.f71914d.getClickObjectName();
        this.y = this.f71914d.getValue();
        this.z = this.f71914d.getContext();
        this.A = this.f71914d.getAttributionContext();
        this.B = this.q.mId;
        this.C = Integer.valueOf(this.o);
        this.D = this.f71914d.getPosition();
        this.E = "restaurant";
        this.G = this.f71914d.getImpressionObjectName();
        this.H = this.f71914d.getValue();
        this.I = this.f71914d.getContext();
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
        return this.u;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String link;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        a aVar = this.f71916f;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = this.f71912a;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar.f();
            List comboItems = aVar2.getComboItems();
            if (comboItems == null || comboItems.isEmpty()) {
                this.f71920j.invoke(new n0(this.p, this.q, aVar.b(false), (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, this.f71921k, 24));
                return;
            }
            MenuComboEntity menuComboEntity = aVar2.getMenuComboEntity();
            if (menuComboEntity != null) {
                this.f71919i.d(menuComboEntity);
                return;
            }
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.j.f72187a);
        b2 b2Var = this.f71918h;
        if (zEquals2) {
            aVar.j();
            if (this.b) {
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.z(this, aVar2, this.f71914d, this.f71922l, this.f71923m);
            }
            CTA redirectionCta = aVar2.getRedirectionCta();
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
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71917g;
        q0 q0Var = this.r;
        if (zEquals3 || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.h.f72167a)) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar2, q0Var, new y(this, ((Number) q0Var.getValue()).intValue() > 0), new x(this, 2), str, false, this.f71920j, null, 608);
        } else if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.e.f72154a)) {
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.u(b2Var);
        } else if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            eVar.j(aVar2, q0Var, new x(this, 0), str, false, this.f71920j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0111  */
    /* JADX WARN: Code duplicated, block: B:81:0x0114  */
    /* JADX WARN: Code duplicated, block: B:87:0x0122  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.x g() {
        CombinationalPricingModel combinationalPricingModel;
        String strH;
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        String variantGroupId;
        MenuItemInCart menuItemInCartV;
        Map<String, Variation> map;
        Variation variation;
        String str6;
        Object next;
        MenuItem menuItem = this.p;
        ServeSize serveSize = menuItem.serveSize;
        if (serveSize == null || (variantGroupId = serveSize.getVariantGroupId()) == null) {
            combinationalPricingModel = null;
        } else {
            if (StringsKt.T(variantGroupId)) {
                variantGroupId = null;
            }
            if (variantGroupId == null || (menuItemInCartV = this.f71917g.d(this.f71912a).getCart().v(menuItem)) == null || (map = menuItemInCartV.mVariants) == null || (variation = map.get(variantGroupId)) == null || (str6 = variation.mId) == null) {
                combinationalPricingModel = null;
            } else {
                if (StringsKt.T(str6)) {
                    str6 = null;
                }
                if (str6 != null) {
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
                                if (((VariationIdentifier) it2.next()).b().equals(variantGroupId + "&" + str6)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    combinationalPricingModel = (CombinationalPricingModel) next;
                } else {
                    combinationalPricingModel = null;
                }
            }
        }
        String strH2 = "";
        if (combinationalPricingModel != null) {
            double d2 = combinationalPricingModel.mFinalPrice;
            if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                d2 = combinationalPricingModel.mPrice;
            }
            strH = d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? in.swiggy.android.dish.dishviewmodels.s.y(d2 / 100.0d) : "";
            if (StringsKt.T(strH)) {
                strH = null;
            }
            if (strH == null) {
                if (menuItem.u()) {
                    strH = menuItem.f();
                } else {
                    strH = menuItem.h();
                }
            }
        } else if (menuItem.u()) {
            strH = menuItem.f();
        } else {
            strH = menuItem.h();
        }
        String str7 = strH;
        if (combinationalPricingModel != null) {
            if (combinationalPricingModel.mFinalPrice > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d3 = combinationalPricingModel.mPrice;
                if (d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strH2 = in.swiggy.android.dish.dishviewmodels.s.y(d3 / 100.0d);
                }
            }
            if (StringsKt.T(strH2)) {
                str = null;
            }
            if (menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            str2 = menuItem.offerHeader;
            if (str2 != null || StringsKt.T(str2)) {
                str3 = null;
            } else {
                str3 = str2;
            }
            str4 = menuItem.offerSubHeader;
            if (str4 != null || StringsKt.T(str4)) {
                str5 = null;
            } else {
                str5 = str4;
            }
            return new in.swiggy.android.widget.grid.dish.first.compose.kit.x(str7, str, str3, z2, str5);
        }
        strH2 = menuItem.u() ? menuItem.h() : null;
        str = strH2;
        if (menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z;
        str2 = menuItem.offerHeader;
        if (str2 != null) {
            str3 = null;
        } else {
            str3 = null;
        }
        str4 = menuItem.offerSubHeader;
        if (str4 != null) {
            str5 = null;
        } else {
            str5 = null;
        }
        return new in.swiggy.android.widget.grid.dish.first.compose.kit.x(str7, str, str3, z3, str5);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.w;
    }

    public final boolean h() {
        String strM;
        if (!this.q.q()) {
            return true;
        }
        MenuItem menuItem = this.p;
        return (menuItem.mIsInStock || (strM = menuItem.m()) == null || strM.length() == 0) ? false : true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        this.f71917g.H(this.f71912a, this.r, new x(this, 1), new GridDishFirstToingBoldV2ComposeViewModel$init$2(2, this.s, n.class, "onQuantityObserved", "onQuantityObserved(II)V", 0));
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
        return this.f71915e;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f71916f.g();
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
