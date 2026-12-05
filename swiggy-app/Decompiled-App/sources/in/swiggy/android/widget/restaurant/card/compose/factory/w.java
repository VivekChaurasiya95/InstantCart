package in.swiggy.android.widget.restaurant.card.compose.factory;

import android.content.SharedPreferences;
import android.net.Uri;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ShowMoreOutletsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.j0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.restaurant.card.compose.CalloutType;
import in.swiggy.android.widget.restaurant.card.compose.RestaurantCardExtraActionType;
import in.swiggy.android.widget.restaurant.card.compose.a1;
import in.swiggy.android.widget.restaurant.card.compose.b1;
import in.swiggy.android.widget.restaurant.card.compose.c1;
import in.swiggy.android.widget.restaurant.card.compose.d1;
import in.swiggy.android.widget.restaurant.card.compose.e1;
import in.swiggy.android.widget.restaurant.card.compose.f1;
import in.swiggy.android.widget.restaurant.card.compose.g1;
import in.swiggy.android.widget.restaurant.card.compose.h1;
import in.swiggy.android.widget.restaurant.card.compose.u1;
import in.swiggy.android.widget.restaurant.card.compose.v1;
import in.swiggy.android.widget.restaurant.card.compose.x1;
import in.swiggy.android.widget.restaurant.card.compose.z0;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.ExpressFrequencyCappingConfig;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantEntityExtraDetails;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends in.swiggy.android.widget.compose.kit.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f76925a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f76926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f76928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f76929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f76930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w1 f76931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f76932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Restaurant f76933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f76934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f76935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f76936m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final boolean q;
    public io.reactivex.disposables.b r;
    public io.reactivex.disposables.b s;
    public boolean t;
    public final androidx.concurrent.futures.q u;
    public final q0 v;
    public final r w;
    public final q0 x;
    public final e0 y;

    /* JADX WARN: Code duplicated, block: B:115:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02df  */
    /* JADX WARN: Code duplicated, block: B:198:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:201:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:202:0x0304  */
    /* JADX WARN: Code duplicated, block: B:204:0x0307  */
    /* JADX WARN: Code duplicated, block: B:224:0x0341  */
    /* JADX WARN: Code duplicated, block: B:226:0x034a  */
    /* JADX WARN: Code duplicated, block: B:231:0x0357  */
    /* JADX WARN: Code duplicated, block: B:237:0x0365  */
    /* JADX WARN: Code duplicated, block: B:241:0x0371  */
    /* JADX WARN: Code duplicated, block: B:242:0x0373 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x0375  */
    /* JADX WARN: Code duplicated, block: B:244:0x0377  */
    /* JADX WARN: Code duplicated, block: B:246:0x037b  */
    /* JADX WARN: Code duplicated, block: B:248:0x037f  */
    /* JADX WARN: Code duplicated, block: B:250:0x0385  */
    /* JADX WARN: Code duplicated, block: B:253:0x038c  */
    /* JADX WARN: Code duplicated, block: B:255:0x038f  */
    /* JADX WARN: Code duplicated, block: B:261:0x039c  */
    /* JADX WARN: Code duplicated, block: B:263:0x039f  */
    /* JADX WARN: Code duplicated, block: B:265:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:268:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:269:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:271:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:272:0x03da  */
    /* JADX WARN: Code duplicated, block: B:274:0x03de  */
    /* JADX WARN: Code duplicated, block: B:279:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:281:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:282:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:284:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:286:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:287:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:290:0x0401  */
    /* JADX WARN: Code duplicated, block: B:291:0x0404  */
    /* JADX WARN: Code duplicated, block: B:294:0x040a  */
    /* JADX WARN: Code duplicated, block: B:300:0x0420  */
    /* JADX WARN: Code duplicated, block: B:311:0x043d  */
    /* JADX WARN: Code duplicated, block: B:315:0x0446  */
    /* JADX WARN: Code duplicated, block: B:317:0x044a  */
    /* JADX WARN: Code duplicated, block: B:319:0x0455  */
    /* JADX WARN: Code duplicated, block: B:322:0x0461  */
    /* JADX WARN: Code duplicated, block: B:323:0x046b  */
    /* JADX WARN: Code duplicated, block: B:325:0x046f  */
    /* JADX WARN: Code duplicated, block: B:327:0x0483  */
    /* JADX WARN: Code duplicated, block: B:328:0x0486  */
    /* JADX WARN: Code duplicated, block: B:330:0x048e  */
    /* JADX WARN: Code duplicated, block: B:331:0x0491  */
    /* JADX WARN: Code duplicated, block: B:333:0x0499  */
    /* JADX WARN: Code duplicated, block: B:334:0x049c  */
    /* JADX WARN: Code duplicated, block: B:336:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:337:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:339:0x04ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x04af  */
    /* JADX WARN: Code duplicated, block: B:342:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:344:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:346:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:349:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:351:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:353:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:358:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:360:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:361:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:363:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:368:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:371:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:376:0x050b  */
    /* JADX WARN: Code duplicated, block: B:378:0x050e  */
    /* JADX WARN: Code duplicated, block: B:379:0x0511  */
    /* JADX WARN: Code duplicated, block: B:382:0x052a  */
    /* JADX WARN: Code duplicated, block: B:384:0x0530  */
    /* JADX WARN: Code duplicated, block: B:385:0x0535  */
    /* JADX WARN: Code duplicated, block: B:388:0x053c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x053e  */
    /* JADX WARN: Code duplicated, block: B:394:0x054f  */
    /* JADX WARN: Code duplicated, block: B:400:0x055f  */
    /* JADX WARN: Code duplicated, block: B:406:0x056f  */
    /* JADX WARN: Code duplicated, block: B:408:0x0574  */
    /* JADX WARN: Code duplicated, block: B:414:0x0585 A[PHI: r8
  0x0585: PHI (r8v28 boolean) = (r8v23 boolean), (r8v23 boolean), (r8v25 boolean), (r8v29 boolean) binds: [B:441:0x05ef, B:443:0x05f5, B:417:0x058d, B:413:0x0584] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:415:0x0589  */
    /* JADX WARN: Code duplicated, block: B:417:0x058d  */
    /* JADX WARN: Code duplicated, block: B:418:0x058f  */
    /* JADX WARN: Code duplicated, block: B:426:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:428:0x05be  */
    /* JADX WARN: Code duplicated, block: B:432:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:435:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:437:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:439:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:442:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:446:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:448:0x0601  */
    /* JADX WARN: Code duplicated, block: B:452:0x060d  */
    /* JADX WARN: Code duplicated, block: B:454:0x0611  */
    /* JADX WARN: Code duplicated, block: B:466:0x063e  */
    /* JADX WARN: Code duplicated, block: B:472:0x0655  */
    /* JADX WARN: Code duplicated, block: B:474:0x0659  */
    /* JADX WARN: Code duplicated, block: B:478:0x0665  */
    /* JADX WARN: Code duplicated, block: B:480:0x0669  */
    /* JADX WARN: Code duplicated, block: B:501:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:503:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:506:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:509:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:511:0x06be  */
    /* JADX WARN: Code duplicated, block: B:512:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:514:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:515:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:518:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:519:0x06da  */
    /* JADX WARN: Code duplicated, block: B:522:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:523:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:526:0x06f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:528:0x06fc  */
    public w(RestaurantEntity restaurantEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, e eVar, b2 b2Var, n nVar, j0 j0Var, RestaurantEntityExtraDetails restaurantEntityExtraDetails, w1 w1Var, o oVar) {
        u uVar;
        boolean z;
        boolean z2;
        in.swiggy.android.widget.restaurant.card.compose.d dVar;
        String string;
        String str2;
        RestaurantDisabledInfo restaurantDisabledInfo;
        String str3;
        Badges badges;
        String strM;
        Badges badges2;
        String iconId;
        String[] strArr;
        String strF;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h bVar2;
        String str4;
        String strP;
        String value;
        boolean zE;
        String strO;
        boolean z3;
        boolean z4;
        SwiggyOneInfo swiggyOneInfo;
        boolean z5;
        String str5;
        boolean z6;
        boolean z7;
        k.a aVar;
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar2;
        boolean z8;
        boolean z9;
        _COROUTINE.a u1Var;
        OrderabilityCommunication orderabilityCommunication;
        String text;
        OrderabilityCommunication orderabilityCommunication2;
        String text2;
        OrderabilityCommunication orderabilityCommunication3;
        String text3;
        TextMessage message;
        TextMessage subTitle;
        TextMessage title;
        AnalyticsData analyticsData2;
        RestaurantDisabledInfo restaurantDisabledInfo2;
        ShowMoreOutletsData showMoreOutletsData;
        AnalyticsData analytics;
        boolean z10;
        String title2;
        String str6;
        int iIntValue;
        Map<String, String> extraData;
        Integer position;
        String str7;
        List listC;
        String str8;
        String strConcat;
        String str9;
        CTA cta;
        String text4;
        CTA cta2;
        String link;
        boolean z11;
        String strG;
        Badges badges3;
        Badges badges4;
        List textExtendedBadges;
        TextBadge textBadge;
        List imageBadges;
        in.swiggy.android.widget.restaurant.card.compose.a aVar3;
        RestaurantDisabledInfo restaurantDisabledInfo3;
        String disabledDescription;
        boolean z12;
        String strG2;
        String str10;
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar4;
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a nVar2;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.l lVarN;
        k.a vVar;
        in.swiggy.android.commons.utils.c cVar;
        CalloutType calloutType;
        OrderabilityCommunication orderabilityCommunication4;
        TextMessage title3;
        String text5;
        Integer badgeType;
        RestaurantSla restaurantSla;
        IconType iconType;
        RestaurantSla restaurantSla2;
        boolean z13;
        String strL;
        String strB;
        String strH;
        List textBadges;
        TextBadge textBadge2;
        List textBadges2;
        TextBadge textBadge3;
        String disabledDescription2;
        ExpressFrequencyCappingConfig expressFrequencyCappingConfig;
        boolean zBooleanValue;
        String discountTag;
        SharedPreferences sharedPreferences = eVar.b;
        str.getClass();
        b2Var.getClass();
        j0Var.getClass();
        this.f76925a = restaurantEntity;
        this.b = analyticsData;
        this.f76926c = bVar;
        this.f76927d = str;
        this.f76928e = eVar;
        this.f76929f = b2Var;
        this.f76930g = nVar;
        this.f76931h = w1Var;
        this.f76932i = oVar;
        Restaurant data = restaurantEntity.getData();
        this.f76933j = data;
        IFeatureFlags iFeatureFlags = eVar.f76861c;
        this.f76934k = new in.swiggy.android.apputils.configurablerating.b(iFeatureFlags);
        int i2 = nVar.b;
        this.f76935l = i2;
        this.f76936m = data.isFavourite;
        kotlinx.coroutines.w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        this.u = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
        this.v = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.w = new r(restaurantEntity, analyticsData, str, i2, eVar, b2Var, j0Var, oVar.f76900f, oVar.f76899e);
        RestaurantDisabledInfo restaurantDisabledInfo4 = data.disabledInfo;
        boolean z14 = restaurantDisabledInfo4 != null && restaurantDisabledInfo4.getIsDisabled();
        boolean zQ = data.q();
        boolean z15 = !z14 && zQ;
        boolean zW = w(z14);
        List listI = zW ? i() : EmptyList.f87280a;
        if (z15) {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(data);
            boolean z16 = h0.M(data, true, g0.d(iFeatureFlags)) == OfferType.NEXT_ORDER_BENEFIT;
            String header = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
            if ((header == null || StringsKt.T(header)) && !z16) {
                uVar = new u(null, null, null, null);
                z14 = z14;
            } else {
                String header2 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                header2 = header2 == null ? "" : header2;
                String subHeader = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getSubHeader() : null;
                String secondaryDiscountCallout = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getSecondaryDiscountCallout() : null;
                StringBuilder sb = new StringBuilder();
                if (subHeader != null && subHeader.length() != 0) {
                    sb.append(subHeader);
                    if (secondaryDiscountCallout != null && secondaryDiscountCallout.length() != 0) {
                        sb.append("\n".concat(secondaryDiscountCallout));
                    }
                }
                String string2 = sb.toString();
                HeaderTypeV2 headerType = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeaderType() : null;
                if ((headerType == null ? -1 : v.f76924a[headerType.ordinal()]) == 1) {
                    discountTag = header2;
                } else {
                    discountTag = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getDiscountTag() : null;
                }
                HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeaderType() : null;
                header2 = (headerType2 == null ? -1 : v.f76924a[headerType2.ordinal()]) == 1 ? string2 : header2;
                HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeaderType() : null;
                string2 = ((headerType3 == null ? -1 : v.f76924a[headerType3.ordinal()]) == 1 || StringsKt.T(string2)) ? null : string2;
                String strL2 = h0.L(data, true, true, g0.d(iFeatureFlags));
                strL2 = StringsKt.T(strL2) ? null : strL2;
                uVar = new u((discountTag == null || StringsKt.T(discountTag)) ? null : discountTag, StringsKt.T(header2) ? null : header2, string2, strL2 != null ? new in.swiggy.android.widget.restaurant.card.compose.p(6, (Integer) null, strL2) : null);
            }
        } else {
            z14 = z14;
            uVar = new u(null, null, null, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = "";
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.f87429a = "";
        ExpressFrequencyCappingConfig expressFrequencyCappingConfig2 = ExpressFrequencyCappingConfig.f81829f;
        if (!restaurantEntityExtraDetails.f81834a) {
            z = zQ;
            z2 = false;
        } else {
            String value2 = iFeatureFlags.getValue("android_blck_mnemonic_configs");
            try {
                expressFrequencyCappingConfig = (ExpressFrequencyCappingConfig) in.swiggy.android.tejas.commons.utils.a.a().a(value2 == null ? "{\"enabled\":\"false\",\"days\":\"1\",\"times\":\"1\",\"lottieUrl\":\"https://media-assets.swiggy.com/express%20sla%20v1.09.json\",\"lottie_dynamic_key\":\"duration\"}" : value2, ExpressFrequencyCappingConfig.class);
            } catch (Exception unused) {
                expressFrequencyCappingConfig = expressFrequencyCappingConfig2;
            }
            expressFrequencyCappingConfig2 = expressFrequencyCappingConfig != null ? expressFrequencyCappingConfig : expressFrequencyCappingConfig2;
            if (com.facebook.appevents.j.O(expressFrequencyCappingConfig2.getEnabled(), false)) {
                String lottieUrl = expressFrequencyCappingConfig2.getLottieUrl();
                lottieUrl = lottieUrl == null ? "" : lottieUrl;
                String lottieDynamicKey = expressFrequencyCappingConfig2.getLottieDynamicKey();
                lottieDynamicKey = lottieDynamicKey == null ? "duration" : lottieDynamicKey;
                ref$ObjectRef.f87429a = lottieUrl;
                ref$ObjectRef2.f87429a = lottieDynamicKey;
                File fileS = ((in.swiggy.android.commons.utils.contextservice.b) eVar.f76866h).s();
                String lottieUrl2 = expressFrequencyCappingConfig2.getLottieUrl();
                boolean zK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(fileS, lottieUrl2 == null ? "" : lottieUrl2);
                final String string3 = sharedPreferences.getString("rx_lottie_last_shown_ts", "");
                try {
                    String days = expressFrequencyCappingConfig2.getDays();
                    String times = expressFrequencyCappingConfig2.getTimes();
                    z = zQ;
                    try {
                        Boolean bool = (Boolean) ((days == null || times == null) ? null : new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.factory.s
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                String str11 = (String) obj;
                                String str12 = (String) obj2;
                                str11.getClass();
                                str12.getClass();
                                int iS = com.facebook.appevents.j.S(1, str12);
                                int iS2 = com.facebook.appevents.j.S(0, str11);
                                if (iS2 == 0 || iS == 0) {
                                    return Boolean.FALSE;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String str13 = string3;
                                if (str13 != null && str13.length() != 0) {
                                    return Boolean.valueOf(jCurrentTimeMillis - Long.parseLong(str13) >= kotlin.time.f.e(com.google.android.play.core.appupdate.b.J0(iS2, DurationUnit.DAYS)) / ((long) iS));
                                }
                                String strValueOf = String.valueOf(jCurrentTimeMillis);
                                w wVar = this;
                                kotlinx.coroutines.n.w(wVar.u, null, null, new RestaurantListCardComposeViewModel$updateLastLottieShownTs$1(wVar, strValueOf, null), 3);
                                return Boolean.TRUE;
                            }
                        }.invoke(days, times));
                        zBooleanValue = bool != null ? bool.booleanValue() : false;
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    z = zQ;
                }
                z2 = zBooleanValue && zK;
            } else {
                z = zQ;
                z2 = false;
            }
        }
        if (z2 || !StringsKt.T((CharSequence) ref$ObjectRef.f87429a)) {
            Object obj = ref$ObjectRef.f87429a;
            String str11 = (String) (StringsKt.T((String) obj) ? null : obj);
            Object obj2 = ref$ObjectRef2.f87429a;
            dVar = new in.swiggy.android.widget.restaurant.card.compose.d(z2, str11, (String) (StringsKt.T((String) obj2) ? null : obj2));
        } else {
            dVar = null;
        }
        String widgetId = restaurantEntity.getWidgetId();
        if (StringsKt.T(widgetId) && (widgetId = data.mId) == null) {
            widgetId = "";
        }
        String str12 = widgetId;
        String str13 = data.mName;
        String str14 = str13 == null ? "" : str13;
        if (!z14) {
            string = data.mImagePath;
            str2 = (string == null || StringsKt.T(string)) ? null : str2;
            restaurantDisabledInfo = data.disabledInfo;
            if (restaurantDisabledInfo != null || (disabledDescription2 = restaurantDisabledInfo.getDisabledDescription()) == null || StringsKt.T(disabledDescription2)) {
                str3 = null;
            } else {
                str3 = disabledDescription2;
            }
            badges = data.restaurantBadges;
            if (badges != null || (textBadges2 = badges.getTextBadges()) == null || (textBadge3 = (TextBadge) CollectionsKt.firstOrNull(textBadges2)) == null) {
                strM = null;
            } else {
                strM = textBadge3.getShortDesc();
            }
            badges2 = data.restaurantBadges;
            if (badges2 != null || (textBadges = badges2.getTextBadges()) == null || (textBadge2 = (TextBadge) CollectionsKt.firstOrNull(textBadges)) == null) {
                iconId = null;
            } else {
                iconId = textBadge2.getIconId();
            }
            strArr = data.mCuisinesList;
            if (strArr != null) {
                strF = kotlin.collections.x.F(strArr, null, 62);
            } else {
                strF = null;
            }
            strF = strF == null ? "" : strF;
            if (strM != null || StringsKt.T(strM) || iconId == null || StringsKt.T(iconId)) {
                bVar2 = new in.swiggy.android.widget.restaurant.card.compose.b(strF);
            } else {
                strM = StringsKt.T(strF) ? strM : defpackage.w.m(strM, " | ", strF);
                String strG3 = data.g();
                strG3.getClass();
                strG3 = StringsKt.T(strG3) ? null : strG3;
                bVar2 = new in.swiggy.android.widget.restaurant.card.compose.c(strG3 != null ? strG3 : iconId, strM);
            }
            if (z14) {
                str4 = null;
            } else {
                strB = data.b();
                strB = (strB != null || StringsKt.T(strB)) ? null : strB;
                strH = data.h();
                strH = (strH != null || StringsKt.T(strH)) ? null : strH;
                if (strB == null && strH != null) {
                    strB = defpackage.w.m(strB, " • ", strH);
                } else if (strB == null) {
                    if (strH == null) {
                        strB = null;
                    } else {
                        strB = strH;
                    }
                }
                str4 = strB;
            }
            if (z14) {
                strP = null;
            } else {
                strL = data.l();
                if (strL == null) {
                    strL = StringsKt.T(strL) ? null : strL;
                    strL = strL == null ? "--" : strL;
                }
                String str15 = data.mTotalRatingsString;
                str15 = (str15 != null || StringsKt.T(str15)) ? null : str15;
                strP = str15 != null ? androidx.camera.camera2.internal.l.p(strL, " (", str15, ")") : strL;
            }
            String strL3 = data.l();
            RatingAssetBracket ratingAssetBracketA = this.f76934k.a(data.l());
            value = iFeatureFlags.getValue("android_sla_font_migration");
            if (value != null) {
                zE = Intrinsics.e(StringsKt.q0(value), Boolean.TRUE);
            } else {
                zE = false;
            }
            if (z15) {
                strO = data.o();
            } else {
                strO = null;
            }
            if (z15) {
                restaurantSla2 = data.sla;
                if (restaurantSla2 == null && restaurantSla2.a()) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (z15) {
                restaurantSla = data.sla;
                if (restaurantSla != null) {
                    iconType = restaurantSla.iconType;
                } else {
                    iconType = null;
                }
                if (iconType == IconType.ICON_TYPE_EXPRESS) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            swiggyOneInfo = data.swiggyOneInfo;
            if (swiggyOneInfo != null) {
                badgeType = swiggyOneInfo.getBadgeType();
                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType == null && badgeType.intValue() == badgeType2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            if (z15 || (orderabilityCommunication4 = data.orderabilityCommunication) == null || (title3 = orderabilityCommunication4.getTitle()) == null || (text5 = title3.getText()) == null || StringsKt.T(text5)) {
                str5 = null;
            } else {
                str5 = text5;
            }
            if (!z || z14) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z15) {
                z7 = false;
                lVarN = h0.N(data.swiggyOneInfo, eVar.f76867i, false);
                lVarN = lVarN == null ? h0.G(h0.H(data)) : lVarN;
                if (lVarN instanceof in.swiggy.dls.componentkit.restaurantlist.datamodels.j) {
                    vVar = new in.swiggy.android.widget.restaurant.card.compose.u(((in.swiggy.dls.componentkit.restaurantlist.datamodels.j) lVarN).f81882a);
                } else if (lVarN instanceof in.swiggy.dls.componentkit.restaurantlist.datamodels.k) {
                    in.swiggy.dls.componentkit.restaurantlist.datamodels.k kVar = (in.swiggy.dls.componentkit.restaurantlist.datamodels.k) lVarN;
                    String str16 = kVar.f81883a;
                    String str17 = kVar.b;
                    String str18 = kVar.f81884c;
                    cVar = kVar.f81885d;
                    if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81869d)) {
                        calloutType = CalloutType.NowOnOne;
                    } else if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81870e)) {
                        calloutType = CalloutType.OfferPack;
                    } else if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81872g)) {
                        calloutType = CalloutType.OneLite;
                    } else if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.f.f81867d)) {
                        calloutType = CalloutType.Black;
                    } else {
                        calloutType = CalloutType.OneBenefit;
                    }
                    vVar = new in.swiggy.android.widget.restaurant.card.compose.v(str16, str17, str18, calloutType);
                } else {
                    if (lVarN == null) {
                        androidx.work.impl.model.p.j();
                        throw null;
                    }
                    vVar = null;
                }
                aVar = vVar;
            } else {
                z7 = false;
                aVar = null;
            }
            if (z14) {
                aVar2 = null;
            } else {
                strG2 = data.g();
                strG2.getClass();
                strG2 = StringsKt.T(strG2) ? null : strG2;
                if (strG2 != null) {
                    nVar2 = new in.swiggy.android.widget.restaurant.card.compose.o(strG2);
                } else {
                    str10 = data.externalRatingsImageUrl;
                    str10 = (str10 != null || StringsKt.T(str10)) ? null : str10;
                    if (str10 != null) {
                        nVar2 = new in.swiggy.android.widget.restaurant.card.compose.n(str10);
                    } else {
                        aVar4 = null;
                    }
                    aVar2 = aVar4;
                }
                aVar4 = nVar2;
                aVar2 = aVar4;
            }
            if (z14 && data.isPromoted) {
                z8 = true;
            } else {
                z8 = z7;
            }
            boolean z17 = this.f76936m;
            if (z15) {
                if (zW || !str.equals("collection-hidden")) {
                    z12 = true;
                } else {
                    z12 = z7;
                }
                if (z12) {
                    z9 = true;
                } else {
                    z9 = z7;
                }
            } else {
                z9 = z7;
            }
            boolean z18 = !listI.isEmpty();
            e0 e0VarD = kotlinx.coroutines.flow.i.d(this.v);
            e0 e0Var = this.w.f76918l;
            if (z14) {
                restaurantDisabledInfo3 = data.disabledInfo;
                if (restaurantDisabledInfo3 != null) {
                    disabledDescription = restaurantDisabledInfo3.getDisabledDescription();
                } else {
                    disabledDescription = null;
                }
                u1Var = new v1(disabledDescription);
            } else if (z) {
                u1Var = in.swiggy.android.widget.restaurant.card.compose.w1.f77140e;
            } else {
                orderabilityCommunication = data.orderabilityCommunication;
                if (orderabilityCommunication != null || (title = orderabilityCommunication.getTitle()) == null) {
                    text = null;
                } else {
                    text = title.getText();
                }
                orderabilityCommunication2 = data.orderabilityCommunication;
                if (orderabilityCommunication2 != null || (subTitle = orderabilityCommunication2.getSubTitle()) == null) {
                    text2 = null;
                } else {
                    text2 = subTitle.getText();
                }
                orderabilityCommunication3 = data.orderabilityCommunication;
                if (orderabilityCommunication3 != null || (message = orderabilityCommunication3.getMessage()) == null) {
                    text3 = null;
                } else {
                    text3 = message.getText();
                }
                u1Var = new u1(text, text2, text3);
            }
            _COROUTINE.a aVar5 = u1Var;
            analyticsData2 = this.b;
            restaurantDisabledInfo2 = data.disabledInfo;
            if (restaurantDisabledInfo2 == null && restaurantDisabledInfo2.getIsDisabled()) {
                z10 = true;
            } else {
                showMoreOutletsData = data.showMoreOutlets;
                if (showMoreOutletsData == null && Intrinsics.e(sharedPreferences.getString("enable_show_all_outlets", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true") && (analytics = showMoreOutletsData.getAnalytics()) != null) {
                    if (this.q) {
                        z10 = true;
                    } else {
                        z10 = true;
                        this.q = true;
                        in.swiggy.android.analytics.interfaces.a aVar6 = eVar.f76860a;
                        String screenName = analytics.getScreenName();
                        String impressionObjectName = analytics.getImpressionObjectName();
                        String value3 = analytics.getValue();
                        if (analyticsData2 != null || (position = analyticsData2.getPosition()) == null) {
                            iIntValue = 9999;
                        } else {
                            iIntValue = position.intValue();
                        }
                        int i3 = iIntValue;
                        String context = analytics.getContext();
                        if (analyticsData2 != null) {
                            extraData = analyticsData2.getExtraData();
                        } else {
                            extraData = null;
                        }
                        eVar.f76860a.a(aVar6.s(screenName, impressionObjectName, value3, i3, context, extraData));
                    }
                    title2 = showMoreOutletsData.getTitle();
                    if (title2 == null && !StringsKt.T(title2)) {
                        str6 = title2;
                    }
                    if (z14) {
                        str7 = null;
                        listC = EmptyList.f87280a;
                    } else {
                        strG = data.g();
                        if (strG != null || StringsKt.T(strG)) {
                            badges3 = data.restaurantBadges;
                            if (badges3 != null || (imageBadges = badges3.getImageBadges()) == null) {
                                str7 = null;
                                listC = null;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                Iterator it = imageBadges.iterator();
                                while (it.hasNext()) {
                                    String imageId = ((ImageBadge) it.next()).getImageId();
                                    if (imageId != null) {
                                        imageId = StringsKt.T(imageId) ? null : imageId;
                                        aVar3 = imageId == null ? null : new in.swiggy.android.widget.restaurant.card.compose.a(imageId, null);
                                    }
                                    if (aVar3 != null) {
                                        arrayList.add(aVar3);
                                    }
                                }
                                str7 = null;
                                listC = CollectionsKt.w0(arrayList, 2);
                            }
                            listC = listC == null ? EmptyList.f87280a : listC;
                            if (listC.isEmpty()) {
                                badges4 = data.restaurantBadges;
                                if (badges4 != null || (textExtendedBadges = badges4.getTextExtendedBadges()) == null || (textBadge = (TextBadge) CollectionsKt.firstOrNull(textExtendedBadges)) == null) {
                                    listC = EmptyList.f87280a;
                                } else {
                                    String iconId2 = textBadge.getIconId();
                                    iconId2 = (iconId2 == null || StringsKt.T(iconId2)) ? str7 : iconId2;
                                    String shortDesc = textBadge.getShortDesc();
                                    shortDesc = (shortDesc == null || StringsKt.T(shortDesc)) ? str7 : shortDesc;
                                    listC = (iconId2 == null && shortDesc == null) ? EmptyList.f87280a : z.c(new in.swiggy.android.widget.restaurant.card.compose.a(iconId2, shortDesc));
                                }
                            }
                        } else {
                            listC = EmptyList.f87280a;
                            str7 = null;
                        }
                    }
                    List list = listC;
                    EmptyList emptyList = EmptyList.f87280a;
                    str8 = data.mName;
                    if (str8 == null) {
                        strConcat = str7;
                    } else {
                        str8 = StringsKt.T(str8) ? str7 : str8;
                        if (str8 != null) {
                            strConcat = str8.concat(" Restaurant");
                        } else {
                            strConcat = str7;
                        }
                    }
                    if (strConcat == null) {
                        str9 = "";
                    } else {
                        str9 = strConcat;
                    }
                    cta = restaurantEntity.getCta();
                    if (cta != null) {
                        text4 = cta.getText();
                    } else {
                        text4 = str7;
                    }
                    cta2 = restaurantEntity.getCta();
                    if (cta2 != null) {
                        link = cta2.getLink();
                    } else {
                        link = str7;
                    }
                    boolean z19 = this.f76932i.f76904j;
                    if (str.equals("explore") || z14) {
                        z11 = z7;
                    } else {
                        z11 = z10;
                    }
                    q0 q0VarA = kotlinx.coroutines.flow.i.a(new x1(str12, str14, str2, z14, str3, bVar2, str4, strP, strL3, ratingAssetBracketA, zE, strO, z3, z4, z5, str5, uVar.f76921a, uVar.b, uVar.f76922c, uVar.f76923d, z6, aVar, aVar2, z8, z17, z9, z18, listI, e0VarD, e0Var, "Button for Actions on Restaurant", aVar5, str6, dVar, list, emptyList, str9, text4, link, z15, z19, z11, new k2(1.0f), l2.b));
                    this.x = q0VarA;
                    this.y = kotlinx.coroutines.flow.i.d(q0VarA);
                }
                z10 = true;
            }
            str6 = null;
            if (z14) {
                strG = data.g();
                if (strG != null) {
                    badges3 = data.restaurantBadges;
                    if (badges3 != null) {
                        str7 = null;
                        listC = null;
                    } else {
                        str7 = null;
                        listC = null;
                    }
                    if (listC == null) {
                    }
                    if (listC.isEmpty()) {
                        badges4 = data.restaurantBadges;
                        if (badges4 != null) {
                            listC = EmptyList.f87280a;
                        } else {
                            listC = EmptyList.f87280a;
                        }
                    }
                } else {
                    badges3 = data.restaurantBadges;
                    if (badges3 != null) {
                        str7 = null;
                        listC = null;
                    } else {
                        str7 = null;
                        listC = null;
                    }
                    if (listC == null) {
                    }
                    if (listC.isEmpty()) {
                        badges4 = data.restaurantBadges;
                        if (badges4 != null) {
                            listC = EmptyList.f87280a;
                        } else {
                            listC = EmptyList.f87280a;
                        }
                    }
                }
            } else {
                str7 = null;
                listC = EmptyList.f87280a;
            }
            List list2 = listC;
            EmptyList emptyList2 = EmptyList.f87280a;
            str8 = data.mName;
            if (str8 == null) {
                strConcat = str7;
            } else {
                if (StringsKt.T(str8)) {
                }
                if (str8 != null) {
                    strConcat = str8.concat(" Restaurant");
                } else {
                    strConcat = str7;
                }
            }
            if (strConcat == null) {
                str9 = "";
            } else {
                str9 = strConcat;
            }
            cta = restaurantEntity.getCta();
            if (cta != null) {
                text4 = cta.getText();
            } else {
                text4 = str7;
            }
            cta2 = restaurantEntity.getCta();
            if (cta2 != null) {
                link = cta2.getLink();
            } else {
                link = str7;
            }
            boolean z110 = this.f76932i.f76904j;
            if (str.equals("explore")) {
                z11 = z7;
            } else {
                z11 = z7;
            }
            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new x1(str12, str14, str2, z14, str3, bVar2, str4, strP, strL3, ratingAssetBracketA, zE, strO, z3, z4, z5, str5, uVar.f76921a, uVar.b, uVar.f76922c, uVar.f76923d, z6, aVar, aVar2, z8, z17, z9, z18, listI, e0VarD, e0Var, "Button for Actions on Restaurant", aVar5, str6, dVar, list2, emptyList2, str9, text4, link, z15, z110, z11, new k2(1.0f), l2.b));
            this.x = q0VarA2;
            this.y = kotlinx.coroutines.flow.i.d(q0VarA2);
        }
        string = sharedPreferences.getString("disabled_image_id", "disabled_restaurant_default_image_quvpkf.svg");
        str2 = string;
        restaurantDisabledInfo = data.disabledInfo;
        if (restaurantDisabledInfo != null) {
            str3 = null;
        } else {
            str3 = null;
        }
        badges = data.restaurantBadges;
        if (badges != null) {
            strM = null;
        } else {
            strM = null;
        }
        badges2 = data.restaurantBadges;
        if (badges2 != null) {
            iconId = null;
        } else {
            iconId = null;
        }
        strArr = data.mCuisinesList;
        if (strArr != null) {
            strF = kotlin.collections.x.F(strArr, null, 62);
        } else {
            strF = null;
        }
        if (strF == null) {
        }
        if (strM != null) {
            bVar2 = new in.swiggy.android.widget.restaurant.card.compose.b(strF);
        } else {
            bVar2 = new in.swiggy.android.widget.restaurant.card.compose.b(strF);
        }
        if (z14) {
            strB = data.b();
            if (strB != null) {
            }
            strH = data.h();
            if (strH != null) {
            }
            if (strB == null) {
                if (strB == null) {
                    if (strH == null) {
                        strB = null;
                    } else {
                        strB = strH;
                    }
                }
            } else if (strB == null) {
                if (strH == null) {
                    strB = null;
                } else {
                    strB = strH;
                }
            }
            str4 = strB;
        } else {
            str4 = null;
        }
        if (z14) {
            strL = data.l();
            if (strL == null) {
                if (StringsKt.T(strL)) {
                }
                if (strL == null) {
                }
            }
            String str19 = data.mTotalRatingsString;
            if (str19 != null) {
            }
            strP = str19 != null ? androidx.camera.camera2.internal.l.p(strL, " (", str19, ")") : strL;
        } else {
            strP = null;
        }
        String strL4 = data.l();
        RatingAssetBracket ratingAssetBracketA2 = this.f76934k.a(data.l());
        value = iFeatureFlags.getValue("android_sla_font_migration");
        if (value != null) {
            zE = Intrinsics.e(StringsKt.q0(value), Boolean.TRUE);
        } else {
            zE = false;
        }
        if (z15) {
            strO = data.o();
        } else {
            strO = null;
        }
        if (z15) {
            z3 = false;
        } else {
            restaurantSla2 = data.sla;
            if (restaurantSla2 == null) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (z13) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z15) {
            z4 = false;
        } else {
            restaurantSla = data.sla;
            if (restaurantSla != null) {
                iconType = restaurantSla.iconType;
            } else {
                iconType = null;
            }
            if (iconType == IconType.ICON_TYPE_EXPRESS) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        swiggyOneInfo = data.swiggyOneInfo;
        if (swiggyOneInfo != null) {
            badgeType = swiggyOneInfo.getBadgeType();
            int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType == null) {
                z5 = false;
            } else {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        if (z15) {
            str5 = null;
        } else {
            str5 = null;
        }
        if (z) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (z15) {
            z7 = false;
            lVarN = h0.N(data.swiggyOneInfo, eVar.f76867i, false);
            if (lVarN == null) {
            }
            if (lVarN instanceof in.swiggy.dls.componentkit.restaurantlist.datamodels.j) {
                vVar = new in.swiggy.android.widget.restaurant.card.compose.u(((in.swiggy.dls.componentkit.restaurantlist.datamodels.j) lVarN).f81882a);
            } else if (lVarN instanceof in.swiggy.dls.componentkit.restaurantlist.datamodels.k) {
                in.swiggy.dls.componentkit.restaurantlist.datamodels.k kVar2 = (in.swiggy.dls.componentkit.restaurantlist.datamodels.k) lVarN;
                String str110 = kVar2.f81883a;
                String str111 = kVar2.b;
                String str112 = kVar2.f81884c;
                cVar = kVar2.f81885d;
                if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81869d)) {
                    calloutType = CalloutType.NowOnOne;
                } else if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81870e)) {
                    calloutType = CalloutType.OfferPack;
                } else if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81872g)) {
                    calloutType = CalloutType.OneLite;
                } else if (cVar.equals(in.swiggy.dls.componentkit.restaurantlist.datamodels.f.f81867d)) {
                    calloutType = CalloutType.Black;
                } else {
                    calloutType = CalloutType.OneBenefit;
                }
                vVar = new in.swiggy.android.widget.restaurant.card.compose.v(str110, str111, str112, calloutType);
            } else {
                if (lVarN == null) {
                    androidx.work.impl.model.p.j();
                    throw null;
                }
                vVar = null;
            }
            aVar = vVar;
        } else {
            z7 = false;
            aVar = null;
        }
        if (z14) {
            strG2 = data.g();
            strG2.getClass();
            if (StringsKt.T(strG2)) {
            }
            if (strG2 != null) {
                nVar2 = new in.swiggy.android.widget.restaurant.card.compose.o(strG2);
            } else {
                str10 = data.externalRatingsImageUrl;
                if (str10 != null) {
                }
                if (str10 != null) {
                    nVar2 = new in.swiggy.android.widget.restaurant.card.compose.n(str10);
                } else {
                    aVar4 = null;
                }
                aVar2 = aVar4;
            }
            aVar4 = nVar2;
            aVar2 = aVar4;
        } else {
            aVar2 = null;
        }
        if (z14) {
            z8 = z7;
        } else {
            z8 = z7;
        }
        boolean z111 = this.f76936m;
        if (z15) {
            z9 = z7;
        } else {
            if (zW) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (z12) {
                z9 = true;
            } else {
                z9 = z7;
            }
        }
        boolean z112 = !listI.isEmpty();
        e0 e0VarD2 = kotlinx.coroutines.flow.i.d(this.v);
        e0 e0Var2 = this.w.f76918l;
        if (z14) {
            restaurantDisabledInfo3 = data.disabledInfo;
            if (restaurantDisabledInfo3 != null) {
                disabledDescription = restaurantDisabledInfo3.getDisabledDescription();
            } else {
                disabledDescription = null;
            }
            u1Var = new v1(disabledDescription);
        } else if (z) {
            orderabilityCommunication = data.orderabilityCommunication;
            if (orderabilityCommunication != null) {
                text = null;
            } else {
                text = null;
            }
            orderabilityCommunication2 = data.orderabilityCommunication;
            if (orderabilityCommunication2 != null) {
                text2 = null;
            } else {
                text2 = null;
            }
            orderabilityCommunication3 = data.orderabilityCommunication;
            if (orderabilityCommunication3 != null) {
                text3 = null;
            } else {
                text3 = null;
            }
            u1Var = new u1(text, text2, text3);
        } else {
            u1Var = in.swiggy.android.widget.restaurant.card.compose.w1.f77140e;
        }
        _COROUTINE.a aVar7 = u1Var;
        analyticsData2 = this.b;
        restaurantDisabledInfo2 = data.disabledInfo;
        if (restaurantDisabledInfo2 == null) {
            showMoreOutletsData = data.showMoreOutlets;
            if (showMoreOutletsData == null) {
                z10 = true;
                str6 = null;
            } else {
                if (this.q) {
                    z10 = true;
                    this.q = true;
                    in.swiggy.android.analytics.interfaces.a aVar8 = eVar.f76860a;
                    String screenName2 = analytics.getScreenName();
                    String impressionObjectName2 = analytics.getImpressionObjectName();
                    String value4 = analytics.getValue();
                    if (analyticsData2 != null) {
                        iIntValue = 9999;
                    } else {
                        iIntValue = 9999;
                    }
                    int i4 = iIntValue;
                    String context2 = analytics.getContext();
                    if (analyticsData2 != null) {
                        extraData = analyticsData2.getExtraData();
                    } else {
                        extraData = null;
                    }
                    eVar.f76860a.a(aVar8.s(screenName2, impressionObjectName2, value4, i4, context2, extraData));
                } else {
                    z10 = true;
                }
                title2 = showMoreOutletsData.getTitle();
                if (title2 == null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
            }
        } else {
            showMoreOutletsData = data.showMoreOutlets;
            if (showMoreOutletsData == null) {
                z10 = true;
                str6 = null;
            } else {
                if (this.q) {
                    z10 = true;
                    this.q = true;
                    in.swiggy.android.analytics.interfaces.a aVar9 = eVar.f76860a;
                    String screenName3 = analytics.getScreenName();
                    String impressionObjectName3 = analytics.getImpressionObjectName();
                    String value5 = analytics.getValue();
                    if (analyticsData2 != null) {
                        iIntValue = 9999;
                    } else {
                        iIntValue = 9999;
                    }
                    int i5 = iIntValue;
                    String context3 = analytics.getContext();
                    if (analyticsData2 != null) {
                        extraData = analyticsData2.getExtraData();
                    } else {
                        extraData = null;
                    }
                    eVar.f76860a.a(aVar9.s(screenName3, impressionObjectName3, value5, i5, context3, extraData));
                } else {
                    z10 = true;
                }
                title2 = showMoreOutletsData.getTitle();
                if (title2 == null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
            }
        }
        if (z14) {
            strG = data.g();
            if (strG != null) {
                badges3 = data.restaurantBadges;
                if (badges3 != null) {
                    str7 = null;
                    listC = null;
                } else {
                    str7 = null;
                    listC = null;
                }
                if (listC == null) {
                }
                if (listC.isEmpty()) {
                    badges4 = data.restaurantBadges;
                    if (badges4 != null) {
                        listC = EmptyList.f87280a;
                    } else {
                        listC = EmptyList.f87280a;
                    }
                }
            } else {
                badges3 = data.restaurantBadges;
                if (badges3 != null) {
                    str7 = null;
                    listC = null;
                } else {
                    str7 = null;
                    listC = null;
                }
                if (listC == null) {
                }
                if (listC.isEmpty()) {
                    badges4 = data.restaurantBadges;
                    if (badges4 != null) {
                        listC = EmptyList.f87280a;
                    } else {
                        listC = EmptyList.f87280a;
                    }
                }
            }
        } else {
            str7 = null;
            listC = EmptyList.f87280a;
        }
        List list3 = listC;
        EmptyList emptyList3 = EmptyList.f87280a;
        str8 = data.mName;
        if (str8 == null) {
            strConcat = str7;
        } else {
            if (StringsKt.T(str8)) {
            }
            if (str8 != null) {
                strConcat = str8.concat(" Restaurant");
            } else {
                strConcat = str7;
            }
        }
        if (strConcat == null) {
            str9 = "";
        } else {
            str9 = strConcat;
        }
        cta = restaurantEntity.getCta();
        if (cta != null) {
            text4 = cta.getText();
        } else {
            text4 = str7;
        }
        cta2 = restaurantEntity.getCta();
        if (cta2 != null) {
            link = cta2.getLink();
        } else {
            link = str7;
        }
        boolean z113 = this.f76932i.f76904j;
        if (str.equals("explore")) {
            z11 = z7;
        } else {
            z11 = z7;
        }
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(new x1(str12, str14, str2, z14, str3, bVar2, str4, strP, strL4, ratingAssetBracketA2, zE, strO, z3, z4, z5, str5, uVar.f76921a, uVar.b, uVar.f76922c, uVar.f76923d, z6, aVar, aVar2, z8, z111, z9, z112, listI, e0VarD2, e0Var2, "Button for Actions on Restaurant", aVar7, str6, dVar, list3, emptyList3, str9, text4, link, z15, z113, z11, new k2(1.0f), l2.b));
        this.x = q0VarA3;
        this.y = kotlinx.coroutines.flow.i.d(q0VarA3);
    }

    public static in.swiggy.android.widget.restaurant.card.compose.e0 g(RestaurantCardExtraActionType restaurantCardExtraActionType) {
        String str;
        int[] iArr = v.b;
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
        int i2 = v.b[restaurantCardExtraActionType.ordinal()];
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
        kotlinx.coroutines.n.h(this.w.f76916j, null);
        kotlinx.coroutines.n.h(this.u, null);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.y;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        AnalyticsData analytics;
        Integer position;
        String collectionId;
        String link;
        String link2;
        String type;
        String clickObjectName;
        o oVar = this.f76932i;
        Map map = oVar.f76896a;
        e eVar = this.f76928e;
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
        bVar.getClass();
        if (o()) {
            h1 h1Var = bVar instanceof h1 ? (h1) bVar : null;
            if (h1Var == null) {
                return;
            }
            boolean z = h1Var instanceof z0;
            n nVar = this.f76930g;
            b2 b2Var = this.f76929f;
            RestaurantEntity restaurantEntity = this.f76925a;
            AnalyticsData analyticsData = this.b;
            Restaurant restaurant = this.f76933j;
            if (z) {
                if (restaurant.restaurantDisplayType == RestaurantDisplayType.Default && restaurant.q()) {
                    OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                    if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null) {
                        aVar.d(eVar.f76860a.q(this.f76927d, "click-preorder-comm", restaurant.mId, null, restaurantEntity.getWidgetId()));
                    }
                }
                if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f76860a;
                    String screenName = analyticsData.getScreenName();
                    String value = analyticsData.getValue();
                    if (value == null) {
                        value = restaurant.mId;
                    }
                    String str = value;
                    Integer position2 = analyticsData.getPosition();
                    in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(screenName, clickObjectName, str, position2 != null ? position2.intValue() : this.f76935l, analyticsData.getContext(), analyticsData.getExtraData());
                    cVarS.n = in.swiggy.android.widget.grid.meals.view.di.a.N(analyticsData.getContext(), this.f76936m);
                    if (oVar.f76902h) {
                        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                        aVar2.b(com.google.android.gms.measurement.internal.v.n(cVarS, contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null, restaurant));
                    }
                    aVar2.d(cVarS);
                }
                in.swiggy.android.analytics.attribution.b bVar2 = this.f76926c;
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
                if (cta2 == null || (link2 = cta2.getLink()) == null) {
                    in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA cta3 = restaurant.cta;
                    link = cta3 != null ? cta3.getLink() : null;
                } else {
                    link = link2;
                }
                if (str2.equalsIgnoreCase("deeplink")) {
                    link = in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a(restaurantEntity, map), link);
                }
                HashMap map2 = new HashMap();
                MenuScrollConfig menuScrollConfig = restaurantEntity.getData().menuScrollConfigItem;
                if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                    String scrollIdentifier = restaurantEntity.getData().menuScrollConfigItem.getScrollIdentifier();
                    map2.put("menu_scroll_identifier_id", scrollIdentifier != null ? scrollIdentifier : "");
                }
                Map map3 = oVar.b;
                if (map3 != null) {
                    for (Map.Entry entry : map3.entrySet()) {
                        String str3 = (String) entry.getKey();
                        map2.put("nav_search_meta_" + str3, (String) entry.getValue());
                    }
                }
                RestaurantBundle.INSTANCE.getClass();
                map2.put("restaurant_meta_data", RestaurantBundle.Companion.a(restaurant));
                Collection collection = restaurant.requestContexts;
                if (collection == null) {
                    collection = EmptyList.f87280a;
                }
                map2.put("restaurant_request_context", collection);
                b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.h1(str2, link, map2, null, nVar.f76895c, this.f76931h, new l0(this, link, 28), new RestaurantListCardComposeViewModel$handleCardTap$3(0, this, w.class, "canHandleAction", "canHandleAction()Z", 0), 8));
                return;
            }
            if (h1Var instanceof d1) {
                s();
                return;
            }
            boolean z2 = h1Var instanceof c1;
            q0 q0Var = this.v;
            if (z2) {
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    v();
                    x(false);
                    return;
                }
                List<in.swiggy.android.widget.restaurant.card.compose.e0> listI = i();
                if (listI.isEmpty()) {
                    return;
                }
                in.swiggy.android.analytics.interfaces.a aVar4 = eVar.f76860a;
                aVar4.d(aVar4.v(this.f76935l, this.f76927d, "click-explicit-icon", restaurant.mId, analyticsData != null ? analyticsData.getExtraData() : null));
                in.swiggy.android.analytics.interfaces.a aVar5 = eVar.f76860a;
                aVar5.a(aVar5.v(this.f76935l, this.f76927d, "impression-explicit-half-card", restaurant.mId, analyticsData != null ? analyticsData.getExtraData() : null));
                in.swiggy.android.analytics.interfaces.a aVar6 = eVar.f76860a;
                aVar6.a(aVar6.v(this.f76935l, this.f76927d, "impression-explicit-half-card", restaurant.mId, analyticsData != null ? analyticsData.getExtraData() : null));
                for (in.swiggy.android.widget.restaurant.card.compose.e0 e0Var : listI) {
                    in.swiggy.android.analytics.interfaces.a aVar7 = eVar.f76860a;
                    aVar7.a(aVar7.s(this.f76927d, "impression-explicit-half-card-item", restaurant.mId, this.f76935l, h(e0Var.f76829a), analyticsData != null ? analyticsData.getExtraData() : null));
                }
                x(true);
                return;
            }
            if (h1Var instanceof b1) {
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    v();
                    x(false);
                    return;
                }
                return;
            }
            if (h1Var instanceof a1) {
                RestaurantCardExtraActionType restaurantCardExtraActionType = ((a1) h1Var).b;
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    v();
                }
                x(false);
                int i2 = v.b[restaurantCardExtraActionType.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    t(restaurantCardExtraActionType);
                    s();
                    return;
                }
                if (i2 == 3 || i2 == 4) {
                    this.w.e(restaurantCardExtraActionType);
                    return;
                }
                if (i2 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                t(restaurantCardExtraActionType);
                Uri.Builder builderAuthority = new Uri.Builder().scheme("swiggy").authority("collectionV2");
                in.swiggy.android.apputils.models.b bVarB = eVar.f76863e.b();
                if (bVarB == null || (collectionId = bVarB.getCollectionId()) == null) {
                    collectionId = "75256";
                }
                String string = builderAuthority.appendQueryParameter("collection_id", collectionId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_ANCHOR_REST_ID, restaurant.mId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, String.valueOf(restaurant.isPromoted)).build().toString();
                string.getClass();
                b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("deeplink", string, null, null, nVar.f76895c, null, null, new RestaurantListCardComposeViewModel$handleExtraActionTap$1(0, this, w.class, "canHandleAction", "canHandleAction()Z", 0), PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE));
                return;
            }
            if (h1Var instanceof f1) {
                in.swiggy.android.listingkit.interfaces.x xVar = oVar.f76899e;
                if (xVar != null) {
                    xVar.n(restaurantEntity, analyticsData != null ? analyticsData.getExtraData() : null, map, new i(1, this, xVar));
                }
                ShowMoreOutletsData showMoreOutletsData = restaurant.showMoreOutlets;
                if (showMoreOutletsData == null || (analytics = showMoreOutletsData.getAnalytics()) == null) {
                    return;
                }
                aVar.d(eVar.f76860a.s(analytics.getScreenName(), analytics.getClickObjectName(), analytics.getValue(), (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analytics.getContext(), analyticsData != null ? analyticsData.getExtraData() : null));
                return;
            }
            if (!(h1Var instanceof g1)) {
                if (h1Var instanceof e1) {
                    kotlinx.coroutines.n.w(this.u, null, null, new RestaurantListCardComposeViewModel$updateLastLottieShownTs$1(this, String.valueOf(System.currentTimeMillis()), null), 3);
                    return;
                } else {
                    androidx.work.impl.model.p.j();
                    return;
                }
            }
            g1 g1Var = (g1) h1Var;
            if (!this.p && Intrinsics.e(g1Var.f76942a, p().f77143c) && restaurant.q()) {
                this.p = true;
                x1 x1VarP = p();
                String str4 = x1VarP.t;
                boolean z3 = ((str4 == null || StringsKt.T(str4)) && x1VarP.v == null) ? false : true;
                ListBuilder listBuilderB = z.b();
                if (z3 && !g1Var.b) {
                    listBuilderB.add("offers");
                }
                if (restaurant.isPromoted && !g1Var.f76943c) {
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
                boolean z4 = restaurant.isPromoted;
                String str8 = this.f76927d;
                if (StringsKt.T(str8)) {
                    str8 = "-";
                }
                dVar.b(new in.swiggy.android.apputils.usecase.c(str5, str7, z4, listBuilderA, str8, restaurantEntity.getWidgetId(), "RestaurantListCardComposeViewModel"));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public final List i() {
        boolean z;
        RestaurantDisabledInfo restaurantDisabledInfo = this.f76933j.disabledInfo;
        if (restaurantDisabledInfo != null) {
            z = restaurantDisabledInfo.getIsDisabled();
        }
        if (!w(z)) {
            return EmptyList.f87280a;
        }
        ListBuilder listBuilderB = z.b();
        String str = this.f76927d;
        if (Intrinsics.e(str, "food-page")) {
            listBuilderB.add(g(RestaurantCardExtraActionType.ShowMoreLikeThis));
        }
        if (Intrinsics.e(str, "collection-hidden")) {
            listBuilderB.add(g(RestaurantCardExtraActionType.Unhide));
        } else if (this.f76936m) {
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
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f76928e.f76863e;
        this.r = iVar.f77250j.subscribe(new b(3, new t(this, 1)), new in.swiggy.android.widget.dish.compose.factory.d(17, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(18)));
        this.s = iVar.f77246f.subscribe(new b(4, new t(this, 0)), new in.swiggy.android.widget.dish.compose.factory.d(18, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(19)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String impressionObjectName;
        if (o()) {
            Restaurant restaurant = this.f76933j;
            boolean z = restaurant.isPromoted;
            e eVar = this.f76928e;
            if (!z && in.swiggy.android.network.interceptors.v.t(eVar.b, "vertical_listing_per_load_impression", "true") && this.n) {
                return;
            }
            RestaurantEntity restaurantEntity = this.f76925a;
            AnalyticsData analyticsData = this.b;
            if (analyticsData != null && (impressionObjectName = analyticsData.getImpressionObjectName()) != null) {
                in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
                String screenName = analyticsData.getScreenName();
                String value = analyticsData.getValue();
                if (value == null) {
                    value = restaurant.mId;
                }
                Integer position = analyticsData.getPosition();
                in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, value, position != null ? position.intValue() : this.f76935l, analyticsData.getContext(), analyticsData.getExtraData());
                cVarS.n = in.swiggy.android.widget.grid.meals.view.di.a.N(analyticsData.getContext(), this.f76936m);
                if (this.f76932i.f76902h) {
                    RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                    aVar.r(com.google.android.gms.measurement.internal.v.n(cVarS, contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null, restaurant));
                }
                aVar.a(cVarS);
            }
            if (restaurant.restaurantDisplayType == RestaurantDisplayType.Default && restaurant.q()) {
                OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null && !this.o) {
                    eVar.f76860a.a(eVar.f76860a.q(this.f76927d, "impression-preorder-comm", restaurant.mId, null, restaurantEntity.getWidgetId()));
                    this.o = true;
                }
            }
            this.n = true;
        }
    }

    public final boolean o() {
        if (this.t) {
            return false;
        }
        o oVar = this.f76932i;
        return ((Boolean) oVar.f76900f.invoke()).booleanValue() && ((Boolean) oVar.f76901g.invoke()).booleanValue();
    }

    public final x1 p() {
        Object value = this.x.getValue();
        value.getClass();
        return (x1) value;
    }

    public final void s() {
        String screenName;
        Integer position;
        e eVar = this.f76928e;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = eVar.f76863e;
        if (o()) {
            boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) eVar.f76862d).T();
            Restaurant restaurant = this.f76933j;
            if (!zT) {
                String str = restaurant.mId;
                str.getClass();
                iVar.getClass();
                iVar.f77252l = str;
                this.f76929f.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("login", null, null, null, null, null, null, new RestaurantListCardComposeViewModel$handleFavouriteTap$1(0, this, w.class, "canHandleAction", "canHandleAction()Z", 0), 126));
                return;
            }
            this.f76936m = !this.f76936m;
            x1 x1VarN = x1.n(p(), this.f76936m, i());
            q0 q0Var = this.x;
            q0Var.getClass();
            q0Var.l(null, x1VarN);
            boolean z = this.f76936m;
            AnalyticsData analyticsData = this.b;
            if (analyticsData != null) {
                analyticsData.addExtraParam(new Pair("Favorite", String.valueOf(z)), new Pair("collid", "VERTICAL_LISTING"));
            }
            CollectionMetadata collectionMetadata = this.f76925a.getCollectionMetadata();
            String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
            String strD = (theme == null || StringsKt.T(theme)) ? "" : defpackage.w.D("t=", theme, "~");
            if (!StringsKt.T("VERTICAL_LISTING")) {
                strD = strD.concat("collid=VERTICAL_LISTING");
            }
            in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = this.f76927d;
                if (StringsKt.T(screenName)) {
                    screenName = "-";
                }
            }
            eVar.f76860a.d(aVar.s(screenName, "click-favorite-button-item", restaurant.mId, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.f76935l : position.intValue(), strD + "~Favorite=" + z, analyticsData != null ? analyticsData.getExtraData() : null));
            in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(this.f76936m, restaurant.mId);
            iVar.getClass();
            iVar.f77248h.invoke(oVar);
        }
    }

    public final void t(RestaurantCardExtraActionType restaurantCardExtraActionType) {
        in.swiggy.android.analytics.interfaces.a aVar = this.f76928e.f76860a;
        String str = this.f76933j.mId;
        String strH = h(restaurantCardExtraActionType);
        AnalyticsData analyticsData = this.b;
        aVar.d(aVar.s(this.f76927d, "click-explicit-half-card", str, this.f76935l, strH, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final void v() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f76928e.f76860a;
        String str = this.f76933j.mId;
        AnalyticsData analyticsData = this.b;
        aVar.d(aVar.v(this.f76935l, this.f76927d, "click-close-explicit-half-card", str, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final boolean w(boolean z) {
        if (z) {
            return false;
        }
        in.swiggy.android.apputils.models.a aVarA = this.f76928e.f76863e.a();
        return ((aVarA != null ? aVarA.getHiddenCard() : null) == null || Intrinsics.e(this.f76927d, "explore") || this.f76933j.restaurantDisplayType == RestaurantDisplayType.WithoutPslaAndRating) ? false : true;
    }

    public final void x(boolean z) {
        q0 q0Var = this.v;
        if (((Boolean) q0Var.getValue()).booleanValue() == z) {
            return;
        }
        com.airbnb.lottie.compose.a.B(z, q0Var, null);
    }
}
