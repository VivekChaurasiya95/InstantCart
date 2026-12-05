package in.swiggy.android.widgetitem.dishfirst;

import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.text.Spanned;
import android.text.SpannedString;
import android.view.View;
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
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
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
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends o implements in.swiggy.android.listingkit.interfaces.n {
    public final String a2;
    public final String b2;
    public final String c2;
    public final ObservableBoolean d2;
    public final ObservableField e2;
    public final ObservableField f2;
    public final Lazy g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.analytics.interfaces.a aVar5, String str, String str2, String str3, AnalyticsData analyticsData, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar6, Integer num, Integer num2, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.commons.utils.a aVar7, androidx.camera.view.c cVar3, WidgetType widgetType, GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfo, c0 c0Var, ThemeInfo themeInfo, AppType appType, in.swiggy.dls.componentkit.menuitem.usecase.b bVar3, in.swiggy.android.apputils.usecase.d dVar, boolean z2, String str4, String str5, String str6, String str7) {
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
        this.c2 = str7;
        this.d2 = new ObservableBoolean(false);
        this.e2 = new ObservableField();
        this.f2 = new ObservableField();
        this.g2 = LazyKt.lazy(new g1(num2, kVar, this, dishFirstMetaInfo, 15));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final void B1() {
        J1();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
    }

    public final String E1() {
        String str = this.T.ratingCountV2;
        return (str == null || StringsKt.T(str)) ? "" : defpackage.w.D("(", str, ")");
    }

    public final AnalyticsData F1() throws JSONException {
        PriceComparisonComms priceComparisonComms = this.T.priceComparisonComms;
        AnalyticsData analyticsData = this.s;
        Map<String, String> extraData = analyticsData.getExtraData();
        LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, priceComparisonComms);
        return new AnalyticsData(analyticsData.getScreenName(), f1(), "", "impression-lpg-tooltip", null, analyticsData.getPosition(), analyticsData.getAttributionContext(), linkedHashMap, 16, null);
    }

    public final void J1() {
        String text;
        MenuItem menuItem = this.T;
        try {
            ServeSize serveSize = menuItem.serveSize;
            String variantGroupId = serveSize != null ? serveSize.getVariantGroupId() : null;
            if (variantGroupId != null) {
                MenuItemInCart menuItemInCartV = U0().getCart().v(menuItem);
                ObservableField observableField = this.e2;
                ObservableField observableField2 = this.f2;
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
            in.swiggy.android.commons.utils.w.l("DishFirstRevampedItemViewModelToingBoldV2", e2);
        }
    }

    /* JADX WARN: Type inference failed for: r15v3, types: [in.swiggy.android.widgetitem.dishfirst.s] */
    /* JADX WARN: Type inference failed for: r1v1, types: [in.swiggy.android.widgetitem.dishfirst.r] */
    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.menuitem.c0 P0() throws JSONException {
        int i2;
        GradientDrawable.Orientation gradientDirection;
        e0 e0Var;
        in.swiggy.dls.componentkit.menuitem.v vVar;
        String textColor;
        TextStyleV2 textStyleV2L0;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        String text;
        LinearGradientWithOrientation bgGradient;
        LinearGradientWithOrientation bgGradient2;
        Float fG;
        Float fG2;
        Float fG3;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        int i3 = in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp;
        MenuItem menuItem = this.T;
        String str = menuItem.rating;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = (str == null || (fG3 = kotlin.text.w.g(str)) == null) ? 0.0f : fG3.floatValue();
        ThemeInfo themeInfo = this.A;
        ThemeType themeType = themeInfo != null ? themeInfo.getThemeType() : null;
        ThemeType themeType2 = ThemeType.THEME_TYPE_DARK;
        if (themeType == themeType2) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_dark;
        } else {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_0_3;
            if (3.0f <= fFloatValue2 && fFloatValue2 < 4.0f) {
                i2 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_3_4;
            } else if (fFloatValue2 >= 4.0f) {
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
        Float fValueOf = Float.valueOf((str3 == null || (fG2 = kotlin.text.w.g(str3)) == null) ? Random.f87473a.h() : fG2.floatValue());
        String strE1 = E1();
        String str4 = menuItem.mDescription;
        String str5 = menuItem.rating;
        if (str5 != null && (fG = kotlin.text.w.g(str5)) != null) {
            fFloatValue = fG.floatValue();
        }
        float f2 = fFloatValue;
        String strE2 = E1();
        int i5 = in.swiggy.dls.componentkit.f.dls_ck_star;
        RatingsPresentationConfig ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig != null ? ratingsPresentationConfig.getRatingIconColor() : null, "color_positive");
        RatingsPresentationConfig ratingsPresentationConfig2 = menuItem.ratingsPresentationConfig;
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig2 != null ? ratingsPresentationConfig2.getRatingTextColor() : null, "text_color_high_emphasis");
        RatingsPresentationConfig ratingsPresentationConfig3 = menuItem.ratingsPresentationConfig;
        TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig3 != null ? ratingsPresentationConfig3.getRatingCountTextColor() : null, "text_color_high_emphasis");
        RatingsPresentationConfig ratingsPresentationConfig4 = menuItem.ratingsPresentationConfig;
        List colors = (ratingsPresentationConfig4 == null || (bgGradient2 = ratingsPresentationConfig4.getBgGradient()) == null) ? null : bgGradient2.getColors();
        if (colors == null) {
            colors = EmptyList.f87280a;
        }
        RatingsPresentationConfig ratingsPresentationConfig5 = menuItem.ratingsPresentationConfig;
        if (ratingsPresentationConfig5 == null || (bgGradient = ratingsPresentationConfig5.getBgGradient()) == null || (gradientDirection = bgGradient.getGradientDirection()) == null) {
            gradientDirection = GradientDrawable.Orientation.LEFT_RIGHT;
        }
        in.swiggy.dls.componentkit.menuitem.q qVar = new in.swiggy.dls.componentkit.menuitem.q(str2, spannedI1, dietaryClassificationA1, null, null, fValueOf, strE1, str4, new in.swiggy.dls.componentkit.menuitem.rating.e(f2, strE2, textColorC, textColorC2, textColorC3, new in.swiggy.dls.componentkit.menuitem.rating.b(colors, gradientDirection), Integer.valueOf(i5), null, null, null, null, 3842), new in.swiggy.dls.componentkit.menuitem.z(fFloatValue2, E1(), false, false, null, null, i4, Integer.valueOf(in.swiggy.android.dls.f.textAppearanceDiscountSubtext), TextStyleV2.OVERLINE_NEUTRAL_REGULAR, textColor2, in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp, 48), in.swiggy.android.accounts.utils.b.F(menuItem.offerCategory), menuItem.offerHeader, menuItem.offerSubHeader, null, 0, 99608);
        String strH1 = h1();
        String str6 = "";
        if (strH1 == null) {
            strH1 = "";
        }
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 26));
        Restaurant restaurant = this.U;
        String str7 = strH1;
        in.swiggy.dls.componentkit.menuitem.t tVarK1 = k1(menuItem, restaurant);
        int i6 = this.W1.b;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVarR0 = R0();
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a("", "");
        n nVar = new n(this, 17);
        String strY1 = o.y1(this);
        this.x.getClass();
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarP1 = p1();
        boolean z = restaurant.isPromoted;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVarM1 = m1();
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = this.f79494a;
        if (aVar2.getHideRestaurantDetails()) {
            e0Var = null;
        } else {
            String str8 = restaurant.mName;
            str8.getClass();
            String strO = restaurant.o();
            String str9 = strO == null ? "" : strO;
            String strL = restaurant.l();
            e0Var = new e0(str8, str9, strL == null ? "" : strL, new n(this, 15), x1());
        }
        List<DishImageBadge> list = menuItem.imageBadges;
        list.getClass();
        in.swiggy.dls.componentkit.menuitem.n nVarV = androidx.camera.core.impl.utils.executor.i.v(list);
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.a aVar3 = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.a(false);
        in.swiggy.android.dls.onelabel.e eVarS1 = !aVar2.getShowOneBanner() ? null : s1();
        boolean z2 = !this.Z;
        int i7 = in.swiggy.android.dls.h.dimen_0dp;
        String str10 = menuItem.outOfStockImageId;
        j0 j0Var = new j0(i3);
        final int i8 = 1;
        ?? r1 = new Function1(this) { // from class: in.swiggy.android.widgetitem.dishfirst.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Map<String, String> extraData;
                Map<String, String> extraData2;
                Map<String, String> extraData3;
                int i9 = i8;
                t tVar = this.b;
                switch (i9) {
                    case 0:
                        String str11 = (String) obj;
                        str11.getClass();
                        MenuItem menuItem2 = tVar.T;
                        in.swiggy.android.analytics.interfaces.a aVar4 = tVar.o;
                        ObservableField observableField = tVar.f2;
                        AnalyticsData analyticsData = tVar.s;
                        int iHashCode = str11.hashCode();
                        if (iHashCode != -1830792679) {
                            if (iHashCode != -1637988038) {
                                if (iHashCode == 1197017486 && str11.equals("click-item-serve-add")) {
                                    in.swiggy.android.analytics.interfaces.a aVar5 = tVar.o;
                                    String str12 = tVar.p;
                                    String value = analyticsData.getValue();
                                    Map<String, String> extraData4 = analyticsData.getExtraData();
                                    if (extraData4 != null) {
                                        extraData3 = new LinkedHashMap<>(extraData4);
                                        extraData3.put("variant", String.valueOf(observableField.b));
                                    } else {
                                        extraData3 = analyticsData.getExtraData();
                                    }
                                    aVar4.d(aVar5.l(str12, "click-item-serve-add", value, "-", extraData3));
                                }
                            } else if (str11.equals("click-item-serve")) {
                                CharSequence charSequence = (CharSequence) observableField.b;
                                String strValueOf = (charSequence == null || charSequence.length() == 0) ? String.valueOf(menuItem2.serveSize.getText()) : String.valueOf(observableField.b);
                                in.swiggy.android.analytics.interfaces.a aVar6 = tVar.o;
                                String str13 = tVar.p;
                                String value2 = analyticsData.getValue();
                                Map<String, String> extraData5 = analyticsData.getExtraData();
                                if (extraData5 != null) {
                                    extraData2 = new LinkedHashMap<>(extraData5);
                                    extraData2.put("variant", strValueOf);
                                } else {
                                    extraData2 = analyticsData.getExtraData();
                                }
                                aVar4.d(aVar6.l(str13, "click-item-serve", value2, "-", extraData2));
                            }
                        } else if (str11.equals("impression-item-serve")) {
                            CharSequence charSequence2 = (CharSequence) observableField.b;
                            String strValueOf2 = (charSequence2 == null || charSequence2.length() == 0) ? String.valueOf(menuItem2.serveSize.getText()) : String.valueOf(observableField.b);
                            in.swiggy.android.analytics.interfaces.a aVar7 = tVar.o;
                            String str14 = tVar.p;
                            String value3 = analyticsData.getValue();
                            Map<String, String> extraData6 = analyticsData.getExtraData();
                            if (extraData6 != null) {
                                extraData = new LinkedHashMap<>(extraData6);
                                extraData.put("variant", strValueOf2);
                            } else {
                                extraData = analyticsData.getExtraData();
                            }
                            aVar4.a(aVar7.l(str14, "impression-item-serve", value3, "-", extraData));
                        }
                        break;
                    default:
                        View view = (View) obj;
                        view.getClass();
                        in.swiggy.android.mxn.toing.a.f60071a.h(view, tVar.f79502j, tVar.f79495c, tVar.b, tVar.f79497e, tVar.F1(), tVar.c2);
                        break;
                }
                return Unit.f87273a;
            }
        };
        AnalyticsData analyticsDataF1 = F1();
        PriceComparisonComms priceComparisonComms = menuItem.priceComparisonComms;
        if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
            vVar = null;
        } else {
            ArrayList data = priceComparisonComms.getData();
            ArrayList arrayList = new ArrayList(b0.q(data, 10));
            Iterator it = data.iterator();
            while (it.hasNext()) {
                PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) it.next();
                String assetType = priceComparisonCommsItem.getAssetType();
                Iterator it2 = it;
                String str11 = str6;
                boolean zK = StringsKt.K(assetType == null ? str6 : assetType, "LOTTIE", true);
                PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                String assetId = priceComparisonCommsItem.getAssetId();
                String str12 = assetId == null ? str11 : assetId;
                PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                String str13 = (textbox2 == null || (text = textbox2.getText()) == null) ? str11 : text;
                int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                if (headerStyling == null || (textColor = headerStyling.getTextColor()) == null) {
                    textColor = str11;
                }
                TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                }
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.u(str12, zK, str13, textSize, textColorC4, textStyleV2L0, headerStyling != null ? headerStyling.getMaxLines() : 1, priceComparisonCommsItem.getShowToolTip()));
                it = it2;
                str6 = str11;
            }
            vVar = new in.swiggy.dls.componentkit.menuitem.v(arrayList, priceComparisonComms.getIsAnimationEnabled() && arrayList.size() >= 2);
        }
        Lazy lazy = f0.f30325a;
        final int i9 = 0;
        final int i10 = 1;
        return new in.swiggy.dls.componentkit.menuitem.c0(qVar, str7, dVar, tVarK1, null, Integer.valueOf(i6), hVarR0, aVar, nVar, strY1, cVarP1, z, aVar3, dVarM1, e0Var, nVarV, (in.swiggy.android.dls.onelabel.c) eVarS1, null, this.v, this.w, Boolean.valueOf(z2), str10, new Function1(this) { // from class: in.swiggy.android.widgetitem.dishfirst.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Map<String, String> extraData;
                Map<String, String> extraData2;
                Map<String, String> extraData3;
                int i11 = i9;
                t tVar = this.b;
                switch (i11) {
                    case 0:
                        String str14 = (String) obj;
                        str14.getClass();
                        MenuItem menuItem2 = tVar.T;
                        in.swiggy.android.analytics.interfaces.a aVar4 = tVar.o;
                        ObservableField observableField = tVar.f2;
                        AnalyticsData analyticsData = tVar.s;
                        int iHashCode = str14.hashCode();
                        if (iHashCode != -1830792679) {
                            if (iHashCode != -1637988038) {
                                if (iHashCode == 1197017486 && str14.equals("click-item-serve-add")) {
                                    in.swiggy.android.analytics.interfaces.a aVar5 = tVar.o;
                                    String str15 = tVar.p;
                                    String value = analyticsData.getValue();
                                    Map<String, String> extraData4 = analyticsData.getExtraData();
                                    if (extraData4 != null) {
                                        extraData3 = new LinkedHashMap<>(extraData4);
                                        extraData3.put("variant", String.valueOf(observableField.b));
                                    } else {
                                        extraData3 = analyticsData.getExtraData();
                                    }
                                    aVar4.d(aVar5.l(str15, "click-item-serve-add", value, "-", extraData3));
                                }
                            } else if (str14.equals("click-item-serve")) {
                                CharSequence charSequence = (CharSequence) observableField.b;
                                String strValueOf = (charSequence == null || charSequence.length() == 0) ? String.valueOf(menuItem2.serveSize.getText()) : String.valueOf(observableField.b);
                                in.swiggy.android.analytics.interfaces.a aVar6 = tVar.o;
                                String str16 = tVar.p;
                                String value2 = analyticsData.getValue();
                                Map<String, String> extraData5 = analyticsData.getExtraData();
                                if (extraData5 != null) {
                                    extraData2 = new LinkedHashMap<>(extraData5);
                                    extraData2.put("variant", strValueOf);
                                } else {
                                    extraData2 = analyticsData.getExtraData();
                                }
                                aVar4.d(aVar6.l(str16, "click-item-serve", value2, "-", extraData2));
                            }
                        } else if (str14.equals("impression-item-serve")) {
                            CharSequence charSequence2 = (CharSequence) observableField.b;
                            String strValueOf2 = (charSequence2 == null || charSequence2.length() == 0) ? String.valueOf(menuItem2.serveSize.getText()) : String.valueOf(observableField.b);
                            in.swiggy.android.analytics.interfaces.a aVar7 = tVar.o;
                            String str17 = tVar.p;
                            String value3 = analyticsData.getValue();
                            Map<String, String> extraData6 = analyticsData.getExtraData();
                            if (extraData6 != null) {
                                extraData = new LinkedHashMap<>(extraData6);
                                extraData.put("variant", strValueOf2);
                            } else {
                                extraData = analyticsData.getExtraData();
                            }
                            aVar4.a(aVar7.l(str17, "impression-item-serve", value3, "-", extraData));
                        }
                        break;
                    default:
                        View view = (View) obj;
                        view.getClass();
                        in.swiggy.android.mxn.toing.a.f60071a.h(view, tVar.f79502j, tVar.f79495c, tVar.b, tVar.f79497e, tVar.F1(), tVar.c2);
                        break;
                }
                return Unit.f87273a;
            }
        }, i7, null, null, null, null, textStyleV2, j0Var, 0, null, null, null, r1, new Function0(this) { // from class: in.swiggy.android.widgetitem.dishfirst.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0049  */
            /* JADX WARN: Code duplicated, block: B:25:0x005a  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11;
                int i12 = i9;
                t tVar = this.b;
                switch (i12) {
                    case 0:
                        SharedPreferences sharedPreferences = tVar.f79502j;
                        IFeatureFlags iFeatureFlags = tVar.f79495c;
                        String str14 = tVar.c2;
                        sharedPreferences.getClass();
                        iFeatureFlags.getClass();
                        String string = str14 != null ? StringsKt.u0(str14).toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        boolean z3 = false;
                        if (string.length() <= 0) {
                            i11 = f0.a(iFeatureFlags).f30323c;
                            if (i11 > 0 || sharedPreferences.getInt("toing_pcc_tooltip_lifetime_v1", 0) < i11) {
                                z3 = true;
                            }
                        } else {
                            Set<String> stringSet = sharedPreferences.getStringSet("toing_pcc_tooltip_shown_listing_session_ids_v1", null);
                            if (stringSet == null) {
                                stringSet = EmptySet.f87282a;
                            }
                            if (!stringSet.contains(string)) {
                                i11 = f0.a(iFeatureFlags).f30323c;
                                if (i11 > 0) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    default:
                        return Boolean.valueOf(Intrinsics.e(tVar.p, "food-page"));
                }
            }
        }, new Function0(this) { // from class: in.swiggy.android.widgetitem.dishfirst.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0049  */
            /* JADX WARN: Code duplicated, block: B:25:0x005a  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11;
                int i12 = i10;
                t tVar = this.b;
                switch (i12) {
                    case 0:
                        SharedPreferences sharedPreferences = tVar.f79502j;
                        IFeatureFlags iFeatureFlags = tVar.f79495c;
                        String str14 = tVar.c2;
                        sharedPreferences.getClass();
                        iFeatureFlags.getClass();
                        String string = str14 != null ? StringsKt.u0(str14).toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        boolean z3 = false;
                        if (string.length() <= 0) {
                            i11 = f0.a(iFeatureFlags).f30323c;
                            if (i11 > 0 || sharedPreferences.getInt("toing_pcc_tooltip_lifetime_v1", 0) < i11) {
                                z3 = true;
                            }
                        } else {
                            Set<String> stringSet = sharedPreferences.getStringSet("toing_pcc_tooltip_shown_listing_session_ids_v1", null);
                            if (stringSet == null) {
                                stringSet = EmptySet.f87282a;
                            }
                            if (!stringSet.contains(string)) {
                                i11 = f0.a(iFeatureFlags).f30323c;
                                if (i11 > 0) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    default:
                        return Boolean.valueOf(Intrinsics.e(tVar.p, "food-page"));
                }
            }
        }, analyticsDataF1, vVar, f0.a(this.f79495c).f30322a, -33291776, 252);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.g2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        ArrayList data;
        PriceComparisonComms priceComparisonComms = this.T.priceComparisonComms;
        if (priceComparisonComms == null || (data = priceComparisonComms.getData()) == null || !(!data.isEmpty())) {
            return;
        }
        this.d2.f(false);
        in.swiggy.android.mxn.toing.a.b(this.f79496d.b);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ArrayList data;
        PriceComparisonComms priceComparisonComms = this.T.priceComparisonComms;
        if (priceComparisonComms == null || (data = priceComparisonComms.getData()) == null) {
            return;
        }
        if (!data.isEmpty()) {
            this.d2.f(i2 > 90);
        }
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        J1();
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
