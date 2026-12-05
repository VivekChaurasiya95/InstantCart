package in.swiggy.android.widget.rxcards.viewmodels;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.feature.freedel.FreeDeliveryLogo;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.CommsStyling;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.icon.Icon;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.DotIndicatorPosition;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77951a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f77951a = i2;
        this.b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:227:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:303:0x051d  */
    /* JADX WARN: Code duplicated, block: B:435:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:459:0x084e  */
    /* JADX WARN: Code duplicated, block: B:484:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:485:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:487:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:488:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:495:0x0903  */
    /* JADX WARN: Code duplicated, block: B:502:0x0914  */
    /* JADX WARN: Code duplicated, block: B:505:0x091b  */
    /* JADX WARN: Code duplicated, block: B:506:0x093d  */
    /* JADX WARN: Code duplicated, block: B:509:0x094b  */
    /* JADX WARN: Code duplicated, block: B:510:0x094e  */
    /* JADX WARN: Code duplicated, block: B:513:0x0956  */
    /* JADX WARN: Code duplicated, block: B:515:0x095f  */
    /* JADX WARN: Code duplicated, block: B:519:0x0980  */
    /* JADX WARN: Code duplicated, block: B:522:0x0989  */
    /* JADX WARN: Code duplicated, block: B:524:0x0991  */
    /* JADX WARN: Code duplicated, block: B:525:0x0994  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:538:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:542:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:543:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:505:0x091b, please report this as an issue */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.dls.componentkit.restaurantcard.datamodel.b bVar;
        int i2;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.c cVar;
        String str;
        List listI1;
        boolean z;
        TextBadge textBadge;
        List listSubList;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.k kVar;
        com.payu.crashlogger.e eVar;
        TextColor textColorC;
        String text;
        TextMessage title;
        boolean z2;
        List list;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVarK;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.c cVar2;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV4;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVarK2;
        Boolean boolValueOf;
        String message;
        List discountInfosList;
        Object next;
        DiscountCalloutInfo discountCalloutInfo;
        String logo;
        List discountInfosList2;
        Object next2;
        String exclusiveOfferMessage;
        Restaurant restaurant;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVarA;
        OrderabilityCommunication orderabilityCommunication;
        String text2;
        OrderabilityCommunication orderabilityCommunication2;
        String text3;
        String strJ;
        String str2;
        String str3;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.h hVar;
        TextMessage subTitle;
        TextMessage title2;
        String value;
        boolean z3;
        RestaurantFooterInfoDto restaurantFooterInfoDto;
        RestaurantFooterInfoDto restaurantFooterInfoDto2;
        in.swiggy.android.dls.imageloading.e eVar2;
        int i3;
        Integer numValueOf;
        Integer num;
        String iconId;
        String footerText;
        String upperCase;
        DiscountCalloutInfo discountCalloutInfo2;
        String message2;
        DiscountCalloutInfo discountCalloutInfo3;
        CommsStyling commsStyling;
        String freeDeliveryTextColor;
        String freeDelMessage;
        List discountInfosList3;
        Object obj;
        List discountInfosList4;
        Object obj2;
        List discountInfosList5;
        Object obj3;
        String strH;
        in.swiggy.android.dovoucher.di.a oVar;
        List discountInfosList6;
        Object obj4;
        String str4 = "";
        boolean z4 = true;
        switch (this.f77951a) {
            case 0:
                e eVar3 = this.b;
                com.payu.crashlogger.e jVar = in.swiggy.dls.componentkit.restaurantcard.datamodel.i.f81779a;
                boolean zM1 = eVar3.m1();
                String str5 = eVar3.f78003h.mName;
                str5.getClass();
                Restaurant restaurant2 = eVar3.f78003h;
                if (eVar3.l1() || eVar3.k1()) {
                    bVar = null;
                } else {
                    RestaurantSla restaurantSla = restaurant2.sla;
                    Integer numValueOf2 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS ? Integer.valueOf(in.swiggy.android.widget.rxcards.d.ic_bolt) : null;
                    boolean zM2 = eVar3.m1();
                    String strO = restaurant2.o();
                    String strK = strO != null ? x0.k(strO) : "";
                    in.swiggy.dls.componentkit.restaurantcard.datamodel.m mVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.m(strK, ((d) eVar3.U2.getF87262a()).f77956a, numValueOf2);
                    String strH2 = h0.H(restaurant2);
                    SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                    String freeDelMessage2 = swiggyOneInfo != null ? swiggyOneInfo.getFreeDelMessage() : null;
                    if (freeDelMessage2 == null || StringsKt.T(freeDelMessage2)) {
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = (AggregatedDiscountInfoV3) eVar3.L2.getF87262a();
                        String message3 = (aggregatedDiscountInfoV5 == null || (discountCalloutInfo3 = aggregatedDiscountInfoV5.getDiscountCalloutInfo()) == null) ? null : discountCalloutInfo3.getMessage();
                        if (message3 != null && !StringsKt.T(message3)) {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV6 = (AggregatedDiscountInfoV3) eVar3.L2.getF87262a();
                            if (aggregatedDiscountInfoV6 == null || (discountCalloutInfo2 = aggregatedDiscountInfoV6.getDiscountCalloutInfo()) == null || (message2 = discountCalloutInfo2.getMessage()) == null) {
                                upperCase = "";
                            } else {
                                upperCase = message2.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                            }
                        } else if (strH2 == null || StringsKt.T(strH2) || !((Boolean) eVar3.O2.getF87262a()).booleanValue()) {
                            upperCase = "";
                        } else {
                            upperCase = strH2.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        }
                    } else {
                        SwiggyOneInfo swiggyOneInfo2 = restaurant2.swiggyOneInfo;
                        if (swiggyOneInfo2 == null || (freeDelMessage = swiggyOneInfo2.getFreeDelMessage()) == null) {
                            upperCase = "";
                        } else {
                            upperCase = freeDelMessage.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        }
                    }
                    SwiggyOneInfo swiggyOneInfo3 = restaurant2.swiggyOneInfo;
                    Integer badgeType = swiggyOneInfo3 != null ? swiggyOneInfo3.getBadgeType() : null;
                    TextColor textColor = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? TextColor.COLOR_SECONDARY_ONE_BLCK : badgeType == null ? null : TextColor.SPECIAL_PRIMARY;
                    if (textColor == null) {
                        textColor = ((AggregatedDiscountInfoV3) eVar3.M2.getF87262a()) != null ? TextColor.COLOR_PRIMARY : (strH2 == null || StringsKt.T(strH2) || !((Boolean) eVar3.O2.getF87262a()).booleanValue()) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.COLOR_PRIMARY;
                    }
                    OrderabilityCommunication orderabilityCommunication3 = restaurant2.orderabilityCommunication;
                    if (orderabilityCommunication3 == null || (commsStyling = orderabilityCommunication3.getCommsStyling()) == null || (freeDeliveryTextColor = commsStyling.getFreeDeliveryTextColor()) == null || in.swiggy.android.instamart_widgets.di.a.P(freeDeliveryTextColor, ((d) eVar3.U2.getF87262a()).f77956a) == null) {
                        ((d) eVar3.U2.getF87262a()).getClass();
                    }
                    bVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.b(mVar, new in.swiggy.dls.componentkit.restaurantcard.datamodel.d(upperCase, textColor), ((d) eVar3.U2.getF87262a()).b, zM2 ? in.swiggy.dls.componentkit.f.dls_ck_circle_bg_black : in.swiggy.dls.componentkit.f.dls_ck_circle_bg, zM2 ? in.swiggy.dls.componentkit.f.dls_ck_sla_dark_bg : in.swiggy.dls.componentkit.f.dls_ck_sla_bg);
                    if (StringsKt.T(strK) && StringsKt.T(upperCase)) {
                        bVar = null;
                    }
                }
                in.swiggy.android.mvvm.services.k kVar2 = eVar3.o;
                Restaurant restaurant3 = eVar3.f78003h;
                if (eVar3.l1()) {
                    cVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.c(0, "");
                } else {
                    String strL = restaurant3.l();
                    String strO2 = (strL == null || StringsKt.T(strL)) ? "-- " : androidx.camera.camera2.internal.l.o(restaurant3.l(), eVar3.Q0());
                    in.swiggy.android.apputils.configurablerating.b bVar2 = eVar3.D;
                    boolean zQ = restaurant3.q();
                    bVar2.getClass();
                    RatingAssetBracket ratingAssetBracketValueOf = RatingAssetBracket.GREY;
                    if (!strO2.equals("--") && zQ) {
                        if (strO2.equals("NEW")) {
                            ratingAssetBracketValueOf = RatingAssetBracket.GREEN;
                        } else {
                            try {
                                Map map = (Map) bVar2.b.getF87262a();
                                if (map != null) {
                                    boolean z5 = false;
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (strO2.compareTo((String) entry.getKey()) >= 0 && !z5) {
                                            z5 = true;
                                            ratingAssetBracketValueOf = RatingAssetBracket.valueOf((String) entry.getValue());
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    int i4 = in.swiggy.android.apputils.configurablerating.a.f30310a[ratingAssetBracketValueOf.ordinal()];
                    if (i4 == 1) {
                        i2 = in.swiggy.dls.componentkit.f.dls_ck_rating_background_grey;
                    } else if (i4 == 2) {
                        i2 = in.swiggy.dls.componentkit.f.dls_ck_rating_background_orange;
                    } else if (i4 != 3) {
                        i2 = i4 != 4 ? in.swiggy.dls.componentkit.f.dls_ck_rating_background_green_2 : in.swiggy.dls.componentkit.f.dls_ck_rating_background_green_2;
                    } else {
                        i2 = in.swiggy.dls.componentkit.f.dls_ck_rating_background_green;
                    }
                    String strB = restaurant3.b();
                    if (strB == null) {
                        strB = "";
                    }
                    String strH3 = restaurant3.h();
                    if (strH3 == null) {
                        strH3 = "";
                    }
                    if (strB.length() == 0 && strH3.length() == 0) {
                        cVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.c(i2, strO2);
                    } else {
                        cVar = strB.length() == 0 ? new in.swiggy.dls.componentkit.restaurantcard.datamodel.c(i2, kVar2.d(in.swiggy.android.widget.rxcards.g.dot_separated_strings, strO2, strH3)) : strH3.length() == 0 ? new in.swiggy.dls.componentkit.restaurantcard.datamodel.c(i2, kVar2.d(in.swiggy.android.widget.rxcards.g.dot_separated_strings, strO2, strB)) : new in.swiggy.dls.componentkit.restaurantcard.datamodel.c(i2, kVar2.d(in.swiggy.android.widget.rxcards.g.dot_and_coma_separated_string, strO2, strB, strH3));
                    }
                }
                Restaurant restaurant4 = eVar3.f78003h;
                if (eVar3.l1() || !eVar3.D2) {
                    str = "";
                } else {
                    String strD = com.google.android.play.core.appupdate.b.v0(restaurant4.d(2)) ? restaurant4.d(2) : "";
                    String str6 = com.bumptech.glide.d.e0(restaurant4.mCostForTwoMessage) ? restaurant4.mCostForTwoMessage : restaurant4.mCostForTwoString;
                    strD.getClass();
                    if (strD.length() == 0 && (str6 == null || StringsKt.T(str6))) {
                        str = "";
                    } else {
                        str6.getClass();
                        if (str6.length() == 0) {
                            str = strD;
                        } else if (strD.length() == 0) {
                            str = str6;
                        } else {
                            strD = eVar3.o.d(in.swiggy.android.widget.rxcards.g.dot_separated_strings, strD, str6);
                            str = strD;
                        }
                    }
                }
                if (eVar3.l1()) {
                    listI1 = z.c(new in.swiggy.dls.componentkit.restaurantcard.datamodel.e(new in.swiggy.android.dls.imageloading.e(eVar3.K0(), in.swiggy.android.commonsui.utils.dls.j.b(eVar3.x, true, null, null, false, true, 494), in.swiggy.android.commonsui.utils.dls.i.c(eVar3.y, in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24)), false));
                } else {
                    listI1 = eVar3.i1();
                    if (listI1.isEmpty()) {
                        String str7 = eVar3.f78003h.mImagePath;
                        str7.getClass();
                        listI1 = z.c(new in.swiggy.dls.componentkit.restaurantcard.datamodel.e(new in.swiggy.android.dls.imageloading.e(str7, in.swiggy.android.commonsui.utils.dls.j.b(eVar3.x, eVar3.k1(), null, null, false, true, 494), in.swiggy.android.commonsui.utils.dls.i.c(eVar3.y, in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24)), eVar3.k1()));
                    }
                }
                List list2 = listI1;
                Restaurant restaurant5 = eVar3.f78003h;
                if (!eVar3.m1() || com.facebook.appevents.j.O(eVar3.B.getValue("android_enable_gourmet_rx_badge"), false)) {
                    ArrayList arrayList = new ArrayList();
                    List imageBadges = restaurant5.restaurantBadges.getImageBadges();
                    if (imageBadges != null) {
                        Iterator it = imageBadges.iterator();
                        while (it.hasNext()) {
                            String imageId = ((ImageBadge) it.next()).getImageId();
                            if (imageId == null) {
                                imageId = "";
                            }
                            if (com.google.android.play.core.appupdate.b.v0(imageId)) {
                                arrayList.add(new in.swiggy.dls.componentkit.restaurantcard.datamodel.a(new in.swiggy.android.dls.imageloading.e(imageId, in.swiggy.android.commonsui.utils.dls.j.b(eVar3.x, false, null, null, false, true, 495), in.swiggy.android.commonsui.utils.dls.i.c(eVar3.y, 0, false, null, false, 30)), ""));
                            }
                            z4 = z4;
                        }
                    }
                    z = z4;
                    if (arrayList.isEmpty()) {
                        List textExtendedBadges = restaurant5.restaurantBadges.getTextExtendedBadges();
                        if (textExtendedBadges != null && (textBadge = (TextBadge) CollectionsKt.firstOrNull(textExtendedBadges)) != null) {
                            String iconId2 = textBadge.getIconId();
                            if (iconId2 == null) {
                                iconId2 = "";
                            }
                            String shortDesc = textBadge.getShortDesc();
                            if (shortDesc == null) {
                                shortDesc = "";
                            }
                            if (com.google.android.play.core.appupdate.b.v0(iconId2) || com.google.android.play.core.appupdate.b.v0(shortDesc)) {
                                arrayList.add(new in.swiggy.dls.componentkit.restaurantcard.datamodel.a(new in.swiggy.android.dls.imageloading.e(iconId2, in.swiggy.android.commonsui.utils.dls.j.b(eVar3.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(eVar3.y, 0, false, null, false, 30)), shortDesc));
                            }
                        }
                    } else if (arrayList.size() > 2) {
                        listSubList = arrayList.subList(0, 2);
                    }
                    listSubList = arrayList;
                } else {
                    z = true;
                    listSubList = EmptyList.f87280a;
                }
                if (eVar3.l1()) {
                    eVar = jVar;
                } else {
                    String color = "color_positive";
                    TextColor textColorC2 = in.swiggy.android.dlsutils.e.c("color_positive", "text_color_high_emphasis");
                    if (eVar3.k1() || eVar3.l1()) {
                        kVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.k("", textColorC2);
                    } else {
                        OrderabilityCommunication orderabilityCommunication4 = eVar3.f78003h.orderabilityCommunication;
                        if (orderabilityCommunication4 == null || (title = orderabilityCommunication4.getTitle()) == null) {
                            textColorC = textColorC2;
                            text = "";
                        } else {
                            String color2 = title.getColor();
                            if (color2 != null && color2.length() != 0) {
                                color = title.getColor();
                            }
                            text = title.getText();
                            if (text == null) {
                                text = "";
                            }
                            textColorC = in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                        }
                        kVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.k(text, textColorC);
                    }
                    eVar = kVar;
                }
                in.swiggy.android.commonsui.utils.dls.i iVar = eVar3.y;
                in.swiggy.android.commonsui.utils.dls.j jVar2 = eVar3.x;
                Restaurant restaurant6 = eVar3.f78003h;
                if (!eVar3.l1()) {
                    if (!eVar3.k1()) {
                        ArrayList arrayList2 = new ArrayList();
                        in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVarJ = h0.J(restaurant6, (AggregatedDiscountInfoV3) eVar3.L2.getF87262a(), jVar2, iVar);
                        in.swiggy.android.dovoucher.di.a aVar = ((d) eVar3.U2.getF87262a()).f77957c;
                        in.swiggy.dls.componentkit.restaurantcard.datamodel.n nVar = aVar instanceof in.swiggy.dls.componentkit.restaurantcard.datamodel.n ? (in.swiggy.dls.componentkit.restaurantcard.datamodel.n) aVar : null;
                        SwiggyOneInfo swiggyOneInfo4 = restaurant6.swiggyOneInfo;
                        in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVarK3 = (swiggyOneInfo4 == null || (exclusiveOfferMessage = swiggyOneInfo4.getExclusiveOfferMessage()) == null || StringsKt.T(exclusiveOfferMessage)) ? null : h0.K("", in.swiggy.android.dodineoutwidgets.di.a.j(exclusiveOfferMessage), nVar != null ? nVar.f81796c : 0, jVar2, iVar);
                        boolean zBooleanValue = ((Boolean) eVar3.O2.getF87262a()).booleanValue();
                        z2 = zM1;
                        AggregatedDiscountInfoV4 aggregatedDiscountInfoV7 = restaurant6.mAggregatedDiscountInfoV4;
                        if (aggregatedDiscountInfoV7 == null || (discountInfosList2 = aggregatedDiscountInfoV7.getDiscountInfosList()) == null) {
                            list = listSubList;
                            aggregatedDiscountInfoV3 = null;
                        } else {
                            Iterator it2 = discountInfosList2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    Iterator it3 = it2;
                                    list = listSubList;
                                    if (((AggregatedDiscountInfoV3) next2).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT) {
                                        listSubList = list;
                                        it2 = it3;
                                    }
                                } else {
                                    list = listSubList;
                                    next2 = null;
                                }
                            }
                            aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next2;
                        }
                        if (aggregatedDiscountInfoV3 == null || (discountCalloutInfo = aggregatedDiscountInfoV3.getDiscountCalloutInfo()) == null) {
                            gVarK = null;
                        } else {
                            String message4 = discountCalloutInfo.getMessage();
                            if (message4 == null) {
                                message4 = "";
                            }
                            FreeDeliveryLogo logoCtx = discountCalloutInfo.getLogoCtx();
                            if (logoCtx == null || (logo = logoCtx.getLogo()) == null) {
                                logo = "";
                            }
                            if (StringsKt.T(message4) || !zBooleanValue) {
                                gVarK = null;
                            } else {
                                gVarK = h0.K(logo, com.payu.crashlogger.e.o(message4), in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new, jVar2, iVar);
                            }
                        }
                        int i5 = in.swiggy.android.widget.rxcards.d.ic_pocket_hero;
                        AggregatedDiscountInfoV4 aggregatedDiscountInfoV8 = restaurant6.mAggregatedDiscountInfoV4;
                        if (aggregatedDiscountInfoV8 == null || (discountInfosList = aggregatedDiscountInfoV8.getDiscountInfosList()) == null) {
                            cVar2 = cVar;
                            aggregatedDiscountInfoV4 = null;
                        } else {
                            Iterator it4 = discountInfosList.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next = it4.next();
                                    cVar2 = cVar;
                                    Iterator it5 = it4;
                                    if (((AggregatedDiscountInfoV3) next).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                                        it4 = it5;
                                        cVar = cVar2;
                                    }
                                } else {
                                    cVar2 = cVar;
                                    next = null;
                                }
                            }
                            aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV3) next;
                        }
                        if (aggregatedDiscountInfoV4 == null) {
                            gVarK2 = null;
                        } else {
                            DiscountCalloutInfo discountCalloutInfo4 = aggregatedDiscountInfoV4.getDiscountCalloutInfo();
                            if (discountCalloutInfo4 == null || (message = discountCalloutInfo4.getMessage()) == null) {
                                message = "";
                            }
                            if (StringsKt.T(message)) {
                                gVarK2 = null;
                            } else {
                                gVarK2 = h0.K("", in.swiggy.android.dodineoutwidgets.di.a.j(message), i5, jVar2, iVar);
                            }
                        }
                        if (gVarK != null) {
                            if (gVarK3 == null || gVarJ == null) {
                                boolValueOf = null;
                            } else {
                                arrayList2.add(gVarK3);
                                arrayList2.add(gVarK);
                                boolValueOf = Boolean.valueOf(arrayList2.add(gVarJ));
                            }
                            if (boolValueOf == null) {
                                if (gVarK3 != null) {
                                    arrayList2.add(gVarK3);
                                }
                                if (gVarJ != null) {
                                    arrayList2.add(gVarJ);
                                }
                                arrayList2.add(gVarK);
                            }
                        } else {
                            if (gVarJ != null) {
                                arrayList2.add(gVarJ);
                            }
                            if (gVarK3 != null) {
                                arrayList2.add(gVarK3);
                            }
                            if (gVarK2 != null) {
                                arrayList2.add(gVarK2);
                            }
                        }
                        jVar = !arrayList2.isEmpty() ? new in.swiggy.dls.componentkit.restaurantcard.datamodel.j(arrayList2, new c(eVar3, 4)) : jVar;
                    }
                    restaurant = eVar3.f78003h;
                    if (eVar3.l1()) {
                        hVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.h(false, null, null, "", "");
                    } else {
                        in.swiggy.android.dls.c cVar3 = new in.swiggy.android.dls.c(eVar3.f2.b, new RestaurantCardViewModel$getOverlayComponentsInfo$favoriteInfo$1(0, eVar3, e.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new c(eVar3, 2), new c(eVar3, 3));
                        if (eVar3.y1) {
                            hVarA = eVar3.P0().a(in.swiggy.android.widget.rxcards.c.vertical_listing_offset, com.bumptech.glide.d.h0(eVar3.I0()));
                        } else {
                            hVarA = null;
                        }
                        orderabilityCommunication = restaurant.orderabilityCommunication;
                        if (orderabilityCommunication != null || (title2 = orderabilityCommunication.getTitle()) == null || (text2 = title2.getText()) == null) {
                            text2 = "";
                        }
                        orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        if (orderabilityCommunication2 != null || (subTitle = orderabilityCommunication2.getSubTitle()) == null || (text3 = subTitle.getText()) == null) {
                            text3 = "";
                        }
                        if (com.google.android.play.core.appupdate.b.v0(text2)) {
                            String strJ2 = in.swiggy.android.dodineoutwidgets.di.a.j(text2);
                            String lowerCase = text3.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            strJ = strJ2 + " " + lowerCase;
                        } else {
                            strJ = in.swiggy.android.dodineoutwidgets.di.a.j(text3);
                        }
                        boolean z6 = eVar3.o2;
                        if (eVar3.k1()) {
                            str2 = strJ;
                        } else {
                            str2 = "";
                        }
                        if (eVar3.k1()) {
                            str3 = eVar3.A1;
                        } else {
                            str3 = "";
                        }
                        hVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.h(z6, cVar3, hVarA, str2, str3);
                    }
                    boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(eVar3.B);
                    String strR0 = eVar3.R0();
                    String str8 = eVar3.x1;
                    value = eVar3.B.getValue("enable_parallax_in_media_cards");
                    if (value == null) {
                        value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    if (com.facebook.appevents.j.O(value, false)) {
                        in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
                        if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                    } else {
                        z3 = false;
                    }
                    boolean zBooleanValue2 = ((Boolean) eVar3.R2.getF87262a()).booleanValue();
                    restaurantFooterInfoDto = eVar3.f78003h.restaurantFooterInfoDto;
                    if (restaurantFooterInfoDto != null && (footerText = restaurantFooterInfoDto.getFooterText()) != null) {
                        str4 = footerText;
                    }
                    restaurantFooterInfoDto2 = eVar3.f78003h.restaurantFooterInfoDto;
                    if (restaurantFooterInfoDto2 != null || (iconId = restaurantFooterInfoDto2.getIconId()) == null || iconId.length() == 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = new in.swiggy.android.dls.imageloading.e(iconId, in.swiggy.android.commonsui.utils.dls.j.b(eVar3.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(eVar3.y, 0, true, BucketKey$BucketKeyValue.PASSIVE, false, 25));
                    }
                    DotIndicatorPosition dotIndicatorPosition = eVar3.E2;
                    List listH1 = eVar3.h1();
                    boolean z7 = !z2;
                    i3 = eVar3.F2;
                    numValueOf = Integer.valueOf(i3);
                    if (i3 > 0) {
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                    return new in.swiggy.dls.componentkit.restaurantcard.datamodel.l(list2, list, str5, bVar, cVar2, str, eVar, jVar, hVar, zA, strR0, str8, new b(eVar3, z ? 1 : 0), z3, zBooleanValue2, str4, eVar2, listH1, dotIndicatorPosition, new b(eVar3, 0), z7, num, eVar3.G2, eVar3.H2);
                }
                jVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.k(restaurant6.disabledInfo.getDisabledDescription(), TextColor.COLOR_NEGATIVE);
                z2 = zM1;
                list = listSubList;
                cVar2 = cVar;
                restaurant = eVar3.f78003h;
                if (eVar3.l1()) {
                    hVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.h(false, null, null, "", "");
                } else {
                    in.swiggy.android.dls.c cVar4 = new in.swiggy.android.dls.c(eVar3.f2.b, new RestaurantCardViewModel$getOverlayComponentsInfo$favoriteInfo$1(0, eVar3, e.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new c(eVar3, 2), new c(eVar3, 3));
                    if (eVar3.y1) {
                        hVarA = eVar3.P0().a(in.swiggy.android.widget.rxcards.c.vertical_listing_offset, com.bumptech.glide.d.h0(eVar3.I0()));
                    } else {
                        hVarA = null;
                    }
                    orderabilityCommunication = restaurant.orderabilityCommunication;
                    if (orderabilityCommunication != null) {
                        text2 = "";
                    } else {
                        text2 = "";
                    }
                    orderabilityCommunication2 = restaurant.orderabilityCommunication;
                    if (orderabilityCommunication2 != null) {
                        text3 = "";
                    } else {
                        text3 = "";
                    }
                    if (com.google.android.play.core.appupdate.b.v0(text2)) {
                        String strJ3 = in.swiggy.android.dodineoutwidgets.di.a.j(text2);
                        String lowerCase2 = text3.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        strJ = strJ3 + " " + lowerCase2;
                    } else {
                        strJ = in.swiggy.android.dodineoutwidgets.di.a.j(text3);
                    }
                    boolean z8 = eVar3.o2;
                    if (eVar3.k1()) {
                        str2 = strJ;
                    } else {
                        str2 = "";
                    }
                    if (eVar3.k1()) {
                        str3 = eVar3.A1;
                    } else {
                        str3 = "";
                    }
                    hVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.h(z8, cVar4, hVarA, str2, str3);
                }
                boolean zA2 = in.swiggy.android.perfmetrics.utils.b.f62146a.a(eVar3.B);
                String strR1 = eVar3.R0();
                String str9 = eVar3.x1;
                value = eVar3.B.getValue("enable_parallax_in_media_cards");
                if (value == null) {
                    value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                if (com.facebook.appevents.j.O(value, false)) {
                    in.swiggy.android.commons.liteListing.h hVar3 = in.swiggy.android.commons.liteListing.g.f31891a;
                    if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                boolean zBooleanValue3 = ((Boolean) eVar3.R2.getF87262a()).booleanValue();
                restaurantFooterInfoDto = eVar3.f78003h.restaurantFooterInfoDto;
                if (restaurantFooterInfoDto != null) {
                    str4 = footerText;
                }
                restaurantFooterInfoDto2 = eVar3.f78003h.restaurantFooterInfoDto;
                if (restaurantFooterInfoDto2 != null) {
                    eVar2 = null;
                } else {
                    eVar2 = null;
                }
                DotIndicatorPosition dotIndicatorPosition2 = eVar3.E2;
                List listH2 = eVar3.h1();
                boolean z9 = !z2;
                i3 = eVar3.F2;
                numValueOf = Integer.valueOf(i3);
                if (i3 > 0) {
                    num = numValueOf;
                } else {
                    num = null;
                }
                return new in.swiggy.dls.componentkit.restaurantcard.datamodel.l(list2, list, str5, bVar, cVar2, str, eVar, jVar, hVar, zA2, strR1, str9, new b(eVar3, z ? 1 : 0), z3, zBooleanValue3, str4, eVar2, listH2, dotIndicatorPosition2, new b(eVar3, 0), z9, num, eVar3.G2, eVar3.H2);
            case 1:
                return Boolean.valueOf(this.b.f78003h.disabledInfo.getIsDisabled());
            case 2:
                e eVar4 = this.b;
                return new in.swiggy.android.dls.a(String.valueOf(eVar4.P.b), String.valueOf(eVar4.Q.b));
            case 3:
                return String.valueOf(this.b.P.b);
            case 4:
                e eVar5 = this.b;
                eVar5.f1().getClass();
                eVar5.Q2.f(true);
                return Unit.f87273a;
            case 5:
                AggregatedDiscountInfoV4 aggregatedDiscountInfoV9 = this.b.f78003h.mAggregatedDiscountInfoV4;
                if (aggregatedDiscountInfoV9 == null || (discountInfosList3 = aggregatedDiscountInfoV9.getDiscountInfosList()) == null) {
                    return null;
                }
                for (Object obj5 : discountInfosList3) {
                    AggregatedDiscountInfoV3 aggregatedDiscountInfoV10 = (AggregatedDiscountInfoV3) obj5;
                    if (aggregatedDiscountInfoV10.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV10.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE && aggregatedDiscountInfoV10.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT && aggregatedDiscountInfoV10.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                        obj = obj5;
                        return (AggregatedDiscountInfoV3) obj;
                    }
                }
                obj = null;
                return (AggregatedDiscountInfoV3) obj;
            case 6:
                AggregatedDiscountInfoV4 aggregatedDiscountInfoV11 = this.b.f78003h.mAggregatedDiscountInfoV4;
                if (aggregatedDiscountInfoV11 == null || (discountInfosList4 = aggregatedDiscountInfoV11.getDiscountInfosList()) == null) {
                    return null;
                }
                for (Object obj6 : discountInfosList4) {
                    if (((AggregatedDiscountInfoV3) obj6).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                        obj2 = obj6;
                        return (AggregatedDiscountInfoV3) obj2;
                    }
                }
                obj2 = null;
                return (AggregatedDiscountInfoV3) obj2;
            case 7:
                AggregatedDiscountInfoV4 aggregatedDiscountInfoV12 = this.b.f78003h.mAggregatedDiscountInfoV4;
                if (aggregatedDiscountInfoV12 == null || (discountInfosList5 = aggregatedDiscountInfoV12.getDiscountInfosList()) == null) {
                    return null;
                }
                for (Object obj7 : discountInfosList5) {
                    if (((AggregatedDiscountInfoV3) obj7).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT) {
                        obj3 = obj7;
                        return (AggregatedDiscountInfoV3) obj3;
                    }
                }
                obj3 = null;
                return (AggregatedDiscountInfoV3) obj3;
            case 8:
                return Boolean.valueOf(g0.d(this.b.B));
            case 9:
                return Boolean.valueOf(!this.b.C0.b);
            case 10:
                return Boolean.valueOf(Intrinsics.e(this.b.B.getValue("bigrx_thumbnail_height"), "increased_bigrx_thumbnail"));
            default:
                e eVar6 = this.b;
                Restaurant restaurant7 = eVar6.f78003h;
                SwiggyOneInfo swiggyOneInfo5 = restaurant7.swiggyOneInfo;
                String freeDelMessage3 = swiggyOneInfo5 != null ? swiggyOneInfo5.getFreeDelMessage() : null;
                if (freeDelMessage3 == null || StringsKt.T(freeDelMessage3)) {
                    SwiggyOneInfo swiggyOneInfo6 = restaurant7.swiggyOneInfo;
                    String exclusiveOfferMessage2 = swiggyOneInfo6 != null ? swiggyOneInfo6.getExclusiveOfferMessage() : null;
                    if (exclusiveOfferMessage2 == null || StringsKt.T(exclusiveOfferMessage2)) {
                        TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        AggregatedDiscountInfoV4 aggregatedDiscountInfoV13 = restaurant7.mAggregatedDiscountInfoV4;
                        if (aggregatedDiscountInfoV13 == null || (discountInfosList6 = aggregatedDiscountInfoV13.getDiscountInfosList()) == null) {
                            strH = h0.H(restaurant7);
                            if (strH == null && !StringsKt.T(strH) && ((Boolean) eVar6.O2.getF87262a()).booleanValue()) {
                                oVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.n(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter_big_cards);
                            } else {
                                oVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.o(new in.swiggy.android.dls.imageloading.e("", in.swiggy.android.commonsui.utils.dls.j.b(eVar6.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(eVar6.y, 0, false, null, false, 31)));
                            }
                        } else {
                            Iterator it6 = discountInfosList6.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    Object next3 = it6.next();
                                    if (((AggregatedDiscountInfoV3) next3).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                                        obj4 = next3;
                                    }
                                } else {
                                    obj4 = null;
                                }
                            }
                            if (((AggregatedDiscountInfoV3) obj4) != null) {
                                oVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.n(in.swiggy.android.widget.rxcards.d.ic_pocket_hero);
                            } else {
                                strH = h0.H(restaurant7);
                                if (strH == null) {
                                    oVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.o(new in.swiggy.android.dls.imageloading.e("", in.swiggy.android.commonsui.utils.dls.j.b(eVar6.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(eVar6.y, 0, false, null, false, 31)));
                                } else {
                                    oVar = new in.swiggy.dls.componentkit.restaurantcard.datamodel.o(new in.swiggy.android.dls.imageloading.e("", in.swiggy.android.commonsui.utils.dls.j.b(eVar6.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(eVar6.y, 0, false, null, false, 31)));
                                }
                            }
                        }
                        return new d(textColor2, oVar, new in.swiggy.dls.componentkit.restaurantcard.datamodel.o(new in.swiggy.android.dls.imageloading.e("", in.swiggy.android.commonsui.utils.dls.j.b(eVar6.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(eVar6.y, 0, false, null, false, 30))));
                    }
                }
                SwiggyOneInfo swiggyOneInfo7 = restaurant7.swiggyOneInfo;
                Integer badgeType2 = swiggyOneInfo7 != null ? swiggyOneInfo7.getBadgeType() : null;
                int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType2 != null && badgeType2.intValue() == badgeType3) {
                    RestaurantSla restaurantSla2 = restaurant7.sla;
                    return new d((restaurantSla2 != null ? restaurantSla2.iconType : null) == IconType.ICON_TYPE_EXPRESS ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.TEXT_COLOR_HIGH_EMPHASIS, new in.swiggy.dls.componentkit.restaurantcard.datamodel.n(in.swiggy.android.dls.i.dls_ck_one_blck_star), new in.swiggy.dls.componentkit.restaurantcard.datamodel.n(Icon.DLS_CK_ONE_BLCK_STAR_FLAT_12_DP.getResId()));
                }
                TextColor textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                int i6 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
                return new d(textColor3, new in.swiggy.dls.componentkit.restaurantcard.datamodel.n(i6), new in.swiggy.dls.componentkit.restaurantcard.datamodel.n(i6));
        }
    }
}
