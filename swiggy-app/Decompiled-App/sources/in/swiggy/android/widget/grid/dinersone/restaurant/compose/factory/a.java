package in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory;

import androidx.camera.core.impl.utils.executor.i;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.c;
import in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DinersoneRestaurantEntity f71816a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f71819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f71820f;

    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    public a(DinersoneRestaurantEntity dinersoneRestaurantEntity, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, ItemStyle itemStyle, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.apputils.configurablerating.b bVar, int i2) {
        c cVar;
        String formattedAddress;
        String str;
        String text;
        String distanceString;
        RatingAssetBracket ratingAssetBracketA;
        TextStyleV2 textStyleV2I0;
        dinersoneRestaurantEntity.getClass();
        b2Var.getClass();
        aVar3.getClass();
        this.f71816a = dinersoneRestaurantEntity;
        this.b = b2Var;
        this.f71817c = aVar3;
        this.f71818d = i2;
        DinersoneRestaurant data = dinersoneRestaurantEntity.getData();
        Media media = (Media) CollectionsKt.firstOrNull(data.getMediaFiles());
        String url = media != null ? media.getUrl() : null;
        Rating rating = data.getRating();
        String value = rating != null ? rating.getValue() : null;
        String str2 = (String) CollectionsKt.firstOrNull(data.getCuisines());
        String strB0 = "";
        String str3 = str2 == null ? "" : str2;
        LocalOfferInfoV3 offerInfoV3 = data.getOfferInfoV3();
        LocalOfferPresentationV2 vendorOffer = offerInfoV3 != null ? offerInfoV3.getVendorOffer() : null;
        if (vendorOffer == null || (title = vendorOffer.getTitle()) == null) {
            cVar = null;
        } else {
            String title = StringsKt.T(title) ? null : title;
            if (title == null) {
                cVar = null;
            } else {
                TextColor textColorC = e.c(vendorOffer.getTextColour(), "text_color_highest_emphasis_inverse");
                LabelFont fontName = vendorOffer.getFontName();
                if (fontName != null) {
                    DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(fontName, null);
                    dlsFontZ = dlsFontZ == DlsFont.NOT_FOUND ? null : dlsFontZ;
                    TextStyle textStyleL = dlsFontZ != null ? in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ) : null;
                    textStyleV2I0 = textStyleL != null ? com.facebook.appevents.c.I0(textStyleL) : i.l0(in.swiggy.android.instamart_widgets.di.b.b0(fontName, DlsFontV2.V2OverlineNeutralBold));
                    textStyleV2I0 = textStyleV2I0 == null ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV2I0;
                }
                cVar = new c(textColorC, textStyleV2I0, title);
            }
        }
        String id = data.getId();
        id = id == null ? "" : id;
        String link = dinersoneRestaurantEntity.getCta().getLink();
        String strConcat = id.concat(link == null ? "" : link);
        String name = data.getName();
        String str4 = name == null ? "" : name;
        RatingAssetBracket ratingAssetBracket = (value == null || (ratingAssetBracketA = bVar.a(value)) == null) ? RatingAssetBracket.GREY : ratingAssetBracketA;
        LocationInfo locationInfo = data.getLocationInfo();
        String str5 = (locationInfo == null || (distanceString = locationInfo.getDistanceString()) == null || StringsKt.T(distanceString)) ? null : distanceString;
        Boolean promoted = data.getPromoted();
        Boolean bool = Boolean.TRUE;
        boolean zE = Intrinsics.e(promoted, bool);
        boolean zE2 = Intrinsics.e(data.isFavourite(), bool);
        CornerRadius cornerRadius = itemStyle != null ? itemStyle.getCornerRadius() : null;
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.b bVar2 = cornerRadius == null ? new in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.b(12.0f, 12.0f, 12.0f, 12.0f) : new in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.b(cornerRadius.getTopLeft(), cornerRadius.getTopRight(), cornerRadius.getBottomRight(), cornerRadius.getBottomLeft());
        CTA secondaryCta = dinersoneRestaurantEntity.getSecondaryCta();
        String str6 = (secondaryCta == null || (text = secondaryCta.getText()) == null || StringsKt.T(text)) ? null : text;
        String name2 = data.getName();
        String str7 = name2 == null ? "" : name2;
        LocationInfo locationInfo2 = data.getLocationInfo();
        String distanceString2 = locationInfo2 != null ? locationInfo2.getDistanceString() : null;
        String str8 = cVar != null ? cVar.f71826a : null;
        AccessibilityData accessibility = dinersoneRestaurantEntity.getData().getAccessibility();
        String altText = accessibility != null ? accessibility.getAltText() : null;
        if (altText != null && !StringsKt.T(altText)) {
            String altText2 = accessibility.getAltText();
            if (altText2 != null) {
                str = altText2;
            }
            this.f71820f = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new d(strConcat, url, str4, value, ratingAssetBracket, str3, str5, cVar, zE, zE2, bVar2, str6, str, aVar, aVar2)));
        }
        LocationInfo locationInfo3 = dinersoneRestaurantEntity.getData().getLocationInfo();
        String str9 = (locationInfo3 == null || (formattedAddress = locationInfo3.getFormattedAddress()) == null || StringsKt.T(formattedAddress)) ? null : formattedAddress;
        String str10 = (distanceString2 == null || StringsKt.T(distanceString2)) ? null : distanceString2;
        String str11 = (value == null || StringsKt.T(value)) ? null : value;
        String str12 = !StringsKt.T(str3) ? str3 : null;
        String costForTwo = dinersoneRestaurantEntity.getData().getCostForTwo();
        strB0 = CollectionsKt.b0(x.v(new String[]{str7, str9, str10, str11, str12, (costForTwo == null || StringsKt.T(costForTwo)) ? null : costForTwo, (str8 == null || StringsKt.T(str8)) ? null : str8}), ", ", null, null, null, 62);
        str = strB0;
        this.f71820f = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new d(strConcat, url, str4, value, ratingAssetBracket, str3, str5, cVar, zE, zE2, bVar2, str6, str, aVar, aVar2)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f71820f;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String screenName;
        bVar.getClass();
        if (bVar instanceof in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.a) {
            DinersoneRestaurantEntity dinersoneRestaurantEntity = this.f71816a;
            AnalyticsData analyticsData = dinersoneRestaurantEntity.getAnalyticsData();
            if (analyticsData != null && (screenName = analyticsData.getScreenName()) != null && !StringsKt.T(screenName)) {
                String screenName2 = analyticsData.getScreenName();
                String clickObjectName = analyticsData.getClickObjectName();
                String value = analyticsData.getValue();
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() : this.f71818d;
                in.swiggy.android.analytics.interfaces.a aVar = this.f71817c;
                aVar.d(aVar.t(screenName2, clickObjectName, value, iIntValue));
            }
            String link = dinersoneRestaurantEntity.getCta().getLink();
            if (link != null) {
                this.b.f69854a.a(new h1(dinersoneRestaurantEntity.getCta().getType(), link, null, null, null, null, null, null, 252));
            }
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String screenName;
        if (this.f71819e) {
            return;
        }
        this.f71819e = true;
        AnalyticsData analyticsData = this.f71816a.getAnalyticsData();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null || StringsKt.T(screenName)) {
            return;
        }
        String screenName2 = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : this.f71818d;
        in.swiggy.android.analytics.interfaces.a aVar = this.f71817c;
        aVar.a(aVar.t(screenName2, impressionObjectName, value, iIntValue));
    }
}
