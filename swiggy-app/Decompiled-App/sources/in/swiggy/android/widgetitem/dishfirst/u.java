package in.swiggy.android.widgetitem.dishfirst;

import android.content.SharedPreferences;
import android.text.Spanned;
import android.text.SpannedString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.e0;
import in.swiggy.dls.componentkit.menuitem.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends o implements in.swiggy.android.listingkit.interfaces.n {
    public final String a2;
    public final String b2;
    public final ObservableBoolean c2;
    public final ObservableField d2;
    public final ObservableField e2;
    public final Lazy f2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.analytics.interfaces.a aVar5, String str, String str2, String str3, AnalyticsData analyticsData, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar6, Integer num, Integer num2, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.commons.utils.a aVar7, androidx.camera.view.c cVar3, WidgetType widgetType, GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfo, c0 c0Var, ThemeInfo themeInfo, AppType appType, in.swiggy.dls.componentkit.menuitem.usecase.b bVar3, in.swiggy.android.apputils.usecase.d dVar, boolean z2, String str4, String str5, String str6) {
        ArrayList data;
        super(aVar, kVar, iFeatureFlags, iVar, jVar, aVar2, aVar3, kVar2, iCartServiceProvider, sharedPreferences, bVar, cVar, z, aVar4, cVar2, aVar5, str, str2, str3, analyticsData, null, aVar6, num, num2, bVar2, cVar3, appType, widgetType, themeInfo, c0Var, null, null, bVar3, dVar, aVar7, z2, null, null, -1610612736, 481);
        cVar.getClass();
        aVar5.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        aVar6.getClass();
        widgetType.getClass();
        dishFirstMetaInfo.getClass();
        appType.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.a2 = str4;
        this.b2 = str5;
        PriceComparisonComms priceComparisonComms = this.T.priceComparisonComms;
        boolean z3 = false;
        if (priceComparisonComms != null && (data = priceComparisonComms.getData()) != null && (!data.isEmpty())) {
            z3 = true;
        }
        this.c2 = new ObservableBoolean(z3);
        this.d2 = new ObservableField();
        this.e2 = new ObservableField();
        this.f2 = LazyKt.lazy(new g1(num2, kVar, this, dishFirstMetaInfo, 16));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final void B1() {
        F1();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
    }

    public final String E1() {
        String str = this.T.ratingCountV2;
        return (str == null || StringsKt.T(str)) ? "" : defpackage.w.D("(", str, ")");
    }

    public final void F1() {
        String text;
        MenuItem menuItem = this.T;
        try {
            ServeSize serveSize = menuItem.serveSize;
            String variantGroupId = serveSize != null ? serveSize.getVariantGroupId() : null;
            if (variantGroupId != null) {
                MenuItemInCart menuItemInCartV = U0().getCart().v(menuItem);
                ObservableField observableField = this.d2;
                ObservableField observableField2 = this.e2;
                if (menuItemInCartV == null) {
                    ServeSize serveSize2 = menuItem.serveSize;
                    if (serveSize2 != null && (text = serveSize2.getText()) != null) {
                        observableField2.f(text);
                    }
                    observableField.f(new in.swiggy.dls.componentkit.menuitem.y(SpannedString.valueOf(o.y1(this)), o.i1(this)));
                    return;
                }
                Map<String, Variation> map = menuItemInCartV.mVariants;
                if (map == null || variantGroupId.length() <= 0) {
                    return;
                }
                Variation variation = map.get(variantGroupId);
                List<CombinationalPricingModel> list = menuItem.mVariantsV2.mPricingList;
                list.getClass();
                CombinationalPricingModel combinationalPricingModelP = androidx.camera.core.impl.utils.p.p(variantGroupId, variation != null ? variation.mId : null, list);
                if (variation != null) {
                    observableField2.f(variation.mName);
                    observableField.f(new in.swiggy.dls.componentkit.menuitem.y(SpannedString.valueOf(androidx.camera.core.impl.utils.p.I(combinationalPricingModelP)), SpannedString.valueOf(androidx.camera.core.impl.utils.p.B(combinationalPricingModelP))));
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DishFirstRevampedItemViewModelToingV2", e2);
        }
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.menuitem.c0 P0() throws JSONException {
        int i2;
        e0 e0Var;
        in.swiggy.dls.componentkit.menuitem.v vVar;
        String textColor;
        TextStyleV2 textStyleV2L0;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        String text;
        Float fG;
        Float fG2;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        int i3 = in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp;
        MenuItem menuItem = this.T;
        String str = menuItem.rating;
        float fFloatValue = (str == null || (fG2 = kotlin.text.w.g(str)) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fG2.floatValue();
        ThemeInfo themeInfo = this.A;
        ThemeType themeType = themeInfo != null ? themeInfo.getThemeType() : null;
        ThemeType themeType2 = ThemeType.THEME_TYPE_DARK;
        if (themeType == themeType2) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_dark;
        } else {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_0_3;
            if (3.0f <= fFloatValue && fFloatValue < 4.0f) {
                i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_3_4;
            } else if (fFloatValue >= 4.0f) {
                i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_4_5;
            }
        }
        int i4 = i2;
        TextColor textColor2 = (themeInfo != null ? themeInfo.getThemeType() : null) == themeType2 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        String str2 = menuItem.mName;
        str2.getClass();
        Spanned spannedI1 = o.i1(this);
        DietaryClassification dietaryClassificationA1 = a1();
        String str3 = menuItem.rating;
        in.swiggy.dls.componentkit.menuitem.q qVar = new in.swiggy.dls.componentkit.menuitem.q(str2, spannedI1, dietaryClassificationA1, null, null, Float.valueOf((str3 == null || (fG = kotlin.text.w.g(str3)) == null) ? Random.f87473a.h() : fG.floatValue()), E1(), menuItem.mDescription, null, new in.swiggy.dls.componentkit.menuitem.z(fFloatValue, E1(), false, false, null, null, i4, Integer.valueOf(in.swiggy.android.dls.f.textAppearanceDiscountSubtext), TextStyleV2.OVERLINE_NEUTRAL_REGULAR, textColor2, in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp, 48), in.swiggy.android.accounts.utils.b.F(menuItem.offerCategory), menuItem.offerHeader, menuItem.offerSubHeader, null, 0, 100120);
        String strH1 = h1();
        if (strH1 == null) {
            strH1 = "";
        }
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 26));
        Restaurant restaurant = this.U;
        in.swiggy.dls.componentkit.menuitem.t tVarK1 = k1(menuItem, restaurant);
        int i5 = this.W1.b;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVarR0 = R0();
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a("", "");
        n nVar = new n(this, 17);
        String strY1 = o.y1(this);
        this.x.getClass();
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarP1 = p1();
        boolean z = restaurant.isPromoted;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVarM1 = m1();
        String str4 = strH1;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = this.f79494a;
        if (aVar2.getHideRestaurantDetails()) {
            e0Var = null;
        } else {
            String str5 = restaurant.mName;
            str5.getClass();
            String strO = restaurant.o();
            String str6 = strO == null ? "" : strO;
            String strL = restaurant.l();
            e0Var = new e0(str5, str6, strL == null ? "" : strL, new n(this, 15), x1());
        }
        List<DishImageBadge> list = menuItem.imageBadges;
        list.getClass();
        in.swiggy.dls.componentkit.menuitem.n nVarV = androidx.camera.core.impl.utils.executor.i.v(list);
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.a aVar3 = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.a(false);
        in.swiggy.android.dls.onelabel.e eVarS1 = !aVar2.getShowOneBanner() ? null : s1();
        boolean z2 = !this.Z;
        int i6 = in.swiggy.android.dls.h.dimen_0dp;
        String str7 = menuItem.outOfStockImageId;
        j0 j0Var = new j0(i3);
        PriceComparisonComms priceComparisonComms = menuItem.priceComparisonComms;
        AnalyticsData analyticsData = this.s;
        Map<String, String> extraData = analyticsData.getExtraData();
        LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, priceComparisonComms);
        AnalyticsData analyticsData2 = new AnalyticsData(analyticsData.getScreenName(), f1(), "", "impression-lpg-tooltip", null, analyticsData.getPosition(), analyticsData.getAttributionContext(), linkedHashMap, 16, null);
        PriceComparisonComms priceComparisonComms2 = menuItem.priceComparisonComms;
        if (priceComparisonComms2 == null || priceComparisonComms2.getData().isEmpty()) {
            vVar = null;
        } else {
            ArrayList data = priceComparisonComms2.getData();
            ArrayList arrayList = new ArrayList(b0.q(data, 10));
            Iterator it = data.iterator();
            while (it.hasNext()) {
                PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) it.next();
                String assetType = priceComparisonCommsItem.getAssetType();
                PriceComparisonComms priceComparisonComms3 = priceComparisonComms2;
                String str8 = assetType == null ? "" : assetType;
                Iterator it2 = it;
                boolean zK = StringsKt.K(str8, "LOTTIE", true);
                PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                String assetId = priceComparisonCommsItem.getAssetId();
                String str9 = assetId == null ? "" : assetId;
                PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                String str10 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                if (headerStyling == null || (textColor = headerStyling.getTextColor()) == null) {
                    textColor = "";
                }
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                }
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.u(str9, zK, str10, textSize, textColorC, textStyleV2L0, headerStyling != null ? headerStyling.getMaxLines() : 1, priceComparisonCommsItem.getShowToolTip()));
                it = it2;
                priceComparisonComms2 = priceComparisonComms3;
            }
            vVar = new in.swiggy.dls.componentkit.menuitem.v(arrayList, priceComparisonComms2.getIsAnimationEnabled() && arrayList.size() >= 2);
        }
        Lazy lazy = f0.f30325a;
        return new in.swiggy.dls.componentkit.menuitem.c0(qVar, str4, dVar, tVarK1, null, Integer.valueOf(i5), hVarR0, aVar, nVar, strY1, cVarP1, z, aVar3, dVarM1, e0Var, nVarV, (in.swiggy.android.dls.onelabel.c) eVarS1, null, this.v, this.w, Boolean.valueOf(z2), str7, new in.swiggy.android.widget.menu.header.compose.a0(this, 25), i6, null, null, null, null, textStyleV2, j0Var, 0, null, null, null, null, null, null, analyticsData2, vVar, f0.a(this.f79495c).f30322a, -33291776, 252);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.f2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ArrayList data;
        PriceComparisonComms priceComparisonComms = this.T.priceComparisonComms;
        if (priceComparisonComms == null || (data = priceComparisonComms.getData()) == null) {
            return;
        }
        if (!data.isEmpty()) {
            this.c2.f(i2 > 90);
        }
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        F1();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.menuitem.t k1(MenuItem menuItem, Restaurant restaurant) {
        menuItem.getClass();
        restaurant.getClass();
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        list.getClass();
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
        if (dishImageBadge == null) {
            return null;
        }
        int iN = this.b.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp);
        return new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, 0, Integer.valueOf(iN), true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25)));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.widgetitem.dishfirst.kit.b
    public final void m0() {
        LinkedHashMap linkedHashMap;
        AnalyticsData analyticsData = this.s;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extraData.entrySet()) {
                if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state") || Intrinsics.e(entry.getKey(), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_TYPE) || Intrinsics.e(entry.getKey(), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap = new LinkedHashMap(linkedHashMap2);
            linkedHashMap.put("journey_type", "DISH_FIRST");
            String str = this.T.mId;
            str.getClass();
            linkedHashMap.put("item_id", str);
        } else {
            linkedHashMap = null;
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        analyticsData.setAttributionContext("favorites_carousel");
        in.swiggy.android.listingkit.interfaces.c.O0(V0(), defpackage.w.n("t=", this.b2, "~collid=", this.a2), this.U.a(), analyticsData.getExtraData(), linkedHashMap3, 4);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final boolean u1() {
        return false;
    }
}
