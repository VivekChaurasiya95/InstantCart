package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.v;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishOrderedCount;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2DietaryClassification;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2ExtraOfferStyle;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2RatingPresentation;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2TagUiModel$LocalAsset;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.m;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.n;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.o;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.p;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.q;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.s;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u;
import in.swiggy.dls.componentkit.menuitem.RatingInfoSize;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f73266a;
    public final com.airbnb.lottie.network.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f73267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f73268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f73270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f73271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f73272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f73273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MenuItemV2Entity f73274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f73275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LambdaSubscriber f73276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LambdaSubscriber f73277m;
    public boolean n;

    /* JADX WARN: Code duplicated, block: B:110:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:113:0x02db  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:124:0x0321  */
    /* JADX WARN: Code duplicated, block: B:128:0x0336  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:156:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:159:0x0406  */
    /* JADX WARN: Code duplicated, block: B:160:0x040b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0414  */
    /* JADX WARN: Code duplicated, block: B:168:0x0419  */
    /* JADX WARN: Code duplicated, block: B:169:0x041c  */
    /* JADX WARN: Code duplicated, block: B:171:0x041f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0460  */
    /* JADX WARN: Code duplicated, block: B:211:0x0481  */
    /* JADX WARN: Code duplicated, block: B:217:0x0493  */
    /* JADX WARN: Code duplicated, block: B:228:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:236:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:239:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:240:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:243:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:244:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:247:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:248:0x04df  */
    /* JADX WARN: Code duplicated, block: B:251:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:252:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:263:0x0501  */
    /* JADX WARN: Code duplicated, block: B:266:0x0511  */
    /* JADX WARN: Code duplicated, block: B:268:0x051e  */
    /* JADX WARN: Code duplicated, block: B:269:0x0521  */
    /* JADX WARN: Code duplicated, block: B:271:0x0525  */
    /* JADX WARN: Code duplicated, block: B:272:0x052a  */
    /* JADX WARN: Code duplicated, block: B:275:0x0534  */
    /* JADX WARN: Code duplicated, block: B:278:0x053b  */
    /* JADX WARN: Code duplicated, block: B:280:0x053e  */
    /* JADX WARN: Code duplicated, block: B:282:0x054a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0552  */
    /* JADX WARN: Code duplicated, block: B:288:0x0566  */
    /* JADX WARN: Code duplicated, block: B:289:0x0569  */
    /* JADX WARN: Code duplicated, block: B:291:0x0571  */
    /* JADX WARN: Code duplicated, block: B:294:0x0577  */
    /* JADX WARN: Code duplicated, block: B:295:0x057a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0580  */
    /* JADX WARN: Code duplicated, block: B:299:0x0583  */
    /* JADX WARN: Code duplicated, block: B:302:0x0591  */
    /* JADX WARN: Code duplicated, block: B:304:0x0596  */
    /* JADX WARN: Code duplicated, block: B:307:0x059f  */
    /* JADX WARN: Code duplicated, block: B:308:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:311:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:312:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:315:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:318:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:321:0x05da  */
    /* JADX WARN: Code duplicated, block: B:323:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:324:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:327:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:328:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:335:0x0616  */
    /* JADX WARN: Code duplicated, block: B:33:0x016a  */
    /* JADX WARN: Code duplicated, block: B:341:0x062f  */
    /* JADX WARN: Code duplicated, block: B:344:0x063a  */
    /* JADX WARN: Code duplicated, block: B:352:0x065c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0662  */
    /* JADX WARN: Code duplicated, block: B:357:0x0683 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:358:0x0685  */
    /* JADX WARN: Code duplicated, block: B:360:0x068c  */
    /* JADX WARN: Code duplicated, block: B:361:0x0690  */
    /* JADX WARN: Code duplicated, block: B:363:0x0694  */
    /* JADX WARN: Code duplicated, block: B:366:0x069c  */
    /* JADX WARN: Code duplicated, block: B:367:0x069f  */
    /* JADX WARN: Code duplicated, block: B:370:0x06be  */
    /* JADX WARN: Code duplicated, block: B:372:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:378:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:384:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:390:0x0707  */
    /* JADX WARN: Code duplicated, block: B:397:0x0733  */
    /* JADX WARN: Code duplicated, block: B:403:0x0772  */
    /* JADX WARN: Code duplicated, block: B:405:0x079f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:406:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:407:0x07a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:408:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:409:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:416:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:418:0x07bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:419:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:420:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:422:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:423:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:425:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:426:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:429:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0186  */
    /* JADX WARN: Code duplicated, block: B:430:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:433:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:434:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:437:0x0805  */
    /* JADX WARN: Code duplicated, block: B:438:0x080e  */
    /* JADX WARN: Code duplicated, block: B:441:0x0816  */
    /* JADX WARN: Code duplicated, block: B:446:0x0825  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4, types: [in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.q] */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.f] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r52v0 */
    /* JADX WARN: Type inference failed for: r52v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r52v6 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v43 */
    public f(k kVar, androidx.constraintlayout.core.motion.utils.f fVar, com.airbnb.lottie.network.f fVar2, a aVar, com.google.net.cronet.okhttptransport.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar3, Optional optional, Optional optional2) {
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h hVar;
        androidx.constraintlayout.core.motion.utils.f fVar4;
        String str;
        boolean zO;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.j jVar;
        ArrayList arrayList;
        Iterator it;
        RestaurantItemNudge restaurantItemNudge;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g gVar;
        DishPersonalisationMarker dishPersonalisationMarker;
        Object orderedCount;
        boolean z;
        RibbonData ribbonData;
        String str2;
        boolean z2;
        List<ItemLevelOfferTags> list;
        boolean z3;
        List<DishImageBadge> list2;
        ?? imageId;
        boolean z4;
        List<MenuSpecialItemCategoryTags> list3;
        boolean z5;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        AnalyticsData analyticsData;
        String str11;
        boolean z6;
        String strH;
        RestaurantItemNudge restaurantItemNudgeM;
        ?? fVar5;
        String str12;
        String str13;
        String str14;
        String str15;
        HorizontalMenuItemV2DietaryClassification horizontalMenuItemV2DietaryClassification;
        String strH2;
        ?? r24;
        String str16;
        float fR;
        String str17;
        String value;
        boolean z7;
        String strD;
        String strB;
        boolean z8;
        boolean zEquals;
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA;
        boolean z9;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        DishPersonalisationMarker dishPersonalisationMarker2;
        ?? r52;
        n nVar;
        HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation;
        HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation2;
        TextColor textColor2;
        String str18;
        o mVar;
        ?? qVar;
        float f2;
        TextStyleV2 textStyleV3;
        TextStyleV2 textStyleV4;
        in.swiggy.dls.componentkit.menuitem.rating.b bVar2;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l lVar;
        in.swiggy.dls.componentkit.menuitem.rating.d dVar;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar2;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar3;
        q qVar2;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar2;
        Integer num;
        Integer num2;
        Integer num3;
        String string;
        boolean z10;
        List<MenuSpecialItemCategoryTags> list4;
        String ratingText;
        String str19;
        HorizontalMenuItemV2ExtraOfferStyle horizontalMenuItemV2ExtraOfferStyle;
        String strM;
        String screenName;
        String str20;
        DishImageBadge dishImageBadge;
        int i2;
        int i3;
        String str21;
        String str22;
        List<DishImageBadge> list5;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g gVar2;
        LabelFont font;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        int i4;
        String str23;
        Restaurant restaurant = kVar.b;
        ListingMenuItem listingMenuItem = kVar.f73292a;
        aVar2.getClass();
        optional.getClass();
        optional2.getClass();
        this.f73266a = kVar;
        this.b = fVar2;
        this.f73267c = aVar;
        this.f73268d = bVar;
        this.f73269e = aVar2;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        menuItem.getClass();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(fVar2.p(restaurant).getCart().c0(menuItem)));
        this.f73270f = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.valueOf(b()));
        this.f73271g = q0VarA2;
        this.f73272h = (g) optional.orElse(null);
        this.f73273i = (in.swiggy.android.listingkit.handlers.a) optional2.orElse(null);
        RestaurantEntity restaurantEntity = new RestaurantEntity(kVar.b, null, kVar.f73293c, null, null, null, false, null, null, 506, null);
        restaurantEntity.setContextMetadata(kVar.f73299i);
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, null, null, null, null, 96, null);
        String str24 = listingMenuItem.getMenuItem().mId;
        str24.getClass();
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        CTA cta = restaurantEntity.getCta();
        in.swiggy.android.menucommons.generator.b bVar3 = new in.swiggy.android.menucommons.generator.b();
        Map map = kVar.f73298h;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str24, menuScrollConfig, cta, bVar3, restaurantEntity, map != null ? new HashMap(map) : null));
        this.f73274j = menuItemV2Entity;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        e0 e0VarD2 = kotlinx.coroutines.flow.i.d(q0VarA2);
        IFeatureFlags iFeatureFlags = (IFeatureFlags) fVar.f9033f;
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) fVar.f9034g;
        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) fVar.f9030c;
        MenuItem menuItem2 = listingMenuItem.getMenuItem();
        boolean zU = menuItem2.u();
        String strM2 = menuItem2.mIsInStock ? null : menuItem2.m();
        boolean z11 = restaurant.q() && (strM2 == null || strM2.length() == 0);
        String str25 = menuItem2.mImagePath;
        if (str25 == null) {
            hVar = null;
        } else {
            str25 = StringsKt.T(str25) ? null : str25;
            if (str25 != null) {
                boolean zQ = restaurant.q();
                Integer numValueOf = Integer.valueOf(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_128dp));
                in.swiggy.android.dls.imageloading.a aVar3 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f9035h, false, numValueOf, numValueOf, true, false, 497), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                String str26 = menuItem2.contentDescription;
                if (str26 != null) {
                    str26 = StringsKt.T(str26) ? null : str26;
                    str26 = str26 == null ? menuItem2.mName : str26;
                }
                hVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h(str25, aVar3, str26, in.swiggy.android.commons.utils.contextservice.c.k((in.swiggy.android.commons.utils.contextservice.c) fVar.b, str25, (zQ && menuItem2.mIsInStock) ? false : true));
            } else {
                hVar = null;
            }
        }
        MenuItem menuItem3 = listingMenuItem.getMenuItem();
        ArrayList arrayList2 = new ArrayList();
        DishPersonalisationMarker dishPersonalisationMarker3 = menuItem3.dishPersonalisationMarker;
        DishOrderedCount orderedCount2 = dishPersonalisationMarker3 != null ? dishPersonalisationMarker3.getOrderedCount() : null;
        if (orderedCount2 == null || orderedCount2 == DishOrderedCount.ORDERED_COUNT_INVALID) {
            if (menuItem3.isNinetyNineStoreItem && (str = menuItem3.ninetyNineStoreImage) != null && str.length() != 0) {
                String str27 = menuItem3.ninetyNineStoreImage;
                str27.getClass();
                arrayList2.add(androidx.constraintlayout.core.motion.utils.f.s(fVar, str27, null, 30));
            }
            RibbonData ribbonData2 = menuItem3.ribbonData;
            String str28 = ribbonData2 != null ? ribbonData2.mText : null;
            str28 = str28 == null ? "" : str28;
            Boolean bool = menuItem3.isBestSeller;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.e(bool, bool2) || str28.equalsIgnoreCase("Bestseller")) {
                arrayList2.add(HorizontalMenuItemV2TagUiModel$LocalAsset.BESTSELLER);
            }
            int i5 = menuItem3.itemLevelDiscount;
            if (i5 == 1) {
                arrayList2.add(HorizontalMenuItemV2TagUiModel$LocalAsset.BUY_ONE_GET_ONE);
            } else if (i5 == 3) {
                arrayList2.add(HorizontalMenuItemV2TagUiModel$LocalAsset.BUY_TWO_GET_ONE);
            }
            if (Intrinsics.e(menuItem3.isBolt, bool2) && menuItem3.boltImageId != null && arrayList2.size() < 2) {
                int iN = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                int iN2 = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_25dp);
                String str29 = menuItem3.boltImageId;
                str29.getClass();
                s sVarQ = fVar.q(str29, Integer.valueOf(iN), Integer.valueOf(iN2), true, BucketKey$BucketKeyValue.PASSIVE);
                fVar4 = fVar;
                arrayList2.add(sVarQ);
            }
            zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("and_bxgy_offer_enabled_v2"), false);
            if (zO || zU || (i4 = menuItem2.itemLevelDiscount) == 1 || i4 == 3) {
                jVar = null;
            } else {
                List<ItemLevelOfferTags> list6 = menuItem2.itemLevelOfferTag;
                list6.getClass();
                ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list6);
                if (itemLevelOfferTags != null) {
                    jVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.j(itemLevelOfferTags.getId(), itemLevelOfferTags.getTitle(), itemLevelOfferTags.getSubTitle(), itemLevelOfferTags.getTextColor(), itemLevelOfferTags.getBackgroundColor(), itemLevelOfferTags.getIcon(), itemLevelOfferTags.getAspectRatio(), itemLevelOfferTags.getPosition());
                } else {
                    jVar = null;
                }
            }
            Iterable iterable = menuItem2.newSpecialCategoryTags;
            Iterable iterable2 = iterable == null ? EmptyList.f87280a : iterable;
            arrayList = new ArrayList(b0.q(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                MenuSpecialItemCategoryTags menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) it.next();
                String text = menuSpecialItemCategoryTags.getText();
                boolean z12 = zO;
                Iterator it2 = it;
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "text_color_high_emphasis");
                font = menuSpecialItemCategoryTags.getFont();
                if (font != null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                arrayList.add(new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.i(textColorC, textStyleV2L0, text));
                zO = z12;
                it = it2;
            }
            boolean z13 = zO;
            if (hVar != null) {
                list5 = menuItem2.imageBadges;
                if (list5 != null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list5)) == null) {
                    restaurantItemNudge = null;
                    gVar2 = null;
                } else {
                    DishImageBadge dishImageBadge2 = dishImageBadge2.getImageId().length() <= 0 ? null : dishImageBadge2;
                    if (dishImageBadge2 != null) {
                        float width = dishImageBadge2.getSize().getWidth();
                        Float fValueOf = width == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(width);
                        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.34862f;
                        float height = dishImageBadge2.getSize().getHeight();
                        Float fValueOf2 = height == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(height);
                        float f3 = fFloatValue * 120.0f;
                        DishImageBadge dishImageBadge3 = dishImageBadge2;
                        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 1.0f;
                        restaurantItemNudge = null;
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h hVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h(dishImageBadge3.getImageId(), new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar4.f9035h, !z11, null, null, false, false, 510), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2)), null, null);
                        float f4 = f3 * fFloatValue2;
                        Padding padding = dishImageBadge3.getPadding();
                        gVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.g(hVar2, f3, f4, padding != null ? new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9));
                    } else {
                        restaurantItemNudge = null;
                        gVar2 = null;
                    }
                }
                gVar = gVar2;
            } else {
                zU = zU;
                arrayList2 = arrayList2;
                arrayList = arrayList;
                restaurantItemNudge = null;
                gVar = null;
            }
            dishPersonalisationMarker = menuItem2.dishPersonalisationMarker;
            if (dishPersonalisationMarker != null) {
                orderedCount = dishPersonalisationMarker.getOrderedCount();
            } else {
                orderedCount = restaurantItemNudge;
            }
            if (orderedCount != null || orderedCount == DishOrderedCount.ORDERED_COUNT_INVALID) {
                z = false;
            } else {
                z = true;
            }
            ribbonData = menuItem2.ribbonData;
            if (ribbonData != null) {
                str2 = ribbonData.mText;
            } else {
                str2 = restaurantItemNudge;
            }
            str2 = str2 == 0 ? "" : str2;
            if (z && (!menuItem2.isNinetyNineStoreItem || (str22 = menuItem2.ninetyNineStoreImage) == null || str22.length() == 0)) {
                Boolean bool3 = menuItem2.isBestSeller;
                Boolean bool4 = Boolean.TRUE;
                if (Intrinsics.e(bool3, bool4) || str2.equalsIgnoreCase("Bestseller") || (i3 = menuItem2.itemLevelDiscount) == 1 || i3 == 3 || !(!Intrinsics.e(menuItem2.isBolt, bool4) || (str21 = menuItem2.boltImageId) == null || str21.length() == 0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            list = menuItem2.itemLevelOfferTag;
            if (list != null || list.isEmpty() || (i2 = menuItem2.itemLevelDiscount) == 1 || i2 == 3 || !z13 || menuItem2.u()) {
                z3 = false;
            } else {
                z3 = true;
            }
            list2 = menuItem2.imageBadges;
            if (list2 != null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list2)) == null) {
                imageId = restaurantItemNudge;
            } else {
                imageId = dishImageBadge.getImageId();
            }
            if (imageId != 0 || imageId.length() == 0 || (str20 = menuItem2.mImagePath) == null || str20.length() == 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            list3 = menuItem2.newSpecialCategoryTags;
            if (list3 != null || list3.isEmpty()) {
                z5 = true;
            } else {
                z5 = false;
            }
            i iVar2 = new i(z2, z3, z4, !z5);
            str3 = restaurant.mId;
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            str5 = restaurant.mName;
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            boolean z14 = restaurant.isPromoted;
            str7 = menuItem2.mId;
            if (str7 == null) {
                str8 = "";
            } else {
                str8 = str7;
            }
            str9 = menuItem2.mName;
            if (str9 == null) {
                str10 = "";
            } else {
                str10 = str9;
            }
            analyticsData = kVar.f73294d;
            if (analyticsData == null && (screenName = analyticsData.getScreenName()) != null) {
                str11 = StringsKt.T(screenName) ? restaurantItemNudge : screenName;
                str11 = str11 == null ? "explore" : str11;
            }
            j jVar2 = new j(str4, str6, str8, str10, z14, str11);
            if (menuItem2.y()) {
                strM = menuItem2.m();
                strM.getClass();
                if (StringsKt.T(strM)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
            if (zU) {
                strH = menuItem2.f();
            } else {
                strH = menuItem2.h();
            }
            restaurantItemNudgeM = restaurant.m();
            if (restaurantItemNudgeM == null) {
                fVar5 = restaurantItemNudge;
            } else {
                restaurantItemNudgeM = h0.c0(menuItem2, restaurant) ? restaurantItemNudgeM : restaurantItemNudge;
                if (restaurantItemNudgeM != null) {
                    String strJ = menuItem2.j();
                    String strA = restaurantItemNudgeM.getLockedMessage();
                    strA = strA == null ? "" : strA;
                    String strD2 = restaurantItemNudgeM.getUnlockedMessage();
                    strD2 = strD2 == null ? "" : strD2;
                    if (((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) fVar4.f9032e)).Q().equals(Boolean.TRUE)) {
                        horizontalMenuItemV2ExtraOfferStyle = HorizontalMenuItemV2ExtraOfferStyle.ONE_BLACK;
                    } else {
                        horizontalMenuItemV2ExtraOfferStyle = HorizontalMenuItemV2ExtraOfferStyle.STANDARD;
                    }
                    fVar5 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.f(strJ, strA, strD2, horizontalMenuItemV2ExtraOfferStyle);
                } else {
                    fVar5 = restaurantItemNudge;
                }
            }
            str12 = menuItem2.mId;
            if (str12 == null) {
                str13 = "";
            } else {
                str13 = str12;
            }
            str14 = menuItem2.mName;
            if (str14 == null) {
                str15 = "";
            } else {
                str15 = str14;
            }
            if (Intrinsics.e(menuItem2.r(), MenuItem.VEG)) {
                horizontalMenuItemV2DietaryClassification = HorizontalMenuItemV2DietaryClassification.VEG;
            } else {
                horizontalMenuItemV2DietaryClassification = HorizontalMenuItemV2DietaryClassification.NON_VEG;
            }
            HorizontalMenuItemV2DietaryClassification horizontalMenuItemV2DietaryClassification2 = horizontalMenuItemV2DietaryClassification;
            strH2 = menuItem2.h();
            if (zU) {
                r24 = strH2;
            } else {
                r24 = restaurantItemNudge;
            }
            in.swiggy.android.repositories.interfaces.b bVar4 = (in.swiggy.android.repositories.interfaces.b) fVar4.f9031d;
            kVar4.getClass();
            bVar4.getClass();
            str16 = menuItem2.rating;
            if (str16 != null) {
                fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str16);
            } else {
                fR = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            menuItem2.rating.getClass();
            str17 = menuItem2.ratingCountV2;
            str17 = str17 == null ? "" : str17;
            value = iFeatureFlags.getValue("item_ratings");
            if (com.facebook.appevents.j.O(value == null ? "true" : value, com.facebook.appevents.j.O("true", false))) {
                str19 = menuItem2.rating;
                str19.getClass();
                if (str19.length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                z7 = false;
            }
            if (str17.length() > 0) {
                strD = kVar4.d(d0.dish_rating_cont_with_bracket_separator, str17);
            } else {
                strD = "";
            }
            in.swiggy.android.repositories.saveablecontexts.h hVar3 = (in.swiggy.android.repositories.saveablecontexts.h) bVar4;
            strB = hVar3.b("item_dish_rating", "unfilled");
            if (!strB.equals("filled") || strB.equals("unfilled")) {
                z8 = true;
            } else {
                z8 = false;
            }
            zEquals = hVar3.b("item_dish_rating", "unfilled").equals("filled");
            eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem2, kVar4, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
            if (!z8 && z7 && eVarA == null) {
                z9 = true;
            } else {
                z9 = false;
            }
            RatingInfoSize ratingInfoSize = RatingInfoSize.Normal;
            if (3.0f <= fR) {
                int i6 = (fR > 4.0f ? 1 : (fR == 4.0f ? 0 : -1));
            }
            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            ratingInfoSize.getClass();
            textStyleV2.getClass();
            textColor.getClass();
            dishPersonalisationMarker2 = menuItem2.dishPersonalisationMarker;
            if (dishPersonalisationMarker2 != null || (ratingText = dishPersonalisationMarker2.getRatingText()) == null || ratingText.length() <= 0) {
                r52 = restaurantItemNudge;
            } else {
                r52 = ratingText;
            }
            nVar = n.f73332a;
            if (r52 != 0) {
                if (eVarA != null) {
                    f2 = eVarA.f81141a;
                    if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        qVar = restaurantItemNudge;
                    } else {
                        TextStyleV2 textStyleV5 = eVarA.f81148i;
                        TextStyleV2 textStyleV6 = textStyleV5 == null ? TextStyleV2.BODY3_NEUTRAL_BOLD : textStyleV5;
                        textStyleV3 = eVarA.f81149j;
                        if (textStyleV3 == null) {
                            textStyleV4 = textStyleV2;
                        } else {
                            textStyleV4 = textStyleV3;
                        }
                        String str30 = NumberFormat.getNumberInstance().format(Float.valueOf(f2));
                        str30.getClass();
                        String str31 = eVarA.f81142c;
                        TextColor textColor3 = eVarA.f81144e;
                        HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation3 = HorizontalMenuItemV2RatingPresentation.PRESENTATION_CONFIG_V3;
                        TextColor textColor4 = eVarA.f81143d;
                        TextColor textColor5 = eVarA.f81145f;
                        bVar2 = eVarA.f81146g;
                        if (bVar2 != null) {
                            lVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l(bVar2.f81133a, bVar2.b.name());
                        } else {
                            lVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l(EmptyList.f87280a, "TOP_BOTTOM");
                        }
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l lVar2 = lVar;
                        dVar = eVarA.f81150k;
                        if (dVar != null || (num3 = dVar.f81137a) == null) {
                            iIntValue = in.swiggy.dls.componentkit.e.rating_v2_card_height;
                        } else {
                            iIntValue = num3.intValue();
                        }
                        float fB = fVar4.b(iIntValue);
                        if (dVar != null || (num2 = dVar.b) == null) {
                            iIntValue2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
                        } else {
                            iIntValue2 = num2.intValue();
                        }
                        float fB2 = fVar4.b(iIntValue2);
                        if (dVar != null || (num = dVar.f81138c) == null) {
                            iIntValue3 = in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp;
                        } else {
                            iIntValue3 = num.intValue();
                        }
                        float fB3 = fVar4.b(iIntValue3);
                        if (dVar != null || (cVar2 = dVar.f81139d) == null) {
                            kVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4);
                        } else {
                            kVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(cVar2.f81134a), fVar4.b(cVar2.f81135c), fVar4.b(cVar2.b), fVar4.b(cVar2.f81136d));
                        }
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar5 = kVar2;
                        if (dVar != null || (cVar = dVar.f81140e) == null) {
                            kVar3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        } else {
                            kVar3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(cVar.f81134a), fVar4.b(cVar.f81135c), fVar4.b(cVar.b), fVar4.b(cVar.f81136d));
                        }
                        qVar2 = new q(str30, str31, true, textStyleV6, textColor3, horizontalMenuItemV2RatingPresentation3, true, textColor4, textStyleV6, textColor3, textStyleV4, textColor5, (o) lVar2, new p(fB, fB2, fB3, kVar5, kVar3));
                    }
                } else if (z7) {
                    if (z9) {
                        horizontalMenuItemV2RatingPresentation = HorizontalMenuItemV2RatingPresentation.XP_V2;
                    } else {
                        horizontalMenuItemV2RatingPresentation = HorizontalMenuItemV2RatingPresentation.LEGACY;
                    }
                    horizontalMenuItemV2RatingPresentation2 = HorizontalMenuItemV2RatingPresentation.LEGACY;
                    if (horizontalMenuItemV2RatingPresentation == horizontalMenuItemV2RatingPresentation2 && z11) {
                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    TextColor textColor6 = textColor;
                    if (horizontalMenuItemV2RatingPresentation == horizontalMenuItemV2RatingPresentation2) {
                        textColor2 = TextColor.RATING_LOW;
                    } else if (zEquals) {
                        textColor2 = TextColor.COLOR_BACKGROUND_PRIMARY;
                    } else if (fR < 3.0f) {
                        textColor2 = TextColor.RATING_LOW;
                    } else if (fR < 4.0f) {
                        textColor2 = TextColor.COLOR_POSITIVE;
                    } else {
                        textColor2 = TextColor.RATING_VERY_GOOD;
                    }
                    TextColor textColor7 = textColor2;
                    String strValueOf = String.valueOf(fR);
                    if (StringsKt.T(strD)) {
                        str18 = null;
                    } else {
                        str18 = strD;
                    }
                    TextStyleV2 textStyleV7 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                    if (zEquals) {
                        mVar = new m(fR);
                    } else {
                        mVar = nVar;
                    }
                    qVar = new q(strValueOf, str18, zEquals, (TextStyleV2) null, (TextColor) null, horizontalMenuItemV2RatingPresentation, true, textColor7, textStyleV7, textColor7, textStyleV2, textColor6, mVar, 8216);
                } else {
                    qVar = 0;
                }
                if (z6) {
                    string = kVar4.getString(in.swiggy.android.commonsui.ui.n.customization_available);
                } else {
                    string = null;
                }
                if (listingMenuItem.getParentHasTags() && ((list4 = menuItem2.newSpecialCategoryTags) == null || list4.isEmpty())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                this.f73275k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new u(str13, str15, horizontalMenuItemV2DietaryClassification2, strH, r24, hVar, qVar, arrayList2, jVar, arrayList, gVar, fVar5, e0VarD2, z11, strM2, z6, string, z10, e0VarD, kVar4.d(l.horizontal_menu_item_v2_content_description, menuItem2.mName, strH), new androidx.navigation.internal.f(fVar4, iVar2, kVar, z11, jVar2, 7))));
            }
            TextStyleV2 textStyleV8 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor8 = TextColor.TEXT_COLOR_MED_EMPHASIS;
            qVar2 = new q((String) r52, (String) null, false, textStyleV8, textColor8, HorizontalMenuItemV2RatingPresentation.USER_PERSONALISATION, false, (TextColor) null, textStyleV8, textColor8, textStyleV8, textColor8, (o) nVar, 8320);
            qVar = qVar2;
            if (z6) {
                string = kVar4.getString(in.swiggy.android.commonsui.ui.n.customization_available);
            } else {
                string = null;
            }
            if (listingMenuItem.getParentHasTags()) {
                z10 = true;
            } else {
                z10 = true;
            }
            this.f73275k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new u(str13, str15, horizontalMenuItemV2DietaryClassification2, strH, r24, hVar, qVar, arrayList2, jVar, arrayList, gVar, fVar5, e0VarD2, z11, strM2, z6, string, z10, e0VarD, kVar4.d(l.horizontal_menu_item_v2_content_description, menuItem2.mName, strH), new androidx.navigation.internal.f(fVar4, iVar2, kVar, z11, jVar2, 7))));
        }
        switch (in.swiggy.android.searchutils.b.f64235a[listingMenuItem.getMenuItem().dishPersonalisationMarker.getOrderedCount().ordinal()]) {
            case 1:
                str23 = "1";
                break;
            case 2:
                str23 = APIConstants.AUTH_OUTSIDE_PAYU;
                break;
            case 3:
                str23 = LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT;
                break;
            case 4:
                str23 = APIConstants.TXN_S2S_FLOW_VALUE;
                break;
            case 5:
                str23 = "5";
                break;
            case 6:
                str23 = CLConstants.CREDTYPE_DEBIT_DLENGTH;
                break;
            case 7:
                str23 = "7";
                break;
            case 8:
                str23 = "8";
                break;
            case 9:
                str23 = "9";
                break;
            case 10:
                str23 = "frequently";
                break;
            case 11:
                str23 = "";
                break;
            default:
                androidx.work.impl.model.p.j();
                throw null;
        }
        arrayList2.add(androidx.constraintlayout.core.motion.utils.f.s(fVar, "search/ORDERED_".concat(str23), BucketKey$BucketKeyValue.PASSIVE, 6));
        fVar4 = fVar;
        zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("and_bxgy_offer_enabled_v2"), false);
        if (zO) {
            jVar = null;
        } else {
            jVar = null;
        }
        Iterable iterable3 = menuItem2.newSpecialCategoryTags;
        Iterable iterable4 = iterable3 == null ? EmptyList.f87280a : iterable3;
        arrayList = new ArrayList(b0.q(iterable4, 10));
        it = iterable4.iterator();
        while (it.hasNext()) {
            MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = (MenuSpecialItemCategoryTags) it.next();
            String text2 = menuSpecialItemCategoryTags2.getText();
            boolean z15 = zO;
            Iterator it3 = it;
            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2.getTextColor(), "text_color_high_emphasis");
            font = menuSpecialItemCategoryTags2.getFont();
            if (font != null) {
                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            } else {
                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            arrayList.add(new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.i(textColorC2, textStyleV2L0, text2));
            zO = z15;
            it = it3;
        }
        boolean z16 = zO;
        if (hVar != null) {
            list5 = menuItem2.imageBadges;
            if (list5 != null) {
                restaurantItemNudge = null;
                gVar2 = null;
            } else {
                restaurantItemNudge = null;
                gVar2 = null;
            }
            gVar = gVar2;
        } else {
            zU = zU;
            arrayList2 = arrayList2;
            arrayList = arrayList;
            restaurantItemNudge = null;
            gVar = null;
        }
        dishPersonalisationMarker = menuItem2.dishPersonalisationMarker;
        if (dishPersonalisationMarker != null) {
            orderedCount = dishPersonalisationMarker.getOrderedCount();
        } else {
            orderedCount = restaurantItemNudge;
        }
        if (orderedCount != null) {
            z = false;
        } else {
            z = false;
        }
        ribbonData = menuItem2.ribbonData;
        if (ribbonData != null) {
            str2 = ribbonData.mText;
        } else {
            str2 = restaurantItemNudge;
        }
        if (str2 == 0) {
        }
        if (z) {
            z2 = true;
        } else {
            z2 = true;
        }
        list = menuItem2.itemLevelOfferTag;
        if (list != null) {
            z3 = false;
        } else {
            z3 = false;
        }
        list2 = menuItem2.imageBadges;
        if (list2 != null) {
            imageId = restaurantItemNudge;
        } else {
            imageId = restaurantItemNudge;
        }
        if (imageId != 0) {
            z4 = false;
        } else {
            z4 = false;
        }
        list3 = menuItem2.newSpecialCategoryTags;
        if (list3 != null) {
            z5 = true;
        } else {
            z5 = true;
        }
        i iVar3 = new i(z2, z3, z4, !z5);
        str3 = restaurant.mId;
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        str5 = restaurant.mName;
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        boolean z17 = restaurant.isPromoted;
        str7 = menuItem2.mId;
        if (str7 == null) {
            str8 = "";
        } else {
            str8 = str7;
        }
        str9 = menuItem2.mName;
        if (str9 == null) {
            str10 = "";
        } else {
            str10 = str9;
        }
        analyticsData = kVar.f73294d;
        if (analyticsData == null) {
        }
        j jVar3 = new j(str4, str6, str8, str10, z17, str11);
        if (menuItem2.y()) {
            strM = menuItem2.m();
            strM.getClass();
            if (StringsKt.T(strM)) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        if (zU) {
            strH = menuItem2.f();
        } else {
            strH = menuItem2.h();
        }
        restaurantItemNudgeM = restaurant.m();
        if (restaurantItemNudgeM == null) {
            fVar5 = restaurantItemNudge;
        } else {
            if (h0.c0(menuItem2, restaurant)) {
            }
            if (restaurantItemNudgeM != null) {
                String strJ2 = menuItem2.j();
                String strA2 = restaurantItemNudgeM.getLockedMessage();
                if (strA2 == null) {
                }
                String strD3 = restaurantItemNudgeM.getUnlockedMessage();
                if (strD3 == null) {
                }
                if (((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) fVar4.f9032e)).Q().equals(Boolean.TRUE)) {
                    horizontalMenuItemV2ExtraOfferStyle = HorizontalMenuItemV2ExtraOfferStyle.ONE_BLACK;
                } else {
                    horizontalMenuItemV2ExtraOfferStyle = HorizontalMenuItemV2ExtraOfferStyle.STANDARD;
                }
                fVar5 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.f(strJ2, strA2, strD3, horizontalMenuItemV2ExtraOfferStyle);
            } else {
                fVar5 = restaurantItemNudge;
            }
        }
        str12 = menuItem2.mId;
        if (str12 == null) {
            str13 = "";
        } else {
            str13 = str12;
        }
        str14 = menuItem2.mName;
        if (str14 == null) {
            str15 = "";
        } else {
            str15 = str14;
        }
        if (Intrinsics.e(menuItem2.r(), MenuItem.VEG)) {
            horizontalMenuItemV2DietaryClassification = HorizontalMenuItemV2DietaryClassification.VEG;
        } else {
            horizontalMenuItemV2DietaryClassification = HorizontalMenuItemV2DietaryClassification.NON_VEG;
        }
        HorizontalMenuItemV2DietaryClassification horizontalMenuItemV2DietaryClassification3 = horizontalMenuItemV2DietaryClassification;
        strH2 = menuItem2.h();
        if (zU) {
            r24 = strH2;
        } else {
            r24 = restaurantItemNudge;
        }
        in.swiggy.android.repositories.interfaces.b bVar5 = (in.swiggy.android.repositories.interfaces.b) fVar4.f9031d;
        kVar4.getClass();
        bVar5.getClass();
        str16 = menuItem2.rating;
        if (str16 != null) {
            fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str16);
        } else {
            fR = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        menuItem2.rating.getClass();
        str17 = menuItem2.ratingCountV2;
        if (str17 == null) {
        }
        value = iFeatureFlags.getValue("item_ratings");
        if (com.facebook.appevents.j.O(value == null ? "true" : value, com.facebook.appevents.j.O("true", false))) {
            str19 = menuItem2.rating;
            str19.getClass();
            if (str19.length() > 0) {
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            z7 = false;
        }
        if (str17.length() > 0) {
            strD = kVar4.d(d0.dish_rating_cont_with_bracket_separator, str17);
        } else {
            strD = "";
        }
        in.swiggy.android.repositories.saveablecontexts.h hVar4 = (in.swiggy.android.repositories.saveablecontexts.h) bVar5;
        strB = hVar4.b("item_dish_rating", "unfilled");
        if (strB.equals("filled")) {
            z8 = true;
        } else {
            z8 = true;
        }
        zEquals = hVar4.b("item_dish_rating", "unfilled").equals("filled");
        eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem2, kVar4, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        if (!z8) {
            z9 = false;
        } else {
            z9 = false;
        }
        RatingInfoSize ratingInfoSize2 = RatingInfoSize.Normal;
        if (3.0f <= fR) {
            int i7 = (fR > 4.0f ? 1 : (fR == 4.0f ? 0 : -1));
        }
        textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        ratingInfoSize2.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        dishPersonalisationMarker2 = menuItem2.dishPersonalisationMarker;
        if (dishPersonalisationMarker2 != null) {
            r52 = restaurantItemNudge;
        } else {
            r52 = restaurantItemNudge;
        }
        nVar = n.f73332a;
        if (r52 != 0) {
            if (eVarA != null) {
                f2 = eVarA.f81141a;
                if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    qVar = restaurantItemNudge;
                } else {
                    TextStyleV2 textStyleV9 = eVarA.f81148i;
                    TextStyleV2 textStyleV10 = textStyleV9 == null ? TextStyleV2.BODY3_NEUTRAL_BOLD : textStyleV9;
                    textStyleV3 = eVarA.f81149j;
                    if (textStyleV3 == null) {
                        textStyleV4 = textStyleV2;
                    } else {
                        textStyleV4 = textStyleV3;
                    }
                    String str32 = NumberFormat.getNumberInstance().format(Float.valueOf(f2));
                    str32.getClass();
                    String str33 = eVarA.f81142c;
                    TextColor textColor9 = eVarA.f81144e;
                    HorizontalMenuItemV2RatingPresentation horizontalMenuItemV2RatingPresentation4 = HorizontalMenuItemV2RatingPresentation.PRESENTATION_CONFIG_V3;
                    TextColor textColor10 = eVarA.f81143d;
                    TextColor textColor11 = eVarA.f81145f;
                    bVar2 = eVarA.f81146g;
                    if (bVar2 != null) {
                        lVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l(bVar2.f81133a, bVar2.b.name());
                    } else {
                        lVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l(EmptyList.f87280a, "TOP_BOTTOM");
                    }
                    in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.l lVar3 = lVar;
                    dVar = eVarA.f81150k;
                    if (dVar != null) {
                        iIntValue = in.swiggy.dls.componentkit.e.rating_v2_card_height;
                    } else {
                        iIntValue = in.swiggy.dls.componentkit.e.rating_v2_card_height;
                    }
                    float fB4 = fVar4.b(iIntValue);
                    if (dVar != null) {
                        iIntValue2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
                    } else {
                        iIntValue2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
                    }
                    float fB5 = fVar4.b(iIntValue2);
                    if (dVar != null) {
                        iIntValue3 = in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp;
                    } else {
                        iIntValue3 = in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp;
                    }
                    float fB6 = fVar4.b(iIntValue3);
                    if (dVar != null) {
                        kVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4);
                    } else {
                        kVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4);
                    }
                    in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k kVar6 = kVar2;
                    if (dVar != null) {
                        kVar3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    } else {
                        kVar3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.k(fVar4.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    }
                    qVar2 = new q(str32, str33, true, textStyleV10, textColor9, horizontalMenuItemV2RatingPresentation4, true, textColor10, textStyleV10, textColor9, textStyleV4, textColor11, (o) lVar3, new p(fB4, fB5, fB6, kVar6, kVar3));
                }
            } else if (z7) {
                qVar = 0;
            } else {
                if (z9) {
                    horizontalMenuItemV2RatingPresentation = HorizontalMenuItemV2RatingPresentation.XP_V2;
                } else {
                    horizontalMenuItemV2RatingPresentation = HorizontalMenuItemV2RatingPresentation.LEGACY;
                }
                horizontalMenuItemV2RatingPresentation2 = HorizontalMenuItemV2RatingPresentation.LEGACY;
                if (horizontalMenuItemV2RatingPresentation == horizontalMenuItemV2RatingPresentation2) {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor12 = textColor;
                if (horizontalMenuItemV2RatingPresentation == horizontalMenuItemV2RatingPresentation2) {
                    textColor2 = TextColor.RATING_LOW;
                } else if (zEquals) {
                    textColor2 = TextColor.COLOR_BACKGROUND_PRIMARY;
                } else if (fR < 3.0f) {
                    textColor2 = TextColor.RATING_LOW;
                } else if (fR < 4.0f) {
                    textColor2 = TextColor.COLOR_POSITIVE;
                } else {
                    textColor2 = TextColor.RATING_VERY_GOOD;
                }
                TextColor textColor13 = textColor2;
                String strValueOf2 = String.valueOf(fR);
                if (StringsKt.T(strD)) {
                    str18 = strD;
                } else {
                    str18 = null;
                }
                TextStyleV2 textStyleV11 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                if (zEquals) {
                    mVar = new m(fR);
                } else {
                    mVar = nVar;
                }
                qVar = new q(strValueOf2, str18, zEquals, (TextStyleV2) null, (TextColor) null, horizontalMenuItemV2RatingPresentation, true, textColor13, textStyleV11, textColor13, textStyleV2, textColor12, mVar, 8216);
            }
            if (z6) {
                string = kVar4.getString(in.swiggy.android.commonsui.ui.n.customization_available);
            } else {
                string = null;
            }
            if (listingMenuItem.getParentHasTags()) {
                z10 = true;
            } else {
                z10 = true;
            }
            this.f73275k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new u(str13, str15, horizontalMenuItemV2DietaryClassification3, strH, r24, hVar, qVar, arrayList2, jVar, arrayList, gVar, fVar5, e0VarD2, z11, strM2, z6, string, z10, e0VarD, kVar4.d(l.horizontal_menu_item_v2_content_description, menuItem2.mName, strH), new androidx.navigation.internal.f(fVar4, iVar3, kVar, z11, jVar3, 7))));
        }
        TextStyleV2 textStyleV12 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
        TextColor textColor14 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        qVar2 = new q((String) r52, (String) null, false, textStyleV12, textColor14, HorizontalMenuItemV2RatingPresentation.USER_PERSONALISATION, false, (TextColor) null, textStyleV12, textColor14, textStyleV12, textColor14, (o) nVar, 8320);
        qVar = qVar2;
        if (z6) {
            string = kVar4.getString(in.swiggy.android.commonsui.ui.n.customization_available);
        } else {
            string = null;
        }
        if (listingMenuItem.getParentHasTags()) {
            z10 = true;
        } else {
            z10 = true;
        }
        this.f73275k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new u(str13, str15, horizontalMenuItemV2DietaryClassification3, strH, r24, hVar, qVar, arrayList2, jVar, arrayList, gVar, fVar5, e0VarD2, z11, strM2, z6, string, z10, e0VarD, kVar4.d(l.horizontal_menu_item_v2_content_description, menuItem2.mName, strH), new androidx.navigation.internal.f(fVar4, iVar3, kVar, z11, jVar3, 7))));
    }

    public final void a() {
        String str;
        k kVar = this.f73266a;
        String str2 = (!kVar.n || (str = kVar.b.adTrackingID) == null || str.length() == 0) ? "click-item-add" : "click-item-add-ad";
        AnalyticsData analyticsData = kVar.f73294d;
        c(analyticsData != null ? analyticsData.getPosition() : null, str2);
        MenuItem menuItem = kVar.f73292a.getMenuItem();
        Restaurant restaurant = kVar.b;
        menuItem.getClass();
        restaurant.getClass();
        ((x) this.b.f14457c).j(menuItem, restaurant, MenuItem.NON_VEG);
    }

    public final boolean b() {
        Restaurant restaurant = this.f73266a.b;
        Double dF = restaurant.f();
        if (dF == null) {
            return false;
        }
        double dDoubleValue = dF.doubleValue();
        if (dDoubleValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return false;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.b.p(restaurant).getCart();
        double dW = cart.w();
        double dI0 = cart.i0();
        String strG0 = cart.g0();
        if (restaurant.e() != MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL) {
            dW = dI0;
        }
        return dW >= dDoubleValue && Intrinsics.e(strG0, restaurant.mId);
    }

    public final void c(Integer num, String str) {
        LinkedHashMap linkedHashMap;
        String value;
        String screenName;
        k kVar = this.f73266a;
        AnalyticsData analyticsData = kVar.f73294d;
        String str2 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "" : screenName;
        String str3 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "" : value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strM = this.f73268d.m(kVar, "direct");
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        String strK = kVar.f73292a.getMenuItem().k();
        strK.getClass();
        String strValueOf = String.valueOf(b());
        strValueOf.getClass();
        if (extraData == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
            linkedHashMap2.put("extra_offer_price", strK);
            linkedHashMap2.put("is_extra_offer_unlocked", strValueOf);
            linkedHashMap = linkedHashMap2;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f73269e;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str2, str, str3, iIntValue, strM, linkedHashMap);
        cVarS.getClass();
        if (kVar.f73303m && (str.equals("click-item-image") || StringsKt.K(str, "click-item-add", false))) {
            RequestContextMetadata requestContextMetadata = kVar.f73299i;
            aVar.b(v.n(cVarS, requestContextMetadata != null ? requestContextMetadata.getHighPriorityMetaData() : null, kVar.b));
        }
        aVar.d(cVarS);
    }
}
