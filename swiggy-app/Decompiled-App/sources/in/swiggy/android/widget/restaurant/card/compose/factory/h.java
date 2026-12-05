package in.swiggy.android.widget.restaurant.card.compose.factory;

import android.net.Uri;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.feature.freedel.FreeDeliveryLogo;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.j0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.restaurant.card.compose.RestaurantCardExtraActionType;
import in.swiggy.android.widget.restaurant.card.compose.b0;
import in.swiggy.android.widget.restaurant.card.compose.c0;
import in.swiggy.android.widget.restaurant.card.compose.d0;
import in.swiggy.android.widget.restaurant.card.compose.v0;
import in.swiggy.android.widget.restaurant.card.compose.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.widget.compose.kit.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f76872a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f76873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f76875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f76876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f76877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w1 f76878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f76879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Restaurant f76880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f76881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f76882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f76883m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public io.reactivex.disposables.b r;
    public io.reactivex.disposables.b s;
    public boolean t;
    public final r u;
    public final q0 v;
    public final e0 w;

    /* JADX WARN: Code duplicated, block: B:177:0x029b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0319 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x031b  */
    /* JADX WARN: Code duplicated, block: B:227:0x032f  */
    /* JADX WARN: Code duplicated, block: B:238:0x034a  */
    /* JADX WARN: Code duplicated, block: B:260:0x0384  */
    /* JADX WARN: Code duplicated, block: B:279:0x03be  */
    /* JADX WARN: Code duplicated, block: B:295:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:297:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:303:0x0410  */
    /* JADX WARN: Code duplicated, block: B:318:0x0453  */
    /* JADX WARN: Code duplicated, block: B:356:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:424:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:442:0x0603  */
    /* JADX WARN: Code duplicated, block: B:444:0x060d  */
    /* JADX WARN: Code duplicated, block: B:478:0x0677  */
    /* JADX WARN: Code duplicated, block: B:502:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:519:0x0704  */
    /* JADX WARN: Code duplicated, block: B:621:0x0884  */
    /* JADX WARN: Code duplicated, block: B:70:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x016c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0182  */
    public h(RestaurantEntity restaurantEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, e eVar, b2 b2Var, n nVar, j0 j0Var, w1 w1Var, o oVar) {
        ArrayList arrayList;
        List listK;
        boolean z;
        String str2;
        String str3;
        TextColor textColor;
        boolean z2;
        TextColor textColor2;
        int i2;
        String str4;
        List listC;
        List listC2;
        String str5;
        String strConcat;
        String disabledDescription;
        RestaurantFooterInfoDto restaurantFooterInfoDto;
        String iconId;
        RestaurantFooterInfoDto restaurantFooterInfoDto2;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage message;
        String text;
        TextMessage subTitle;
        TextMessage title;
        OrderabilityCommunication orderabilityCommunication2;
        TextMessage title2;
        Object next;
        in.swiggy.android.widget.restaurant.card.compose.p pVar;
        in.swiggy.android.widget.restaurant.card.compose.p pVar2;
        Object next2;
        in.swiggy.android.widget.restaurant.card.compose.p pVar3;
        Object next3;
        in.swiggy.android.widget.restaurant.card.compose.p pVar4;
        DiscountCalloutInfo discountCalloutInfo;
        DiscountCalloutInfo discountCalloutInfo2;
        FreeDeliveryLogo logoCtx;
        DiscountCalloutInfo discountCalloutInfo3;
        int i3;
        String logoImageId;
        List listW0;
        List textExtendedBadges;
        TextBadge textBadge;
        List imageBadges;
        in.swiggy.android.widget.restaurant.card.compose.a aVar;
        String strB0;
        String strH;
        int i4;
        List discountInfosList;
        List discountInfosList2;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3;
        String upperCase;
        DiscountCalloutInfo discountCalloutInfo4;
        List discountInfosList3;
        Object next4;
        String strO;
        str.getClass();
        b2Var.getClass();
        j0Var.getClass();
        this.f76872a = restaurantEntity;
        this.b = analyticsData;
        this.f76873c = bVar;
        this.f76874d = str;
        this.f76875e = eVar;
        this.f76876f = b2Var;
        this.f76877g = nVar;
        this.f76878h = w1Var;
        this.f76879i = oVar;
        Restaurant data = restaurantEntity.getData();
        this.f76880j = data;
        int i5 = nVar.b;
        this.f76881k = i5;
        Boolean bool = Boolean.FALSE;
        this.f76882l = kotlinx.coroutines.flow.i.a(bool);
        this.f76883m = kotlinx.coroutines.flow.i.a(bool);
        this.n = data.isFavourite;
        this.u = new r(restaurantEntity, analyticsData, str, i5, eVar, b2Var, j0Var, oVar.f76900f, oVar.f76899e);
        RestaurantDisabledInfo restaurantDisabledInfo = data.disabledInfo;
        boolean z3 = restaurantDisabledInfo != null && restaurantDisabledInfo.getIsDisabled();
        boolean zQ = data.q();
        boolean z4 = !z3 && zQ;
        boolean zY = y(z3);
        List listI = zY ? i() : EmptyList.f87280a;
        boolean z5 = (z3 || (zY && str.equals("collection-hidden"))) ? false : true;
        boolean z6 = (listI.isEmpty() || !z5 || v()) ? false : true;
        String widgetId = restaurantEntity.getWidgetId();
        if (StringsKt.T(widgetId) && (widgetId = data.mId) == null) {
            widgetId = "";
        }
        String str6 = widgetId;
        String str7 = data.mName;
        String str8 = str7 == null ? "" : str7;
        if (z3) {
            listK = a0.k(eVar.b.getString("disabled_image_id_vertical_listing", "mnd/rx/disable_rx.svg"));
        } else {
            List<MediaItem> list = data.mediaItems;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof MediaItem.ImageMediaItem) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String assetId = ((MediaItem.ImageMediaItem) it.next()).getAssetId();
                    assetId = (assetId == null || StringsKt.T(assetId)) ? null : assetId;
                    if (assetId != null) {
                        arrayList.add(assetId);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                listK = arrayList.isEmpty() ? null : arrayList;
                if (listK == null) {
                    listK = a0.k(data.mImagePath);
                }
            } else {
                listK = a0.k(data.mImagePath);
            }
        }
        List list2 = listK;
        boolean zE = Intrinsics.e(this.f76875e.f76861c.getValue("bigrx_thumbnail_height"), "increased_bigrx_thumbnail");
        String value = this.f76875e.f76861c.getValue("enable_parallax_in_media_cards");
        if (com.facebook.appevents.j.O(value == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : value, false)) {
            in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
            if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (z3) {
            str2 = null;
        } else {
            Restaurant restaurant = this.f76880j;
            String strL = restaurant.l();
            if (strL != null) {
                strL = StringsKt.T(strL) ? null : strL;
                strL = strL == null ? "--" : strL;
            }
            String str9 = restaurant.mTotalRatingsString;
            str9 = (str9 == null || StringsKt.T(str9)) ? null : str9;
            strL = str9 != null ? androidx.camera.camera2.internal.l.p(strL, " (", str9, ")") : strL;
            String strB = restaurant.b();
            strB = (strB == null || StringsKt.T(strB)) ? null : strB;
            String strH2 = restaurant.h();
            strH2 = (strH2 == null || StringsKt.T(strH2)) ? null : strH2;
            if (strB != null && strH2 != null) {
                strL = com.airbnb.lottie.compose.a.n(strL, " • ", strB, ", ", strH2);
            } else if (strB != null) {
                strL = defpackage.w.m(strL, " • ", strB);
            } else if (strH2 != null) {
                strL = defpackage.w.m(strL, " • ", strH2);
            }
            str2 = strL;
        }
        String strL2 = this.f76880j.l();
        String strK = (!z4 || (strO = this.f76880j.o()) == null) ? null : x0.k(strO);
        if (z4) {
            Restaurant restaurant2 = this.f76880j;
            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
            String freeDelMessage = (swiggyOneInfo == null || (freeDelMessage = swiggyOneInfo.getFreeDelMessage()) == null || StringsKt.T(freeDelMessage)) ? null : freeDelMessage;
            if (freeDelMessage != null) {
                upperCase = freeDelMessage.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } else {
                AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant2.mAggregatedDiscountInfoV4;
                if (aggregatedDiscountInfoV4 == null || (discountInfosList3 = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
                    aggregatedDiscountInfoV3 = null;
                } else {
                    Iterator it2 = discountInfosList3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it2.next();
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = (AggregatedDiscountInfoV3) next4;
                        if (aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                            break;
                        }
                    }
                    aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next4;
                }
                String message2 = (aggregatedDiscountInfoV3 == null || (discountCalloutInfo4 = aggregatedDiscountInfoV3.getDiscountCalloutInfo()) == null || (message2 = discountCalloutInfo4.getMessage()) == null || StringsKt.T(message2)) ? null : message2;
                if (message2 != null) {
                    upperCase = message2.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                } else {
                    String strH3 = h0.H(restaurant2);
                    if (strH3 == null) {
                        upperCase = null;
                    } else {
                        strH3 = StringsKt.T(strH3) ? null : strH3;
                        if (strH3 != null && g0.d(this.f76875e.f76861c)) {
                            upperCase = strH3.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        } else {
                            upperCase = null;
                        }
                    }
                }
            }
            str3 = upperCase;
        } else {
            str3 = null;
        }
        if (z4) {
            Restaurant restaurant3 = this.f76880j;
            String strH4 = h0.H(restaurant3);
            SwiggyOneInfo swiggyOneInfo2 = restaurant3.swiggyOneInfo;
            String freeDelMessage2 = (swiggyOneInfo2 == null || (freeDelMessage2 = swiggyOneInfo2.getFreeDelMessage()) == null || StringsKt.T(freeDelMessage2)) ? null : freeDelMessage2;
            SwiggyOneInfo swiggyOneInfo3 = restaurant3.swiggyOneInfo;
            Integer badgeType = swiggyOneInfo3 != null ? swiggyOneInfo3.getBadgeType() : null;
            textColor = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? TextColor.COLOR_SECONDARY_ONE_BLCK : badgeType == null ? null : TextColor.SPECIAL_PRIMARY;
            if (textColor == null) {
                if (freeDelMessage2 != null) {
                    textColor = TextColor.SPECIAL_PRIMARY;
                } else {
                    AggregatedDiscountInfoV4 aggregatedDiscountInfoV6 = restaurant3.mAggregatedDiscountInfoV4;
                    if (aggregatedDiscountInfoV6 != null && (discountInfosList2 = aggregatedDiscountInfoV6.getDiscountInfosList()) != null) {
                        List list3 = discountInfosList2;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it3 = list3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (((AggregatedDiscountInfoV3) it3.next()).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                                        textColor = TextColor.COLOR_PRIMARY;
                                    }
                                } else if (strH4 == null) {
                                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                                }
                            }
                        } else if (strH4 == null) {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        } else {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        }
                    } else if (strH4 == null && !StringsKt.T(strH4) && g0.d(this.f76875e.f76861c)) {
                        textColor = TextColor.COLOR_PRIMARY;
                    } else {
                        textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                }
            }
        } else {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        TextColor textColor3 = textColor;
        if (z4) {
            RestaurantSla restaurantSla = this.f76880j.sla;
            if ((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z4 && t()) {
            Restaurant restaurant4 = this.f76880j;
            RestaurantSla restaurantSla2 = restaurant4.sla;
            boolean z7 = (restaurantSla2 != null ? restaurantSla2.iconType : null) == IconType.ICON_TYPE_EXPRESS;
            SwiggyOneInfo swiggyOneInfo4 = restaurant4.swiggyOneInfo;
            if (swiggyOneInfo4 != null) {
                Integer badgeType2 = swiggyOneInfo4.getBadgeType();
                int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType2 != null && badgeType2.intValue() == badgeType3 && z7) {
                    textColor2 = TextColor.COLOR_SECONDARY_ONE_BLCK;
                } else {
                    textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
            } else {
                textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            }
        } else {
            textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        TextColor textColor4 = textColor2;
        int i6 = v() ? in.swiggy.dls.componentkit.f.dls_ck_sla_dark_bg : in.swiggy.dls.componentkit.f.dls_ck_sla_bg;
        if (z4) {
            boolean zT = t();
            Restaurant restaurant5 = this.f76880j;
            if (zT) {
                SwiggyOneInfo swiggyOneInfo5 = restaurant5.swiggyOneInfo;
                if (swiggyOneInfo5 != null) {
                    Integer badgeType4 = swiggyOneInfo5.getBadgeType();
                    int badgeType5 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                    if (badgeType4 != null && badgeType4.intValue() == badgeType5) {
                        i4 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
                    } else {
                        i4 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
                    }
                } else {
                    i4 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
                }
            } else {
                AggregatedDiscountInfoV4 aggregatedDiscountInfoV7 = restaurant5.mAggregatedDiscountInfoV4;
                if (aggregatedDiscountInfoV7 == null || (discountInfosList = aggregatedDiscountInfoV7.getDiscountInfosList()) == null) {
                    strH = h0.H(restaurant5);
                    if (strH == null && !StringsKt.T(strH) && g0.d(this.f76875e.f76861c)) {
                        i4 = in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter_big_cards;
                    } else {
                        i4 = 0;
                    }
                } else {
                    List list4 = discountInfosList;
                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                        strH = h0.H(restaurant5);
                        if (strH == null) {
                            i4 = 0;
                        } else {
                            i4 = 0;
                        }
                    } else {
                        Iterator it4 = list4.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                strH = h0.H(restaurant5);
                                if (strH == null) {
                                    i4 = 0;
                                } else {
                                    i4 = 0;
                                }
                            } else if (((AggregatedDiscountInfoV3) it4.next()).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                                i4 = in.swiggy.dls.componentkit.f.pocket_hero_black;
                            }
                        }
                    }
                }
            }
            i2 = i4;
        } else {
            i2 = 0;
        }
        if (z3) {
            str4 = null;
        } else {
            Restaurant restaurant6 = this.f76880j;
            String[] strArr = restaurant6.mCuisinesList;
            if (strArr != null) {
                List listS = 2 >= strArr.length ? kotlin.collections.x.S(strArr) : kotlin.collections.u.c(kotlin.collections.u.k(strArr, 0, 2));
                if (listS != null) {
                    strB0 = CollectionsKt.b0(listS, ", ", null, null, null, 62);
                    strB0 = StringsKt.T(strB0) ? null : strB0;
                }
            }
            String str10 = com.bumptech.glide.d.e0(restaurant6.mCostForTwoMessage) ? restaurant6.mCostForTwoMessage : restaurant6.mCostForTwoString;
            String strB1 = CollectionsKt.b0(kotlin.collections.x.v(new String[]{strB0, (str10 == null || StringsKt.T(str10)) ? null : str10}), " • ", null, null, null, 62);
            str4 = StringsKt.T(strB1) ? null : strB1;
        }
        if (z3) {
            listC = EmptyList.f87280a;
        } else {
            Restaurant restaurant7 = this.f76880j;
            if (!v() || com.facebook.appevents.j.O(this.f76875e.f76861c.getValue("android_enable_gourmet_rx_badge"), false)) {
                Badges badges = restaurant7.restaurantBadges;
                if (badges == null || (imageBadges = badges.getImageBadges()) == null) {
                    listW0 = null;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it5 = imageBadges.iterator();
                    while (it5.hasNext()) {
                        String imageId = ((ImageBadge) it5.next()).getImageId();
                        if (imageId == null) {
                            aVar = null;
                        } else {
                            imageId = StringsKt.T(imageId) ? null : imageId;
                            if (imageId == null) {
                                aVar = null;
                            } else {
                                aVar = new in.swiggy.android.widget.restaurant.card.compose.a(imageId, null);
                            }
                        }
                        if (aVar != null) {
                            arrayList3.add(aVar);
                        }
                    }
                    listW0 = CollectionsKt.w0(arrayList3, 2);
                }
                listW0 = listW0 == null ? EmptyList.f87280a : listW0;
                if (listW0.isEmpty()) {
                    Badges badges2 = restaurant7.restaurantBadges;
                    if (badges2 == null || (textExtendedBadges = badges2.getTextExtendedBadges()) == null || (textBadge = (TextBadge) CollectionsKt.firstOrNull(textExtendedBadges)) == null) {
                        listC = EmptyList.f87280a;
                    } else {
                        String iconId2 = textBadge.getIconId();
                        iconId2 = (iconId2 == null || StringsKt.T(iconId2)) ? null : iconId2;
                        String shortDesc = textBadge.getShortDesc();
                        shortDesc = (shortDesc == null || StringsKt.T(shortDesc)) ? null : shortDesc;
                        listC = (iconId2 == null && shortDesc == null) ? EmptyList.f87280a : z.c(new in.swiggy.android.widget.restaurant.card.compose.a(iconId2, shortDesc));
                    }
                } else {
                    listC = listW0;
                }
            } else {
                listC = EmptyList.f87280a;
            }
        }
        List list5 = listC;
        if (z4) {
            Restaurant restaurant8 = this.f76880j;
            AggregatedDiscountInfoV4 aggregatedDiscountInfoV8 = restaurant8.mAggregatedDiscountInfoV4;
            List discountInfosList4 = aggregatedDiscountInfoV8 != null ? aggregatedDiscountInfoV8.getDiscountInfosList() : null;
            if (discountInfosList4 != null) {
                Set setU = kotlin.collections.x.U(new HeaderTypeV2[]{HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO, HeaderTypeV2.HEADER_TYPE_V2_FREEBIE, HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT, HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY});
                List list6 = discountInfosList4;
                Iterator it6 = list6.iterator();
                do {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (CollectionsKt.N(setU, ((AggregatedDiscountInfoV3) next).getHeaderType()));
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV9 = (AggregatedDiscountInfoV3) next;
                String strJ = aggregatedDiscountInfoV9 != null ? in.swiggy.android.dodineoutwidgets.di.a.j(h0.R(restaurant8, aggregatedDiscountInfoV9)) : null;
                if (strJ == null) {
                    pVar = null;
                } else {
                    strJ = StringsKt.T(strJ) ? null : strJ;
                    if (strJ != null) {
                        pVar = new in.swiggy.android.widget.restaurant.card.compose.p(strJ, (aggregatedDiscountInfoV9 == null || (logoImageId = aggregatedDiscountInfoV9.getLogoImageId()) == null || StringsKt.T(logoImageId)) ? null : logoImageId, Integer.valueOf(h0.Q(restaurant8)));
                    } else {
                        pVar = null;
                    }
                }
                SwiggyOneInfo swiggyOneInfo6 = restaurant8.swiggyOneInfo;
                if (swiggyOneInfo6 == null || (exclusiveOfferMessage = swiggyOneInfo6.getExclusiveOfferMessage()) == null) {
                    pVar2 = null;
                } else {
                    String exclusiveOfferMessage = StringsKt.T(exclusiveOfferMessage) ? null : exclusiveOfferMessage;
                    if (exclusiveOfferMessage != null) {
                        String strJ2 = in.swiggy.android.dodineoutwidgets.di.a.j(exclusiveOfferMessage);
                        SwiggyOneInfo swiggyOneInfo7 = restaurant8.swiggyOneInfo;
                        if (swiggyOneInfo7 != null) {
                            Integer badgeType6 = swiggyOneInfo7.getBadgeType();
                            int badgeType7 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                            if (badgeType6 != null && badgeType6.intValue() == badgeType7) {
                                i3 = in.swiggy.dls.componentkit.f.dls_ck_one_blck_star_flat_12dp;
                            } else {
                                i3 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
                            }
                        } else {
                            i3 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
                        }
                        pVar2 = new in.swiggy.android.widget.restaurant.card.compose.p(2, Integer.valueOf(i3), strJ2);
                    } else {
                        pVar2 = null;
                    }
                }
                Iterator it7 = list6.iterator();
                do {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                } while (((AggregatedDiscountInfoV3) next2).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV10 = (AggregatedDiscountInfoV3) next2;
                String header = (aggregatedDiscountInfoV10 == null || (discountCalloutInfo3 = aggregatedDiscountInfoV10.getDiscountCalloutInfo()) == null || (header = discountCalloutInfo3.getMessage()) == null) ? aggregatedDiscountInfoV10 != null ? aggregatedDiscountInfoV10.getHeader() : null : header;
                if (header == null) {
                    pVar3 = null;
                } else {
                    header = (StringsKt.T(header) || !g0.d(this.f76875e.f76861c)) ? null : header;
                    if (header != null) {
                        pVar3 = new in.swiggy.android.widget.restaurant.card.compose.p(header, (aggregatedDiscountInfoV10 == null || (discountCalloutInfo2 = aggregatedDiscountInfoV10.getDiscountCalloutInfo()) == null || (logoCtx = discountCalloutInfo2.getLogoCtx()) == null) ? null : logoCtx.getLogo(), Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new));
                    } else {
                        pVar3 = null;
                    }
                }
                Iterator it8 = list6.iterator();
                do {
                    if (!it8.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it8.next();
                } while (((AggregatedDiscountInfoV3) next3).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV11 = (AggregatedDiscountInfoV3) next3;
                String header2 = (aggregatedDiscountInfoV11 == null || (discountCalloutInfo = aggregatedDiscountInfoV11.getDiscountCalloutInfo()) == null || (header2 = discountCalloutInfo.getMessage()) == null) ? aggregatedDiscountInfoV11 != null ? aggregatedDiscountInfoV11.getHeader() : null : header2;
                if (header2 == null) {
                    pVar4 = null;
                } else {
                    header2 = StringsKt.T(header2) ? null : header2;
                    if (header2 != null) {
                        pVar4 = new in.swiggy.android.widget.restaurant.card.compose.p(2, Integer.valueOf(in.swiggy.dls.componentkit.f.pocket_hero_black), header2);
                    } else {
                        pVar4 = null;
                    }
                }
                listC2 = pVar3 != null ? (pVar == null || pVar2 == null) ? kotlin.collections.x.v(new in.swiggy.android.widget.restaurant.card.compose.p[]{pVar2, pVar, pVar3}) : a0.j(pVar2, pVar3, pVar) : kotlin.collections.x.v(new in.swiggy.android.widget.restaurant.card.compose.p[]{pVar, pVar2, pVar4});
            } else {
                AggregatedDiscountInfo aggregatedDiscountInfo = restaurant8.mAggregatedDiscountInfo;
                if (aggregatedDiscountInfo == null || (header = aggregatedDiscountInfo.getHeader()) == null) {
                    listC2 = null;
                } else {
                    String header3 = StringsKt.T(header3) ? null : header3;
                    if (header3 != null) {
                        listC2 = z.c(new in.swiggy.android.widget.restaurant.card.compose.p(6, (Integer) null, header3));
                    } else {
                        listC2 = null;
                    }
                }
                if (listC2 == null) {
                    listC2 = EmptyList.f87280a;
                }
            }
        } else {
            listC2 = EmptyList.f87280a;
        }
        List list7 = listC2;
        int i7 = in.swiggy.dls.componentkit.f.dls_ck_offers_icon;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(this.f76882l);
        String text2 = (!z4 || (orderabilityCommunication2 = this.f76880j.orderabilityCommunication) == null || (title2 = orderabilityCommunication2.getTitle()) == null) ? null : title2.getText();
        boolean z8 = !z3 && this.f76880j.isPromoted;
        boolean z9 = this.n;
        e0 e0VarD2 = kotlinx.coroutines.flow.i.d(this.f76883m);
        e0 e0Var = this.u.f76918l;
        boolean z10 = zQ && !z3;
        if (zQ || z3) {
            str5 = null;
        } else {
            Restaurant restaurant9 = this.f76880j;
            OrderabilityCommunication orderabilityCommunication3 = restaurant9.orderabilityCommunication;
            String text3 = (orderabilityCommunication3 == null || (title = orderabilityCommunication3.getTitle()) == null) ? null : title.getText();
            text3 = text3 == null ? "" : text3;
            OrderabilityCommunication orderabilityCommunication4 = restaurant9.orderabilityCommunication;
            String text4 = (orderabilityCommunication4 == null || (subTitle = orderabilityCommunication4.getSubTitle()) == null) ? null : subTitle.getText();
            text4 = text4 == null ? "" : text4;
            text3 = text3.length() > 0 ? Character.toUpperCase(text3.charAt(0)) + text3.substring(1) : text3;
            String lowerCase = text4.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List listJ = a0.j(text3, lowerCase);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listJ) {
                if (!StringsKt.T((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            String strB2 = CollectionsKt.b0(arrayList4, " ", null, null, null, 62);
            str5 = StringsKt.T(strB2) ? null : strB2;
        }
        String str11 = (zQ || z3 || (orderabilityCommunication = this.f76880j.orderabilityCommunication) == null || (message = orderabilityCommunication.getMessage()) == null || (text = message.getText()) == null || StringsKt.T(text)) ? null : text;
        String footerText = (z3 || (restaurantFooterInfoDto2 = this.f76880j.restaurantFooterInfoDto) == null) ? null : restaurantFooterInfoDto2.getFooterText();
        String str12 = (z3 || (restaurantFooterInfoDto = this.f76880j.restaurantFooterInfoDto) == null || (iconId = restaurantFooterInfoDto.getIconId()) == null || StringsKt.T(iconId)) ? null : iconId;
        CTA cta = this.f76872a.getCta();
        String link = cta != null ? cta.getLink() : null;
        RestaurantDisabledInfo restaurantDisabledInfo2 = this.f76880j.disabledInfo;
        String str13 = (restaurantDisabledInfo2 == null || (disabledDescription = restaurantDisabledInfo2.getDisabledDescription()) == null || StringsKt.T(disabledDescription)) ? null : disabledDescription;
        boolean zV = v();
        String str14 = this.f76880j.mName;
        if (str14 == null) {
            strConcat = null;
        } else {
            str14 = StringsKt.T(str14) ? null : str14;
            if (str14 != null) {
                strConcat = str14.concat(" Restaurant");
            } else {
                strConcat = null;
            }
        }
        String str15 = strConcat == null ? "" : strConcat;
        CTA cta2 = this.f76872a.getCta();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new v0(str6, str8, list2, zE, z, str2, strL2, strK, str3, textColor3, z2, textColor4, i6, i2, str4, list5, list7, i7, e0VarD, z4, text2, z8, z9, z5, z6, listI, e0VarD2, e0Var, "Button for Actions on Restaurant", z10, str5, str11, footerText, str12, link, z3, str13, zV, str15, cta2 != null ? cta2.getText() : null, new k2(1.0f), l2.b));
        this.v = q0VarA;
        this.w = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static in.swiggy.android.widget.restaurant.card.compose.e0 g(RestaurantCardExtraActionType restaurantCardExtraActionType) {
        String str;
        int[] iArr = g.f76871a;
        int i2 = iArr[restaurantCardExtraActionType.ordinal()];
        String str2 = "Hide this restaurant";
        if (i2 == 1) {
            str = "Add to favourites";
        } else if (i2 == 2) {
            str = "Remove from favourites";
        } else if (i2 == 3) {
            str = "Hide this restaurant";
        } else if (i2 == 4) {
            str = "Unhide this restaurant";
        } else {
            if (i2 != 5) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str = "Show similar restaurants";
        }
        int i3 = iArr[restaurantCardExtraActionType.ordinal()];
        if (i3 == 1) {
            str2 = "Mark this restaurant as Favorite";
        } else if (i3 == 2) {
            str2 = "Remove this restaurant from Favorites";
        } else if (i3 != 3) {
            if (i3 == 4) {
                str2 = "Unhide this restaurant";
            } else {
                if (i3 != 5) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                str2 = "Show more restaurants like this";
            }
        }
        return new in.swiggy.android.widget.restaurant.card.compose.e0(restaurantCardExtraActionType, str, str2);
    }

    public static String h(RestaurantCardExtraActionType restaurantCardExtraActionType) {
        int i2 = g.f76871a[restaurantCardExtraActionType.ordinal()];
        if (i2 == 1) {
            return "Favourite";
        }
        if (i2 == 2) {
            return "Unfavourite";
        }
        if (i2 == 3) {
            return "Hide";
        }
        if (i2 == 4) {
            return "Unhide";
        }
        if (i2 == 5) {
            return "SMLT";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.t) {
            return;
        }
        this.t = true;
        io.reactivex.disposables.b bVar = this.r;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.s;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        this.r = null;
        this.s = null;
        kotlinx.coroutines.n.h(this.u.f76916j, null);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.w;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String collectionId;
        String link;
        String type;
        String clickObjectName;
        e eVar = this.f76875e;
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
        bVar.getClass();
        if (o()) {
            String link2 = null;
            d0 d0Var = bVar instanceof d0 ? (d0) bVar : null;
            if (d0Var == null) {
                return;
            }
            boolean z = d0Var instanceof in.swiggy.android.widget.restaurant.card.compose.w;
            n nVar = this.f76877g;
            b2 b2Var = this.f76876f;
            AnalyticsData analyticsData = this.b;
            RestaurantEntity restaurantEntity = this.f76872a;
            Restaurant restaurant = this.f76880j;
            if (z) {
                if (restaurant.q()) {
                    OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                    if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null) {
                        aVar.d(eVar.f76860a.f(this.f76881k, this.f76874d, "click-preorder-bigcard-comm", restaurant.mId, restaurantEntity.getWidgetId()));
                    }
                }
                o oVar = this.f76879i;
                if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f76860a;
                    String screenName = analyticsData.getScreenName();
                    String value = analyticsData.getValue();
                    if (value == null) {
                        value = restaurant.mId;
                    }
                    String str = value;
                    Integer position = analyticsData.getPosition();
                    in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(screenName, clickObjectName, str, position != null ? position.intValue() : this.f76881k, analyticsData.getContext(), analyticsData.getExtraData());
                    cVarS.n = in.swiggy.android.widget.grid.meals.view.di.a.N(analyticsData.getContext(), this.n);
                    if (oVar.f76902h) {
                        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                        aVar2.b(com.google.android.gms.measurement.internal.v.n(cVarS, contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null, restaurant));
                    }
                    aVar2.d(cVarS);
                }
                in.swiggy.android.analytics.attribution.b bVar2 = this.f76873c;
                if (bVar2 != null) {
                    aVar.k(bVar2);
                }
                in.swiggy.android.listingkit.handlers.a aVar3 = oVar.f76898d;
                if (aVar3 != null) {
                    aVar3.Q0(restaurantEntity);
                }
                CTA cta = restaurantEntity.getCta();
                String str2 = (cta == null || (type = cta.getType()) == null) ? "deeplink" : type;
                CTA cta2 = restaurantEntity.getCta();
                if (cta2 == null || (link = cta2.getLink()) == null) {
                    in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA cta3 = restaurant.cta;
                    if (cta3 != null) {
                        link2 = cta3.getLink();
                    }
                } else {
                    link2 = link;
                }
                if (str2.equalsIgnoreCase("deeplink")) {
                    link2 = in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a(restaurantEntity, oVar.f76896a), link2);
                }
                String str3 = link2;
                HashMap map = new HashMap();
                MenuScrollConfig menuScrollConfig = restaurantEntity.getData().menuScrollConfigItem;
                if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                    String scrollIdentifier = restaurantEntity.getData().menuScrollConfigItem.getScrollIdentifier();
                    map.put("menu_scroll_identifier_id", scrollIdentifier != null ? scrollIdentifier : "");
                }
                Map map2 = oVar.b;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        String str4 = (String) entry.getKey();
                        map.put("nav_search_meta_" + str4, (String) entry.getValue());
                    }
                }
                RestaurantBundle.INSTANCE.getClass();
                map.put("restaurant_meta_data", RestaurantBundle.Companion.a(restaurant));
                Collection collection = restaurant.requestContexts;
                if (collection == null) {
                    collection = EmptyList.f87280a;
                }
                map.put("restaurant_request_context", collection);
                b2Var.f69854a.a(new h1(str2, str3, map, null, nVar.f76895c, this.f76878h, new l0(this, str3, 27), new RestaurantCardComposeViewModel$handleCardTap$3(0, this, h.class, "canHandleAction", "canHandleAction()Z", 0), 8));
                return;
            }
            if (d0Var instanceof in.swiggy.android.widget.restaurant.card.compose.a0) {
                s();
                return;
            }
            boolean z2 = d0Var instanceof in.swiggy.android.widget.restaurant.card.compose.z;
            q0 q0Var = this.f76883m;
            if (z2) {
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    x();
                    z(false);
                    return;
                }
                List<in.swiggy.android.widget.restaurant.card.compose.e0> listI = i();
                if (listI.isEmpty()) {
                    return;
                }
                in.swiggy.android.analytics.interfaces.a aVar4 = eVar.f76860a;
                aVar4.d(aVar4.v(this.f76881k, this.f76874d, "click-explicit-icon", restaurant.mId, analyticsData != null ? analyticsData.getExtraData() : null));
                in.swiggy.android.analytics.interfaces.a aVar5 = eVar.f76860a;
                aVar5.a(aVar5.v(this.f76881k, this.f76874d, "impression-explicit-half-card", restaurant.mId, analyticsData != null ? analyticsData.getExtraData() : null));
                in.swiggy.android.analytics.interfaces.a aVar6 = eVar.f76860a;
                aVar6.a(aVar6.v(this.f76881k, this.f76874d, "impression-explicit-half-card", restaurant.mId, analyticsData != null ? analyticsData.getExtraData() : null));
                for (in.swiggy.android.widget.restaurant.card.compose.e0 e0Var : listI) {
                    in.swiggy.android.analytics.interfaces.a aVar7 = eVar.f76860a;
                    aVar7.a(aVar7.s(this.f76874d, "impression-explicit-half-card-item", restaurant.mId, this.f76881k, h(e0Var.f76829a), analyticsData != null ? analyticsData.getExtraData() : null));
                }
                z(true);
                return;
            }
            if (d0Var instanceof y) {
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    x();
                    z(false);
                    return;
                }
                return;
            }
            if (d0Var instanceof in.swiggy.android.widget.restaurant.card.compose.x) {
                RestaurantCardExtraActionType restaurantCardExtraActionType = ((in.swiggy.android.widget.restaurant.card.compose.x) d0Var).b;
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    x();
                }
                z(false);
                int i2 = g.f76871a[restaurantCardExtraActionType.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    w(restaurantCardExtraActionType);
                    s();
                    return;
                }
                if (i2 == 3 || i2 == 4) {
                    this.u.e(restaurantCardExtraActionType);
                    return;
                }
                if (i2 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                w(restaurantCardExtraActionType);
                Uri.Builder builderAuthority = new Uri.Builder().scheme("swiggy").authority("collectionV2");
                in.swiggy.android.apputils.models.b bVarB = eVar.f76863e.b();
                if (bVarB == null || (collectionId = bVarB.getCollectionId()) == null) {
                    collectionId = "75256";
                }
                String string = builderAuthority.appendQueryParameter("collection_id", collectionId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_ANCHOR_REST_ID, restaurant.mId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, String.valueOf(restaurant.isPromoted)).build().toString();
                string.getClass();
                b2Var.f69854a.a(new h1("deeplink", string, null, null, nVar.f76895c, null, null, new RestaurantCardComposeViewModel$handleExtraActionTap$1(0, this, h.class, "canHandleAction", "canHandleAction()Z", 0), PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE));
                return;
            }
            if (d0Var instanceof b0) {
                Boolean bool = Boolean.TRUE;
                q0 q0Var2 = this.f76882l;
                q0Var2.getClass();
                q0Var2.l(null, bool);
                return;
            }
            if (!(d0Var instanceof c0)) {
                androidx.work.impl.model.p.j();
                return;
            }
            c0 c0Var = (c0) d0Var;
            if (!this.q && Intrinsics.e(c0Var.f76822a, p().f77121c) && restaurant.q()) {
                this.q = true;
                ListBuilder listBuilderB = z.b();
                if (!p().s.isEmpty() && !c0Var.b) {
                    listBuilderB.add("offers");
                }
                if (restaurant.isPromoted && !c0Var.f76823c) {
                    listBuilderB.add("AdTag");
                }
                ListBuilder listBuilderA = z.a(listBuilderB);
                if (listBuilderA.isEmpty()) {
                    return;
                }
                in.swiggy.android.apputils.usecase.d dVar = eVar.f76864f;
                String str5 = restaurant.mId;
                str5.getClass();
                String str6 = restaurant.mName;
                String str7 = str6 == null ? "" : str6;
                boolean z3 = restaurant.isPromoted;
                String str8 = this.f76874d;
                if (StringsKt.T(str8)) {
                    str8 = "-";
                }
                dVar.b(new in.swiggy.android.apputils.usecase.c(str5, str7, z3, listBuilderA, str8, restaurantEntity.getWidgetId(), "RestaurantCardComposeViewModel"));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public final List i() {
        boolean z;
        RestaurantDisabledInfo restaurantDisabledInfo = this.f76880j.disabledInfo;
        if (restaurantDisabledInfo != null) {
            z = restaurantDisabledInfo.getIsDisabled();
        }
        if (!y(z)) {
            return EmptyList.f87280a;
        }
        ListBuilder listBuilderB = z.b();
        String str = this.f76874d;
        if (Intrinsics.e(str, "food-page")) {
            listBuilderB.add(g(RestaurantCardExtraActionType.ShowMoreLikeThis));
        }
        if (Intrinsics.e(str, "collection-hidden")) {
            listBuilderB.add(g(RestaurantCardExtraActionType.Unhide));
        } else if (this.n) {
            listBuilderB.add(g(RestaurantCardExtraActionType.Unfavorite));
        } else {
            listBuilderB.add(g(RestaurantCardExtraActionType.Favorite));
            if (Intrinsics.e(str, "food-page") || StringsKt.K(str, "collection", false) || StringsKt.K(str, "landing-page-", false)) {
                listBuilderB.add(g(RestaurantCardExtraActionType.Hide));
            }
        }
        return z.a(listBuilderB);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f76875e.f76863e;
        this.r = iVar.f77250j.subscribe(new b(1, new f(this, 1)), new in.swiggy.android.widget.dish.compose.factory.d(15, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(15)));
        this.s = iVar.f77246f.subscribe(new b(2, new f(this, 0)), new in.swiggy.android.widget.dish.compose.factory.d(16, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(16)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String impressionObjectName;
        if (o()) {
            Restaurant restaurant = this.f76880j;
            boolean z = restaurant.isPromoted;
            e eVar = this.f76875e;
            if (!z && in.swiggy.android.network.interceptors.v.t(eVar.b, "vertical_listing_per_load_impression", "true") && this.o) {
                return;
            }
            RestaurantEntity restaurantEntity = this.f76872a;
            AnalyticsData analyticsData = this.b;
            if (analyticsData != null && (impressionObjectName = analyticsData.getImpressionObjectName()) != null) {
                in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
                String screenName = analyticsData.getScreenName();
                String value = analyticsData.getValue();
                if (value == null) {
                    value = restaurant.mId;
                }
                Integer position = analyticsData.getPosition();
                in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, value, position != null ? position.intValue() : this.f76881k, analyticsData.getContext(), analyticsData.getExtraData());
                cVarS.n = in.swiggy.android.widget.grid.meals.view.di.a.N(analyticsData.getContext(), this.n);
                if (this.f76879i.f76902h) {
                    RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                    aVar.r(com.google.android.gms.measurement.internal.v.n(cVarS, contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null, restaurant));
                }
                aVar.a(cVarS);
            }
            if (restaurant.q()) {
                OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null && !this.p) {
                    eVar.f76860a.a(eVar.f76860a.f(this.f76881k, this.f76874d, "impression-preorder-bigcard-comm", restaurant.mId, restaurantEntity.getWidgetId()));
                    this.p = true;
                }
            }
            this.o = true;
        }
    }

    public final boolean o() {
        if (this.t) {
            return false;
        }
        o oVar = this.f76879i;
        return ((Boolean) oVar.f76900f.invoke()).booleanValue() && ((Boolean) oVar.f76901g.invoke()).booleanValue();
    }

    public final v0 p() {
        Object value = this.v.getValue();
        value.getClass();
        return (v0) value;
    }

    public final void s() {
        String screenName;
        Integer position;
        e eVar = this.f76875e;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = eVar.f76863e;
        if (o()) {
            boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) eVar.f76862d).T();
            Restaurant restaurant = this.f76880j;
            if (!zT) {
                String str = restaurant.mId;
                str.getClass();
                iVar.getClass();
                iVar.f77252l = str;
                this.f76876f.f69854a.a(new h1("login", null, null, null, null, null, null, new RestaurantCardComposeViewModel$handleFavouriteTap$1(0, this, h.class, "canHandleAction", "canHandleAction()Z", 0), 126));
                return;
            }
            this.n = !this.n;
            v0 v0VarN = v0.n(p(), this.n, i());
            q0 q0Var = this.v;
            q0Var.getClass();
            q0Var.l(null, v0VarN);
            boolean z = this.n;
            AnalyticsData analyticsData = this.b;
            if (analyticsData != null) {
                analyticsData.addExtraParam(new Pair("Favorite", String.valueOf(z)), new Pair("collid", "VERTICAL_LISTING"));
            }
            CollectionMetadata collectionMetadata = this.f76872a.getCollectionMetadata();
            String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
            String strD = (theme == null || StringsKt.T(theme)) ? "" : defpackage.w.D("t=", theme, "~");
            if (!StringsKt.T("VERTICAL_LISTING")) {
                strD = strD.concat("collid=VERTICAL_LISTING");
            }
            in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = this.f76874d;
                if (StringsKt.T(screenName)) {
                    screenName = "-";
                }
            }
            eVar.f76860a.d(aVar.s(screenName, "click-favorite-button-item", restaurant.mId, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.f76881k : position.intValue(), strD + "~Favorite=" + z, analyticsData != null ? analyticsData.getExtraData() : null));
            in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(this.n, restaurant.mId);
            iVar.getClass();
            iVar.f77248h.invoke(oVar);
        }
    }

    public final boolean t() {
        Restaurant restaurant = this.f76880j;
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        String freeDelMessage = swiggyOneInfo != null ? swiggyOneInfo.getFreeDelMessage() : null;
        if (freeDelMessage != null && !StringsKt.T(freeDelMessage)) {
            return true;
        }
        SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
        String exclusiveOfferMessage = swiggyOneInfo2 != null ? swiggyOneInfo2.getExclusiveOfferMessage() : null;
        return (exclusiveOfferMessage == null || StringsKt.T(exclusiveOfferMessage)) ? false : true;
    }

    public final boolean v() {
        ThemeInfo defaultMode;
        WidgetTheme widgetTheme = this.f76872a.getWidgetTheme();
        return ((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK;
    }

    public final void w(RestaurantCardExtraActionType restaurantCardExtraActionType) {
        in.swiggy.android.analytics.interfaces.a aVar = this.f76875e.f76860a;
        String str = this.f76880j.mId;
        String strH = h(restaurantCardExtraActionType);
        AnalyticsData analyticsData = this.b;
        aVar.d(aVar.s(this.f76874d, "click-explicit-half-card", str, this.f76881k, strH, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final void x() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f76875e.f76860a;
        String str = this.f76880j.mId;
        AnalyticsData analyticsData = this.b;
        aVar.d(aVar.v(this.f76881k, this.f76874d, "click-close-explicit-half-card", str, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final boolean y(boolean z) {
        if (z) {
            return false;
        }
        in.swiggy.android.apputils.models.a aVarA = this.f76875e.f76863e.a();
        return ((aVarA != null ? aVarA.getHiddenCard() : null) == null || Intrinsics.e(this.f76874d, "explore") || this.f76880j.restaurantDisplayType == RestaurantDisplayType.WithoutPslaAndRating) ? false : true;
    }

    public final void z(boolean z) {
        q0 q0Var = this.f76883m;
        if (((Boolean) q0Var.getValue()).booleanValue() == z) {
            return;
        }
        com.airbnb.lottie.compose.a.B(z, q0Var, null);
    }
}
