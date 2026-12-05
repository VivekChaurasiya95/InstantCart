package in.swiggy.android.widget_item_dinersone_restaurant;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalRestaurantHighlightsV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.OfferType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m extends c implements in.swiggy.android.widget_item_dinersone_restaurant_kit.f, in.swiggy.android.searchresultskit.interfaces.a, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.listingkit.interfaces.o, in.swiggy.android.listingkit.interfaces.p, in.swiggy.android.listingkit.interfaces.u, in.swiggy.android.listingkit.interfaces.t {
    public in.swiggy.android.apputils.configurablerating.b A0;
    public final ObservableBoolean A1;
    public SharedPreferences C0;
    public final Lazy C1;
    public final DinersoneRestaurantEntity N;
    public final boolean O;
    public io.reactivex.processors.b P;
    public int Q;
    public final ObservableField R;
    public final Lazy S;
    public final Lazy T;
    public in.swiggy.android.widget_item_dinersone_restaurant.view.a T1;
    public final ObservableFloat U;
    public final Lazy U1;
    public final ObservableFloat V;
    public final ObservableFloat W;
    public final ObservableFloat X;
    public final ObservableBoolean Y;
    public int Z;
    public in.swiggy.android.commons.utils.contextservice.c c0;
    public Function1 c1;
    public Function0 e1;
    public int g1;
    public IFeatureFlags p0;
    public final Lazy p1;
    public final ObservableInt x1;
    public final ObservableInt y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(DinersoneRestaurantEntity dinersoneRestaurantEntity, int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, String str, boolean z, in.swiggy.android.exoplayer.b bVar) {
        super(dinersoneRestaurantEntity, i2, i3, i4, aVar, str, bVar);
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        this.N = dinersoneRestaurantEntity;
        this.O = z;
        this.Q = -1;
        this.R = new ObservableField();
        this.S = LazyKt.lazy(new l(this, 2));
        this.T = LazyKt.lazy(new l(this, 3));
        this.U = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.V = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.W = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.X = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.Y = new ObservableBoolean(true);
        this.p1 = LazyKt.lazy(new l(this, 4));
        this.x1 = new ObservableInt(-1);
        this.y1 = new ObservableInt(-1);
        this.A1 = new ObservableBoolean(false);
        this.C1 = LazyKt.lazy(new l(this, 5));
        this.U1 = LazyKt.lazy(new com.moengage.richnotification.internal.j(i3, 6));
    }

    public static final in.swiggy.android.dls.imageloading.e X0(m mVar, String str) {
        if (str == null) {
            return null;
        }
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.a(mVar.P0(), BusinessLine.Dineout, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(mVar.M0(), 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 27));
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        if (z) {
            a();
        } else {
            c();
        }
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.f
    public final void S2(LifeCycleVideoViewConstants lifeCycleVideoViewConstants) {
        lifeCycleVideoViewConstants.getClass();
        this.z.f(lifeCycleVideoViewConstants);
    }

    /* JADX WARN: Code duplicated, block: B:352:0x065f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    public final in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a V0() {
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar;
        ArrayList arrayList;
        ?? arrayList2;
        Triple triple;
        String name;
        String string;
        boolean z;
        TextInfoV2 textInfoOption;
        TextInfoV2 textInfoOption2;
        TextInfoV2 textInfoOption3;
        String str;
        in.swiggy.android.dls.imageloading.e eVar;
        DlsFontV2 dlsFontV2B0;
        String imageId;
        DynamicTooltipV2Entity toolTipV2;
        DynamicTooltipV2Entity toolTipV3;
        String logo;
        LabelFont font;
        DlsFontV2 dlsFontV2B1;
        DlsFontV2 dlsFontV2B2;
        String logo2;
        LabelFont font2;
        DlsFontV2 dlsFontV2B3;
        DlsFontV2 dlsFontV2B4;
        String logo3;
        LabelFont font3;
        DlsFontV2 dlsFontV2B5;
        DlsFontV2 dlsFontV2B6;
        String str2 = "https://media-assets.swiggy.com/swiggy/image/upload/";
        Q0().a();
        DinersoneRestaurant data = this.N.getData();
        String strB0 = CollectionsKt.b0(data.getCuisines(), a1(), null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(10), 30);
        Rating rating = data.getRating();
        String value = rating != null ? rating.getValue() : null;
        ArrayList arrayList3 = new ArrayList();
        LocalOfferInfoV3 offerInfoV3 = data.getOfferInfoV3();
        if (offerInfoV3 != null) {
            LocalOfferPresentationV2 vendorOffer = offerInfoV3.getVendorOffer();
            if (vendorOffer != null) {
                LogoCtx offerLogo = vendorOffer.getOfferLogo();
                in.swiggy.android.dls.imageloading.e eVarX0 = X0(this, offerLogo != null ? offerLogo.getLogo() : null);
                OfferType offerType = OfferType.VENDOR_OFFER;
                String strM = defpackage.w.m(vendorOffer.getTitle(), " ", vendorOffer.getSubtitle());
                String subtext = vendorOffer.getSubtext();
                String textColour = vendorOffer.getTextColour();
                TextColor textColorC = (textColour == null || StringsKt.T(textColour)) ? null : in.swiggy.android.dlsutils.e.c(textColour, "text_color_high_emphasis");
                String bgColour = vendorOffer.getBgColour();
                TextColor textColorC2 = (bgColour == null || StringsKt.T(bgColour)) ? null : in.swiggy.android.dlsutils.e.c(bgColour, "text_color_high_emphasis");
                LogoCtx offerLogo2 = vendorOffer.getOfferLogo();
                String text = offerLogo2 != null ? offerLogo2.getText() : null;
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(P0(), false, null, null, false, false, 511);
                LogoCtx offerLogo3 = vendorOffer.getOfferLogo();
                if (offerLogo3 == null || (logo3 = offerLogo3.getLogo()) == null) {
                    logo3 = "";
                }
                String strB = aVarB.b(Y0(), Y0(), logo3);
                LabelFont fontName = vendorOffer.getFontName();
                TextStyleV2 textStyleV2L0 = (fontName == null || (dlsFontV2B6 = in.swiggy.android.instamart_widgets.di.b.b0(fontName, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B6);
                TextInfoV2 subTextStyle = vendorOffer.getSubTextStyle();
                String color = subTextStyle != null ? subTextStyle.getColor() : null;
                TextColor textColorC3 = (color == null || StringsKt.T(color)) ? null : in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                TextInfoV2 subTextStyle2 = vendorOffer.getSubTextStyle();
                arrayList3.add(new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b(offerType, strM, eVarX0, subtext, textColorC3, (subTextStyle2 == null || (font3 = subTextStyle2.getFont()) == null || (dlsFontV2B5 = in.swiggy.android.instamart_widgets.di.b.b0(font3, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B5), textStyleV2L0, textColorC, textColorC2, text, strB, null, 6144));
            } else {
                LocalOfferPresentationV2 paymentOffer = offerInfoV3.getPaymentOffer();
                if (paymentOffer != null) {
                    LogoCtx offerLogo4 = paymentOffer.getOfferLogo();
                    in.swiggy.android.dls.imageloading.e eVarX1 = X0(this, offerLogo4 != null ? offerLogo4.getLogo() : null);
                    OfferType offerType2 = OfferType.PAYMENT_OFFER;
                    String strM2 = defpackage.w.m(paymentOffer.getTitle(), " ", paymentOffer.getSubtitle());
                    String subtext2 = paymentOffer.getSubtext();
                    String textColour2 = paymentOffer.getTextColour();
                    TextColor textColorC4 = (textColour2 == null || StringsKt.T(textColour2)) ? null : in.swiggy.android.dlsutils.e.c(textColour2, "text_color_high_emphasis");
                    String bgColour2 = paymentOffer.getBgColour();
                    TextColor textColorC5 = (bgColour2 == null || StringsKt.T(bgColour2)) ? null : in.swiggy.android.dlsutils.e.c(bgColour2, "text_color_high_emphasis");
                    LogoCtx offerLogo5 = paymentOffer.getOfferLogo();
                    String text2 = offerLogo5 != null ? offerLogo5.getText() : null;
                    in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(P0(), false, null, null, false, false, 511);
                    LogoCtx offerLogo6 = paymentOffer.getOfferLogo();
                    if (offerLogo6 == null || (logo = offerLogo6.getLogo()) == null) {
                        logo = "";
                    }
                    String strB2 = aVarB2.b(Y0(), Y0(), logo);
                    LabelFont fontName2 = paymentOffer.getFontName();
                    TextStyleV2 textStyleV2L1 = (fontName2 == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(fontName2, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2);
                    TextInfoV2 subTextStyle3 = paymentOffer.getSubTextStyle();
                    String color2 = subTextStyle3 != null ? subTextStyle3.getColor() : null;
                    TextColor textColorC6 = (color2 == null || StringsKt.T(color2)) ? null : in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    TextInfoV2 subTextStyle4 = paymentOffer.getSubTextStyle();
                    arrayList3.add(new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b(offerType2, strM2, eVarX1, subtext2, textColorC6, (subTextStyle4 == null || (font = subTextStyle4.getFont()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1), textStyleV2L1, textColorC4, textColorC5, text2, strB2, null, 6144));
                }
            }
            LocalOfferPresentationV2 couponOffer = offerInfoV3.getCouponOffer();
            if (couponOffer != null) {
                LogoCtx offerLogo7 = couponOffer.getOfferLogo();
                in.swiggy.android.dls.imageloading.e eVarX2 = X0(this, offerLogo7 != null ? offerLogo7.getLogo() : null);
                LogoCtx offerLogo8 = couponOffer.getOfferLogo();
                String textColor = offerLogo8 != null ? offerLogo8.getTextColor() : null;
                TextColor textColorC7 = (textColor == null || StringsKt.T(textColor)) ? null : in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                OfferType offerType3 = OfferType.COUPON_OFFER;
                String strM3 = defpackage.w.m(couponOffer.getTitle(), " ", couponOffer.getSubtitle());
                String subtext3 = couponOffer.getSubtext();
                String textColour3 = couponOffer.getTextColour();
                TextColor textColorC8 = (textColour3 == null || StringsKt.T(textColour3)) ? null : in.swiggy.android.dlsutils.e.c(textColour3, "text_color_high_emphasis");
                String bgColour3 = couponOffer.getBgColour();
                TextColor textColorC9 = (bgColour3 == null || StringsKt.T(bgColour3)) ? null : in.swiggy.android.dlsutils.e.c(bgColour3, "text_color_high_emphasis");
                LogoCtx offerLogo9 = couponOffer.getOfferLogo();
                String text3 = offerLogo9 != null ? offerLogo9.getText() : null;
                in.swiggy.android.commonsui.utils.dls.a aVarB3 = in.swiggy.android.commonsui.utils.dls.j.b(P0(), false, null, null, false, false, 511);
                LogoCtx offerLogo10 = couponOffer.getOfferLogo();
                if (offerLogo10 == null || (logo2 = offerLogo10.getLogo()) == null) {
                    logo2 = "";
                }
                String strB3 = aVarB3.b(Y0(), Y0(), logo2);
                LabelFont fontName3 = couponOffer.getFontName();
                TextStyleV2 textStyleV2L2 = (fontName3 == null || (dlsFontV2B4 = in.swiggy.android.instamart_widgets.di.b.b0(fontName3, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B4);
                TextInfoV2 subTextStyle5 = couponOffer.getSubTextStyle();
                String color3 = subTextStyle5 != null ? subTextStyle5.getColor() : null;
                TextColor textColorC10 = (color3 == null || StringsKt.T(color3)) ? null : in.swiggy.android.dlsutils.e.c(color3, "text_color_high_emphasis");
                TextInfoV2 subTextStyle6 = couponOffer.getSubTextStyle();
                arrayList3.add(new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b(offerType3, strM3, eVarX2, subtext3, textColorC10, (subTextStyle6 == null || (font2 = subTextStyle6.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3), textStyleV2L2, textColorC8, textColorC9, text3, strB3, textColorC7, 4096));
            }
        }
        List listR0 = R0(null, null);
        RestaurantRibbon restaurantRibbon = data.getRestaurantRibbon();
        if (restaurantRibbon != null) {
            in.swiggy.android.dls.imageloading.e eVarX3 = X0(this, restaurantRibbon.getImageId());
            String text4 = restaurantRibbon.getText();
            String textColour4 = restaurantRibbon.getTextColour();
            aVar = new in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a(text4, (textColour4 == null || StringsKt.T(textColour4)) ? null : in.swiggy.android.dlsutils.e.c(textColour4, "text_color_high_emphasis"), restaurantRibbon.getBgColour(), restaurantRibbon.getGradientColors(), restaurantRibbon.getGradientAngle(), restaurantRibbon.getImageId(), eVarX3, 128);
        } else {
            aVar = null;
        }
        List<RestaurantRibbon> restaurantRibbonV2 = data.getRestaurantRibbonV2();
        if (restaurantRibbonV2 != null) {
            List<RestaurantRibbon> list = restaurantRibbonV2;
            ArrayList arrayList4 = new ArrayList(b0.q(list, 10));
            for (RestaurantRibbon restaurantRibbon2 : list) {
                in.swiggy.android.dls.imageloading.e eVarX4 = X0(this, restaurantRibbon2 != null ? restaurantRibbon2.getImageId() : null);
                in.swiggy.dls.common_component_kit.model.tooltip.a aVar2 = (restaurantRibbon2 == null || (toolTipV2 = restaurantRibbon2.getToolTipV2()) == null) ? null : new in.swiggy.dls.common_component_kit.model.tooltip.a(g0.c(toolTipV2.getTitle()), g0.c(toolTipV2.getDescription()), X0(this, (restaurantRibbon2 == null || (toolTipV3 = restaurantRibbon2.getToolTipV2()) == null) ? null : toolTipV3.getThumbnailImage()), null);
                String text5 = restaurantRibbon2 != null ? restaurantRibbon2.getText() : null;
                String textColour5 = restaurantRibbon2 != null ? restaurantRibbon2.getTextColour() : null;
                arrayList4.add(new in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a(text5, (textColour5 == null || StringsKt.T(textColour5)) ? null : in.swiggy.android.dlsutils.e.c(textColour5, "text_color_high_emphasis"), restaurantRibbon2 != null ? restaurantRibbon2.getBgColour() : null, restaurantRibbon2 != null ? restaurantRibbon2.getGradientColors() : null, restaurantRibbon2 != null ? restaurantRibbon2.getGradientAngle() : 0, restaurantRibbon2 != null ? restaurantRibbon2.getImageId() : null, eVarX4, aVar2));
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        List<LocalRestaurantHighlightsV2> restaurantHighlightsV2 = data.getRestaurantHighlightsV2();
        if (restaurantHighlightsV2 != null) {
            List<LocalRestaurantHighlightsV2> list2 = restaurantHighlightsV2;
            arrayList2 = new ArrayList(b0.q(list2, 10));
            for (LocalRestaurantHighlightsV2 localRestaurantHighlightsV2 : list2) {
                ImageBadge logo4 = localRestaurantHighlightsV2.getLogo();
                if (logo4 == null || (imageId = logo4.getImageId()) == null) {
                    str = str2;
                    eVar = null;
                } else {
                    try {
                        if (StringsKt.K(imageId, str2, false)) {
                            str = str2;
                            try {
                                imageId = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(imageId, str2, "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                            } catch (Exception unused) {
                            }
                        } else {
                            str = str2;
                        }
                    } catch (Exception unused2) {
                    }
                    eVar = new in.swiggy.android.dls.imageloading.e(imageId, in.swiggy.android.commonsui.utils.dls.j.a(P0(), BusinessLine.Dineout, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(M0(), 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 27));
                }
                String title = localRestaurantHighlightsV2.getTitle();
                String textColour6 = localRestaurantHighlightsV2.getTextColour();
                TextColor textColorC11 = (textColour6 == null || StringsKt.T(textColour6)) ? null : in.swiggy.android.dlsutils.e.c(textColour6, "text_color_high_emphasis");
                String bgColour4 = localRestaurantHighlightsV2.getBgColour();
                TextColor textColorC12 = (bgColour4 == null || StringsKt.T(bgColour4)) ? null : in.swiggy.android.dlsutils.e.c(bgColour4, "text_color_high_emphasis");
                LabelFont fontName4 = localRestaurantHighlightsV2.getFontName();
                arrayList2.add(new in.swiggy.dls.componentkit.highlights.datamodels.a(title, textColorC11, textColorC12, eVar, (fontName4 == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(fontName4, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)));
                str2 = str;
            }
        } else {
            arrayList2 = EmptyList.f87280a;
        }
        in.swiggy.dls.componentkit.highlights.datamodels.b bVar = !((Collection) arrayList2).isEmpty() ? new in.swiggy.dls.componentkit.highlights.datamodels.b(arrayList2, new l(this, 0)) : null;
        EntityTileTextContainer entityTileTextContainer = data.getEntityTileTextContainer();
        if (entityTileTextContainer != null) {
            TextContainerV2 title2 = entityTileTextContainer.getTitle();
            DoTextInfoV2 doTextInfoV2C = (title2 == null || (textInfoOption3 = title2.getTextInfoOption()) == null) ? null : g0.c(textInfoOption3);
            TextContainerV2 description1 = entityTileTextContainer.getDescription1();
            DoTextInfoV2 doTextInfoV2C2 = (description1 == null || (textInfoOption2 = description1.getTextInfoOption()) == null) ? null : g0.c(textInfoOption2);
            TextContainerV2 description2 = entityTileTextContainer.getDescription2();
            triple = new Triple(doTextInfoV2C, doTextInfoV2C2, (description2 == null || (textInfoOption = description2.getTextInfoOption()) == null) ? null : g0.c(textInfoOption));
        } else {
            triple = null;
        }
        AccessibilityData accessibility = this.N.getData().getAccessibility();
        String str3 = ((accessibility == null || (name = accessibility.getAltText()) == null) && (name = this.N.getData().getName()) == null) ? "" : name;
        AccessibilityData accessibility2 = this.N.getData().getAccessibility();
        if (accessibility2 == null || (string = accessibility2.getAltTextCta()) == null) {
            string = T0().getString(y.action_open);
        }
        ObservableInt observableInt = this.y1;
        int i2 = this.f79298l;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        observableInt.f(numValueOf != null ? numValueOf.intValue() : Y0());
        ObservableInt observableInt2 = this.x1;
        int i3 = this.f79299m;
        Integer numValueOf2 = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf2 = null;
        }
        observableInt2.f(numValueOf2 != null ? numValueOf2.intValue() : -1);
        String name2 = data.getName();
        in.swiggy.android.apputils.configurablerating.b bVar2 = this.A0;
        if (bVar2 == null) {
            Intrinsics.l("configurableRatingUtil");
            throw null;
        }
        RatingAssetBracket ratingAssetBracketA = bVar2.a(value);
        String vegClassifier = data.getVegClassifier();
        LocationInfo locationInfo = data.getLocationInfo();
        String formattedAddress = locationInfo != null ? locationInfo.getFormattedAddress() : null;
        String costForTwo = data.getCostForTwo();
        LocationInfo locationInfo2 = data.getLocationInfo();
        String distanceString = locationInfo2 != null ? locationInfo2.getDistanceString() : null;
        in.swiggy.android.dls.c cVar = this.L;
        boolean zE = Intrinsics.e(data.getPromoted(), Boolean.TRUE);
        Float aspectRatio = data.getAspectRatio();
        in.swiggy.android.dls.a aVar3 = new in.swiggy.android.dls.a(str3, string);
        ObservableBoolean observableBoolean = this.A1;
        Boolean showBottomArc = data.getShowBottomArc();
        boolean z2 = this.O;
        DoTextInfoV2 doTextInfoV2 = triple != null ? (DoTextInfoV2) triple.f87271a : null;
        DoTextInfoV2 doTextInfoV3 = triple != null ? (DoTextInfoV2) triple.b : null;
        DoTextInfoV2 doTextInfoV4 = triple != null ? (DoTextInfoV2) triple.f87272c : null;
        String markerCommsText = data.getMarkerCommsText();
        IFeatureFlags iFeatureFlags = this.p0;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value2 = iFeatureFlags.getValue("enable_parallax_in_media_cards");
        if (value2 == null) {
            value2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value2, false)) {
            in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
            if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a(name2, value, ratingAssetBracketA, strB0, vegClassifier, formattedAddress, costForTwo, distanceString, arrayList3, cVar, zE, listR0, aspectRatio, showBottomArc, aVar, bVar, aVar3, observableBoolean, z2, doTextInfoV2, doTextInfoV3, doTextInfoV4, markerCommsText, z, arrayList, new l(this, 1));
    }

    public final int Y0() {
        return ((Number) this.p1.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.A1.f(true);
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        if (this.c1 == null) {
            return;
        }
        ((in.swiggy.android.mndutils.tooltip.b) this.C1.getF87262a()).a(this.g1, new l(this, 6));
    }

    public abstract String a1();

    @Override // in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.U1.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.A1.f(false);
        this.z.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
        z0();
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.f
    public final void c2(int i2, int i3) {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.c0;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iQ = com.google.android.play.core.appupdate.b.Q(i2, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.c0;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iQ2 = com.google.android.play.core.appupdate.b.Q(i3, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a);
        this.U.f(iQ);
        this.W.f(iQ2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.g1 = i2;
        if (i2 < 80) {
            z0();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        this.Q = i2;
        ObservableField observableField = this.z;
        if (i2 == 100) {
            observableField.f(LifeCycleVideoViewConstants.ON_APPEARED);
        } else {
            observableField.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
        }
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.c, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        io.reactivex.processors.b bVar = this.P;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.l(new in.swiggy.android.widget.rdg.compose.factory.b(26, new k(this, 1)), new in.swiggy.android.widget.dish.compose.factory.d(21, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(11)));
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.c, in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.c1 = null;
        this.e1 = null;
        this.T1 = null;
        in.swiggy.android.mndutils.tooltip.b bVar = (in.swiggy.android.mndutils.tooltip.b) this.C1.getF87262a();
        androidx.concurrent.futures.q qVar = bVar.p;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        bVar.p = null;
        super.onRelease();
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.a
    public final void q0(boolean z, boolean z2) {
        com.facebook.appevents.f fVar;
        this.Z = T0().a(v.shadow_ambient_2);
        T0().a(v.shadow_spot_2);
        com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
        com.facebook.appevents.f lVar2 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar3 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar4 = new com.google.android.material.shape.l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
        float fS = T0().s(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        float fS2 = T0().s(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        float fS3 = T0().s(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        if (z) {
            com.facebook.appevents.f fVarL = com.facebook.appevents.internal.e.l(0);
            aVar = new com.google.android.material.shape.a(fS3);
            com.facebook.appevents.f fVarL2 = com.facebook.appevents.internal.e.l(0);
            com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a(fS3);
            this.U.f(fS);
            fVar = fVarL;
            lVar2 = fVarL2;
            aVar2 = aVar5;
        } else {
            fVar = lVar;
        }
        ObservableFloat observableFloat = this.W;
        if (z2) {
            observableFloat.f(T0().s(in.swiggy.android.commonsui.ui.g.dimen_18dp));
            this.X.f(T0().s(in.swiggy.android.commonsui.ui.g.dimen_3dp));
        } else {
            observableFloat.f(fS2);
        }
        this.Y.f(true);
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = fVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar3;
        oVar.f22345h = aVar4;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        this.R.f(oVar);
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        return U0() != null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        Function0 function0;
        Lazy lazy = this.C1;
        in.swiggy.android.mndutils.tooltip.b bVar = (in.swiggy.android.mndutils.tooltip.b) lazy.getF87262a();
        androidx.concurrent.futures.q qVar = bVar.p;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        bVar.p = null;
        if (!((in.swiggy.android.mndutils.tooltip.b) lazy.getF87262a()).q || (function0 = this.e1) == null) {
            return;
        }
        function0.invoke();
    }
}
