package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.content.SharedPreferences;
import android.text.Spanned;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishOrderedCount;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.MenuItemOfferCategory;
import in.swiggy.dls.componentkit.menuitem.g0;
import in.swiggy.dls.componentkit.menuitem.z;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class i implements in.swiggy.android.mvvm.base.a, in.swiggy.swiggy.mxn_kit.interfaces.a {
    public final boolean A;
    public final boolean B;
    public MenuItemV2Entity C;
    public in.swiggy.android.repositories.cart.interfaces.cart.a D;
    public LambdaSubscriber E;
    public in.swiggy.dls.componentkit.menuitem.j F;
    public final ObservableField G;
    public final boolean H;
    public final boolean I;
    public final String J;
    public final Lazy K;
    public final boolean L;
    public in.swiggy.android.menucommons.viewmodel.b M;
    public final Lazy N;
    public final Lazy O;
    public final Lazy P;
    public final in.swiggy.dls.componentkit.menuitem.usecase.a Q;
    public final in.swiggy.android.apputils.usecase.d R;
    public in.swiggy.dls.componentkit.menuitem.j S;
    public final com.google.android.gms.measurement.internal.v T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f78061a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f78062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f78065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f78066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f78067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f78068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f78069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f78070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RequestContextMetadata f78071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f78072m;
    public final in.swiggy.android.widget.grid.rxcards.dependencies.a n;
    public final boolean o;
    public final AnalyticsData p;
    public final in.swiggy.android.analytics.interfaces.a q;
    public final in.swiggy.android.mvvm.services.k r;
    public final in.swiggy.android.commons.utils.contextservice.c s;
    public final ICartService t;
    public final in.swiggy.android.commonsui.utils.dls.j u;
    public final in.swiggy.android.commonsui.utils.dls.i v;
    public final in.swiggy.android.repositories.interfaces.b w;
    public final SharedPreferences x;
    public final in.swiggy.android.repositories.interfaces.a y;
    public final IFeatureFlags z;

    /* JADX WARN: Code duplicated, block: B:20:0x00c0  */
    public i(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.listingkit.handlers.a aVar3, in.swiggy.android.dishkit.interfaces.a aVar4, in.swiggy.android.listingkit.interfaces.k kVar, int i2, HashMap map, RequestContextMetadata requestContextMetadata, String str, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, boolean z, boolean z2, AnalyticsData analyticsData2) {
        boolean z3;
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.f78061a = listingMenuItem;
        this.b = restaurant;
        this.f78062c = analyticsData;
        this.f78063d = bVar;
        this.f78064e = aVar;
        this.f78065f = aVar2;
        this.f78066g = aVar3;
        this.f78067h = aVar4;
        this.f78068i = kVar;
        this.f78069j = i2;
        this.f78070k = map;
        this.f78071l = requestContextMetadata;
        this.f78072m = str;
        this.n = aVar5;
        this.o = z;
        this.p = analyticsData2;
        this.q = aVar5.f72930e;
        this.r = aVar5.f72927a;
        this.s = aVar5.b;
        ICartServiceProvider iCartServiceProvider = aVar5.f72937l;
        String str2 = restaurant.mId;
        str2.getClass();
        this.t = iCartServiceProvider.getCartService(new CartServiceProviderContext(str2, null, 2, null));
        this.u = aVar5.f72928c;
        this.v = aVar5.f72929d;
        this.w = aVar5.f72934i;
        this.x = aVar5.f72935j;
        this.y = aVar5.K;
        IFeatureFlags iFeatureFlags = aVar5.f72938m;
        this.z = iFeatureFlags;
        boolean z4 = true;
        int i3 = 0;
        this.A = com.google.android.play.core.appupdate.b.v0(restaurant.adTrackingID) && z2;
        String str3 = restaurant.adTrackingID;
        this.B = (!com.airbnb.lottie.compose.a.C(iFeatureFlags, "fmp_rdg_collection_ads", false) || str3 == null || StringsKt.T(str3)) ? false : true;
        this.G = new ObservableField(0);
        if (listingMenuItem.getMenuItem().y()) {
            String strM = listingMenuItem.getMenuItem().m();
            strM.getClass();
            if (StringsKt.T(strM)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        this.H = z3;
        boolean zQ = restaurant.q();
        this.I = zQ;
        String strM2 = listingMenuItem.getMenuItem().mIsInStock ? null : listingMenuItem.getMenuItem().m();
        this.J = strM2;
        this.K = LazyKt.lazy(new f(this, i3));
        if (!zQ || (strM2 != null && strM2.length() != 0)) {
            z4 = false;
        }
        this.L = z4;
        this.N = LazyKt.lazy(new f(this, 4));
        this.O = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(18));
        this.P = LazyKt.lazy(new f(this, 5));
        this.Q = aVar5.I;
        this.R = aVar5.p;
        this.T = new com.google.android.gms.measurement.internal.v(28);
    }

    public final void a() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        ListingMenuItem listingMenuItem = this.f78061a;
        int iC0 = aVar.c0(listingMenuItem.getMenuItem());
        ObservableField observableField = this.G;
        Integer num = (Integer) observableField.b;
        int iIntValue = num != null ? num.intValue() : 0;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.s;
        in.swiggy.android.mvvm.services.k kVar = this.r;
        if (iIntValue < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.getString(in.swiggy.android.widget.rxcards.g.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.d(in.swiggy.android.widget.rxcards.g.cart_item_added_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        } else if (iIntValue > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.getString(in.swiggy.android.widget.rxcards.g.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.d(in.swiggy.android.widget.rxcards.g.cart_item_removed_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = this.D;
        if (aVar2 != null) {
            observableField.f(Integer.valueOf(aVar2.c0(listingMenuItem.getMenuItem())));
        } else {
            Intrinsics.l("cart");
            throw null;
        }
    }

    public void b(Integer num, String str) {
        AnalyticsData analyticsData = this.f78062c;
        String screenName = analyticsData.getScreenName();
        String str2 = screenName == null ? "" : screenName;
        String value = analyticsData.getValue();
        String str3 = value == null ? "" : value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strD = d("direct");
        Map<String, String> extraData = analyticsData.getExtraData();
        in.swiggy.android.analytics.interfaces.a aVar = this.q;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str2, str, str3, iIntValue, strD, extraData);
        cVarS.getClass();
        if ((str.equals("click-item-image") || str.equals("click-item-image-ad") || str.equals("click-item-add") || str.equals("click-item-add-ad")) && this.o) {
            RequestContextMetadata contextMetadata = ((RestaurantEntity) this.P.getF87262a()).getContextMetadata();
            HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
            this.T.getClass();
            aVar.b(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, this.b));
        }
        aVar.d(cVarS);
    }

    public void c() {
        boolean z;
        h bVar;
        Spanned spannedP;
        String strH;
        z zVar;
        in.swiggy.dls.componentkit.menuitem.v vVar;
        f fVar;
        boolean z2;
        boolean z3;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        in.swiggy.dls.componentkit.menuitem.n nVar;
        String textColor;
        TextStyleV2 textStyleV2L1;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B1;
        String text;
        String str;
        String str2;
        String str3;
        boolean z4 = this.H;
        in.swiggy.android.mvvm.services.k kVar = this.r;
        String string = z4 ? kVar.getString(in.swiggy.android.commonsui.ui.n.customization_available) : "";
        boolean z5 = this.L;
        int i2 = 2;
        if (z5) {
            z = z5;
            bVar = new in.swiggy.dls.componentkit.menuitem.a(new f(this, 6), new f(this, i2), new HorizontalMenuItemViewModel$setDataModel$actionBtn$1(0, this, i.class, "launchCart", "launchCart()V", 0), string, (ThemeType) null, (AddItemButtonV2Variant) null, 112);
        } else {
            z = z5;
            bVar = new in.swiggy.dls.componentkit.menuitem.b(this.J);
        }
        h hVar = bVar;
        in.swiggy.android.repositories.saveablecontexts.h hVar2 = (in.swiggy.android.repositories.saveablecontexts.h) this.w;
        String strB = hVar2.b("item_dish_rating", "unfilled");
        boolean z6 = strB.equals("filled") || strB.equals("unfilled");
        boolean zEquals = hVar2.b("item_dish_rating", "unfilled").equals("filled");
        ListingMenuItem listingMenuItem = this.f78061a;
        if (listingMenuItem.getMenuItem().u()) {
            spannedP = listingMenuItem.getMenuItem().o();
            strH = listingMenuItem.getMenuItem().h();
        } else {
            spannedP = listingMenuItem.getMenuItem().p();
            strH = "";
        }
        String str4 = listingMenuItem.getMenuItem().mImagePath;
        String str5 = (str4 == null || str4.length() == 0) ? null : listingMenuItem.getMenuItem().mImagePath;
        String str6 = listingMenuItem.getMenuItem().mDescription;
        boolean z7 = str6 == null || str6.length() == 0;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        menuItem.getClass();
        this.b.getClass();
        ArrayList arrayList = new ArrayList();
        if (listingMenuItem.getMenuItem().dishPersonalisationMarker.getOrderedCount() != DishOrderedCount.ORDERED_COUNT_INVALID) {
            switch (in.swiggy.android.searchutils.b.f64235a[listingMenuItem.getMenuItem().dishPersonalisationMarker.getOrderedCount().ordinal()]) {
                case 1:
                    str3 = "1";
                    break;
                case 2:
                    str3 = APIConstants.AUTH_OUTSIDE_PAYU;
                    break;
                case 3:
                    str3 = LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT;
                    break;
                case 4:
                    str3 = APIConstants.TXN_S2S_FLOW_VALUE;
                    break;
                case 5:
                    str3 = "5";
                    break;
                case 6:
                    str3 = CLConstants.CREDTYPE_DEBIT_DLENGTH;
                    break;
                case 7:
                    str3 = "7";
                    break;
                case 8:
                    str3 = "8";
                    break;
                case 9:
                    str3 = "9";
                    break;
                case 10:
                    str3 = "frequently";
                    break;
                case 11:
                    str3 = "";
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            arrayList.add(new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e("search/ORDERED_".concat(str3), in.swiggy.android.commonsui.utils.dls.j.b(this.u, false, null, null, true, false, in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), in.swiggy.android.commonsui.utils.dls.i.c(this.v, 0, true, BucketKey$BucketKeyValue.PASSIVE, false, 25))));
        }
        if (arrayList.size() < 1) {
            if (menuItem.isNinetyNineStoreItem && (str2 = menuItem.ninetyNineStoreImage) != null && str2.length() != 0) {
                String str7 = menuItem.ninetyNineStoreImage;
                str7.getClass();
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(str7, in.swiggy.android.commonsui.utils.dls.j.b(this.u, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.v, 0, false, null, false, 31))));
            }
            RibbonData ribbonData = menuItem.ribbonData;
            if (ribbonData == null || (str = ribbonData.mText) == null) {
                str = "";
            }
            boolean z8 = menuItem.isBestSeller.booleanValue() || (com.google.android.play.core.appupdate.b.v0(str) && "Bestseller".equalsIgnoreCase(str));
            boolean z9 = menuItem.isBolt.booleanValue() && menuItem.boltImageId != null;
            if (z8) {
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.r(kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller)));
            }
            int i3 = menuItem.itemLevelDiscount;
            if (i3 == 1 || i3 == 3) {
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.r(i3 != 1 ? i3 != 3 ? kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1)));
            }
            if (z9 && arrayList.size() < 2) {
                int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_25dp);
                String str8 = menuItem.boltImageId;
                str8.getClass();
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(str8, in.swiggy.android.commonsui.utils.dls.j.b(this.u, false, Integer.valueOf(iN), Integer.valueOf(iN2), true, false, 497), in.swiggy.android.commonsui.utils.dls.i.c(this.v, 0, true, BucketKey$BucketKeyValue.PASSIVE, false, 25))));
            }
        }
        in.swiggy.android.menucommons.viewmodel.b bVar2 = this.M;
        if (bVar2 == null) {
            Intrinsics.l("dishRatingViewModel");
            throw null;
        }
        if (!bVar2.f56161d) {
            zVar = null;
        } else {
            if (bVar2 == null) {
                Intrinsics.l("dishRatingViewModel");
                throw null;
            }
            float f2 = bVar2.b;
            if (bVar2 == null) {
                Intrinsics.l("dishRatingViewModel");
                throw null;
            }
            zVar = new z(f2, bVar2.f56162e, z6, zEquals, null, null, 0, null, null, null, 0, 4080);
        }
        String string2 = this.x.getString("item_details_message", "More Details");
        in.swiggy.dls.componentkit.menuitem.o oVar = !z7 ? new in.swiggy.dls.componentkit.menuitem.o(string2 != null ? string2 : "More Details") : null;
        Integer numValueOf = Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_128dp));
        String str9 = listingMenuItem.getMenuItem().mName;
        str9.getClass();
        DietaryClassification dietaryClassification = Intrinsics.e(listingMenuItem.getMenuItem().r(), MenuItem.VEG) ? DietaryClassification.VEG : DietaryClassification.NON_VEG;
        List<ItemLevelOfferTags> list = listingMenuItem.getMenuItem().itemLevelOfferTag;
        list.getClass();
        List<ItemLevelOfferTags> list2 = list;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (ItemLevelOfferTags itemLevelOfferTags : list2) {
            String id = itemLevelOfferTags.getId();
            in.swiggy.dls.componentkit.menuitem.o oVar2 = oVar;
            String title = itemLevelOfferTags.getTitle();
            boolean z10 = z;
            String subTitle = itemLevelOfferTags.getSubTitle();
            ListingMenuItem listingMenuItem2 = listingMenuItem;
            String textColor2 = itemLevelOfferTags.getTextColor();
            Spanned spanned = spannedP;
            String backgroundColor = itemLevelOfferTags.getBackgroundColor();
            String str10 = str5;
            String icon = itemLevelOfferTags.getIcon();
            String str11 = str9;
            Float aspectRatio = itemLevelOfferTags.getAspectRatio();
            Integer position = itemLevelOfferTags.getPosition();
            in.swiggy.dls.componentkit.menuitem.p pVar = new in.swiggy.dls.componentkit.menuitem.p();
            pVar.f81106a = id;
            pVar.b = title;
            pVar.f81107c = subTitle;
            pVar.f81108d = textColor2;
            pVar.f81109e = backgroundColor;
            pVar.f81110f = icon;
            pVar.f81111g = aspectRatio;
            pVar.f81112h = position;
            arrayList2.add(pVar);
            str9 = str11;
            spannedP = spanned;
            oVar = oVar2;
            z = z10;
            listingMenuItem = listingMenuItem2;
            str5 = str10;
        }
        in.swiggy.dls.componentkit.menuitem.o oVar3 = oVar;
        boolean z11 = z;
        ListingMenuItem listingMenuItem3 = listingMenuItem;
        Spanned spanned2 = spannedP;
        String str12 = str5;
        String str13 = str9;
        MenuItemOfferCategory menuItemOfferCategoryF = in.swiggy.android.accounts.utils.b.F(listingMenuItem3.getMenuItem().offerCategory);
        String str14 = listingMenuItem3.getMenuItem().offerHeader;
        String str15 = listingMenuItem3.getMenuItem().offerSubHeader;
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(listingMenuItem3.getMenuItem(), kVar, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        PriceComparisonComms priceComparisonComms = listingMenuItem3.getMenuItem().priceComparisonComms;
        String str16 = "text_color_high_emphasis";
        if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
            vVar = null;
        } else {
            ArrayList<PriceComparisonCommsItem> data = priceComparisonComms.getData();
            ArrayList arrayList3 = new ArrayList(b0.q(data, 10));
            for (PriceComparisonCommsItem priceComparisonCommsItem : data) {
                String assetType = priceComparisonCommsItem.getAssetType();
                if (assetType == null) {
                    assetType = "";
                }
                boolean zK = StringsKt.K(assetType, "LOTTIE", true);
                PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                String assetId = priceComparisonCommsItem.getAssetId();
                String str17 = assetId == null ? "" : assetId;
                PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                String str18 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                if (headerStyling == null || (textColor = headerStyling.getTextColor()) == null) {
                    textColor = "";
                }
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                    textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                }
                arrayList3.add(new in.swiggy.dls.componentkit.menuitem.u(str17, zK, str18, textSize, textColorC, textStyleV2L1, headerStyling != null ? headerStyling.getMaxLines() : 1, false));
            }
            vVar = new in.swiggy.dls.componentkit.menuitem.v(arrayList3, priceComparisonComms.getIsAnimationEnabled() && arrayList3.size() >= 2);
        }
        IFeatureFlags iFeatureFlags = this.z;
        in.swiggy.dls.componentkit.menuitem.q qVar = new in.swiggy.dls.componentkit.menuitem.q(str13, spanned2, dietaryClassification, null, arrayList2, null, null, null, eVarA, null, menuItemOfferCategoryF, str14, str15, vVar, f0.a(iFeatureFlags).f30322a, 3560);
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.u, false, numValueOf, numValueOf, true, false, 497);
        String str19 = (String) this.K.getF87262a();
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        in.swiggy.android.dls.imageloading.d dVar2 = new in.swiggy.android.dls.imageloading.d(aVarB, in.swiggy.android.commonsui.utils.dls.i.d(this.v, 0, str19, true, bucketKey$BucketKeyValue, 41));
        boolean z12 = !z11;
        in.swiggy.android.dls.imageloading.d dVar3 = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.u, z12, null, null, false, false, 510), in.swiggy.android.commonsui.utils.dls.i.c(this.v, 0, false, bucketKey$BucketKeyValue, false, 27));
        Integer num = (Integer) this.G.b;
        f fVar2 = new f(this, 1);
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a(kVar.d(in.swiggy.android.widget.rxcards.g.horizontal_item_content_description, listingMenuItem3.getMenuItem().mName, spanned2), "");
        f fVar3 = new f(this, 3);
        String ratingText = listingMenuItem3.getMenuItem().dishPersonalisationMarker.getRatingText();
        MenuItem menuItem2 = listingMenuItem3.getMenuItem();
        menuItem2.getClass();
        int i4 = menuItem2.itemLevelDiscount;
        boolean z13 = i4 == 1 || i4 == 3;
        boolean zEquals2 = com.airbnb.lottie.compose.a.h(iFeatureFlags, "and_bxgy_offer_enabled_v2", false).equals(Boolean.TRUE);
        if (listingMenuItem3.getMenuItem().newSpecialCategoryTags.isEmpty()) {
            fVar = fVar3;
            z2 = z13;
            z3 = zEquals2;
            dVar = null;
        } else {
            List<MenuSpecialItemCategoryTags> list3 = listingMenuItem3.getMenuItem().newSpecialCategoryTags;
            list3.getClass();
            List<MenuSpecialItemCategoryTags> list4 = list3;
            ArrayList arrayList4 = new ArrayList(b0.q(list4, 10));
            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list4) {
                f fVar4 = fVar3;
                boolean z14 = z13;
                String text2 = menuSpecialItemCategoryTags.getText();
                boolean z15 = zEquals2;
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), str16);
                LabelFont font = menuSpecialItemCategoryTags.getFont();
                String str20 = str16;
                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                arrayList4.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC2, textStyleV2L0, text2));
                z13 = z14;
                zEquals2 = z15;
                fVar3 = fVar4;
                str16 = str20;
            }
            fVar = fVar3;
            z2 = z13;
            z3 = zEquals2;
            dVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList4);
        }
        List<DishImageBadge> list5 = listingMenuItem3.getMenuItem().imageBadges;
        list5.getClass();
        if (list5.isEmpty() || ((DishImageBadge) CollectionsKt.U(list5)).getImageId().length() == 0) {
            nVar = null;
        } else {
            DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.U(list5);
            Padding padding = dishImageBadge.getPadding();
            nVar = new in.swiggy.dls.componentkit.menuitem.n(dishImageBadge.getImageId(), dishImageBadge.getSize().getWidth(), dishImageBadge.getSize().getHeight(), padding != null ? new in.swiggy.dls.common_component_kit.model.l(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null);
        }
        in.swiggy.dls.componentkit.menuitem.j jVar = new in.swiggy.dls.componentkit.menuitem.j(qVar, str12, dVar2, strH, arrayList, num, zVar, oVar3, fVar2, hVar, aVar, fVar, Boolean.valueOf(z12), g0.f81058a, null, ratingText, dVar, nVar, listingMenuItem3.getParentHasTags(), dVar3, Boolean.valueOf(z2), Boolean.valueOf(z3), new g(this, 1), null, null, 117440512);
        this.S = jVar;
        this.F = jVar;
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.a
    public final String d(String str) {
        String str2;
        String context = this.f78062c.getContext();
        if (context == null) {
            context = "{}";
        }
        Restaurant restaurant = this.b;
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = this.f78061a.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), str), String.valueOf(this.f78069j)), "source_item_id", ""), "source_item_section", ""), "section", "cross sell");
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        Iterator it = aVar.B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4), "rig_title", ""), "smart_facet_enabled", String.valueOf(this.n.L.f64443d));
        HashMap map = this.f78070k;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = this.f78072m;
        if (str5 != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "widget_name", str5);
        }
        if (!this.B) {
            return strD3;
        }
        String str6 = restaurant.adTrackingID;
        str6.getClass();
        return in.swiggy.android.searchutils.c.d(strD3, "adTrackingId", str6);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        ICartService iCartService = this.t;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        this.D = cart;
        ListingMenuItem listingMenuItem = this.f78061a;
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, null, null, null, null, 96, null);
        String str = listingMenuItem.getMenuItem().mId;
        str.getClass();
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        Lazy lazy = this.P;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, menuScrollConfig, ((RestaurantEntity) lazy.getF87262a()).getCta(), (in.swiggy.android.menucommons.generator.b) this.O.getF87262a(), (RestaurantEntity) lazy.getF87262a(), this.f78070k));
        this.C = menuItemV2Entity;
        this.M = new in.swiggy.android.menucommons.viewmodel.b(listingMenuItem.getMenuItem(), this.r, this.z, this.w);
        a();
        c();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.E);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) iCartService.subscribeMenuItemChanged(listingMenuItem.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(18, new g(this, 0)), new in.swiggy.android.widget.rdg.compose.factory.b(19, new p0(18)));
        this.E = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78064e);
    }
}
