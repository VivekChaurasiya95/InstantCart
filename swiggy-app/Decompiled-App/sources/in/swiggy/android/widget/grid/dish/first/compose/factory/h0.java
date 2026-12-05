package in.swiggy.android.widget.grid.dish.first.compose.factory;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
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
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
    public final String A;
    public final String B;
    public final String C;
    public final Integer D;
    public final Integer E;
    public final String F;
    public boolean G;
    public final String H;
    public final String I;
    public final String J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f71963a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f71965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f71967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f71968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f71969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f71970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f71971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f71972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b2 f71973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.a f71974m;
    public final in.swiggy.android.widget.dish.compose.kit.u n;
    public final String o;
    public final MenuItem p;
    public final Restaurant q;
    public final q0 r;
    public final n s;
    public final q0 t;
    public final q0 u;
    public final kotlinx.coroutines.flow.e0 v;
    public final String w;
    public final Integer x;
    public final String y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:168:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d1  */
    public h0(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Integer num, boolean z, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, float f2, float f3, in.swiggy.android.dls.imageloading.a aVar3, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.accounts.fragmentservices.impl.e eVar, a aVar5, IFeatureFlags iFeatureFlags, boolean z2, String str, String str2, Function1 function1, b2 b2Var, in.swiggy.android.dish.impl.a aVar6, in.swiggy.android.widget.dish.compose.kit.u uVar, String str3, t0 t0Var) {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        in.swiggy.android.widget.grid.dish.first.compose.kit.p pVar;
        TextColor textColor;
        Float fG;
        Float fG2;
        String text;
        in.swiggy.android.widget.grid.dish.first.compose.kit.f0 f0Var;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        String strM;
        Float fG3;
        float fFloatValue;
        DishImageBadge dishImageBadge;
        String imageId;
        ArrayList data;
        aVar4.getClass();
        iFeatureFlags.getClass();
        str.getClass();
        str2.getClass();
        function1.getClass();
        b2Var.getClass();
        this.f71963a = aVar;
        this.b = num;
        this.f71964c = z;
        this.f71965d = analyticsData;
        this.f71966e = aVar4;
        this.f71967f = eVar;
        this.f71968g = aVar5;
        this.f71969h = iFeatureFlags;
        this.f71970i = str;
        this.f71971j = str2;
        this.f71972k = function1;
        this.f71973l = b2Var;
        this.f71974m = aVar6;
        this.n = uVar;
        this.o = str3;
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        this.p = menuItem;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.q = restaurant;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        this.r = q0VarA;
        this.s = new n(t0Var);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(h());
        this.t = q0VarA2;
        PriceComparisonComms priceComparisonComms = menuItem.priceComparisonComms;
        boolean z3 = true;
        this.u = kotlinx.coroutines.flow.i.a(Boolean.valueOf((priceComparisonComms == null || (data = priceComparisonComms.getData()) == null || !(data.isEmpty() ^ true)) ? false : true));
        String str4 = restaurant.mId;
        str4 = str4 == null ? "" : str4;
        String str5 = menuItem.mId;
        String strP = androidx.camera.camera2.internal.l.p(str4, "_", str5 == null ? "" : str5, "_toing_v2");
        String str6 = menuItem.mName;
        String str7 = str6 == null ? "" : str6;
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
        String str8 = menuItem.mImagePath;
        String str9 = (str8 == null || StringsKt.T(str8)) ? null : str8;
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        String str10 = (list == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list)) == null || (imageId = dishImageBadge.getImageId()) == null || StringsKt.T(imageId)) ? null : imageId;
        List<DishImageBadge> list2 = menuItem.imageBadges;
        float fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (list2 == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list2)) == null) {
            pVar = null;
        } else {
            DishImageBadge dishImageBadge2 = StringsKt.T(dishImageBadge2.getImageId()) ? null : dishImageBadge2;
            if (dishImageBadge2 != null) {
                String imageId2 = dishImageBadge2.getImageId();
                float width = dishImageBadge2.getSize().getWidth();
                Float fValueOf = width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(width);
                float fFloatValue3 = fValueOf != null ? fValueOf.floatValue() : 0.3f;
                float height = dishImageBadge2.getSize().getHeight();
                Float fValueOf2 = height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(height);
                float fFloatValue4 = fValueOf2 != null ? fValueOf2.floatValue() : 1.0f;
                Padding padding = dishImageBadge2.getPadding();
                float fFloatValue5 = 8.0f;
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
                        fFloatValue5 = fValueOf4.floatValue();
                    }
                }
                pVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.p(imageId2, fFloatValue3, fFloatValue4, fFloatValue, fFloatValue5);
            } else {
                pVar = null;
            }
        }
        String str11 = menuItem.rating;
        float fFloatValue6 = (str11 == null || (fG3 = kotlin.text.w.g(str11)) == null) ? 0.0f : fG3.floatValue();
        String str12 = menuItem.ratingCountV2;
        String strD = (str12 == null || StringsKt.T(str12)) ? "" : defpackage.w.D("(", str12, ")");
        String str13 = !StringsKt.T(strD) ? strD : null;
        if (z2) {
            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
        } else {
            String str14 = menuItem.rating;
            if (((str14 == null || (fG2 = kotlin.text.w.g(str14)) == null) ? 0.0f : fG2.floatValue()) >= 4.0f) {
                textColor = TextColor.RATING_EXCELLENT;
            } else {
                String str15 = menuItem.rating;
                if (str15 != null && (fG = kotlin.text.w.g(str15)) != null) {
                    fFloatValue2 = fG.floatValue();
                }
                textColor = fFloatValue2 >= 3.0f ? TextColor.RATING_VERY_GOOD : TextColor.RATING_LOW;
            }
        }
        TextColor textColor2 = textColor;
        TextColor textColor3 = z2 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        String str16 = restaurant.mName;
        String str17 = (str16 == null || StringsKt.T(str16) || aVar.getHideRestaurantDetails()) ? null : str16;
        String strO = restaurant.o();
        String str18 = (strO == null || StringsKt.T(strO) || aVar.getHideRestaurantDetails()) ? null : strO;
        boolean zI = i();
        boolean z4 = !i();
        AddButtonConfiguration addButtonConfiguration = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration != null && (text = addButtonConfiguration.getText()) != null) {
            text = StringsKt.T(text) ? null : text;
            text = text == null ? "ADD" : text;
        }
        String str19 = text;
        String str20 = (!i() || (strM = menuItem.m()) == null || StringsKt.T(strM)) ? null : strM;
        kotlinx.coroutines.flow.e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.e0 e0VarD2 = kotlinx.coroutines.flow.i.d(q0VarA2);
        PriceComparisonComms priceComparisonComms2 = menuItem.priceComparisonComms;
        if (priceComparisonComms2 == null || priceComparisonComms2.getData().isEmpty()) {
            f0Var = null;
        } else {
            ArrayList data2 = priceComparisonComms2.getData();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(data2, 10));
            Iterator it = data2.iterator();
            while (it.hasNext()) {
                PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) it.next();
                PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                String assetId = priceComparisonCommsItem.getAssetId();
                assetId = assetId == null ? "" : assetId;
                String assetType = priceComparisonCommsItem.getAssetType();
                PriceComparisonComms priceComparisonComms3 = priceComparisonComms2;
                Iterator it2 = it;
                boolean zK = StringsKt.K(assetType == null ? "" : assetType, "LOTTIE", z3);
                PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                String text2 = textbox2 != null ? textbox2.getText() : null;
                text2 = text2 == null ? "" : text2;
                String textColor4 = headerStyling != null ? headerStyling.getTextColor() : null;
                arrayList.add(new in.swiggy.android.widget.grid.dish.first.compose.kit.e0(assetId, zK, text2, in.swiggy.android.dlsutils.e.c(textColor4 == null ? "" : textColor4, "text_color_high_emphasis"), (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.OVERLINE_NEUTRAL_REGULAR : textStyleV2L0));
                it = it2;
                priceComparisonComms2 = priceComparisonComms3;
                z3 = true;
            }
            boolean z5 = priceComparisonComms2.getIsAnimationEnabled() && arrayList.size() >= 2;
            Lazy lazy = in.swiggy.android.apputils.f0.f30325a;
            f0Var = new in.swiggy.android.widget.grid.dish.first.compose.kit.f0(arrayList, z5, in.swiggy.android.apputils.f0.a(this.f71969h).f30322a);
        }
        this.v = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.grid.dish.first.compose.kit.i0(strP, aVar2, aVar3, new in.swiggy.android.widget.grid.dish.first.compose.kit.h0(str7, gridDishFirstDietaryType2, str9, str10, pVar, f2, f3, fFloatValue6, str13, textColor2, textColor3, str17, str18, zI, z4, str19, str20, e0VarD, e0VarD2, f0Var, kotlinx.coroutines.flow.i.d(this.u)))));
        this.w = this.f71965d.getScreenName();
        this.x = this.f71965d.getPosition();
        this.y = this.f71965d.getClickObjectName();
        this.z = this.f71965d.getValue();
        this.A = this.f71965d.getContext();
        this.B = this.f71965d.getAttributionContext();
        this.C = this.q.mId;
        this.D = this.b;
        this.E = this.f71965d.getPosition();
        this.F = "restaurant";
        this.H = this.f71965d.getImpressionObjectName();
        this.I = this.f71965d.getValue();
        this.J = this.f71965d.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.J;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.D;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.G;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.H;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.F;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.E;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.v;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        PriceComparisonComms priceComparisonComms;
        ArrayList data;
        String link;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71963a;
        a aVar2 = this.f71968g;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.f();
            List comboItems = aVar.getComboItems();
            if (comboItems == null || comboItems.isEmpty()) {
                this.f71972k.invoke(new n0(this.p, this.q, aVar2.b(false), (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, this.n, 24));
                return;
            }
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            if (menuComboEntity != null) {
                this.f71974m.d(menuComboEntity);
                return;
            }
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a)) {
            g(new GridDishFirstToingV2ComposeViewModel$onAction$1(0, aVar2, a.class, "sendAddClick", "sendAddClick()V", 0));
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.e.f72154a);
        b2 b2Var = this.f71973l;
        if (zEquals2) {
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.u(b2Var);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.h.f72167a)) {
            g(new GridDishFirstToingV2ComposeViewModel$onAction$2(0, aVar2, a.class, "sendIncrementClick", "sendIncrementClick()V", 0));
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            this.f71967f.j(aVar, this.r, new e0(this, 0), this.o, false, this.f71972k);
            return;
        }
        if (!bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.j.f72187a)) {
            if (!(bVar instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.i) || (priceComparisonComms = this.p.priceComparisonComms) == null || (data = priceComparisonComms.getData()) == null || !(!data.isEmpty())) {
                return;
            }
            com.airbnb.lottie.compose.a.B(((in.swiggy.android.widget.grid.dish.first.compose.kit.i) bVar).f72180a, this.u, null);
            return;
        }
        aVar2.j();
        if (this.f71964c) {
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.z(this, aVar, this.f71965d, this.f71970i, this.f71971j);
        }
        CTA redirectionCta = aVar.getRedirectionCta();
        if (redirectionCta == null || (link = redirectionCta.getLink()) == null) {
            return;
        }
        String str = StringsKt.T(link) ? null : link;
        if (str != null) {
            b2Var.f69854a.a(new n1(str));
        }
    }

    public final void g(final Function0 function0) {
        in.swiggy.android.accounts.fragmentservices.impl.e.a(this.f71967f, this.f71963a, this.r, new Function0() { // from class: in.swiggy.android.widget.grid.dish.first.compose.factory.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                n nVar = this.f71948a.s;
                nVar.getClass();
                nVar.b = GridDishFirstCartTransitionTracker$PendingTransition.ADDED;
                function0.invoke();
                return Unit.f87273a;
            }
        }, new GridDishFirstToingV2ComposeViewModel$addItemToCart$2(0, this, h0.class, "queueToingSourceAttribution", "queueToingSourceAttribution()V", 0), this.o, false, this.f71972k, null, 608);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.x;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.g0 h() {
        g0 g0Var;
        String strF;
        String strY;
        String variantGroupId;
        MenuItemInCart menuItemInCartV;
        Map<String, Variation> map;
        Variation variation;
        Object next;
        MenuItem menuItem = this.p;
        ServeSize serveSize = menuItem.serveSize;
        if (serveSize == null || (variantGroupId = serveSize.getVariantGroupId()) == null) {
            g0Var = null;
        } else {
            if (StringsKt.T(variantGroupId)) {
                variantGroupId = null;
            }
            if (variantGroupId == null || (menuItemInCartV = this.f71967f.d(this.f71963a).getCart().v(menuItem)) == null || (map = menuItemInCartV.mVariants) == null || (variation = map.get(variantGroupId)) == null) {
                g0Var = null;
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
                            if (((VariationIdentifier) it2.next()).b().equals(variantGroupId + "&" + variation.mId)) {
                                break loop0;
                            }
                        }
                    }
                }
                g0Var = new g0((CombinationalPricingModel) next);
            }
        }
        if (g0Var != null) {
            CombinationalPricingModel combinationalPricingModel = g0Var.f71950a;
            if (combinationalPricingModel != null) {
                double d2 = combinationalPricingModel.mFinalPrice;
                if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d2 = combinationalPricingModel.mPrice;
                }
                strF = d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? in.swiggy.android.dish.dishviewmodels.s.y(d2 / 100.0d) : "";
            } else {
                strF = null;
            }
            if (strF == null) {
                strF = "";
            }
        } else {
            strF = null;
        }
        if (strF == null) {
            strF = "";
        }
        if (StringsKt.T(strF)) {
            strF = menuItem.u() ? menuItem.f() : menuItem.h();
        }
        String str = strF;
        if (g0Var != null) {
            CombinationalPricingModel combinationalPricingModel2 = g0Var.f71950a;
            if (combinationalPricingModel2 == null) {
                strY = null;
            } else if (combinationalPricingModel2.mFinalPrice > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d3 = combinationalPricingModel2.mPrice;
                if (d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strY = in.swiggy.android.dish.dishviewmodels.s.y(d3 / 100.0d);
                } else {
                    strY = "";
                }
            } else {
                strY = "";
            }
            if (strY == null) {
                strY = "";
            }
        } else {
            strY = null;
        }
        if (strY == null) {
            strY = "";
        }
        if (StringsKt.T(strY)) {
            String strH = menuItem.h();
            if (!menuItem.u()) {
                strH = null;
            }
            strY = strH != null ? strH : "";
        }
        String str2 = !StringsKt.T(strY) ? strY : null;
        boolean z = menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH;
        String str3 = menuItem.offerHeader;
        String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
        String str5 = menuItem.offerSubHeader;
        return new in.swiggy.android.widget.grid.dish.first.compose.kit.g0(str, str2, str4, z, (str5 == null || StringsKt.T(str5)) ? null : str5);
    }

    public final boolean i() {
        String strM;
        if (!this.q.q()) {
            return true;
        }
        MenuItem menuItem = this.p;
        return (menuItem.mIsInStock || (strM = menuItem.m()) == null || strM.length() == 0) ? false : true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        this.f71967f.H(this.f71963a, this.r, new e0(this, 1), new GridDishFirstToingV2ComposeViewModel$init$2(2, this.s, n.class, "onQuantityObserved", "onQuantityObserved(II)V", 0));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.w;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.G = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f71966e;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f71968g.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.A;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.C;
    }
}
