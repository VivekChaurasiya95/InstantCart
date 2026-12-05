package in.swiggy.android.widget_item_dinersone_restaurant;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.OfferType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class t extends c {
    public final DinersoneRestaurantEntity N;
    public final CTA O;
    public final int P;
    public final int Q;
    public final int R;
    public final String S;
    public final IFeatureFlags T;
    public in.swiggy.android.apputils.configurablerating.b U;
    public final Lazy V;
    public final ObservableInt W;
    public final ObservableInt X;
    public final ObservableBoolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(DinersoneRestaurantEntity dinersoneRestaurantEntity, CTA cta, int i2, int i3, int i4, int i5, in.swiggy.android.analytics.interfaces.a aVar, String str, int i6, String str2, DinersoneSectionType dinersoneSectionType, SharedPreferences sharedPreferences, in.swiggy.android.exoplayer.b bVar, IFeatureFlags iFeatureFlags) {
        super(dinersoneRestaurantEntity, i2, i3, i4, aVar, str, bVar);
        str.getClass();
        str2.getClass();
        dinersoneSectionType.getClass();
        this.N = dinersoneRestaurantEntity;
        this.O = cta;
        this.P = i4;
        this.Q = i5;
        this.R = i6;
        this.S = str2;
        this.T = iFeatureFlags;
        this.V = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 28));
        this.W = new ObservableInt(-1);
        this.X = new ObservableInt(-1);
        this.Y = new ObservableBoolean(false);
    }

    public static final in.swiggy.android.dls.imageloading.e X0(t tVar, String str) {
        if (str == null) {
            return null;
        }
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.a(tVar.P0(), BusinessLine.Dineout, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(tVar.M0(), 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 27));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a V0() {
        String name;
        String string;
        CTA cta;
        CTA cta2;
        DinersoneRestaurant dinersoneRestaurant;
        LocalOfferInfoV3 localOfferInfoV3;
        String logo;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        LabelFont font2;
        DlsFontV2 dlsFontV2B2;
        DlsFontV2 dlsFontV2B3;
        String logo2;
        String logo3;
        LabelFont font3;
        DlsFontV2 dlsFontV2B4;
        DlsFontV2 dlsFontV2B5;
        LocalOfferPresentationV2 vendorOffer;
        Q0().a();
        DinersoneRestaurantEntity dinersoneRestaurantEntity = this.N;
        DinersoneRestaurant data = dinersoneRestaurantEntity.getData();
        String str = (String) CollectionsKt.U(data.getCuisines());
        Rating rating = data.getRating();
        String value = rating != null ? rating.getValue() : null;
        LocalOfferInfoV3 offerInfoV3 = data.getOfferInfoV3();
        String title = (offerInfoV3 == null || (vendorOffer = offerInfoV3.getVendorOffer()) == null) ? null : vendorOffer.getTitle();
        AccessibilityData accessibility = dinersoneRestaurantEntity.getData().getAccessibility();
        String str2 = "";
        if ((accessibility == null || (name = accessibility.getAltText()) == null) && (name = dinersoneRestaurantEntity.getData().getName()) == null) {
            name = "";
        }
        AccessibilityData accessibility2 = dinersoneRestaurantEntity.getData().getAccessibility();
        if (accessibility2 == null || (string = accessibility2.getAltTextCta()) == null) {
            string = T0().getString(y.action_open);
        }
        int i2 = this.f79298l;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Y0();
        ObservableInt observableInt = this.X;
        observableInt.f(iIntValue);
        int i3 = this.f79299m;
        Integer numValueOf2 = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : -1;
        ObservableInt observableInt2 = this.W;
        observableInt2.f(iIntValue2);
        in.swiggy.android.dls.imageloading.e eVar = (in.swiggy.android.dls.imageloading.e) CollectionsKt.U(R0(Integer.valueOf(observableInt.b), Integer.valueOf(observableInt2.b)));
        final CTA cta3 = dinersoneRestaurantEntity.getCta();
        final int i4 = 0;
        cta3.setOnClick(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.analytics.impl.a aVar;
                int i5 = i4;
                CTA cta4 = cta3;
                t tVar = this.b;
                switch (i5) {
                    case 0:
                        tVar.d1(tVar.N);
                        tVar.a1(cta4);
                        break;
                    case 1:
                        DinersoneRestaurantEntity dinersoneRestaurantEntity2 = tVar.N;
                        tVar.d1(dinersoneRestaurantEntity2);
                        String id = dinersoneRestaurantEntity2.getData().getId();
                        if (id != null) {
                            if (StringsKt.T(id)) {
                                id = null;
                            }
                            if (id != null && (aVar = tVar.r) != null) {
                                aVar.e(id);
                            }
                        }
                        tVar.a1(cta4);
                        break;
                    default:
                        tVar.a1(cta4);
                        tVar.f69570a.d(tVar.f69570a.f(tVar.P + 1, tVar.o, "contextual-widget", "view-all-restaurants", JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("horizontal_postion", Integer.valueOf(tVar.R + 1)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, tVar.S))))));
                        break;
                }
                return Unit.f87273a;
            }
        });
        final CTA secondaryCta = dinersoneRestaurantEntity.getSecondaryCta();
        char c2 = 1;
        if (secondaryCta != null) {
            final char c3 = c2 == true ? 1 : 0;
            secondaryCta.setOnClick(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.s
                public final /* synthetic */ t b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    in.swiggy.android.analytics.impl.a aVar;
                    int i5 = c3;
                    CTA cta4 = secondaryCta;
                    t tVar = this.b;
                    switch (i5) {
                        case 0:
                            tVar.d1(tVar.N);
                            tVar.a1(cta4);
                            break;
                        case 1:
                            DinersoneRestaurantEntity dinersoneRestaurantEntity2 = tVar.N;
                            tVar.d1(dinersoneRestaurantEntity2);
                            String id = dinersoneRestaurantEntity2.getData().getId();
                            if (id != null) {
                                if (StringsKt.T(id)) {
                                    id = null;
                                }
                                if (id != null && (aVar = tVar.r) != null) {
                                    aVar.e(id);
                                }
                            }
                            tVar.a1(cta4);
                            break;
                        default:
                            tVar.a1(cta4);
                            tVar.f69570a.d(tVar.f69570a.f(tVar.P + 1, tVar.o, "contextual-widget", "view-all-restaurants", JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("horizontal_postion", Integer.valueOf(tVar.R + 1)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, tVar.S))))));
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            cta = secondaryCta;
        } else {
            cta = null;
        }
        final CTA cta4 = this.O;
        if (cta4 != null) {
            final int i5 = 2;
            cta4.setOnClick(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.s
                public final /* synthetic */ t b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    in.swiggy.android.analytics.impl.a aVar;
                    int i6 = i5;
                    CTA cta5 = cta4;
                    t tVar = this.b;
                    switch (i6) {
                        case 0:
                            tVar.d1(tVar.N);
                            tVar.a1(cta5);
                            break;
                        case 1:
                            DinersoneRestaurantEntity dinersoneRestaurantEntity2 = tVar.N;
                            tVar.d1(dinersoneRestaurantEntity2);
                            String id = dinersoneRestaurantEntity2.getData().getId();
                            if (id != null) {
                                if (StringsKt.T(id)) {
                                    id = null;
                                }
                                if (id != null && (aVar = tVar.r) != null) {
                                    aVar.e(id);
                                }
                            }
                            tVar.a1(cta5);
                            break;
                        default:
                            tVar.a1(cta5);
                            tVar.f69570a.d(tVar.f69570a.f(tVar.P + 1, tVar.o, "contextual-widget", "view-all-restaurants", JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("horizontal_postion", Integer.valueOf(tVar.R + 1)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, tVar.S))))));
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            cta2 = cta4;
        } else {
            cta2 = null;
        }
        this.Y.f(this.Q == this.R - 1 && cta2 != null);
        ArrayList arrayList = new ArrayList();
        LocalOfferInfoV3 offerInfoV4 = data.getOfferInfoV3();
        if (offerInfoV4 != null) {
            LocalOfferPresentationV2 vendorOffer2 = offerInfoV4.getVendorOffer();
            if (vendorOffer2 != null) {
                LogoCtx offerLogo = vendorOffer2.getOfferLogo();
                in.swiggy.android.dls.imageloading.e eVarX0 = X0(this, offerLogo != null ? offerLogo.getLogo() : null);
                OfferType offerType = OfferType.VENDOR_OFFER;
                String strM = defpackage.w.m(vendorOffer2.getTitle(), " ", vendorOffer2.getSubtitle());
                String subtext = vendorOffer2.getSubtext();
                String textColour = vendorOffer2.getTextColour();
                TextColor textColorC = (textColour == null || StringsKt.T(textColour)) ? null : in.swiggy.android.dlsutils.e.c(textColour, "text_color_high_emphasis");
                String bgColour = vendorOffer2.getBgColour();
                TextColor textColorC2 = (bgColour == null || StringsKt.T(bgColour)) ? null : in.swiggy.android.dlsutils.e.c(bgColour, "text_color_high_emphasis");
                LogoCtx offerLogo2 = vendorOffer2.getOfferLogo();
                String text = offerLogo2 != null ? offerLogo2.getText() : null;
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(P0(), false, null, null, false, false, 511);
                LogoCtx offerLogo3 = vendorOffer2.getOfferLogo();
                if (offerLogo3 == null || (logo3 = offerLogo3.getLogo()) == null) {
                    logo3 = "";
                }
                localOfferInfoV3 = offerInfoV4;
                dinersoneRestaurant = data;
                String strB = aVarB.b(Y0(), Y0(), logo3);
                LabelFont fontName = vendorOffer2.getFontName();
                TextStyleV2 textStyleV2L0 = (fontName == null || (dlsFontV2B5 = in.swiggy.android.instamart_widgets.di.b.b0(fontName, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B5);
                TextInfoV2 subTextStyle = vendorOffer2.getSubTextStyle();
                String color = subTextStyle != null ? subTextStyle.getColor() : null;
                TextColor textColorC3 = (color == null || StringsKt.T(color)) ? null : in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                TextInfoV2 subTextStyle2 = vendorOffer2.getSubTextStyle();
                arrayList.add(new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b(offerType, strM, eVarX0, subtext, textColorC3, (subTextStyle2 == null || (font3 = subTextStyle2.getFont()) == null || (dlsFontV2B4 = in.swiggy.android.instamart_widgets.di.b.b0(font3, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B4), textStyleV2L0, textColorC, textColorC2, text, strB, null, 6144));
            } else {
                localOfferInfoV3 = offerInfoV4;
                dinersoneRestaurant = data;
                LocalOfferPresentationV2 paymentOffer = localOfferInfoV3.getPaymentOffer();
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
                    TextStyleV2 textStyleV2L1 = (fontName2 == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(fontName2, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1);
                    TextInfoV2 subTextStyle3 = paymentOffer.getSubTextStyle();
                    String color2 = subTextStyle3 != null ? subTextStyle3.getColor() : null;
                    TextColor textColorC6 = (color2 == null || StringsKt.T(color2)) ? null : in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    TextInfoV2 subTextStyle4 = paymentOffer.getSubTextStyle();
                    arrayList.add(new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b(offerType2, strM2, eVarX1, subtext2, textColorC6, (subTextStyle4 == null || (font = subTextStyle4.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0), textStyleV2L1, textColorC4, textColorC5, text2, strB2, null, 6144));
                }
            }
            LocalOfferPresentationV2 couponOffer = localOfferInfoV3.getCouponOffer();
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
                if (offerLogo10 != null && (logo2 = offerLogo10.getLogo()) != null) {
                    str2 = logo2;
                }
                String strB3 = aVarB3.b(Y0(), Y0(), str2);
                LabelFont fontName3 = couponOffer.getFontName();
                TextStyleV2 textStyleV2L2 = (fontName3 == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(fontName3, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3);
                TextInfoV2 subTextStyle5 = couponOffer.getSubTextStyle();
                String color3 = subTextStyle5 != null ? subTextStyle5.getColor() : null;
                TextColor textColorC10 = (color3 == null || StringsKt.T(color3)) ? null : in.swiggy.android.dlsutils.e.c(color3, "text_color_high_emphasis");
                TextInfoV2 subTextStyle6 = couponOffer.getSubTextStyle();
                arrayList.add(new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b(offerType3, strM3, eVarX2, subtext3, textColorC10, (subTextStyle6 == null || (font2 = subTextStyle6.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2), textStyleV2L2, textColorC8, textColorC9, text3, strB3, textColorC7, 4096));
            }
        } else {
            dinersoneRestaurant = data;
        }
        String name2 = dinersoneRestaurant.getName();
        in.swiggy.android.apputils.configurablerating.b bVar = this.U;
        if (bVar == null) {
            Intrinsics.l("configurableRatingUtil");
            throw null;
        }
        RatingAssetBracket ratingAssetBracketA = bVar.a(value);
        LocationInfo locationInfo = dinersoneRestaurant.getLocationInfo();
        String distanceString = locationInfo != null ? locationInfo.getDistanceString() : null;
        LocationInfo locationInfo2 = dinersoneRestaurant.getLocationInfo();
        String formattedAddress = locationInfo2 != null ? locationInfo2.getFormattedAddress() : null;
        String costForTwo = dinersoneRestaurant.getCostForTwo();
        Boolean promoted = dinersoneRestaurant.getPromoted();
        boolean zBooleanValue = promoted != null ? promoted.booleanValue() : false;
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a(name, string);
        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
        IFeatureFlags iFeatureFlags = this.T;
        iFeatureFlags.getClass();
        return new in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a(name2, value, ratingAssetBracketA, str, distanceString, formattedAddress, costForTwo, arrayList, title, this.L, zBooleanValue, eVar, cta3, cta, aVar, cta2, o0.b(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_async_viewstub"), false)))));
    }

    public final int Y0() {
        return ((Number) this.V.getF87262a()).intValue();
    }

    public final void a1(CTA cta) {
        String type;
        if (cta == null || (type = cta.getType()) == null) {
            type = "deeplink";
        }
        String link = cta != null ? cta.getLink() : null;
        in.swiggy.android.listingkit.interfaces.k kVar = this.q;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, type, link, null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    public final void d1(DinersoneRestaurantEntity dinersoneRestaurantEntity) {
        boolean z;
        boolean z2;
        String str;
        String distanceString;
        String value;
        String subtitle;
        String string;
        String str2;
        String value2;
        AnalyticsData analyticsData;
        String context;
        String title;
        Map<String, String> extraData;
        String link = dinersoneRestaurantEntity.getCta().getLink();
        if (link == null || StringsKt.T(link)) {
            z = false;
        } else {
            try {
                String queryParameter = Uri.parse(link).getQueryParameter("subPage");
                if (queryParameter == null || !queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Exception unused) {
            }
        }
        CTA secondaryCta = dinersoneRestaurantEntity.getSecondaryCta();
        String link2 = secondaryCta != null ? secondaryCta.getLink() : null;
        if (link2 == null || StringsKt.T(link2)) {
            z2 = false;
        } else {
            try {
                String queryParameter2 = Uri.parse(link2).getQueryParameter("subPage");
                if (queryParameter2 == null || !queryParameter2.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Exception unused2) {
            }
        }
        LocalOfferInfoV3 offerInfoV3 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
        LocalOfferPresentationV2 vendorOffer = offerInfoV3 != null ? offerInfoV3.getVendorOffer() : null;
        DinersoneRestaurantType widgetType = dinersoneRestaurantEntity.getWidgetType();
        boolean z3 = widgetType == DinersoneRestaurantType.NEARBY_PAY_CX || widgetType == DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE;
        AnalyticsData analyticsData2 = dinersoneRestaurantEntity.getAnalyticsData();
        String clickObjectName = analyticsData2 != null ? analyticsData2.getClickObjectName() : null;
        DinersoneRestaurantType dinersoneRestaurantType = DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL;
        if (widgetType != dinersoneRestaurantType || clickObjectName == null || clickObjectName.length() <= 0) {
            if (z3) {
                String adTrackingId = dinersoneRestaurantEntity.getData().getAdTrackingId();
                clickObjectName = "click-rx".concat((adTrackingId == null || StringsKt.T(adTrackingId)) ? "" : "-ad");
            } else {
                clickObjectName = (z || z2) ? "scan-qr-paybill-btn" : "contextual-widget";
            }
        }
        String str3 = clickObjectName;
        DinersoneRestaurant data = dinersoneRestaurantEntity.getData();
        AnalyticsData analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
        if (analyticsData3 == null || (extraData = analyticsData3.getExtraData()) == null || (str = extraData.get("collection_id")) == null) {
            str = "";
        }
        String id = data.getId();
        if (id == null) {
            id = "";
        }
        String name = data.getName();
        if (name == null) {
            name = "";
        }
        LocationInfo locationInfo = data.getLocationInfo();
        if (locationInfo == null || (distanceString = locationInfo.getDistanceString()) == null) {
            distanceString = "";
        }
        Rating rating = data.getRating();
        if (rating == null || (value = rating.getValue()) == null) {
            value = "";
        }
        String str4 = (vendorOffer == null || (title = vendorOffer.getTitle()) == null) ? "" : title;
        if (vendorOffer == null || (subtitle = vendorOffer.getSubtitle()) == null) {
            subtitle = "";
        }
        boolean z4 = z3;
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, this.S);
        Pair pair2 = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, id);
        Pair pair3 = new Pair("restaurant_name", name);
        Pair pair4 = new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, distanceString);
        Pair pair5 = new Pair("rating", value);
        Pair pair6 = new Pair("offer", str4);
        Pair pair7 = new Pair("offer_count", subtitle);
        Pair pair8 = new Pair("wishlist", String.valueOf(data.isFavourite()));
        Pair pair9 = new Pair("collection_id", str);
        int i2 = this.P;
        Map mapG = p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("horizontal_position_of_rx", String.valueOf(i2)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, widgetType.name()));
        AnalyticsData analyticsData4 = dinersoneRestaurantEntity.getAnalyticsData();
        Map<String, String> extraData2 = analyticsData4 != null ? analyticsData4.getExtraData() : null;
        if (extraData2 == null) {
            extraData2 = p0.c();
        }
        LinkedHashMap linkedHashMapK = p0.k(mapG, extraData2);
        if (widgetType != dinersoneRestaurantType || (analyticsData = dinersoneRestaurantEntity.getAnalyticsData()) == null || (context = analyticsData.getContext()) == null || context.length() <= 0) {
            string = JSONObjectInstrumentation.toString(new JSONObject(linkedHashMapK));
        } else {
            AnalyticsData analyticsData5 = dinersoneRestaurantEntity.getAnalyticsData();
            string = analyticsData5 != null ? analyticsData5.getContext() : null;
        }
        if (z4) {
            str2 = id;
        } else {
            AnalyticsData analyticsData6 = dinersoneRestaurantEntity.getAnalyticsData();
            str2 = (analyticsData6 == null || (value2 = analyticsData6.getValue()) == null) ? "" : value2;
        }
        this.f69570a.d(this.f69570a.s(this.o, str3, str2, i2 + 1, string, linkedHashMapK));
    }
}
