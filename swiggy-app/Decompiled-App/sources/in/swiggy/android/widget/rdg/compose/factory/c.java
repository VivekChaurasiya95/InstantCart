package in.swiggy.android.widget.rdg.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.dish.compose.kit.DishFirstCartMutation;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.dish.compose.kit.p;
import in.swiggy.android.widget.dish.compose.kit.r;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstMenuTagLocalAsset;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.s;
import in.swiggy.android.widget.grid.dish.first.compose.kit.t;
import in.swiggy.android.widget.grid.dish.first.compose.kit.u;
import in.swiggy.android.widget.rdg.compose.kit.g;
import in.swiggy.android.widget.rdg.compose.kit.i;
import in.swiggy.android.widget.rdg.compose.kit.j;
import in.swiggy.android.widget.rdg.compose.kit.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.rdg.model.a f76612a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f76613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f76615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f76617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f76618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f76619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f76620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f76621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f76622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Restaurant f76623m;
    public final RestaurantEntity n;
    public final in.swiggy.android.menucommons.generator.b o;
    public final boolean p;
    public final Lazy q;
    public final LinkedHashMap r;
    public final LinkedHashMap s;
    public final LinkedHashSet t;
    public final LinkedHashSet u;
    public final e0 v;

    /* JADX WARN: Code duplicated, block: B:100:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:172:0x0293  */
    /* JADX WARN: Code duplicated, block: B:256:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:322:0x0509  */
    /* JADX WARN: Code duplicated, block: B:340:0x0549  */
    /* JADX WARN: Code duplicated, block: B:342:0x054f  */
    /* JADX WARN: Code duplicated, block: B:345:0x0556  */
    /* JADX WARN: Code duplicated, block: B:349:0x055d  */
    /* JADX WARN: Code duplicated, block: B:350:0x0560  */
    /* JADX WARN: Code duplicated, block: B:353:0x056a  */
    /* JADX WARN: Code duplicated, block: B:356:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:358:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:361:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:364:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:365:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:367:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:368:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:370:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:371:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:373:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:374:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:376:0x060e  */
    /* JADX WARN: Code duplicated, block: B:378:0x0612  */
    /* JADX WARN: Code duplicated, block: B:381:0x061a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0145  */
    /* JADX WARN: Code duplicated, block: B:56:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0179  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c7  */
    public c(in.swiggy.android.tejas.feature.listing.rdg.model.a aVar, IFeatureFlags iFeatureFlags, AnalyticsData analyticsData, String str, Map map, in.swiggy.android.analytics.interfaces.a aVar2, b2 b2Var, d dVar, io.reactivex.internal.disposables.a aVar3, Function1 function1, String str2, boolean z) {
        String strO;
        boolean z2;
        String strM;
        String strK;
        boolean z3;
        String strO2;
        String strK2;
        String str3;
        List list;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar2;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B1;
        String str4;
        in.swiggy.android.widget.grid.dish.first.compose.kit.o oVar;
        GridDishFirstDietaryType gridDishFirstDietaryType;
        s sVar;
        s sVar2;
        String str5;
        in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar4;
        c2 aVar5;
        String lockedMessage;
        String str6;
        String unlockedMessage;
        String str7;
        String strM2;
        DishImageBadge dishImageBadge;
        String imageId;
        List<MenuSpecialItemCategoryTags> list2;
        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags;
        TextInfoV2 titleInfo;
        String title;
        SwiggyOneLogo logoCtx;
        String text;
        SwiggyOneLogo logoCtx2;
        String subHeader;
        iFeatureFlags.getClass();
        str.getClass();
        aVar2.getClass();
        b2Var.getClass();
        aVar3.getClass();
        function1.getClass();
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar6 = aVar;
        this.f76612a = aVar6;
        this.b = iFeatureFlags;
        this.f76613c = analyticsData;
        this.f76614d = str;
        this.f76615e = map;
        this.f76616f = aVar2;
        this.f76617g = b2Var;
        this.f76618h = dVar;
        this.f76619i = aVar3;
        this.f76620j = function1;
        this.f76621k = str2;
        this.f76622l = z;
        Restaurant restaurant = aVar6.a().a().getRestaurant();
        this.f76623m = restaurant;
        this.n = new RestaurantEntity(restaurant, null, aVar6.a().a().getCta(), null, null, null, false, null, null, 506, null);
        this.o = new in.swiggy.android.menucommons.generator.b();
        String str8 = restaurant.adTrackingID;
        this.p = (str8 == null || StringsKt.T(str8) || !restaurant.isPromoted) ? false : true;
        this.q = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 10));
        this.r = new LinkedHashMap();
        this.s = new LinkedHashMap();
        this.t = new LinkedHashSet();
        this.u = new LinkedHashSet();
        List menuItems = aVar6.a().a().getMenuItems();
        String widgetId = aVar6.getWidgetId();
        String str9 = "";
        if (StringsKt.T(widgetId) && (widgetId = restaurant.mId) == null) {
            widgetId = "";
        }
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
        if (aggregatedDiscountInfoV3X != null) {
            StringBuilder sb = new StringBuilder();
            String header = aggregatedDiscountInfoV3X.getHeader();
            sb.append(header == null ? "" : header);
            if (sb.length() > 0 && (subHeader = aggregatedDiscountInfoV3X.getSubHeader()) != null && subHeader.length() != 0) {
                sb.append(SafeJsonPrimitive.NULL_CHAR);
            }
            String subHeader2 = aggregatedDiscountInfoV3X.getSubHeader();
            sb.append(subHeader2 == null ? "" : subHeader2);
            String string = sb.toString();
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
            strO = o(lowerCase);
        } else {
            strO = null;
        }
        strO = (strO == null || StringsKt.T(strO)) ? null : strO;
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        if (swiggyOneInfo != null) {
            Integer badgeType = swiggyOneInfo.getBadgeType();
            int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType != null && badgeType.intValue() == badgeType2) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (swiggyOneInfo == null || (exclusiveOfferMessage = swiggyOneInfo.getExclusiveOfferMessage()) == null) {
            strM = null;
        } else {
            String exclusiveOfferMessage = StringsKt.T(exclusiveOfferMessage) ? null : exclusiveOfferMessage;
            if (exclusiveOfferMessage != null) {
                strM = com.google.android.play.core.appupdate.b.K(exclusiveOfferMessage);
            } else {
                strM = null;
            }
        }
        strM = strM == null ? "" : strM;
        if (swiggyOneInfo == null || (freeDelMessage = swiggyOneInfo.getFreeDelMessage()) == null) {
            strK = null;
        } else {
            String freeDelMessage = StringsKt.T(freeDelMessage) ? null : freeDelMessage;
            if (freeDelMessage != null) {
                strK = com.google.android.play.core.appupdate.b.K(freeDelMessage);
            } else {
                strK = null;
            }
        }
        strK = strK == null ? "" : strK;
        if (strM.length() > 0 && strK.length() > 0) {
            strM = w.m(strM, " + ", strK);
        } else if (strM.length() <= 0) {
            strM = strK.length() > 0 ? strK : null;
        }
        if (restaurant.q()) {
            String logo = (swiggyOneInfo == null || (logoCtx2 = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx2.getLogo();
            if ((logo == null || StringsKt.T(logo)) && (strM == null || StringsKt.T(strM))) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || (strH = h0.H(restaurant)) == null) {
            strO2 = null;
        } else {
            String strH = StringsKt.T(strH) ? null : strH;
            if (strH != null) {
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                String lowerCase2 = strH.toLowerCase(locale2);
                lowerCase2.getClass();
                strO2 = o(lowerCase2);
            } else {
                strO2 = null;
            }
        }
        TextMessage textMessageJ = restaurant.j();
        String str10 = (textMessageJ == null || (text = textMessageJ.getText()) == null || StringsKt.T(text)) ? null : text;
        String str11 = restaurant.mAvgRatingString;
        str11 = (str11 == null || StringsKt.T(str11) || str11.equals("--")) ? null : str11;
        String str12 = restaurant.mTotalRatingsString;
        str12 = (str12 == null || StringsKt.T(str12)) ? null : str12;
        String strP = str11 == null ? null : str12 != null ? l.p(str11, " (", str12, ")") : str11;
        String str13 = restaurant.mName;
        String str14 = str13 == null ? "" : str13;
        boolean z4 = restaurant.isPromoted;
        String strO3 = restaurant.o();
        String str15 = (strO3 == null || StringsKt.T(strO3) || !restaurant.q()) ? null : strO3;
        String str16 = str10 == null ? strO : null;
        String str17 = str10 == null ? strO2 : null;
        boolean z5 = str10 == null && z3;
        String str18 = str10 == null ? strM : null;
        if (swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null || (text = logoCtx.getText()) == null) {
            strK2 = null;
        } else {
            String text2 = StringsKt.T(text2) ? null : text2;
            if (text2 != null) {
                strK2 = x0.k(text2);
            } else {
                strK2 = null;
            }
        }
        HeaderAction headerAction = aVar6.a().a().getHeaderAction();
        i iVar = new i(str14, z4, strP, str15, str16, str17, z5, z2, str18, strK2, (headerAction == null || (titleInfo = headerAction.getTitleInfo()) == null || (title = titleInfo.getTitle()) == null || StringsKt.T(title)) ? null : title, str10);
        List list3 = menuItems;
        ArrayList arrayList = new ArrayList(b0.q(list3, 10));
        Iterator it = list3.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            MenuItem menuItem = ((ListingMenuItem) next).getMenuItem();
            boolean z6 = (restaurant.q() && menuItem.mIsInStock) ? false : true;
            RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
            boolean zC0 = h0.c0(menuItem, restaurant);
            RibbonData ribbonData = menuItem.ribbonData;
            String str19 = ribbonData != null ? ribbonData.mText : null;
            boolean z7 = Intrinsics.e(menuItem.isBestSeller, Boolean.TRUE) || (str19 == null ? str9 : str19).equalsIgnoreCase("Bestseller");
            String text3 = (!aVar6.a().a().getSupportsMetaInfo() || (list2 = menuItem.newSpecialCategoryTags) == null || (menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) CollectionsKt.firstOrNull(list2)) == null || (text3 = menuSpecialItemCategoryTags.getText()) == null || StringsKt.T(text3)) ? null : text3;
            List<DishImageBadge> list4 = menuItem.imageBadges;
            String str20 = (list4 == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list4)) == null || (imageId = dishImageBadge.getImageId()) == null || StringsKt.T(imageId)) ? null : imageId;
            boolean supportsMetaInfo = aVar6.a().a().getSupportsMetaInfo();
            if (supportsMetaInfo) {
                Iterable iterable = menuItem.newSpecialCategoryTags;
                List listW0 = CollectionsKt.w0(iterable == null ? EmptyList.f87280a : iterable, 2);
                str3 = str9;
                ArrayList arrayList2 = new ArrayList(b0.q(listW0, 10));
                Iterator it2 = listW0.iterator();
                while (it2.hasNext()) {
                    MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = (MenuSpecialItemCategoryTags) it2.next();
                    String text4 = menuSpecialItemCategoryTags2.getText();
                    Iterator it3 = it2;
                    String str21 = text4 == null ? str3 : text4;
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2.getTextColor(), "color_highlight");
                    int i4 = i3;
                    LabelFont font = menuSpecialItemCategoryTags2.getFont();
                    RestaurantItemNudge restaurantItemNudge = restaurantItemNudgeM;
                    if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                    }
                    arrayList2.add(new t(textColorC, textStyleV2L0, str21));
                    it2 = it3;
                    i3 = i4;
                    restaurantItemNudgeM = restaurantItemNudge;
                }
                list = arrayList2;
            } else {
                str3 = str9;
                list = EmptyList.f87280a;
            }
            int i5 = i3;
            RestaurantItemNudge restaurantItemNudge2 = restaurantItemNudgeM;
            if (supportsMetaInfo) {
                Collection collection = menuItem.newSpecialCategoryTags;
                collection = collection == null ? EmptyList.f87280a : collection;
                collection = collection.isEmpty() ? null : collection;
                if (collection == null) {
                    dVar2 = null;
                } else {
                    Collection<MenuSpecialItemCategoryTags> collection2 = collection;
                    ArrayList arrayList3 = new ArrayList(b0.q(collection2, 10));
                    for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags3 : collection2) {
                        String text5 = menuSpecialItemCategoryTags3.getText();
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags3.getTextColor(), "color_highlight");
                        LabelFont font2 = menuSpecialItemCategoryTags3.getFont();
                        if (font2 == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(font2, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        arrayList3.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC2, textStyleV2L1, text5));
                    }
                    dVar2 = new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList3);
                }
            } else {
                dVar2 = null;
            }
            int i6 = menuItem.itemLevelDiscount;
            Integer numValueOf = i6 != 1 ? i6 != 3 ? null : Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1);
            if (str20 != null) {
                String str22 = str20;
                str4 = str22;
                oVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.o(str22, 0.3f, 1.0f, 8.0f, 8.0f);
            } else {
                str4 = str20;
                oVar = null;
            }
            String str23 = menuItem.mName;
            String str24 = str23 == null ? str3 : str23;
            String strF = menuItem.u() ? menuItem.f() : menuItem.h();
            String strH2 = menuItem.u() ? menuItem.h() : null;
            String strR = menuItem.r();
            if (strR == null) {
                gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
            } else {
                int iHashCode = strR.hashCode();
                if (iHashCode != -1986526805) {
                    if (iHashCode != 68581) {
                        if (iHashCode == 84856 && strR.equals(MenuItem.VEG)) {
                            gridDishFirstDietaryType = GridDishFirstDietaryType.VEG;
                        } else {
                            gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                        }
                    } else if (strR.equals(MenuItem.EGG)) {
                        gridDishFirstDietaryType = GridDishFirstDietaryType.EGG;
                    } else {
                        gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                    }
                } else if (strR.equals(MenuItem.NON_VEG)) {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.NON_VEG;
                } else {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                }
            }
            GridDishFirstDietaryType gridDishFirstDietaryType2 = gridDishFirstDietaryType;
            String str25 = menuItem.mImagePath;
            String str26 = (str25 == null || StringsKt.T(str25)) ? null : str25;
            int i7 = menuItem.itemLevelDiscount;
            if (i7 == 1) {
                sVar = new s(null, GridDishFirstMenuTagLocalAsset.B1G1, 1);
            } else if (i7 != 3) {
                if (z7) {
                    sVar = new s(null, GridDishFirstMenuTagLocalAsset.BESTSELLER, 1);
                } else {
                    sVar2 = null;
                }
                boolean z8 = !z6;
                if (z6) {
                    strM2 = menuItem.m();
                    if (strM2 == null) {
                        strM2 = StringsKt.T(strM2) ? null : strM2;
                        strM2 = strM2 == null ? "Unavailable" : strM2;
                    }
                    str5 = strM2;
                } else {
                    str5 = null;
                }
                c0 c0VarX = x(menuItem, i2);
                String str27 = menuItem.mName;
                aVar4 = new in.swiggy.android.widget.grid.dish.first.compose.kit.a(str24, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, strF, strH2, gridDishFirstDietaryType2, str26, (String) null, (String) null, (List) null, (GradientDrawable.Orientation) null, (TextColor) null, (TextColor) null, (TextColor) null, false, (String) null, (String) null, false, false, list, sVar2, oVar, (u) null, false, z6, z8, "ADD", str5, (p0) c0VarX, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (str27 == null ? str3 : str27).concat(" Dish"), false, (Map) null, 104070186, 13);
                if (zC0) {
                    c0 c0VarA = A(menuItem);
                    String strI = menuItem.mId;
                    strI = strI == null ? str3 : strI;
                    strI = StringsKt.T(strI) ? l.i(i2, "dish_") : strI;
                    String strJ = menuItem.j();
                    if (restaurantItemNudge2 != null) {
                        lockedMessage = restaurantItemNudge2.getLockedMessage();
                    } else {
                        lockedMessage = null;
                    }
                    if (lockedMessage == null) {
                        str6 = str3;
                    } else {
                        str6 = lockedMessage;
                    }
                    if (restaurantItemNudge2 != null) {
                        unlockedMessage = restaurantItemNudge2.getUnlockedMessage();
                    } else {
                        unlockedMessage = null;
                    }
                    if (unlockedMessage == null) {
                        str7 = str3;
                    } else {
                        str7 = unlockedMessage;
                    }
                    aVar5 = new k(strI, aVar4, new m0(strJ, str6, str7, ((Boolean) ((q0) c0VarA).getValue()).booleanValue(), c0VarA, null, this.f76622l, 261984), z7, str4, numValueOf, dVar2, text3);
                } else {
                    String str28 = menuItem.mId;
                    str28 = str28 == null ? str3 : str28;
                    aVar5 = new in.swiggy.android.widget.rdg.compose.kit.a(StringsKt.T(str28) ? l.i(i2, "dish_") : str28, aVar4);
                }
                arrayList.add(aVar5);
                aVar6 = aVar;
                it = it;
                restaurant = restaurant;
                str9 = str3;
                i2 = i5;
            } else {
                sVar = new s(null, GridDishFirstMenuTagLocalAsset.B2G1, 1);
            }
            sVar2 = sVar;
            boolean z9 = !z6;
            if (z6) {
                strM2 = menuItem.m();
                if (strM2 == null) {
                    if (StringsKt.T(strM2)) {
                    }
                    if (strM2 == null) {
                    }
                }
                str5 = strM2;
            } else {
                str5 = null;
            }
            c0 c0VarX2 = x(menuItem, i2);
            String str29 = menuItem.mName;
            aVar4 = new in.swiggy.android.widget.grid.dish.first.compose.kit.a(str24, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, strF, strH2, gridDishFirstDietaryType2, str26, (String) null, (String) null, (List) null, (GradientDrawable.Orientation) null, (TextColor) null, (TextColor) null, (TextColor) null, false, (String) null, (String) null, false, false, list, sVar2, oVar, (u) null, false, z6, z9, "ADD", str5, (p0) c0VarX2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (str29 == null ? str3 : str29).concat(" Dish"), false, (Map) null, 104070186, 13);
            if (zC0) {
                c0 c0VarA2 = A(menuItem);
                String strI2 = menuItem.mId;
                if (strI2 == null) {
                }
                if (StringsKt.T(strI2)) {
                }
                String strJ2 = menuItem.j();
                if (restaurantItemNudge2 != null) {
                    lockedMessage = restaurantItemNudge2.getLockedMessage();
                } else {
                    lockedMessage = null;
                }
                if (lockedMessage == null) {
                    str6 = str3;
                } else {
                    str6 = lockedMessage;
                }
                if (restaurantItemNudge2 != null) {
                    unlockedMessage = restaurantItemNudge2.getUnlockedMessage();
                } else {
                    unlockedMessage = null;
                }
                if (unlockedMessage == null) {
                    str7 = str3;
                } else {
                    str7 = unlockedMessage;
                }
                aVar5 = new k(strI2, aVar4, new m0(strJ2, str6, str7, ((Boolean) ((q0) c0VarA2).getValue()).booleanValue(), c0VarA2, null, this.f76622l, 261984), z7, str4, numValueOf, dVar2, text3);
            } else {
                String str210 = menuItem.mId;
                if (str210 == null) {
                }
                aVar5 = new in.swiggy.android.widget.rdg.compose.kit.a(StringsKt.T(str210) ? l.i(i2, "dish_") : str210, aVar4);
            }
            arrayList.add(aVar5);
            aVar6 = aVar;
            it = it;
            restaurant = restaurant;
            str9 = str3;
            i2 = i5;
        }
        this.v = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new j(widgetId, iVar, arrayList, aVar.a().a().getSupportsMetaInfo())));
    }

    public static String g(String str, String str2, String str3) {
        if (str3 == null || StringsKt.T(str3)) {
            return str;
        }
        try {
            String string = StringsKt.u0(str).toString();
            if (!Intrinsics.e(string, "{}") && string.length() != 0) {
                if (!x.p(string, "}", false)) {
                    return str;
                }
                return StringsKt.Z(string, "}") + ",\"" + str2 + "\":\"" + str3 + "\"}";
            }
            return "{\"" + str2 + "\":\"" + str3 + "\"}";
        } catch (Exception unused) {
            return str;
        }
    }

    public static String h(Integer num, String str) {
        try {
            String string = StringsKt.u0(str).toString();
            if (!Intrinsics.e(string, "{}") && string.length() != 0) {
                if (x.p(string, "}", false)) {
                    return StringsKt.Z(string, "}") + ",\"horizontalTiles\":" + num + "}";
                }
                return str;
            }
            return "{\"horizontalTiles\":" + num + "}";
        } catch (Exception unused) {
        }
    }

    public static String o(String str) {
        String strValueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            strValueOf = CharsKt.d(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        sb.append(str.substring(1));
        return sb.toString();
    }

    public final c0 A(MenuItem menuItem) {
        String str = menuItem.mId;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = this.s;
        Object objA = linkedHashMap.get(str);
        if (objA == null) {
            Object obj = this.f76618h.get();
            obj.getClass();
            IFeatureFlags iFeatureFlags = this.b;
            objA = kotlinx.coroutines.flow.i.a(Boolean.valueOf(h0.u(this.f76623m, (ICartService) obj, iFeatureFlags)));
            linkedHashMap.put(str, objA);
        }
        return (c0) objA;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.v;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String str;
        MenuItem menuItemM;
        boolean z;
        String str2;
        int i2;
        MenuItem menuItem;
        bVar.getClass();
        if (bVar.equals(g.f76643a)) {
            w();
            return;
        }
        boolean z2 = bVar instanceof in.swiggy.android.widget.rdg.compose.kit.e;
        in.swiggy.android.analytics.interfaces.a aVar = this.f76616f;
        Restaurant restaurant = this.f76623m;
        if (z2) {
            ListingMenuItem listingMenuItemS = s(((in.swiggy.android.widget.rdg.compose.kit.e) bVar).f76641a);
            if (listingMenuItemS == null || (menuItem = listingMenuItemS.getMenuItem()) == null) {
                return;
            }
            aVar.d(this.f76616f.i("affordable-meals", "click_mux_widget_item", w.m(restaurant.mId, "~", menuItem.mId), this.f76614d, restaurant.mId, (Map) this.q.getF87262a()));
            w();
            return;
        }
        boolean z3 = bVar instanceof in.swiggy.android.widget.rdg.compose.kit.d;
        Function1 function1 = this.f76620j;
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar2 = this.f76612a;
        if (z3) {
            String str3 = ((in.swiggy.android.widget.rdg.compose.kit.d) bVar).f76640a;
            ListingMenuItem listingMenuItemS2 = s(str3);
            if (listingMenuItemS2 == null) {
                return;
            }
            MenuItem menuItem2 = listingMenuItemS2.getMenuItem();
            Iterator it = aVar2.a().a().getMenuItems().iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else {
                    if (Intrinsics.e(((ListingMenuItem) it.next()).getMenuItem().mId, str3)) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
            }
            String strT = t();
            if (i2 >= 0) {
                strT = g(strT, "horizontalPosition", String.valueOf(i2 + 1));
            }
            if (this.p) {
                strT = g(strT, "adTrackingId", restaurant.adTrackingID);
            }
            String strM = w.m(restaurant.mId, "~", menuItem2.mId);
            String str4 = this.f76614d;
            AnalyticsData analyticsData = new AnalyticsData("affordable-meals", strM, strT, null, "click-item", StringsKt.toIntOrNull(str4), null, null, 200, null);
            String str5 = menuItem2.mId;
            String str6 = str5 == null ? "" : str5;
            String widgetId = aVar2.getWidgetId();
            Integer intOrNull = StringsKt.toIntOrNull(str4);
            function1.invoke(new n0(menuItem2, restaurant, analyticsData, (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, new in.swiggy.android.widget.dish.compose.kit.u(str6, widgetId, (String) null, intOrNull != null ? intOrNull.intValue() : 0, 0, false, menuItem2.mName, 112), 24));
            return;
        }
        boolean z4 = bVar instanceof in.swiggy.android.widget.rdg.compose.kit.b;
        LinkedHashMap linkedHashMap = this.r;
        LinkedHashSet linkedHashSet = this.t;
        IFeatureFlags iFeatureFlags = this.b;
        d dVar = this.f76618h;
        if (z4) {
            String str7 = ((in.swiggy.android.widget.rdg.compose.kit.b) bVar).f76638a;
            ListingMenuItem listingMenuItemS3 = s(str7);
            if (listingMenuItemS3 == null) {
                return;
            }
            MenuItem menuItem3 = listingMenuItemS3.getMenuItem();
            if (restaurant.q() && menuItem3.mIsInStock) {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) dVar.get()).getCart();
                ArrayList arrayListB = cart.B();
                if (!arrayListB.isEmpty()) {
                    Iterator it2 = arrayListB.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        MenuItemInCart menuItemInCart = (MenuItemInCart) it2.next();
                        if (menuItemInCart != null && (menuItemM = menuItemInCart.m()) != null && menuItemM.B()) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                if (cart.isEmpty() || !z || menuItem3.B()) {
                    if (p(menuItem3) == 0) {
                        String str8 = restaurant.adTrackingID;
                        str2 = (!com.airbnb.lottie.compose.a.C(iFeatureFlags, "fmp_rdg_collection_ads", false) || str8 == null || StringsKt.T(str8)) ? "click-item-add" : "click-item-add-ad";
                    } else {
                        str2 = "click-item-increment";
                    }
                    z(menuItem3, str7, str2);
                    linkedHashSet.add(str7);
                }
                function1.invoke(new p(new r(new in.swiggy.android.tejas.commons.feature.dishfirst.a(listingMenuItemS3, aVar2.a().a().getCta(), restaurant.redirectionCta, this.f76613c, false, null, false, 8176), DishFirstCartMutation.ADD_OR_INCREMENT, MenuItem.NON_VEG, null, null, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(12), 112)));
                c0 c0Var = (c0) linkedHashMap.get(str7);
                if (c0Var != null) {
                    ((q0) c0Var).l(null, Integer.valueOf(p(menuItem3)));
                }
                int size = aVar2.a().a().getMenuItems().size();
                if (cart.U(restaurant.mId) || menuItem3.y() || size <= 1) {
                    return;
                }
                aVar.a(this.f76616f.f(2, "affordable-meals", "impression-item-added", w.m(restaurant.mId, "~", menuItem3.mId), h(Integer.valueOf(size), g(g(i(), "rest_id", restaurant.mId), "verticalTiles", APIConstants.AUTH_OUTSIDE_PAYU))));
                return;
            }
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.rdg.compose.kit.c) {
            String str9 = ((in.swiggy.android.widget.rdg.compose.kit.c) bVar).f76639a;
            ListingMenuItem listingMenuItemS4 = s(str9);
            if (listingMenuItemS4 == null) {
                return;
            }
            MenuItem menuItem4 = listingMenuItemS4.getMenuItem();
            z(menuItem4, str9, "click-item-decrement");
            linkedHashSet.add(str9);
            function1.invoke(new p(new r(new in.swiggy.android.tejas.commons.feature.dishfirst.a(listingMenuItemS4, aVar2.a().a().getCta(), restaurant.redirectionCta, this.f76613c, false, null, false, 8176), DishFirstCartMutation.DECREMENT, MenuItem.NON_VEG, null, null, null, 240)));
            c0 c0Var2 = (c0) linkedHashMap.get(str9);
            if (c0Var2 != null) {
                ((q0) c0Var2).l(null, Integer.valueOf(p(menuItem4)));
                return;
            }
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.rdg.compose.kit.f) {
            String str10 = ((in.swiggy.android.widget.rdg.compose.kit.f) bVar).f76642a;
            Iterator it3 = aVar2.a().a().getMenuItems().iterator();
            int i4 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i4 = -1;
                    break;
                } else if (Intrinsics.e(((ListingMenuItem) it3.next()).getMenuItem().mId, str10)) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 >= 0 && this.u.add(str10)) {
                MenuItem menuItem5 = ((ListingMenuItem) aVar2.a().a().getMenuItems().get(i4)).getMenuItem();
                String strV = v(menuItem5, i4);
                String str11 = restaurant.adTrackingID;
                if (!com.airbnb.lottie.compose.a.C(iFeatureFlags, "fmp_rdg_collection_ads", false) || str11 == null || StringsKt.T(str11)) {
                    str = "impression_mux_widget_item";
                } else {
                    String str12 = restaurant.adTrackingID;
                    if (str12 == null) {
                        str12 = "";
                    }
                    strV = g(strV, "adTrackingId", str12);
                    str = "impression_mux_widget_item-ad";
                }
                String str13 = strV;
                String str14 = str;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Object obj = dVar.get();
                obj.getClass();
                aVar.a(this.f76616f.s("affordable-meals", str14, w.m(restaurant.mId, "~", menuItem5.mId), i4 + 1, str13, h0.E(restaurant, linkedHashMap2, menuItem5, (ICartService) obj, iFeatureFlags)));
            }
        }
    }

    public final String i() {
        String context;
        AnalyticsData analyticsData = this.f76613c;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String str = this.f76621k;
        return str != null ? g(context, "collid", str) : context;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        y();
        Object obj = this.f76618h.get();
        obj.getClass();
        ICartService iCartService = (ICartService) obj;
        List menuItems = this.f76612a.a().a().getMenuItems();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : menuItems) {
            if (hashSet.add(((ListingMenuItem) obj2).getMenuItem().mId)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            io.reactivex.internal.disposables.a aVar = this.f76619i;
            if (!zHasNext) {
                aVar.b(iCartService.subscribeToCartItemChanged().l(new b(1, new in.swiggy.android.widget.menu.header.compose.a0(this, 4)), new in.swiggy.android.widget.dish.compose.factory.d(14, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(11))));
                return;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) it.next();
            String str = listingMenuItem.getMenuItem().mId;
            if (str == null) {
                str = "";
            }
            if (!StringsKt.T(str)) {
                aVar.b(iCartService.subscribeMenuItemChanged(str).l(new b(0, new a(this, listingMenuItem)), new in.swiggy.android.widget.dish.compose.factory.d(13, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(10))));
            }
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        boolean z = this.p;
        String str = z ? "impression-item-collection-item-ad" : "impression-item-collection-item";
        Restaurant restaurant = this.f76623m;
        String str2 = restaurant.mId;
        String strT = z ? restaurant.adTrackingID : t();
        Map map = (Map) this.q.getF87262a();
        in.swiggy.android.analytics.interfaces.a aVar = this.f76616f;
        aVar.a(aVar.i("affordable-meals", str, str2, this.f76614d, strT, map));
    }

    public final int p(MenuItem menuItem) {
        return ((ICartService) this.f76618h.get()).getCart().c0(menuItem);
    }

    public final ListingMenuItem s(String str) {
        Object next;
        Iterator it = this.f76612a.a().a().getMenuItems().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.e(((ListingMenuItem) next).getMenuItem().mId, str)) {
                return (ListingMenuItem) next;
            }
        }
        next = null;
        return (ListingMenuItem) next;
    }

    public final String t() {
        return h(Integer.valueOf(this.f76612a.a().a().getMenuItems().size()), g(g(i(), "rest_id", this.f76623m.mId), "verticalTiles", this.f76614d));
    }

    public final String v(MenuItem menuItem, int i2) {
        String strG = g(i(), "rest_id", this.f76623m.mId);
        String str = menuItem.mId;
        if (str == null) {
            str = "";
        }
        return g(g(g(g(g(g(strG, "item_id", str), "shown_price", String.valueOf(menuItem.e())), "actual_price", String.valueOf(menuItem.n())), "verticalTiles", this.f76614d), "horizontalPosition", String.valueOf(i2)), "horizontalTiles", String.valueOf(this.f76612a.a().a().getMenuItems().size()));
    }

    public final void w() {
        String type;
        boolean z = this.p;
        String str = z ? "click-item-collection-item-ad" : "click-item-collection-item";
        Restaurant restaurant = this.f76623m;
        String str2 = restaurant.mId;
        String strT = z ? restaurant.adTrackingID : t();
        Map map = (Map) this.q.getF87262a();
        in.swiggy.android.analytics.interfaces.a aVar = this.f76616f;
        aVar.d(aVar.i("affordable-meals", str, str2, this.f76614d, strT, map));
        Object obj = restaurant.requestContexts;
        if (obj == null) {
            obj = EmptyList.f87280a;
        }
        HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj));
        RestaurantEntity restaurantEntity = this.n;
        CTA cta = restaurantEntity.getCta();
        if (cta == null || (type = cta.getType()) == null) {
            type = "deeplink";
        }
        MenuScrollConfig menuScrollConfig = restaurantEntity.getData().menuScrollConfigItem;
        String strU = "";
        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
            String scrollIdentifier = restaurantEntity.getData().menuScrollConfigItem.getScrollIdentifier();
            if (scrollIdentifier == null) {
                scrollIdentifier = "";
            }
            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
        }
        String link = cta != null ? cta.getLink() : null;
        String str3 = restaurant.mId;
        str3.getClass();
        if (link != null && !StringsKt.T(link)) {
            strU = in.swiggy.android.instamart_widgets.di.a.U(link, str3, "layout_VALUE_MEALS_RESTAURANT_MENU", null);
        }
        this.f76617g.f69854a.a(new h1(type, strU, mapE, null, null, null, null, null, 248));
    }

    public final c0 x(MenuItem menuItem, int i2) {
        String strI = menuItem.mId;
        if (strI == null) {
            strI = "";
        }
        if (StringsKt.T(strI)) {
            strI = l.i(i2, "dish_");
        }
        LinkedHashMap linkedHashMap = this.r;
        Object objA = linkedHashMap.get(strI);
        if (objA == null) {
            objA = kotlinx.coroutines.flow.i.a(Integer.valueOf(p(menuItem)));
            linkedHashMap.put(strI, objA);
        }
        return (c0) objA;
    }

    public final void y() {
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar = this.f76612a;
        int i2 = 0;
        for (Object obj : aVar.a().a().getMenuItems()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) obj;
            ((q0) x(listingMenuItem.getMenuItem(), i2)).l(null, Integer.valueOf(p(listingMenuItem.getMenuItem())));
            i2 = i3;
        }
        Iterator it = aVar.a().a().getMenuItems().iterator();
        while (it.hasNext()) {
            c0 c0VarA = A(((ListingMenuItem) it.next()).getMenuItem());
            Object obj2 = this.f76618h.get();
            obj2.getClass();
            IFeatureFlags iFeatureFlags = this.b;
            q0 q0Var = (q0) c0VarA;
            q0Var.l(null, Boolean.valueOf(h0.u(this.f76623m, (ICartService) obj2, iFeatureFlags)));
        }
    }

    public final void z(MenuItem menuItem, String str, String str2) {
        Iterator it = this.f76612a.a().a().getMenuItems().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((ListingMenuItem) it.next()).getMenuItem().mId, str)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            i2 = 0;
        }
        String strV = v(menuItem, i2);
        Restaurant restaurant = this.f76623m;
        String str3 = restaurant.adTrackingID;
        IFeatureFlags iFeatureFlags = this.b;
        if (com.airbnb.lottie.compose.a.C(iFeatureFlags, "fmp_rdg_collection_ads", false) && str3 != null && !StringsKt.T(str3)) {
            String str4 = restaurant.adTrackingID;
            if (str4 == null) {
                str4 = "";
            }
            strV = g(strV, "adTrackingId", str4);
        }
        String str5 = strV;
        String strM = w.m(restaurant.mId, "~", menuItem.mId);
        Map linkedHashMap = this.f76615e;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String strK = menuItem.k();
        strK.getClass();
        Object obj = this.f76618h.get();
        obj.getClass();
        String strValueOf = String.valueOf(h0.u(restaurant, (ICartService) obj, iFeatureFlags));
        strValueOf.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("extra_offer_price", strK);
        linkedHashMap2.put("is_extra_offer_unlocked", strValueOf);
        this.f76616f.d(this.f76616f.i("affordable-meals", str2, strM, this.f76614d, str5, linkedHashMap2));
    }
}
