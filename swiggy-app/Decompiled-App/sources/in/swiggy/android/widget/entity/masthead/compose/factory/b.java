package in.swiggy.android.widget.entity.masthead.compose.factory;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.BadgeData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.CallOutData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoStyle;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.OutLetTimingData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShapeEnum;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.entity.masthead.compose.kit.MastheadBadgeShape;
import in.swiggy.android.widget.entity.masthead.compose.kit.MastheadVariant;
import in.swiggy.android.widget.entity.masthead.compose.kit.d;
import in.swiggy.android.widget.entity.masthead.compose.kit.f;
import in.swiggy.android.widget.entity.masthead.compose.kit.g;
import in.swiggy.android.widget.entity.masthead.compose.kit.j;
import in.swiggy.android.widget.entity.masthead.compose.kit.k;
import in.swiggy.android.widget.entity.masthead.compose.kit.l;
import in.swiggy.android.widget.entity.masthead.compose.kit.m;
import in.swiggy.android.widget.entity.masthead.compose.kit.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71278a;
    public final EntityInfoWithMastheadData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f71279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f71281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f71282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f71283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f71284h;

    /* JADX WARN: Code duplicated, block: B:109:0x019e  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:219:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:221:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:223:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:285:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:286:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:288:0x03be  */
    /* JADX WARN: Code duplicated, block: B:289:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:294:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:299:0x03df  */
    /* JADX WARN: Code duplicated, block: B:304:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:309:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:314:0x040c  */
    /* JADX WARN: Code duplicated, block: B:319:0x041b  */
    /* JADX WARN: Code duplicated, block: B:324:0x0429  */
    /* JADX WARN: Code duplicated, block: B:329:0x0438  */
    /* JADX WARN: Code duplicated, block: B:334:0x0447  */
    /* JADX WARN: Code duplicated, block: B:340:0x0458  */
    /* JADX WARN: Code duplicated, block: B:379:0x0509  */
    /* JADX WARN: Code duplicated, block: B:382:0x0527  */
    /* JADX WARN: Code duplicated, block: B:383:0x0529  */
    /* JADX WARN: Code duplicated, block: B:386:0x0530  */
    /* JADX WARN: Code duplicated, block: B:387:0x0537  */
    /* JADX WARN: Code duplicated, block: B:390:0x053f  */
    /* JADX WARN: Code duplicated, block: B:391:0x0546  */
    /* JADX WARN: Code duplicated, block: B:396:0x0557  */
    /* JADX WARN: Code duplicated, block: B:399:0x055d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0562  */
    /* JADX WARN: Code duplicated, block: B:402:0x0566  */
    /* JADX WARN: Code duplicated, block: B:403:0x056b  */
    /* JADX WARN: Code duplicated, block: B:405:0x056f  */
    /* JADX WARN: Code duplicated, block: B:406:0x057a  */
    /* JADX WARN: Code duplicated, block: B:408:0x0580  */
    /* JADX WARN: Code duplicated, block: B:411:0x058d  */
    /* JADX WARN: Code duplicated, block: B:412:0x0592  */
    /* JADX WARN: Code duplicated, block: B:414:0x0595  */
    /* JADX WARN: Code duplicated, block: B:415:0x0598  */
    /* JADX WARN: Code duplicated, block: B:417:0x059c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:418:0x059e  */
    /* JADX WARN: Code duplicated, block: B:419:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:420:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:423:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:431:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:433:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:436:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:448:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:452:0x0608 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:453:0x060a  */
    /* JADX WARN: Code duplicated, block: B:454:0x060d  */
    /* JADX WARN: Code duplicated, block: B:455:0x0610 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:456:0x0612  */
    /* JADX WARN: Code duplicated, block: B:458:0x0619  */
    /* JADX WARN: Code duplicated, block: B:468:0x0634 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:469:0x0636  */
    /* JADX WARN: Code duplicated, block: B:473:0x063f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:474:0x0641  */
    /* JADX WARN: Code duplicated, block: B:476:0x0647  */
    /* JADX WARN: Code duplicated, block: B:484:0x065e  */
    /* JADX WARN: Code duplicated, block: B:486:0x0661  */
    /* JADX WARN: Code duplicated, block: B:487:0x0664  */
    /* JADX WARN: Code duplicated, block: B:494:0x0679  */
    /* JADX WARN: Code duplicated, block: B:502:0x0695  */
    /* JADX WARN: Code duplicated, block: B:504:0x0698  */
    /* JADX WARN: Code duplicated, block: B:505:0x069b  */
    /* JADX WARN: Code duplicated, block: B:512:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:515:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:517:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:529:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:534:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:541:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:551:0x071a  */
    public b(String str, EntityInfoWithMastheadData entityInfoWithMastheadData, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.apputils.configurablerating.b bVar) {
        MastheadVariant mastheadVariant;
        Object next;
        n nVar;
        Object obj;
        m mVar;
        j jVar;
        boolean z;
        AdditionalInfoData additionalInfo;
        CTA cta;
        TextInfoV2 subText;
        String entityName;
        CornerRadius cornerRadius;
        String str2;
        String str3;
        TextStyleV2 textStyleV2P;
        TextColor textColorO;
        TextStyleV2 textStyleV2P2;
        TextColor textColorO2;
        TextStyleV2 textStyleV2P3;
        TextColor textColorO3;
        TextStyleV2 textStyleV2P4;
        TextColor textColorO4;
        TextStyleV2 textStyleV2P5;
        TextColor textColorO5;
        String strM;
        l lVar;
        TextInfoV2 subText2;
        TextInfoV2 subText3;
        TextInfoV2 text;
        TextInfoV2 text2;
        TextInfoV2 subText4;
        TextInfoV2 subText5;
        TextInfoV2 text3;
        TextInfoV2 text4;
        TextInfoV2 titleV2;
        TextInfoV2 titleV3;
        ActionButtonData actionButtonData;
        List<CTA> actionList;
        AdditionalInfoData additionalInfo2;
        CTA cta2;
        TextInfoV2 subText6;
        TextInfoV2 text5;
        AdditionalInfoData additionalInfo3;
        CTA cta3;
        TextInfoV2 subText7;
        TextInfoV2 text6;
        TextInfoV2 titleV4;
        TextInfoV2 text7;
        float bottomLeft;
        float value;
        float f2;
        boolean z2;
        CTA galleryCta;
        String link;
        CTA galleryCta2;
        String type;
        String containerColor;
        float topLeft;
        float topRight;
        float bottomRight;
        m mVar2;
        String entityName2;
        String str4;
        String str5;
        String secondaryText;
        LocationInfo locationInfo;
        AdditionalInfoData additionalInfo4;
        CTA cta4;
        CtaMetaInfo meta;
        String ctaImage;
        String vegClassifier;
        String strM2;
        String str6;
        String str7;
        String title;
        String str8;
        String color;
        String title2;
        String str9;
        String color2;
        m mVar3;
        boolean z3;
        String navigationUrl;
        boolean z4;
        boolean z5;
        ActionButtonData actionButtonData2;
        List<CTA> actionList2;
        LocationInfo locationInfo2;
        TimingsInfoData timingsInfo;
        OutLetTimingData outletTiming;
        String title3;
        TimingsInfoData timingsInfo2;
        TextInfoV2 message;
        TimingsInfoData timingsInfo3;
        TextInfoV2 message2;
        TimingsInfoData timingsInfo4;
        TextInfoV2 status;
        TimingsInfoData timingsInfo5;
        TextInfoV2 status2;
        EntityShortInfoStyle transformedStyle;
        Dimension height;
        EntityShortInfoStyle transformedStyle2;
        EntityShortInfoStyle transformedStyle3;
        CallOutData callOut;
        MastheadBadgeShape mastheadBadgeShape;
        Rating rating;
        List<String> cuisines;
        LocationInfo locationInfo3;
        LocationInfo locationInfo4;
        entityInfoWithMastheadData.getClass();
        b2Var.getClass();
        aVar.getClass();
        this.f71278a = str;
        this.b = entityInfoWithMastheadData;
        this.f71279c = b2Var;
        this.f71280d = aVar;
        this.f71281e = bVar;
        EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
        Integer numValueOf = info != null ? Integer.valueOf(info.getMastHeadEntityType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            mastheadVariant = MastheadVariant.VOUCHER;
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            mastheadVariant = MastheadVariant.EVENT;
        } else if (numValueOf != null && numValueOf.intValue() == 4) {
            mastheadVariant = MastheadVariant.EVENT_V2;
        } else {
            mastheadVariant = (numValueOf != null && numValueOf.intValue() == 5) ? MastheadVariant.EVENT_V3 : MastheadVariant.RESTAURANT;
        }
        MastheadVariant mastheadVariant2 = mastheadVariant;
        boolean z6 = mastheadVariant2 == MastheadVariant.VOUCHER;
        boolean z7 = mastheadVariant2 == MastheadVariant.EVENT_V3;
        boolean z8 = mastheadVariant2 == MastheadVariant.EVENT || mastheadVariant2 == MastheadVariant.EVENT_V2 || z7;
        Iterator<T> it = entityInfoWithMastheadData.getMediaFiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Media) next).getType(), "VIDEO"));
        Media media = (Media) next;
        if (media != null) {
            VideoCard videoCardInfo = media.getVideoCardInfo();
            boolean mute = videoCardInfo != null ? videoCardInfo.getMute() : true;
            String url = media.getUrl();
            String str10 = url == null ? "" : url;
            Media placeholder = media.getPlaceholder();
            String url2 = placeholder != null ? placeholder.getUrl() : null;
            String str11 = url2 == null ? "" : url2;
            VideoCard videoCardInfo2 = media.getVideoCardInfo();
            nVar = new n(str10, str11, mute, mute, videoCardInfo2 != null ? videoCardInfo2.getAutoPlay() : false);
        } else {
            nVar = null;
        }
        if (nVar != null) {
            obj = EmptyList.f87280a;
        } else {
            List<Media> mediaFiles = entityInfoWithMastheadData.getMediaFiles();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = mediaFiles.iterator();
            while (it2.hasNext()) {
                String url3 = ((Media) it2.next()).getUrl();
                if (url3 != null) {
                    arrayList.add(url3);
                }
            }
            obj = arrayList;
        }
        String distanceString = (info == null || (locationInfo4 = info.getLocationInfo()) == null) ? null : locationInfo4.getDistanceString();
        String formattedAddress = (info == null || (locationInfo3 = info.getLocationInfo()) == null) ? null : locationInfo3.getFormattedAddress();
        String strB0 = (info == null || (cuisines = info.getCuisines()) == null) ? null : CollectionsKt.b0(cuisines, ", ", null, null, null, 62);
        if (info == null || (rating = info.getRating()) == null) {
            mVar = null;
        } else {
            String value2 = rating.getValue();
            rating = (value2 == null || StringsKt.T(value2)) ? null : rating;
            if (rating != null) {
                mVar = new m(rating.getValue(), rating.getDescription(), rating.getIcon(), Intrinsics.e(rating.getStyle(), "RATING_STYLE_V2"), this.f71281e.a(rating.getValue()).name());
            } else {
                mVar = null;
            }
        }
        if (info == null || !info.getHasCallOutData() || (callOut = info.getCallOut()) == null) {
            jVar = null;
        } else {
            BadgeData badge = callOut.getBadge();
            String creativeId = badge != null ? badge.getCreativeId() : null;
            ShapeEnum shapeEnum = badge != null ? badge.getShapeEnum() : null;
            int i2 = shapeEnum == null ? -1 : a.f71277a[shapeEnum.ordinal()];
            if (i2 != 1) {
                mastheadBadgeShape = i2 != 2 ? MastheadBadgeShape.INVALID : MastheadBadgeShape.HEXAGON;
            } else {
                mastheadBadgeShape = MastheadBadgeShape.CIRCLE;
            }
            MastheadBadgeShape mastheadBadgeShape2 = mastheadBadgeShape;
            String backgroundColour = badge != null ? badge.getBackgroundColour() : null;
            List<String> borderGradient = badge != null ? badge.getBorderGradient() : null;
            List<String> list = borderGradient == null ? EmptyList.f87280a : borderGradient;
            TextInfoV2 callOutText = callOut.getCallOutText();
            String title4 = callOutText != null ? callOutText.getTitle() : null;
            String str12 = title4 == null ? "" : title4;
            TextInfoV2 callOutText2 = callOut.getCallOutText();
            jVar = new j(creativeId, mastheadBadgeShape2, backgroundColour, list, str12, e.c(callOutText2 != null ? callOutText2.getColor() : null, "sub_brands_dine_cash_primary"), callOut.getCallOutBackgroundColor(), callOut.getCalloutTextAnimationType() == AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT, (badge != null ? badge.getBadgeAnimationType() : null) == AnimationType.ANIMATION_TYPE_EASE_IN);
        }
        CornerRadius containerCornerRadius = (info == null || (transformedStyle3 = info.getTransformedStyle()) == null) ? null : transformedStyle3.getContainerCornerRadius();
        CornerRadius cornerRadius2 = entityInfoWithMastheadData.getCornerRadius();
        if (mastheadVariant2 == MastheadVariant.EVENT_V2 || z7) {
            LocationInfo locationInfo5 = info != null ? info.getLocationInfo() : null;
            TimingsInfoData timingsInfo6 = info != null ? info.getTimingsInfo() : null;
            String title5 = (locationInfo5 == null || (text7 = locationInfo5.getText()) == null) ? null : text7.getTitle();
            if (title5 == null || title5.length() == 0) {
                String title6 = (locationInfo5 == null || (subText = locationInfo5.getSubText()) == null) ? null : subText.getTitle();
                if (title6 == null || title6.length() == 0) {
                    String text8 = (locationInfo5 == null || (additionalInfo = locationInfo5.getAdditionalInfo()) == null || (cta = additionalInfo.getCta()) == null) ? null : cta.getText();
                    if (text8 == null || text8.length() == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            if (info == null || (titleV4 = info.getTitleV2()) == null || (entityName = titleV4.getTitle()) == null) {
                if (info != null) {
                    entityName = info.getEntityName();
                } else {
                    entityName = null;
                }
                if (entityName == null) {
                    entityName = "";
                }
            } else {
                entityName = StringsKt.T(entityName) ? null : entityName;
                if (entityName == null) {
                    if (info != null) {
                        entityName = info.getEntityName();
                    } else {
                        entityName = null;
                    }
                    if (entityName == null) {
                        entityName = "";
                    }
                }
            }
            String iconUrl = timingsInfo6 != null ? timingsInfo6.getIconUrl() : null;
            String title7 = (timingsInfo6 == null || (text6 = timingsInfo6.getText()) == null) ? null : text6.getTitle();
            String title8 = (timingsInfo6 == null || (subText7 = timingsInfo6.getSubText()) == null) ? null : subText7.getTitle();
            String text9 = (timingsInfo6 == null || (additionalInfo3 = timingsInfo6.getAdditionalInfo()) == null || (cta3 = additionalInfo3.getCta()) == null) ? null : cta3.getText();
            String iconUrl2 = locationInfo5 != null ? locationInfo5.getIconUrl() : null;
            String title9 = (locationInfo5 == null || (text5 = locationInfo5.getText()) == null) ? null : text5.getTitle();
            String title10 = (locationInfo5 == null || (subText6 = locationInfo5.getSubText()) == null) ? null : subText6.getTitle();
            String text10 = (locationInfo5 == null || (additionalInfo2 = locationInfo5.getAdditionalInfo()) == null || (cta2 = additionalInfo2.getCta()) == null) ? null : cta2.getText();
            String navigationUrl2 = locationInfo5 != null ? locationInfo5.getNavigationUrl() : null;
            boolean z9 = !(navigationUrl2 == null || navigationUrl2.length() == 0);
            if (info == null || (actionButtonData = info.getActionButtonData()) == null || (actionList = actionButtonData.getActionList()) == null) {
                cornerRadius = containerCornerRadius;
            } else {
                cornerRadius = containerCornerRadius;
                boolean z10 = actionList.isEmpty() ^ true;
                if (z7) {
                    str2 = "scenes_revamp/direction_dark_upd.png";
                } else {
                    str2 = null;
                }
                if (z7) {
                    str3 = "scenes_revamp/call_dark_upd.png";
                } else {
                    str3 = null;
                }
                if (info != null || (titleV3 = info.getTitleV2()) == null) {
                    textStyleV2P = null;
                } else {
                    textStyleV2P = p(titleV3);
                }
                if (info != null || (titleV2 = info.getTitleV2()) == null) {
                    textColorO = null;
                } else {
                    textColorO = o(titleV2);
                }
                if (timingsInfo6 != null || (text4 = timingsInfo6.getText()) == null) {
                    textStyleV2P2 = null;
                } else {
                    textStyleV2P2 = p(text4);
                }
                if (timingsInfo6 != null || (text3 = timingsInfo6.getText()) == null) {
                    textColorO2 = null;
                } else {
                    textColorO2 = o(text3);
                }
                if (timingsInfo6 != null || (subText5 = timingsInfo6.getSubText()) == null) {
                    textStyleV2P3 = null;
                } else {
                    textStyleV2P3 = p(subText5);
                }
                if (timingsInfo6 != null || (subText4 = timingsInfo6.getSubText()) == null) {
                    textColorO3 = null;
                } else {
                    textColorO3 = o(subText4);
                }
                if (locationInfo5 != 0 || (text2 = locationInfo5.getText()) == null) {
                    textStyleV2P4 = null;
                } else {
                    textStyleV2P4 = p(text2);
                }
                if (locationInfo5 != 0 || (text = locationInfo5.getText()) == null) {
                    textColorO4 = null;
                } else {
                    textColorO4 = o(text);
                }
                if (locationInfo5 != 0 || (subText3 = locationInfo5.getSubText()) == null) {
                    textStyleV2P5 = null;
                } else {
                    textStyleV2P5 = p(subText3);
                }
                if (locationInfo5 != 0 || (subText2 = locationInfo5.getSubText()) == null) {
                    textColorO5 = null;
                } else {
                    textColorO5 = o(subText2);
                }
                TextColor textColor = textColorO3;
                String str13 = title8;
                String str14 = title10;
                String str15 = str2;
                TextColor textColor2 = textColorO;
                TextStyleV2 textStyleV2 = textStyleV2P3;
                TextColor textColor3 = textColorO4;
                TextColor textColor4 = textColorO5;
                strM = distanceString;
                lVar = new l(entityName, iconUrl, title7, str13, text9, iconUrl2, title9, str14, text10, z, z9, z10, str15, str3, z7, textStyleV2P, textColor2, textStyleV2P2, textColorO2, textStyleV2, textColor, textStyleV2P4, textColor3, textStyleV2P5, textColor4);
            }
            if (z7) {
                str2 = "scenes_revamp/direction_dark_upd.png";
            } else {
                str2 = null;
            }
            if (z7) {
                str3 = "scenes_revamp/call_dark_upd.png";
            } else {
                str3 = null;
            }
            if (info != null) {
                textStyleV2P = null;
            } else {
                textStyleV2P = null;
            }
            if (info != null) {
                textColorO = null;
            } else {
                textColorO = null;
            }
            if (timingsInfo6 != null) {
                textStyleV2P2 = null;
            } else {
                textStyleV2P2 = null;
            }
            if (timingsInfo6 != null) {
                textColorO2 = null;
            } else {
                textColorO2 = null;
            }
            if (timingsInfo6 != null) {
                textStyleV2P3 = null;
            } else {
                textStyleV2P3 = null;
            }
            if (timingsInfo6 != null) {
                textColorO3 = null;
            } else {
                textColorO3 = null;
            }
            if (locationInfo5 != 0) {
                textStyleV2P4 = null;
            } else {
                textStyleV2P4 = null;
            }
            if (locationInfo5 != 0) {
                textColorO4 = null;
            } else {
                textColorO4 = null;
            }
            if (locationInfo5 != 0) {
                textStyleV2P5 = null;
            } else {
                textStyleV2P5 = null;
            }
            if (locationInfo5 != 0) {
                textColorO5 = null;
            } else {
                textColorO5 = null;
            }
            TextColor textColor5 = textColorO3;
            String str16 = title8;
            String str17 = title10;
            String str18 = str2;
            TextColor textColor6 = textColorO;
            TextStyleV2 textStyleV3 = textStyleV2P3;
            TextColor textColor7 = textColorO4;
            TextColor textColor8 = textColorO5;
            strM = distanceString;
            lVar = new l(entityName, iconUrl, title7, str16, text9, iconUrl2, title9, str17, text10, z, z9, z10, str18, str3, z7, textStyleV2P, textColor6, textStyleV2P2, textColorO2, textStyleV3, textColor5, textStyleV2P4, textColor7, textStyleV2P5, textColor8);
        } else {
            cornerRadius = containerCornerRadius;
            strM = distanceString;
            lVar = null;
        }
        String str19 = this.f71278a;
        AutoscrollConfig autoScrollConfig = entityInfoWithMastheadData.getAutoScrollConfig();
        int durationInSec = autoScrollConfig != null ? autoScrollConfig.getDurationInSec() : 0;
        FavouriteItemStyle dimensionItemStyle = (info == null || (transformedStyle2 = info.getTransformedStyle()) == null) ? null : transformedStyle2.getDimensionItemStyle();
        if (dimensionItemStyle != null && (height = dimensionItemStyle.getHeight()) != null) {
            DimensionType type2 = height.getType();
            bottomLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (type2 == DimensionType.TYPE_RELATIVE) {
                int i3 = a.b[height.getReference().ordinal()];
                if (i3 == 1) {
                    value = height.getValue();
                } else if (i3 == 2) {
                    float value3 = dimensionItemStyle.getWidth().getValue();
                    Float fValueOf = value3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(value3);
                    value = height.getValue() / (fValueOf != null ? fValueOf.floatValue() : 1.0f);
                }
            }
            if (!z6 || z7) {
                f2 = bottomLeft;
            } else {
                f2 = z8 ? 0.27f : 0.45f;
            }
            k kVar = new k(cornerRadius2.getTopLeft(), cornerRadius2.getTopRight(), cornerRadius2.getBottomRight(), cornerRadius2.getBottomLeft());
            if (obj.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            galleryCta = entityInfoWithMastheadData.getGalleryCta();
            if (galleryCta != null) {
                link = galleryCta.getLink();
            } else {
                link = null;
            }
            galleryCta2 = entityInfoWithMastheadData.getGalleryCta();
            if (galleryCta2 != null) {
                type = galleryCta2.getType();
            } else {
                type = null;
            }
            if (info != null || (transformedStyle = info.getTransformedStyle()) == null) {
                containerColor = null;
            } else {
                containerColor = transformedStyle.getContainerColor();
            }
            if (cornerRadius != null) {
                topLeft = cornerRadius.getTopLeft();
            } else {
                topLeft = bottomLeft;
            }
            if (cornerRadius != null) {
                topRight = cornerRadius.getTopRight();
            } else {
                topRight = bottomLeft;
            }
            if (cornerRadius != null) {
                bottomRight = cornerRadius.getBottomRight();
            } else {
                bottomRight = bottomLeft;
            }
            bottomLeft = cornerRadius != null ? cornerRadius.getBottomLeft() : bottomLeft;
            mVar2 = mVar;
            k kVar2 = new k(topLeft, topRight, bottomRight, bottomLeft);
            if (info != 0) {
                entityName2 = info.getEntityName();
            } else {
                entityName2 = null;
            }
            if (entityName2 == null) {
                str4 = "";
            } else {
                str4 = entityName2;
            }
            if (z8 != 0) {
                if (strM != null || strM.length() == 0) {
                    str5 = formattedAddress;
                } else {
                    str5 = formattedAddress;
                    if (str5 != null && str5.length() != 0) {
                        strM = w.m(strM, " · ", str5);
                    }
                    secondaryText = strM;
                }
                if (strM != null || strM.length() == 0) {
                    strM = str5;
                }
                secondaryText = strM;
            } else if (info != 0) {
                secondaryText = info.getSecondaryText();
                str5 = formattedAddress;
            } else {
                str5 = formattedAddress;
                secondaryText = null;
            }
            if (z8 == 0 || info == 0 || (locationInfo = info.getLocationInfo()) == null || (additionalInfo4 = locationInfo.getAdditionalInfo()) == null || (cta4 = additionalInfo4.getCta()) == null || (meta = cta4.getMeta()) == null) {
                ctaImage = null;
            } else {
                ctaImage = meta.getCtaImage();
            }
            if (z8 == 0 || info == 0) {
                vegClassifier = null;
            } else {
                vegClassifier = info.getVegClassifier();
            }
            if (z8 != 0) {
                if (info != 0) {
                    strM2 = info.getCostForTwo();
                } else {
                    strM2 = null;
                }
                str6 = strB0;
                if (str6 == null && !StringsKt.T(str6) && strM2 != null && !StringsKt.T(strM2)) {
                    strM2 = w.m(str6, " | ", strM2);
                } else if (str6 == null && !StringsKt.T(str6)) {
                    strM2 = str6;
                } else if (strM2 != null || StringsKt.T(strM2)) {
                    strM2 = "";
                }
                str7 = strM2;
            } else if (str5 == null) {
                str7 = "";
            } else {
                str7 = str5;
            }
            if (info != 0 || (timingsInfo5 = info.getTimingsInfo()) == null || (status2 = timingsInfo5.getStatus()) == null) {
                title = null;
            } else {
                title = status2.getTitle();
            }
            if (title == null) {
                str8 = "";
            } else {
                str8 = title;
            }
            if (info != 0 || (timingsInfo4 = info.getTimingsInfo()) == null || (status = timingsInfo4.getStatus()) == null) {
                color = null;
            } else {
                color = status.getColor();
            }
            TextColor textColorC = e.c(color, "color_positive");
            TextStyleV2 textStyleV4 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            if (info != 0 || (timingsInfo3 = info.getTimingsInfo()) == null || (message2 = timingsInfo3.getMessage()) == null) {
                title2 = null;
            } else {
                title2 = message2.getTitle();
            }
            if (title2 == null) {
                str9 = "";
            } else {
                str9 = title2;
            }
            if (info != 0 || (timingsInfo2 = info.getTimingsInfo()) == null || (message = timingsInfo2.getMessage()) == null) {
                color2 = null;
            } else {
                color2 = message.getColor();
            }
            TextColor textColorC2 = e.c(color2, "text_color_med_emphasis");
            TextStyleV2 textStyleV5 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            if (z8 != 0) {
                mVar3 = null;
            } else {
                mVar3 = mVar2;
            }
            boolean z11 = !z8;
            if (info != 0 || (timingsInfo = info.getTimingsInfo()) == null || (outletTiming = timingsInfo.getOutletTiming()) == null || (title3 = outletTiming.getTitle()) == null || title3.length() <= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (info != 0 || (locationInfo2 = info.getLocationInfo()) == null) {
                navigationUrl = null;
            } else {
                navigationUrl = locationInfo2.getNavigationUrl();
            }
            if (navigationUrl != null || navigationUrl.length() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z12 = !z4;
            if (info != 0 || (actionButtonData2 = info.getActionButtonData()) == null || (actionList2 = actionButtonData2.getActionList()) == null || !(!actionList2.isEmpty())) {
                z5 = false;
            } else {
                z5 = true;
            }
            q0 q0VarA = i.a(new in.swiggy.android.widget.entity.masthead.compose.kit.i(str19, mastheadVariant2, obj, durationInSec, false, 280.0f, value, kVar, f2, z2, link, type, nVar, containerColor, kVar2, str4, secondaryText, ctaImage, vegClassifier, str7, str8, textColorC, textStyleV4, str9, textColorC2, textStyleV5, mVar3, z11, z3, z12, z5, jVar, lVar));
            this.f71283g = q0VarA;
            this.f71284h = i.d(q0VarA);
        }
        bottomLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        value = bottomLeft;
        if (z6) {
            f2 = bottomLeft;
        } else {
            f2 = bottomLeft;
        }
        k kVar3 = new k(cornerRadius2.getTopLeft(), cornerRadius2.getTopRight(), cornerRadius2.getBottomRight(), cornerRadius2.getBottomLeft());
        if (obj.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        galleryCta = entityInfoWithMastheadData.getGalleryCta();
        if (galleryCta != null) {
            link = galleryCta.getLink();
        } else {
            link = null;
        }
        galleryCta2 = entityInfoWithMastheadData.getGalleryCta();
        if (galleryCta2 != null) {
            type = galleryCta2.getType();
        } else {
            type = null;
        }
        if (info != null) {
            containerColor = null;
        } else {
            containerColor = null;
        }
        if (cornerRadius != null) {
            topLeft = cornerRadius.getTopLeft();
        } else {
            topLeft = bottomLeft;
        }
        if (cornerRadius != null) {
            topRight = cornerRadius.getTopRight();
        } else {
            topRight = bottomLeft;
        }
        if (cornerRadius != null) {
            bottomRight = cornerRadius.getBottomRight();
        } else {
            bottomRight = bottomLeft;
        }
        if (cornerRadius != null) {
        }
        mVar2 = mVar;
        k kVar4 = new k(topLeft, topRight, bottomRight, bottomLeft);
        if (info != 0) {
            entityName2 = info.getEntityName();
        } else {
            entityName2 = null;
        }
        if (entityName2 == null) {
            str4 = "";
        } else {
            str4 = entityName2;
        }
        if (z8 != 0) {
            if (strM != null) {
                str5 = formattedAddress;
                if (strM != null) {
                    strM = str5;
                } else {
                    strM = str5;
                }
            } else {
                str5 = formattedAddress;
                if (strM != null) {
                    strM = str5;
                } else {
                    strM = str5;
                }
            }
            secondaryText = strM;
        } else if (info != 0) {
            secondaryText = info.getSecondaryText();
            str5 = formattedAddress;
        } else {
            str5 = formattedAddress;
            secondaryText = null;
        }
        if (z8 == 0) {
            ctaImage = null;
        } else {
            ctaImage = meta.getCtaImage();
        }
        if (z8 == 0) {
            vegClassifier = null;
        } else {
            vegClassifier = info.getVegClassifier();
        }
        if (z8 != 0) {
            if (info != 0) {
                strM2 = info.getCostForTwo();
            } else {
                strM2 = null;
            }
            str6 = strB0;
            if (str6 == null) {
                if (str6 == null) {
                    if (strM2 != null) {
                        strM2 = "";
                    } else {
                        strM2 = "";
                    }
                } else if (strM2 != null) {
                    strM2 = "";
                } else {
                    strM2 = "";
                }
            } else if (str6 == null) {
                if (strM2 != null) {
                    strM2 = "";
                } else {
                    strM2 = "";
                }
            } else if (strM2 != null) {
                strM2 = "";
            } else {
                strM2 = "";
            }
            str7 = strM2;
        } else if (str5 == null) {
            str7 = "";
        } else {
            str7 = str5;
        }
        if (info != 0) {
            title = null;
        } else {
            title = null;
        }
        if (title == null) {
            str8 = "";
        } else {
            str8 = title;
        }
        if (info != 0) {
            color = null;
        } else {
            color = null;
        }
        TextColor textColorC3 = e.c(color, "color_positive");
        TextStyleV2 textStyleV6 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        if (info != 0) {
            title2 = null;
        } else {
            title2 = null;
        }
        if (title2 == null) {
            str9 = "";
        } else {
            str9 = title2;
        }
        if (info != 0) {
            color2 = null;
        } else {
            color2 = null;
        }
        TextColor textColorC4 = e.c(color2, "text_color_med_emphasis");
        TextStyleV2 textStyleV7 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
        if (z8 != 0) {
            mVar3 = null;
        } else {
            mVar3 = mVar2;
        }
        boolean z13 = !z8;
        if (info != 0) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (info != 0) {
            navigationUrl = null;
        } else {
            navigationUrl = null;
        }
        if (navigationUrl != null) {
            z4 = true;
        } else {
            z4 = true;
        }
        boolean z14 = !z4;
        if (info != 0) {
            z5 = false;
        } else {
            z5 = false;
        }
        q0 q0VarA2 = i.a(new in.swiggy.android.widget.entity.masthead.compose.kit.i(str19, mastheadVariant2, obj, durationInSec, false, 280.0f, value, kVar3, f2, z2, link, type, nVar, containerColor, kVar4, str4, secondaryText, ctaImage, vegClassifier, str7, str8, textColorC3, textStyleV6, str9, textColorC4, textStyleV7, mVar3, z13, z3, z14, z5, jVar, lVar));
        this.f71283g = q0VarA2;
        this.f71284h = i.d(q0VarA2);
    }

    public static TextColor o(TextInfoV2 textInfoV2) {
        String color = textInfoV2.getColor();
        if (color != null) {
            if (StringsKt.T(color)) {
                color = null;
            }
            if (color != null) {
                return e.c(color, "text_color_highest_emphasis");
            }
        }
        return null;
    }

    public static TextStyleV2 p(TextInfoV2 textInfoV2) {
        LabelFont font = textInfoV2.getFont();
        if (font == null) {
            return null;
        }
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font, null);
        if (dlsFontZ == DlsFont.NOT_FOUND) {
            dlsFontZ = null;
        }
        TextStyle textStyleL = dlsFontZ != null ? in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ) : null;
        return textStyleL != null ? com.facebook.appevents.c.I0(textStyleL) : androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(font, null));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f71284h;
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0138  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        n nVar;
        String clickObjectName;
        String strI;
        String value;
        LocationInfo locationInfo;
        AdditionalInfoData additionalInfo;
        CTA cta;
        String link;
        LocationInfo locationInfo2;
        AdditionalInfoData additionalInfo2;
        LocationInfo locationInfo3;
        String navigationUrl;
        String link2;
        String type;
        bVar.getClass();
        boolean z = bVar instanceof d;
        b2 b2Var = this.f71279c;
        String str = "deeplink";
        EntityInfoWithMastheadData entityInfoWithMastheadData = this.b;
        if (z) {
            CTA galleryCta = entityInfoWithMastheadData.getGalleryCta();
            if (galleryCta != null && (link2 = galleryCta.getLink()) != null) {
                String str2 = !StringsKt.T(link2) ? link2 : null;
                if (str2 != null) {
                    CTA galleryCta2 = entityInfoWithMastheadData.getGalleryCta();
                    if (galleryCta2 != null && (type = galleryCta2.getType()) != null && type.length() != 0) {
                        str = type;
                    }
                    b2Var.f69854a.a(new h1(str, str2, null, null, null, null, null, null, 252));
                }
            }
            g("entity_image_view_gallery");
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.entity.masthead.compose.kit.c) {
            EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
            if (info != null && (locationInfo3 = info.getLocationInfo()) != null && (navigationUrl = locationInfo3.getNavigationUrl()) != null) {
                String str3 = !StringsKt.T(navigationUrl) ? navigationUrl : null;
                if (str3 != null) {
                    b2Var.f69854a.a(new h1(CTAData.TYPE_MAPS_DIRECTION, str3, null, null, null, null, null, null, 252));
                }
            }
            h("direction");
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.entity.masthead.compose.kit.b) {
            h("call");
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.entity.masthead.compose.kit.e) {
            h("operational_timing");
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.entity.masthead.compose.kit.a) {
            EntityShortInfoData info2 = entityInfoWithMastheadData.getInfo();
            CTA cta2 = (info2 == null || (locationInfo2 = info2.getLocationInfo()) == null || (additionalInfo2 = locationInfo2.getAdditionalInfo()) == null) ? null : additionalInfo2.getCta();
            if (cta2 != null && (link = cta2.getLink()) != null) {
                String str4 = !StringsKt.T(link) ? link : null;
                if (str4 != null) {
                    String type2 = cta2.getType();
                    if (type2 != null && type2.length() != 0) {
                        str = type2;
                    }
                    b2Var.f69854a.a(new h1(str, str4, null, null, null, null, null, null, 252));
                }
            }
            EntityShortInfoData info3 = entityInfoWithMastheadData.getInfo();
            AnalyticsData analytics = (info3 == null || (locationInfo = info3.getLocationInfo()) == null || (additionalInfo = locationInfo.getAdditionalInfo()) == null || (cta = additionalInfo.getCta()) == null) ? null : cta.getAnalytics();
            if (analytics == null || (clickObjectName = analytics.getImpressionObjectName()) == null) {
                clickObjectName = analytics != null ? analytics.getClickObjectName() : null;
            }
            if (analytics == null || (strI = analytics.getScreenName()) == null) {
                strI = i();
            } else {
                if (StringsKt.T(strI)) {
                    strI = null;
                }
                if (strI == null) {
                    strI = i();
                }
            }
            String str5 = strI;
            if (clickObjectName == null) {
                clickObjectName = "entity_info_masthead";
            }
            String str6 = clickObjectName;
            if (analytics == null || (value = analytics.getValue()) == null) {
                value = "outlet_switcher_dropdown";
            }
            in.swiggy.android.analytics.gtm.c cVarF = this.f71280d.f(9999, str5, str6, value, analytics != null ? analytics.getContext() : null);
            cVarF.getClass();
            this.f71280d.d(cVarF);
            return;
        }
        if (!(bVar instanceof g)) {
            if (bVar instanceof f) {
                g("entity_image_full_screen");
                return;
            }
            return;
        }
        boolean z2 = ((g) bVar).f71312a;
        q0 q0Var = this.f71283g;
        Object value2 = q0Var.getValue();
        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar = value2 instanceof in.swiggy.android.widget.entity.masthead.compose.kit.i ? (in.swiggy.android.widget.entity.masthead.compose.kit.i) value2 : null;
        if (iVar != null && (nVar = iVar.o) != null) {
            n nVar2 = new n(nVar.f71351a, nVar.b, nVar.f71352c, z2, nVar.f71354e);
            String str7 = iVar.f71313c;
            MastheadVariant mastheadVariant = iVar.f71314d;
            List list = iVar.f71315e;
            int i2 = iVar.f71316f;
            boolean z3 = iVar.f71317g;
            float f2 = iVar.f71318h;
            float f3 = iVar.f71319i;
            k kVar = iVar.f71320j;
            float f4 = iVar.f71321k;
            boolean z4 = iVar.f71322l;
            String str8 = iVar.f71323m;
            String str9 = iVar.n;
            String str10 = iVar.p;
            k kVar2 = iVar.q;
            String str11 = iVar.r;
            String str12 = iVar.s;
            String str13 = iVar.t;
            String str14 = iVar.u;
            String str15 = iVar.v;
            String str16 = iVar.w;
            TextColor textColor = iVar.x;
            TextStyleV2 textStyleV2 = iVar.y;
            String str17 = iVar.z;
            TextColor textColor2 = iVar.A;
            TextStyleV2 textStyleV3 = iVar.B;
            m mVar = iVar.C;
            boolean z5 = iVar.D;
            boolean z6 = iVar.E;
            boolean z7 = iVar.F;
            boolean z8 = iVar.G;
            j jVar = iVar.H;
            l lVar = iVar.I;
            str7.getClass();
            mastheadVariant.getClass();
            list.getClass();
            kVar.getClass();
            kVar2.getClass();
            str11.getClass();
            str15.getClass();
            str16.getClass();
            textColor.getClass();
            textStyleV2.getClass();
            str17.getClass();
            textColor2.getClass();
            textStyleV3.getClass();
            q0Var.l(null, new in.swiggy.android.widget.entity.masthead.compose.kit.i(str7, mastheadVariant, list, i2, z3, f2, f3, kVar, f4, z4, str8, str9, nVar2, str10, kVar2, str11, str12, str13, str14, str15, str16, textColor, textStyleV2, str17, textColor2, textStyleV3, mVar, z5, z6, z7, z8, jVar, lVar));
        }
        g("entity_image_volume");
    }

    public final void g(String str) {
        String strI = i();
        EntityInfoWithMastheadData entityInfoWithMastheadData = this.b;
        AnalyticsData analyticsInfo = entityInfoWithMastheadData.getAnalyticsInfo();
        String value = analyticsInfo != null ? analyticsInfo.getValue() : null;
        String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("restaurantid", entityInfoWithMastheadData.getEntityId())));
        in.swiggy.android.analytics.interfaces.a aVar = this.f71280d;
        aVar.d(aVar.f(9999, strI, str, value, string));
    }

    public final void h(String str) {
        String strI = i();
        String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", this.b.getEntityId())));
        in.swiggy.android.analytics.interfaces.a aVar = this.f71280d;
        aVar.d(aVar.f(9999, strI, "entity_info_masthead", str, string));
    }

    public final String i() {
        String screenName;
        AnalyticsData analyticsInfo = this.b.getAnalyticsInfo();
        if (analyticsInfo == null || (screenName = analyticsInfo.getScreenName()) == null) {
            return "DO-Detail";
        }
        if (StringsKt.T(screenName)) {
            screenName = null;
        }
        return screenName == null ? "DO-Detail" : screenName;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        CallOutData callOut;
        TextInfoV2 callOutText;
        CallOutData callOut2;
        BadgeData badge;
        if (this.f71282f) {
            return;
        }
        this.f71282f = true;
        EntityInfoWithMastheadData entityInfoWithMastheadData = this.b;
        AnalyticsData analyticsInfo = entityInfoWithMastheadData.getAnalyticsInfo();
        String title = null;
        String impressionObjectName = analyticsInfo != null ? analyticsInfo.getImpressionObjectName() : null;
        if (!StringsKt.T(i()) && impressionObjectName != null && !StringsKt.T(impressionObjectName)) {
            String strI = i();
            String value = analyticsInfo != null ? analyticsInfo.getValue() : null;
            String context = analyticsInfo != null ? analyticsInfo.getContext() : null;
            in.swiggy.android.analytics.interfaces.a aVar = this.f71280d;
            aVar.a(aVar.f(9999, strI, impressionObjectName, value, context));
        }
        EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
        if (info == null || info.getCallOut() == null) {
            return;
        }
        EntityShortInfoData info2 = entityInfoWithMastheadData.getInfo();
        boolean z = ((info2 == null || (callOut2 = info2.getCallOut()) == null || (badge = callOut2.getBadge()) == null) ? null : badge.getShapeEnum()) == ShapeEnum.SHAPE_HEXAGON;
        String strI2 = i();
        String str = z ? "dinecash_plus_callout" : "restaurant_icon";
        String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("restaurantid", entityInfoWithMastheadData.getEntityId())));
        EntityShortInfoData info3 = entityInfoWithMastheadData.getInfo();
        if (info3 != null && (callOut = info3.getCallOut()) != null && (callOutText = callOut.getCallOutText()) != null) {
            title = callOutText.getTitle();
        }
        if (title == null) {
            title = "";
        }
        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("callout_text", title));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f71280d;
        aVar2.a(aVar2.s(strI2, "entity_info_masthead", str, 9999, string, linkedHashMapI));
    }
}
