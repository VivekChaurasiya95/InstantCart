package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.v;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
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
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishOrderedCount;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemDietaryClassification;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemRatingPresentation;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemTagUiModel$LocalAsset;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.l;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.m;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.n;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.o;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.q;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.r;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.s;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.w;
import in.swiggy.dls.componentkit.menuitem.RatingInfoSize;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f73134a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f73135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f73136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f73138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f73139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f73140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f73141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MenuItemV2Entity f73142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f73143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LambdaSubscriber f73144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f73145m;

    /* JADX WARN: Code duplicated, block: B:109:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:195:0x0454  */
    /* JADX WARN: Code duplicated, block: B:262:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:268:0x0517  */
    /* JADX WARN: Code duplicated, block: B:305:0x0599  */
    /* JADX WARN: Code duplicated, block: B:33:0x0167  */
    /* JADX WARN: Code duplicated, block: B:421:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:423:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0183  */
    /* JADX WARN: Code duplicated, block: B:482:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:485:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:487:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:489:0x090a  */
    /* JADX WARN: Code duplicated, block: B:490:0x090c  */
    /* JADX WARN: Code duplicated, block: B:492:0x0910  */
    /* JADX WARN: Code duplicated, block: B:494:0x0914  */
    /* JADX WARN: Code duplicated, block: B:495:0x091d  */
    public e(j jVar, androidx.constraintlayout.core.motion.utils.f fVar, a aVar, a aVar2, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.mxn_common.helpers.b bVar, Optional optional, Optional optional2) {
        in.swiggy.android.widget.horizontal.menu.item.compose.kit.h hVar;
        String str;
        in.swiggy.android.widget.horizontal.menu.item.compose.kit.j jVar2;
        in.swiggy.android.widget.horizontal.menu.item.compose.kit.g gVar;
        boolean z;
        String screenName;
        boolean z2;
        boolean z3;
        s sVar;
        s sVar2;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar2;
        Integer num;
        Integer num2;
        Integer num3;
        PriceComparisonComms priceComparisonComms;
        String str2;
        m mVar;
        String str3;
        String str4;
        String string;
        String string2;
        String str5;
        Object failure;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        String ratingText;
        String str6;
        DishImageBadge dishImageBadge;
        int i2;
        int i3;
        String str7;
        String str8;
        in.swiggy.android.widget.horizontal.menu.item.compose.kit.g gVar2;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B1;
        int i4;
        String str9;
        Restaurant restaurant = jVar.b;
        ListingMenuItem listingMenuItem = jVar.f73160a;
        aVar4.getClass();
        optional.getClass();
        optional2.getClass();
        this.f73134a = jVar;
        this.b = aVar;
        this.f73135c = aVar2;
        this.f73136d = aVar3;
        this.f73137e = aVar4;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        menuItem.getClass();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Integer.valueOf(aVar.d(restaurant).getCart().c0(menuItem)));
        this.f73138f = q0VarA;
        Boolean bool = Boolean.TRUE;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(bool);
        this.f73139g = q0VarA2;
        this.f73140h = (f) optional.orElse(null);
        this.f73141i = (in.swiggy.android.listingkit.handlers.a) optional2.orElse(null);
        RestaurantEntity restaurantEntity = new RestaurantEntity(jVar.b, null, jVar.f73161c, null, null, null, false, null, null, 506, null);
        restaurantEntity.setContextMetadata(jVar.f73167i);
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, null, null, null, null, 96, null);
        String str10 = listingMenuItem.getMenuItem().mId;
        str10.getClass();
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        CTA cta = restaurantEntity.getCta();
        in.swiggy.android.menucommons.generator.b bVar2 = new in.swiggy.android.menucommons.generator.b();
        Map map = jVar.f73166h;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str10, menuScrollConfig, cta, bVar2, restaurantEntity, map != null ? new HashMap(map) : null));
        this.f73142j = menuItemV2Entity;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        e0 e0VarD2 = kotlinx.coroutines.flow.i.d(q0VarA2);
        IFeatureFlags iFeatureFlags = (IFeatureFlags) fVar.f9033f;
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) fVar.f9034g;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) fVar.f9030c;
        MenuItem menuItem2 = listingMenuItem.getMenuItem();
        boolean zU = menuItem2.u();
        String strM = menuItem2.mIsInStock ? null : menuItem2.m();
        boolean z4 = restaurant.q() && (strM == null || strM.length() == 0);
        String str11 = menuItem2.mImagePath;
        if (str11 == null) {
            hVar = null;
        } else {
            str11 = StringsKt.T(str11) ? null : str11;
            if (str11 != null) {
                boolean zQ = restaurant.q();
                Integer numValueOf = Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_128dp));
                in.swiggy.android.dls.imageloading.a aVar5 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f9035h, false, numValueOf, numValueOf, true, false, 497), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                String str12 = menuItem2.contentDescription;
                if (str12 != null) {
                    str12 = StringsKt.T(str12) ? null : str12;
                    str12 = str12 == null ? menuItem2.mName : str12;
                }
                hVar = new in.swiggy.android.widget.horizontal.menu.item.compose.kit.h(str11, aVar5, str12, in.swiggy.android.commons.utils.contextservice.c.k((in.swiggy.android.commons.utils.contextservice.c) fVar.b, str11, (zQ && menuItem2.mIsInStock) ? false : true));
            } else {
                hVar = null;
            }
        }
        MenuItem menuItem3 = listingMenuItem.getMenuItem();
        ArrayList arrayList = new ArrayList();
        DishPersonalisationMarker dishPersonalisationMarker = menuItem3.dishPersonalisationMarker;
        DishOrderedCount orderedCount = dishPersonalisationMarker != null ? dishPersonalisationMarker.getOrderedCount() : null;
        if (orderedCount == null || orderedCount == DishOrderedCount.ORDERED_COUNT_INVALID) {
            if (menuItem3.isNinetyNineStoreItem && (str = menuItem3.ninetyNineStoreImage) != null && str.length() != 0) {
                String str13 = menuItem3.ninetyNineStoreImage;
                str13.getClass();
                arrayList.add(androidx.constraintlayout.core.motion.utils.f.r(fVar, str13, null, 30));
            }
            RibbonData ribbonData = menuItem3.ribbonData;
            String str14 = ribbonData != null ? ribbonData.mText : null;
            str14 = str14 == null ? "" : str14;
            if (Intrinsics.e(menuItem3.isBestSeller, bool) || str14.equalsIgnoreCase("Bestseller")) {
                arrayList.add(HorizontalMenuItemTagUiModel$LocalAsset.BESTSELLER);
            }
            int i5 = menuItem3.itemLevelDiscount;
            if (i5 == 1) {
                arrayList.add(HorizontalMenuItemTagUiModel$LocalAsset.BUY_ONE_GET_ONE);
            } else if (i5 == 3) {
                arrayList.add(HorizontalMenuItemTagUiModel$LocalAsset.BUY_TWO_GET_ONE);
            }
            if (Intrinsics.e(menuItem3.isBolt, bool) && menuItem3.boltImageId != null && arrayList.size() < 2) {
                int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_25dp);
                String str15 = menuItem3.boltImageId;
                str15.getClass();
                arrayList.add(fVar.p(str15, Integer.valueOf(iN), Integer.valueOf(iN2), true, BucketKey$BucketKeyValue.PASSIVE));
            }
        } else {
            switch (in.swiggy.android.searchutils.b.f64235a[listingMenuItem.getMenuItem().dishPersonalisationMarker.getOrderedCount().ordinal()]) {
                case 1:
                    str9 = "1";
                    break;
                case 2:
                    str9 = APIConstants.AUTH_OUTSIDE_PAYU;
                    break;
                case 3:
                    str9 = LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT;
                    break;
                case 4:
                    str9 = APIConstants.TXN_S2S_FLOW_VALUE;
                    break;
                case 5:
                    str9 = "5";
                    break;
                case 6:
                    str9 = CLConstants.CREDTYPE_DEBIT_DLENGTH;
                    break;
                case 7:
                    str9 = "7";
                    break;
                case 8:
                    str9 = "8";
                    break;
                case 9:
                    str9 = "9";
                    break;
                case 10:
                    str9 = "frequently";
                    break;
                case 11:
                    str9 = "";
                    break;
                default:
                    p.j();
                    throw null;
            }
            arrayList.add(androidx.constraintlayout.core.motion.utils.f.r(fVar, "search/ORDERED_".concat(str9), BucketKey$BucketKeyValue.PASSIVE, 6));
        }
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("and_bxgy_offer_enabled_v2"), false);
        if (!zO || zU || (i4 = menuItem2.itemLevelDiscount) == 1 || i4 == 3) {
            jVar2 = null;
        } else {
            List<ItemLevelOfferTags> list = menuItem2.itemLevelOfferTag;
            list.getClass();
            ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list);
            if (itemLevelOfferTags != null) {
                jVar2 = new in.swiggy.android.widget.horizontal.menu.item.compose.kit.j(itemLevelOfferTags.getId(), itemLevelOfferTags.getTitle(), itemLevelOfferTags.getSubTitle(), itemLevelOfferTags.getTextColor(), itemLevelOfferTags.getBackgroundColor(), itemLevelOfferTags.getIcon(), itemLevelOfferTags.getAspectRatio(), itemLevelOfferTags.getPosition());
            } else {
                jVar2 = null;
            }
        }
        Iterable iterable = menuItem2.newSpecialCategoryTags;
        Iterable<MenuSpecialItemCategoryTags> iterable2 = iterable == null ? EmptyList.f87280a : iterable;
        ArrayList arrayList2 = new ArrayList(b0.q(iterable2, 10));
        for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : iterable2) {
            String text = menuSpecialItemCategoryTags.getText();
            boolean z5 = zO;
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "text_color_high_emphasis");
            LabelFont font = menuSpecialItemCategoryTags.getFont();
            if (font == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            arrayList2.add(new in.swiggy.android.widget.horizontal.menu.item.compose.kit.i(textColorC, textStyleV2L1, text));
            zO = z5;
        }
        boolean z6 = zO;
        if (hVar != null) {
            List<DishImageBadge> list2 = menuItem2.imageBadges;
            if (list2 == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list2)) == null) {
                gVar2 = null;
            } else {
                DishImageBadge dishImageBadge2 = dishImageBadge2.getImageId().length() <= 0 ? null : dishImageBadge2;
                if (dishImageBadge2 != null) {
                    float width = dishImageBadge2.getSize().getWidth();
                    Float fValueOf = width == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(width);
                    float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.34862f;
                    float height = dishImageBadge2.getSize().getHeight();
                    Float fValueOf2 = height == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(height);
                    float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 1.0f;
                    float f2 = fFloatValue * 120.0f;
                    DishImageBadge dishImageBadge3 = dishImageBadge2;
                    in.swiggy.android.widget.horizontal.menu.item.compose.kit.h hVar2 = new in.swiggy.android.widget.horizontal.menu.item.compose.kit.h(dishImageBadge3.getImageId(), new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f9035h, !z4, null, null, false, false, 510), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2)), null, null);
                    float f3 = f2 * fFloatValue2;
                    Padding padding = dishImageBadge3.getPadding();
                    gVar2 = new in.swiggy.android.widget.horizontal.menu.item.compose.kit.g(hVar2, f2, f3, padding != null ? new in.swiggy.android.widget.horizontal.menu.item.compose.kit.k(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : new in.swiggy.android.widget.horizontal.menu.item.compose.kit.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9));
                } else {
                    gVar2 = null;
                }
            }
            gVar = gVar2;
        } else {
            listingMenuItem = listingMenuItem;
            arrayList = arrayList;
            arrayList2 = arrayList2;
            gVar = null;
        }
        DishPersonalisationMarker dishPersonalisationMarker2 = menuItem2.dishPersonalisationMarker;
        DishOrderedCount orderedCount2 = dishPersonalisationMarker2 != null ? dishPersonalisationMarker2.getOrderedCount() : null;
        boolean z7 = (orderedCount2 == null || orderedCount2 == DishOrderedCount.ORDERED_COUNT_INVALID) ? false : true;
        RibbonData ribbonData2 = menuItem2.ribbonData;
        String str16 = ribbonData2 != null ? ribbonData2.mText : null;
        str16 = str16 == null ? "" : str16;
        if (z7 || !(!menuItem2.isNinetyNineStoreItem || (str8 = menuItem2.ninetyNineStoreImage) == null || str8.length() == 0)) {
            z = true;
        } else {
            Boolean bool2 = menuItem2.isBestSeller;
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.e(bool2, bool3) || str16.equalsIgnoreCase("Bestseller") || (i3 = menuItem2.itemLevelDiscount) == 1 || i3 == 3 || !(!Intrinsics.e(menuItem2.isBolt, bool3) || (str7 = menuItem2.boltImageId) == null || str7.length() == 0)) {
                z = true;
            } else {
                z = false;
            }
        }
        List<ItemLevelOfferTags> list3 = menuItem2.itemLevelOfferTag;
        boolean z8 = (list3 == null || list3.isEmpty() || (i2 = menuItem2.itemLevelDiscount) == 1 || i2 == 3 || !z6 || menuItem2.u()) ? false : true;
        List<DishImageBadge> list4 = menuItem2.imageBadges;
        String imageId = (list4 == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list4)) == null) ? null : dishImageBadge.getImageId();
        boolean z9 = (imageId == null || imageId.length() == 0 || (str6 = menuItem2.mImagePath) == null || str6.length() == 0) ? false : true;
        List<MenuSpecialItemCategoryTags> list5 = menuItem2.newSpecialCategoryTags;
        h hVar3 = new h(z, z8, z9, !(list5 == null || list5.isEmpty()));
        String str17 = restaurant.mId;
        String str18 = str17 == null ? "" : str17;
        String str19 = restaurant.mName;
        String str20 = str19 == null ? "" : str19;
        boolean z10 = restaurant.isPromoted;
        String str21 = menuItem2.mId;
        String str22 = str21 == null ? "" : str21;
        String str23 = menuItem2.mName;
        String str24 = str23 == null ? "" : str23;
        AnalyticsData analyticsData = jVar.f73162d;
        if (analyticsData != null && (screenName = analyticsData.getScreenName()) != null) {
            screenName = StringsKt.T(screenName) ? null : screenName;
            screenName = screenName == null ? "explore" : screenName;
        }
        i iVar2 = new i(str18, str20, str22, str24, z10, screenName);
        if (menuItem2.y()) {
            String strM2 = menuItem2.m();
            strM2.getClass();
            if (StringsKt.T(strM2)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        String strF = zU != 0 ? menuItem2.f() : menuItem2.h();
        String str25 = menuItem2.mId;
        String str26 = str25 == null ? "" : str25;
        String str27 = menuItem2.mName;
        String str28 = str27 == null ? "" : str27;
        HorizontalMenuItemDietaryClassification horizontalMenuItemDietaryClassification = Intrinsics.e(menuItem2.r(), MenuItem.VEG) ? HorizontalMenuItemDietaryClassification.VEG : HorizontalMenuItemDietaryClassification.NON_VEG;
        String strH = zU != 0 ? menuItem2.h() : null;
        in.swiggy.android.repositories.interfaces.b bVar3 = (in.swiggy.android.repositories.interfaces.b) fVar.f9031d;
        kVar.getClass();
        bVar3.getClass();
        String str29 = menuItem2.rating;
        float fR = str29 != null ? com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str29) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        menuItem2.rating.getClass();
        String str30 = menuItem2.ratingCountV2;
        str30 = str30 == null ? "" : str30;
        String value = iFeatureFlags.getValue("item_ratings");
        if (com.facebook.appevents.j.O(value == null ? "true" : value, com.facebook.appevents.j.O("true", false))) {
            String str31 = menuItem2.rating;
            str31.getClass();
            if (str31.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        String strD = str30.length() > 0 ? kVar.d(d0.dish_rating_cont_with_bracket_separator, str30) : "";
        in.swiggy.android.repositories.saveablecontexts.h hVar4 = (in.swiggy.android.repositories.saveablecontexts.h) bVar3;
        String strB = hVar4.b("item_dish_rating", "unfilled");
        boolean z11 = strB.equals("filled") || strB.equals("unfilled");
        boolean zEquals = hVar4.b("item_dish_rating", "unfilled").equals("filled");
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem2, kVar, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        boolean z12 = z11 && z3 && eVarA == null;
        RatingInfoSize ratingInfoSize = RatingInfoSize.Normal;
        if (3.0f <= fR) {
            int i6 = (fR > 4.0f ? 1 : (fR == 4.0f ? 0 : -1));
        }
        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        ratingInfoSize.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        DishPersonalisationMarker dishPersonalisationMarker3 = menuItem2.dishPersonalisationMarker;
        String str32 = (dishPersonalisationMarker3 == null || (ratingText = dishPersonalisationMarker3.getRatingText()) == null || ratingText.length() <= 0) ? null : ratingText;
        in.swiggy.android.widget.horizontal.menu.item.compose.kit.p pVar = in.swiggy.android.widget.horizontal.menu.item.compose.kit.p.f73209a;
        if (str32 == null) {
            if (eVarA != null) {
                eVarA = eVarA.f81141a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : eVarA;
                if (eVarA != null) {
                    TextStyleV2 textStyleV3 = eVarA.f81148i;
                    TextStyleV2 textStyleV4 = textStyleV3 == null ? TextStyleV2.BODY3_NEUTRAL_BOLD : textStyleV3;
                    TextStyleV2 textStyleV5 = eVarA.f81149j;
                    TextStyleV2 textStyleV6 = textStyleV5 == null ? textStyleV2 : textStyleV5;
                    String str33 = NumberFormat.getNumberInstance().format(Float.valueOf(eVarA.f81141a));
                    str33.getClass();
                    String str34 = eVarA.f81142c;
                    TextColor textColor2 = eVarA.f81144e;
                    HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation = HorizontalMenuItemRatingPresentation.PRESENTATION_CONFIG_V3;
                    TextColor textColor3 = eVarA.f81143d;
                    TextColor textColor4 = eVarA.f81145f;
                    in.swiggy.dls.componentkit.menuitem.rating.b bVar4 = eVarA.f81146g;
                    n nVar = bVar4 != null ? new n(bVar4.f81133a, bVar4.b.name()) : new n(EmptyList.f87280a, "TOP_BOTTOM");
                    in.swiggy.dls.componentkit.menuitem.rating.d dVar = eVarA.f81150k;
                    sVar2 = new s(str33, str34, true, textStyleV4, textColor2, horizontalMenuItemRatingPresentation, true, textColor3, textStyleV4, textColor2, textStyleV6, textColor4, (q) nVar, new r(fVar.b((dVar == null || (num3 = dVar.f81137a) == null) ? in.swiggy.dls.componentkit.e.rating_v2_card_height : num3.intValue()), fVar.b((dVar == null || (num2 = dVar.b) == null) ? in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp : num2.intValue()), fVar.b((dVar == null || (num = dVar.f81138c) == null) ? in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp : num.intValue()), (dVar == null || (cVar2 = dVar.f81139d) == null) ? new in.swiggy.android.widget.horizontal.menu.item.compose.kit.k(fVar.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), fVar.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), fVar.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4) : new in.swiggy.android.widget.horizontal.menu.item.compose.kit.k(fVar.b(cVar2.f81134a), fVar.b(cVar2.f81135c), fVar.b(cVar2.b), fVar.b(cVar2.f81136d)), (dVar == null || (cVar = dVar.f81140e) == null) ? new in.swiggy.android.widget.horizontal.menu.item.compose.kit.k(fVar.b(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14) : new in.swiggy.android.widget.horizontal.menu.item.compose.kit.k(fVar.b(cVar.f81134a), fVar.b(cVar.f81135c), fVar.b(cVar.b), fVar.b(cVar.f81136d))));
                }
                priceComparisonComms = menuItem2.priceComparisonComms;
                if (priceComparisonComms != null || priceComparisonComms.getData().isEmpty()) {
                    str2 = null;
                    mVar = null;
                } else {
                    ArrayList<PriceComparisonCommsItem> data = priceComparisonComms.getData();
                    ArrayList arrayList3 = new ArrayList(b0.q(data, 10));
                    for (PriceComparisonCommsItem priceComparisonCommsItem : data) {
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f9035h, false, null, null, false, false, 511);
                        PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                        PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                        String assetId = priceComparisonCommsItem.getAssetId();
                        String str35 = assetId == null ? "" : assetId;
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = URLDecoder.decode(str35, StandardCharsets.UTF_8.name());
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        String str36 = (String) (Result.a(failure) != null ? str35 : failure);
                        int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        str36.getClass();
                        IFeatureFlags iFeatureFlags2 = iFeatureFlags;
                        String strB2 = aVarB.b(iN3, 0, str36);
                        String assetType = priceComparisonCommsItem.getAssetType();
                        boolean zK = StringsKt.K(assetType == null ? "" : assetType, "LOTTIE", true);
                        PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                        String text2 = textbox2 != null ? textbox2.getText() : null;
                        String str37 = text2 == null ? "" : text2;
                        TextStyleV2 textStyleV7 = (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.OVERLINE_NEUTRAL_REGULAR : textStyleV2L0;
                        String textColor5 = headerStyling != null ? headerStyling.getTextColor() : null;
                        arrayList3.add(new l(str35, strB2, zK, str37, textStyleV7, in.swiggy.android.dlsutils.e.c(textColor5 == null ? "" : textColor5, "text_color_high_emphasis"), headerStyling != null ? headerStyling.getMaxLines() : 1, new in.swiggy.android.dls.imageloading.a(aVarB, in.swiggy.android.commonsui.utils.dls.i.b(iVar, null, null, 3))));
                        iFeatureFlags = iFeatureFlags2;
                        priceComparisonComms = priceComparisonComms;
                    }
                    str2 = null;
                    mVar = new m(arrayList3, priceComparisonComms.getIsAnimationEnabled() && arrayList3.size() >= 2, f0.a(iFeatureFlags).f30322a);
                }
                str3 = menuItem2.mDescription;
                if (str3 == null) {
                    str4 = str2;
                } else if ((StringsKt.T(str3) ? str2 : str3) != null) {
                    string2 = ((SharedPreferences) fVar.f9032e).getString("item_details_message", "More Details");
                    if (string2 == null) {
                        str5 = "More Details";
                    } else {
                        str5 = string2;
                    }
                    str4 = str5;
                } else {
                    str4 = str2;
                }
                if (z2) {
                    string = kVar.getString(in.swiggy.android.commonsui.ui.n.customization_available);
                } else {
                    string = str2;
                }
                this.f73143k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new w(str26, str28, horizontalMenuItemDietaryClassification, strF, strH, hVar, sVar, arrayList, jVar2, arrayList2, gVar, mVar, str4, z4, strM, z2, string, listingMenuItem.getParentHasTags(), e0VarD, e0VarD2, kVar.d(k.horizontal_menu_item_content_description, menuItem2.mName, strF), new androidx.navigation.internal.f(fVar, hVar3, jVar, z4, iVar2, 6))));
            }
            if (z3) {
                HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation2 = z12 ? HorizontalMenuItemRatingPresentation.XP_V2 : HorizontalMenuItemRatingPresentation.LEGACY;
                HorizontalMenuItemRatingPresentation horizontalMenuItemRatingPresentation3 = HorizontalMenuItemRatingPresentation.LEGACY;
                if (horizontalMenuItemRatingPresentation2 == horizontalMenuItemRatingPresentation3 && z4) {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor6 = textColor;
                TextColor textColor7 = horizontalMenuItemRatingPresentation2 == horizontalMenuItemRatingPresentation3 ? TextColor.RATING_LOW : zEquals ? TextColor.COLOR_BACKGROUND_PRIMARY : fR < 3.0f ? TextColor.RATING_LOW : fR < 4.0f ? TextColor.COLOR_POSITIVE : TextColor.RATING_VERY_GOOD;
                sVar = new s(String.valueOf(fR), !StringsKt.T(strD) ? strD : null, zEquals, (TextStyleV2) null, (TextColor) null, horizontalMenuItemRatingPresentation2, true, textColor7, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor7, textStyleV2, textColor6, zEquals ? new o(fR) : pVar, 8216);
            } else {
                sVar = null;
            }
            priceComparisonComms = menuItem2.priceComparisonComms;
            if (priceComparisonComms != null) {
                str2 = null;
                mVar = null;
            } else {
                str2 = null;
                mVar = null;
            }
            str3 = menuItem2.mDescription;
            if (str3 == null) {
                str4 = str2;
            } else if ((StringsKt.T(str3) ? str2 : str3) != null) {
                string2 = ((SharedPreferences) fVar.f9032e).getString("item_details_message", "More Details");
                if (string2 == null) {
                    str5 = "More Details";
                } else {
                    str5 = string2;
                }
                str4 = str5;
            } else {
                str4 = str2;
            }
            if (z2) {
                string = kVar.getString(in.swiggy.android.commonsui.ui.n.customization_available);
            } else {
                string = str2;
            }
            this.f73143k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new w(str26, str28, horizontalMenuItemDietaryClassification, strF, strH, hVar, sVar, arrayList, jVar2, arrayList2, gVar, mVar, str4, z4, strM, z2, string, listingMenuItem.getParentHasTags(), e0VarD, e0VarD2, kVar.d(k.horizontal_menu_item_content_description, menuItem2.mName, strF), new androidx.navigation.internal.f(fVar, hVar3, jVar, z4, iVar2, 6))));
        }
        TextStyleV2 textStyleV8 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
        TextColor textColor8 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        sVar2 = new s(str32, (String) null, false, textStyleV8, textColor8, HorizontalMenuItemRatingPresentation.USER_PERSONALISATION, false, (TextColor) null, textStyleV8, textColor8, textStyleV8, textColor8, (q) pVar, 8320);
        sVar = sVar2;
        priceComparisonComms = menuItem2.priceComparisonComms;
        if (priceComparisonComms != null) {
            str2 = null;
            mVar = null;
        } else {
            str2 = null;
            mVar = null;
        }
        str3 = menuItem2.mDescription;
        if (str3 == null) {
            str4 = str2;
        } else if ((StringsKt.T(str3) ? str2 : str3) != null) {
            string2 = ((SharedPreferences) fVar.f9032e).getString("item_details_message", "More Details");
            if (string2 == null) {
                str5 = "More Details";
            } else {
                str5 = string2;
            }
            str4 = str5;
        } else {
            str4 = str2;
        }
        if (z2) {
            string = kVar.getString(in.swiggy.android.commonsui.ui.n.customization_available);
        } else {
            string = str2;
        }
        this.f73143k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new w(str26, str28, horizontalMenuItemDietaryClassification, strF, strH, hVar, sVar, arrayList, jVar2, arrayList2, gVar, mVar, str4, z4, strM, z2, string, listingMenuItem.getParentHasTags(), e0VarD, e0VarD2, kVar.d(k.horizontal_menu_item_content_description, menuItem2.mName, strF), new androidx.navigation.internal.f(fVar, hVar3, jVar, z4, iVar2, 6))));
    }

    public final void a() {
        String str;
        j jVar = this.f73134a;
        String str2 = (!jVar.n || (str = jVar.b.adTrackingID) == null || str.length() == 0) ? "click-item-add" : "click-item-add-ad";
        AnalyticsData analyticsData = jVar.f73162d;
        b(analyticsData != null ? analyticsData.getPosition() : null, str2);
        MenuItem menuItem = jVar.f73160a.getMenuItem();
        Restaurant restaurant = jVar.b;
        menuItem.getClass();
        restaurant.getClass();
        ((x) this.b.f73123c).j(menuItem, restaurant, MenuItem.NON_VEG);
    }

    public final void b(Integer num, String str) {
        String value;
        String screenName;
        j jVar = this.f73134a;
        AnalyticsData analyticsData = jVar.f73162d;
        String str2 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "" : screenName;
        String str3 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "" : value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strB = this.f73136d.B(jVar, "direct");
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        in.swiggy.android.analytics.interfaces.a aVar = this.f73137e;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str2, str, str3, iIntValue, strB, extraData);
        cVarS.getClass();
        if (jVar.f73171m && (str.equals("click-item-image") || str.equals("click-item-add") || str.equals("click-item-image-ad") || str.equals("click-item-add-ad"))) {
            RequestContextMetadata requestContextMetadata = jVar.f73167i;
            aVar.b(v.n(cVarS, requestContextMetadata != null ? requestContextMetadata.getHighPriorityMetaData() : null, jVar.b));
        }
        aVar.d(cVarS);
    }

    public final void c(String str) {
        String str2;
        String str3;
        AnalyticsData analyticsDataCopyWithModifiedContext;
        j jVar = this.f73134a;
        AnalyticsData analyticsData = jVar.f73162d;
        boolean zEquals = str.equals(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
        if (zEquals) {
            str2 = jVar.o ? "click-item-image-ad" : "click-item-image";
        } else {
            str2 = "click-item-info";
        }
        b(analyticsData != null ? analyticsData.getPosition() : null, str2);
        f fVar = this.f73140h;
        if (fVar != null) {
            ListingMenuItem listingMenuItem = jVar.f73160a;
            Restaurant restaurant = jVar.b;
            AnalyticsData analyticsDataCopyWithModifiedClickObjectName = (analyticsData == null || (analyticsDataCopyWithModifiedContext = analyticsData.copyWithModifiedContext(this.f73136d.B(jVar, str))) == null) ? null : analyticsDataCopyWithModifiedContext.copyWithModifiedClickObjectName("click-item");
            Map map = jVar.f73166h;
            fVar.w(new g(listingMenuItem, restaurant, analyticsDataCopyWithModifiedClickObjectName, map != null ? new HashMap(map) : null, jVar.f73167i, zEquals ? jVar.f73163e : null, zEquals && jVar.n && (str3 = jVar.b.adTrackingID) != null && str3.length() != 0));
        }
    }
}
