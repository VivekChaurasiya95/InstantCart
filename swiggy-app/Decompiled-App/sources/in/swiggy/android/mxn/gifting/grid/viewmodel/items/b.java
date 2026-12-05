package in.swiggy.android.mxn.gifting.grid.viewmodel.items;

import android.content.SharedPreferences;
import android.view.View;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.r;
import com.swiggy.presentation.food.v2.ThemeType;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.titleBar.delegate.f;
import in.swiggy.android.giftingCart.d;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.widget.instamart.item.kit.g;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ThemeConfig;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;
import in.swiggy.dls.giftstore_component_kit.product_item.view.ProductCardView;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.f0;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class b extends c implements in.swiggy.android.giftingCartKit.interfaces.a, in.swiggy.android.giftingCartKit.interfaces.b, g, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProductCardWidgetDataModel f59329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeType f59332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ProductCardViewType f59333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.gradient.b f59334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f59335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f59336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.exoplayerpool.c f59337l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f59338m;
    public in.swiggy.android.exoplayer.b n;
    public i o;
    public k p;
    public SharedPreferences q;
    public in.swiggy.dls.giftstore_component_kit.product_item.model.d r;
    public WeakReference s;
    public boolean t;
    public boolean u;
    public z v;
    public q0 w;
    public final f x;
    public int y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ProductCardWidgetDataModel productCardWidgetDataModel, int i2, int i3, String str, ThemeType themeType, ProductCardViewType productCardViewType, in.swiggy.android.tejas.commons.gradient.b bVar, com.google.android.exoplayer2.util.k kVar, Function1 function1, d dVar, in.swiggy.android.commonsui.exoplayerpool.c cVar) {
        super(productCardWidgetDataModel, i2, kVar);
        productCardWidgetDataModel.getClass();
        str.getClass();
        themeType.getClass();
        productCardViewType.getClass();
        this.f59329d = productCardWidgetDataModel;
        this.f59330e = i3;
        this.f59331f = str;
        this.f59332g = themeType;
        this.f59333h = productCardViewType;
        this.f59334i = bVar;
        this.f59335j = function1;
        this.f59336k = dVar;
        this.f59337l = cVar;
        this.x = new f(this, 11);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:109:0x022b  */
    /* JADX WARN: Code duplicated, block: B:114:0x023e  */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0278  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:192:0x054b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0552  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ff  */
    public final in.swiggy.dls.giftstore_component_kit.product_item.model.d F0() {
        boolean z;
        String imageId;
        ProductCardWidgetDataModel productCardWidgetDataModel;
        String name;
        String title;
        boolean z2;
        String string;
        RestaurantAvailability restaurantAvailability;
        boolean z3;
        in.swiggy.dls.giftstore_component_kit.product_item.model.d dVar;
        RestaurantSla restaurantSla;
        Object next;
        List list;
        f0 d0Var;
        EmptyList emptyList;
        Object next2;
        String text;
        String id;
        List<String> images;
        Boolean bool;
        Boolean bool2;
        String strI;
        String description;
        Integer numValueOf;
        Integer numValueOf2;
        Price price;
        String value;
        String unit;
        e eVar;
        Integer numValueOf3;
        VariantSla sla;
        String icon;
        VariantSla sla2;
        VariantSla sla3;
        Price price2;
        Price price3;
        Price price4;
        Offer offer;
        FlashSalePrice flashSalePrice;
        Number numberValueOf;
        List<MediaItem> mediaItems;
        Object next3;
        Icon icon2;
        String creativeId;
        in.swiggy.dls.giftstore_component_kit.product_item.model.d dVar2 = this.r;
        if (dVar2 != null) {
            return dVar2;
        }
        i iVar = this.o;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        j jVar = this.f59338m;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        k kVar = this.p;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iM0 = M0();
        String strI0 = I0();
        ProductCardWidgetDataModel productCardWidgetDataModel2 = this.f59329d;
        productCardWidgetDataModel2.getClass();
        ThemeType themeType = this.f59332g;
        themeType.getClass();
        ProductCardViewType productCardViewType = this.f59333h;
        productCardViewType.getClass();
        Function1 function1 = this.f59335j;
        function1.getClass();
        d dVar3 = this.f59336k;
        dVar3.getClass();
        strI0.getClass();
        com.google.android.exoplayer2.util.k kVar2 = this.b;
        kVar2.getClass();
        int i2 = in.swiggy.android.mxn.gifting.model.a.f59347a[productCardViewType.ordinal()];
        ViewTypeConfig viewTypeConfig = i2 != 1 ? i2 != 2 ? ViewTypeConfig.Small : ViewTypeConfig.Small : ViewTypeConfig.LARGE;
        ThemeConfig themeConfig = (!themeType.equals(ThemeType.THEME_TYPE_LIGHT.INSTANCE) && themeType.equals(ThemeType.THEME_TYPE_DARK.INSTANCE)) ? ThemeConfig.DARK : ThemeConfig.LIGHT;
        ThemeConfig themeConfig2 = themeConfig;
        boolean z4 = productCardWidgetDataModel2 instanceof ProductCardWidgetDataModel.MartItem;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.f59334i;
        String strI2 = "";
        if (z4) {
            ProductCardWidgetDataModel.MartItem martItem = (ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel2;
            InstamartProduct item = martItem.getProduct().getItem();
            Iterator<T> it = item.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!((Variation) next2).isListingVariant());
            Variation variation = (Variation) next2;
            if (variation == null) {
                variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
            }
            Variation variation2 = variation;
            String productId = item.getProductId();
            boolean inStock = item.getInStock();
            Badge badge = (Badge) CollectionsKt.firstOrNull(item.getBadges());
            z = z4;
            e eVar2 = new e((badge == null || (icon2 = badge.getIcon()) == null || (creativeId = icon2.getCreativeId()) == null) ? "" : creativeId, j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022), i.c(iVar, in.swiggy.dls.giftstore_component_kit.b.gf_ck_placeholder, false, null, false, 30));
            if (badge == null || (text = badge.getText()) == null) {
                text = "";
            }
            in.swiggy.dls.giftstore_component_kit.product_item.model.a aVar = new in.swiggy.dls.giftstore_component_kit.product_item.model.a(eVar2, text);
            in.swiggy.dls.giftstore_component_kit.product_item.model.e eVarA = in.swiggy.android.mxn.gifting.model.b.a(bVar);
            String displayName = item.getDisplayName();
            if (variation2 == null || (mediaItems = variation2.getMediaItems()) == null) {
                if (variation2 != null || (images = variation2.getImages()) == null) {
                    id = null;
                } else {
                    id = (String) CollectionsKt.firstOrNull(images);
                }
                if (id == null) {
                    id = "";
                }
            } else {
                Iterator<T> it2 = mediaItems.iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (((MediaItem) next3).getType() != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a);
                MediaItem mediaItem = (MediaItem) next3;
                if (mediaItem == null || (id = mediaItem.getId()) == null) {
                    if (variation2 != null) {
                        id = null;
                    } else {
                        id = null;
                    }
                    if (id == null) {
                        id = "";
                    }
                }
            }
            BusinessLine businessLine = BusinessLine.Instamart;
            e eVar3 = new e(id, j.a(jVar, businessLine, null, null, false, false, 1022), i.c(iVar, in.swiggy.dls.giftstore_component_kit.b.gf_ck_placeholder, false, null, false, 30));
            String brand = item.getBrand();
            VegClassifier vegClassifier = variation2 != null ? variation2.getVegClassifier() : null;
            int i3 = vegClassifier == null ? -1 : in.swiggy.android.mxn.gifting.model.a.b[vegClassifier.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    bool2 = null;
                } else {
                    bool = Boolean.FALSE;
                }
                if (variation2 != null) {
                    flashSalePrice = variation2.getPrice().getFlashSalePrice();
                    if (flashSalePrice == null) {
                        numberValueOf = Integer.valueOf((int) variation2.getPrice().getDiscounted());
                    } else {
                        numberValueOf = Double.valueOf(flashSalePrice.getNonFlashSalePrice());
                    }
                    strI = l.i(kotlin.math.c.a(numberValueOf.doubleValue()), "₹");
                } else {
                    strI = "";
                }
                if (variation2 != null || (price4 = variation2.getPrice()) == null || (offer = price4.getOffer()) == null || (description = offer.getDescription()) == null) {
                    description = "";
                }
                if (variation2 != null || (price3 = variation2.getPrice()) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) price3.getActual());
                }
                if (variation2 != null || (price2 = variation2.getPrice()) == null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf((int) price2.getDiscounted());
                }
                if (!Intrinsics.e(numValueOf, numValueOf2) && variation2 != null && (price = variation2.getPrice()) != null) {
                    strI2 = l.i((int) price.getActual(), "₹");
                }
                in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar2 = new in.swiggy.dls.giftstore_component_kit.product_item.model.b(description, strI, strI2);
                if (variation2 != null || (sla3 = variation2.getSla()) == null) {
                    value = null;
                } else {
                    value = sla3.getValue();
                }
                if (variation2 != null || (sla2 = variation2.getSla()) == null) {
                    unit = null;
                } else {
                    unit = sla2.getUnit();
                }
                String strM = w.m(value, " ", unit);
                if (variation2 != null || (sla = variation2.getSla()) == null || (icon = sla.getIcon()) == null) {
                    eVar = null;
                } else {
                    eVar = new e(icon, j.a(jVar, businessLine, null, null, false, false, 1022), i.c(iVar, 0, false, null, false, 31));
                }
                in.swiggy.dls.giftstore_component_kit.product_item.model.c cVar = new in.swiggy.dls.giftstore_component_kit.product_item.model.c(eVar, strM);
                in.swiggy.dls.componentkit.menuitem.rating.e eVarB = in.swiggy.android.mxn.gifting.utils.a.b(variation2, kVar, false);
                IMProductWithAnalytics product = martItem.getProduct();
                in.swiggy.android.dls.addbutton.w addButtonSize = viewTypeConfig.getAddButtonSize();
                int iC = dVar3.c(item.getProductId(), GiftingItemType.INSTAMART);
                if (!viewTypeConfig.isSmallView() || item.getVariations().size() <= 1) {
                    numValueOf3 = null;
                } else {
                    numValueOf3 = Integer.valueOf(item.getVariations().size());
                }
                dVar = new in.swiggy.dls.giftstore_component_kit.product_item.model.d(productId, inStock, aVar, iM0, eVarA, displayName, eVar3, brand, bool2, bVar2, cVar, eVarB, new in.swiggy.android.dls.addbutton.g(addButtonSize, new v(product, kVar2, function1, dVar3, strI0, 11), new g1(product, dVar3, kVar2, function1, 2), new p(19), null, iC, numValueOf3, ItemEmphasis.LOW, null, viewTypeConfig.getButtonVariant(), null, null, null, null, null, null, null, 260864), viewTypeConfig, themeConfig2, item.isAvailable(), EmptyList.f87280a, null, null);
                productCardWidgetDataModel = productCardWidgetDataModel2;
            } else {
                bool = Boolean.TRUE;
            }
            bool2 = bool;
            if (variation2 != null) {
                flashSalePrice = variation2.getPrice().getFlashSalePrice();
                if (flashSalePrice == null) {
                    numberValueOf = Integer.valueOf((int) variation2.getPrice().getDiscounted());
                } else {
                    numberValueOf = Double.valueOf(flashSalePrice.getNonFlashSalePrice());
                }
                strI = l.i(kotlin.math.c.a(numberValueOf.doubleValue()), "₹");
            } else {
                strI = "";
            }
            if (variation2 != null) {
                description = "";
            } else {
                description = "";
            }
            if (variation2 != null) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            if (variation2 != null) {
                numValueOf2 = null;
            } else {
                numValueOf2 = null;
            }
            if (!Intrinsics.e(numValueOf, numValueOf2)) {
                strI2 = l.i((int) price.getActual(), "₹");
            }
            in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar3 = new in.swiggy.dls.giftstore_component_kit.product_item.model.b(description, strI, strI2);
            if (variation2 != null) {
                value = null;
            } else {
                value = null;
            }
            if (variation2 != null) {
                unit = null;
            } else {
                unit = null;
            }
            String strM2 = w.m(value, " ", unit);
            if (variation2 != null) {
                eVar = null;
            } else {
                eVar = null;
            }
            in.swiggy.dls.giftstore_component_kit.product_item.model.c cVar2 = new in.swiggy.dls.giftstore_component_kit.product_item.model.c(eVar, strM2);
            in.swiggy.dls.componentkit.menuitem.rating.e eVarB2 = in.swiggy.android.mxn.gifting.utils.a.b(variation2, kVar, false);
            IMProductWithAnalytics product2 = martItem.getProduct();
            in.swiggy.android.dls.addbutton.w addButtonSize2 = viewTypeConfig.getAddButtonSize();
            int iC2 = dVar3.c(item.getProductId(), GiftingItemType.INSTAMART);
            if (viewTypeConfig.isSmallView()) {
                numValueOf3 = null;
            } else {
                numValueOf3 = null;
            }
            dVar = new in.swiggy.dls.giftstore_component_kit.product_item.model.d(productId, inStock, aVar, iM0, eVarA, displayName, eVar3, brand, bool2, bVar3, cVar2, eVarB2, new in.swiggy.android.dls.addbutton.g(addButtonSize2, new v(product2, kVar2, function1, dVar3, strI0, 11), new g1(product2, dVar3, kVar2, function1, 2), new p(19), null, iC2, numValueOf3, ItemEmphasis.LOW, null, viewTypeConfig.getButtonVariant(), null, null, null, null, null, null, null, 260864), viewTypeConfig, themeConfig2, item.isAvailable(), EmptyList.f87280a, null, null);
            productCardWidgetDataModel = productCardWidgetDataModel2;
        } else {
            z = z4;
            if (!(productCardWidgetDataModel2 instanceof ProductCardWidgetDataModel.FoodItem)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            ProductCardWidgetDataModel.FoodItem foodItem = (ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel2;
            MenuItem menuItem = foodItem.getDishItem().getData().getMenuItem();
            String str = menuItem.mId;
            str.getClass();
            boolean z5 = menuItem.mIsInStock;
            List<DishImageBadge> list2 = menuItem.imageBadges;
            list2.getClass();
            DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list2);
            if (dishImageBadge == null || (imageId = dishImageBadge.getImageId()) == null) {
                imageId = "";
            }
            BusinessLine businessLine2 = BusinessLine.Food;
            productCardWidgetDataModel = productCardWidgetDataModel2;
            e eVar4 = new e(imageId, j.a(jVar, businessLine2, null, null, false, false, 1022), i.c(iVar, 0, false, null, false, 31));
            if (dishImageBadge == null || (name = dishImageBadge.getName()) == null) {
                name = "";
            }
            in.swiggy.dls.giftstore_component_kit.product_item.model.a aVar2 = new in.swiggy.dls.giftstore_component_kit.product_item.model.a(eVar4, name);
            in.swiggy.dls.giftstore_component_kit.product_item.model.e eVarA2 = in.swiggy.android.mxn.gifting.model.b.a(bVar);
            String str2 = menuItem.mName;
            str2.getClass();
            String str3 = menuItem.mImagePath;
            if (str3 == null) {
                str3 = "";
            }
            e eVar5 = new e(str3, j.a(jVar, businessLine2, null, null, false, false, 1022), i.c(iVar, in.swiggy.dls.giftstore_component_kit.b.gf_ck_placeholder, false, null, false, 30));
            String str4 = foodItem.getDishItem().getData().getRestaurant().mName;
            if (str4 == null) {
                str4 = "";
            }
            boolean zE = Intrinsics.e(menuItem.r(), MenuItem.VEG);
            List<ItemLevelOfferTags> list3 = menuItem.itemLevelOfferTag;
            list3.getClass();
            ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list3);
            if (itemLevelOfferTags == null || (title = itemLevelOfferTags.getTitle()) == null) {
                title = "";
            }
            in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar4 = new in.swiggy.dls.giftstore_component_kit.product_item.model.b(title, l.i(kotlin.math.c.a(menuItem.e()), "₹"), l.i(kotlin.math.c.a(menuItem.n()), "₹"));
            Restaurant restaurant = foodItem.getDishItem().getData().getRestaurant();
            if (restaurant == null || (restaurantSla = restaurant.sla) == null || (string = restaurantSla.slaString) == null) {
                z2 = false;
            } else {
                z2 = false;
                if (StringsKt.K(string, "-", false)) {
                    string = StringsKt.u0(StringsKt.j0(string, "-", string)).toString();
                }
                if (string == null) {
                }
                in.swiggy.dls.giftstore_component_kit.product_item.model.c cVar3 = new in.swiggy.dls.giftstore_component_kit.product_item.model.c(null, string);
                in.swiggy.dls.componentkit.menuitem.rating.e eVarC = in.swiggy.android.mxn.gifting.utils.a.c(menuItem, kVar, d0.string_with_peranthisis, foodItem.getDishItem().getData().getRestaurant(), 24);
                ListingMenuItem data = foodItem.getDishItem().getData();
                in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(viewTypeConfig.getAddButtonSize(), new g1(dVar3, data, kVar2, foodItem.getCta(), 1), new in.swiggy.android.feature.collection.compose.b(25, kVar2, dVar3, data), new p(18), null, dVar3.c(foodItem.getProductId(), GiftingItemType.FOOD), null, ItemEmphasis.LOW, null, viewTypeConfig.getButtonVariant(), null, null, null, null, null, null, null, 260864);
                restaurantAvailability = foodItem.getDishItem().getData().getRestaurant().availability;
                if (restaurantAvailability != null) {
                    z3 = restaurantAvailability.isOpen;
                } else {
                    z3 = z2;
                }
                dVar = new in.swiggy.dls.giftstore_component_kit.product_item.model.d(str, z5, aVar2, iM0, eVarA2, str2, eVar5, str4, Boolean.valueOf(zE), bVar4, cVar3, eVarC, gVar, viewTypeConfig, themeConfig2, z3, EmptyList.f87280a, null, null);
            }
            string = "";
            in.swiggy.dls.giftstore_component_kit.product_item.model.c cVar4 = new in.swiggy.dls.giftstore_component_kit.product_item.model.c(null, string);
            in.swiggy.dls.componentkit.menuitem.rating.e eVarC2 = in.swiggy.android.mxn.gifting.utils.a.c(menuItem, kVar, d0.string_with_peranthisis, foodItem.getDishItem().getData().getRestaurant(), 24);
            ListingMenuItem data2 = foodItem.getDishItem().getData();
            in.swiggy.android.dls.addbutton.g gVar2 = new in.swiggy.android.dls.addbutton.g(viewTypeConfig.getAddButtonSize(), new g1(dVar3, data2, kVar2, foodItem.getCta(), 1), new in.swiggy.android.feature.collection.compose.b(25, kVar2, dVar3, data2), new p(18), null, dVar3.c(foodItem.getProductId(), GiftingItemType.FOOD), null, ItemEmphasis.LOW, null, viewTypeConfig.getButtonVariant(), null, null, null, null, null, null, null, 260864);
            restaurantAvailability = foodItem.getDishItem().getData().getRestaurant().availability;
            if (restaurantAvailability != null) {
                z3 = restaurantAvailability.isOpen;
            } else {
                z3 = z2;
            }
            dVar = new in.swiggy.dls.giftstore_component_kit.product_item.model.d(str, z5, aVar2, iM0, eVarA2, str2, eVar5, str4, Boolean.valueOf(zE), bVar4, cVar4, eVarC2, gVar2, viewTypeConfig, themeConfig2, z3, EmptyList.f87280a, null, null);
        }
        in.swiggy.dls.giftstore_component_kit.product_item.model.d dVar4 = dVar;
        ProductCardWidgetDataModel.MartItem martItem2 = z ? (ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel : null;
        if (martItem2 != null) {
            InstamartProduct item2 = martItem2.getProduct().getItem();
            Iterator<T> it3 = item2.getVariations().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!((Variation) next).isListingVariant());
            Variation variation3 = (Variation) next;
            if (variation3 == null) {
                variation3 = (Variation) CollectionsKt.firstOrNull(item2.getVariations());
            }
            if (variation3 == null) {
                emptyList = EmptyList.f87280a;
            } else {
                List<MediaItem> mediaItems2 = variation3.getMediaItems();
                ArrayList arrayList = new ArrayList();
                for (MediaItem mediaItem2 : mediaItems2) {
                    int type = mediaItem2.getType();
                    if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_VIDEO.INSTANCE.f26880a) {
                        String id2 = mediaItem2.getId();
                        d0Var = new e0(id2, new androidx.compose.foundation.contextmenu.i(25, id2, this), new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 5), mediaItem2.getThumbnailId(), this.x, null, new in.swiggy.android.instamartcommons.fragments.b(2, this, id2), 416);
                    } else {
                        d0Var = type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a ? new in.swiggy.dls.im.componentkit.items.d0(mediaItem2.getId(), null, null, 6) : null;
                    }
                    if (d0Var != null) {
                        arrayList.add(d0Var);
                    }
                }
                if (arrayList.isEmpty()) {
                    List<String> images2 = variation3.getImages();
                    arrayList = new ArrayList(b0.q(images2, 10));
                    Iterator<T> it4 = images2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(new in.swiggy.dls.im.componentkit.items.d0((String) it4.next(), null, null, 6));
                    }
                }
                list = arrayList;
            }
            GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$1 giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$1 = new GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$1(1, this, b.class, "onItemVisibilityHandleUpdated", "onItemVisibilityHandleUpdated(Lin/swiggy/dls/im/componentkit/items/ItemVisibilityHandle;)V", 0);
            GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$2 giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$2 = new GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$2(0, this, b.class, "refreshVisibilityOnReattach", "refreshVisibilityOnReattach()V", 0);
            String str5 = dVar4.f83366a;
            str5.getClass();
            in.swiggy.dls.giftstore_component_kit.product_item.model.a aVar3 = dVar4.f83367c;
            aVar3.getClass();
            in.swiggy.dls.giftstore_component_kit.product_item.model.e eVar6 = dVar4.f83369e;
            eVar6.getClass();
            String str6 = dVar4.f83370f;
            str6.getClass();
            e eVar7 = dVar4.f83371g;
            eVar7.getClass();
            String str7 = dVar4.f83372h;
            str7.getClass();
            in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar5 = dVar4.f83374j;
            bVar5.getClass();
            in.swiggy.dls.giftstore_component_kit.product_item.model.c cVar5 = dVar4.f83375k;
            cVar5.getClass();
            in.swiggy.android.dls.addbutton.g gVar3 = dVar4.f83377m;
            gVar3.getClass();
            ViewTypeConfig viewTypeConfig2 = dVar4.n;
            viewTypeConfig2.getClass();
            ThemeConfig themeConfig3 = dVar4.o;
            themeConfig3.getClass();
            list.getClass();
            in.swiggy.dls.giftstore_component_kit.product_item.model.d dVar5 = new in.swiggy.dls.giftstore_component_kit.product_item.model.d(str5, dVar4.b, aVar3, dVar4.f83368d, eVar6, str6, eVar7, str7, dVar4.f83373i, bVar5, cVar5, dVar4.f83376l, gVar3, viewTypeConfig2, themeConfig3, dVar4.p, list, giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$1, giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$2);
            this.r = dVar5;
            return dVar5;
        }
        emptyList = EmptyList.f87280a;
        list = emptyList;
        GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$1 giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$3 = new GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$1(1, this, b.class, "onItemVisibilityHandleUpdated", "onItemVisibilityHandleUpdated(Lin/swiggy/dls/im/componentkit/items/ItemVisibilityHandle;)V", 0);
        GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$2 giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$4 = new GiftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$2(0, this, b.class, "refreshVisibilityOnReattach", "refreshVisibilityOnReattach()V", 0);
        String str8 = dVar4.f83366a;
        str8.getClass();
        in.swiggy.dls.giftstore_component_kit.product_item.model.a aVar4 = dVar4.f83367c;
        aVar4.getClass();
        in.swiggy.dls.giftstore_component_kit.product_item.model.e eVar8 = dVar4.f83369e;
        eVar8.getClass();
        String str9 = dVar4.f83370f;
        str9.getClass();
        e eVar9 = dVar4.f83371g;
        eVar9.getClass();
        String str10 = dVar4.f83372h;
        str10.getClass();
        in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar6 = dVar4.f83374j;
        bVar6.getClass();
        in.swiggy.dls.giftstore_component_kit.product_item.model.c cVar6 = dVar4.f83375k;
        cVar6.getClass();
        in.swiggy.android.dls.addbutton.g gVar4 = dVar4.f83377m;
        gVar4.getClass();
        ViewTypeConfig viewTypeConfig3 = dVar4.n;
        viewTypeConfig3.getClass();
        ThemeConfig themeConfig4 = dVar4.o;
        themeConfig4.getClass();
        list.getClass();
        in.swiggy.dls.giftstore_component_kit.product_item.model.d dVar6 = new in.swiggy.dls.giftstore_component_kit.product_item.model.d(str8, dVar4.b, aVar4, dVar4.f83368d, eVar8, str9, eVar9, str10, dVar4.f83373i, bVar6, cVar6, dVar4.f83376l, gVar4, viewTypeConfig3, themeConfig4, dVar4.p, list, giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$3, giftingItemViewModel$getProductCardUiDataModel$1$enrichedModel$4);
        this.r = dVar6;
        return dVar6;
    }

    public String I0() {
        return this.f59331f;
    }

    public List K0(View view) {
        ArrayList arrayList = new ArrayList();
        ProductCardView productCardView = view instanceof ProductCardView ? (ProductCardView) view : null;
        if (productCardView == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(productCardView.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }

    public int M0() {
        return this.f59330e;
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.a
    public final void O1(in.swiggy.android.giftingCartKit.operations.f fVar) {
        fVar.getClass();
        boolean z = fVar instanceof in.swiggy.android.giftingCartKit.operations.d;
        ObservableInt observableInt = this.f59340c;
        ProductCardWidgetDataModel productCardWidgetDataModel = this.f59329d;
        if (z) {
            if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
                in.swiggy.android.giftingCartKit.operations.d dVar = (in.swiggy.android.giftingCartKit.operations.d) fVar;
                if (Intrinsics.e(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId(), dVar.f51695a)) {
                    observableInt.f(observableInt.b + dVar.f51696c);
                    return;
                }
                return;
            }
            return;
        }
        boolean z2 = fVar instanceof in.swiggy.android.giftingCartKit.operations.a;
        d dVar2 = this.f59336k;
        if (z2) {
            if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
                String str = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
                MenuItem menuItem = ((in.swiggy.android.giftingCartKit.operations.a) fVar).f51685a;
                if (Intrinsics.e(str, menuItem.mId)) {
                    String str2 = menuItem.mId;
                    str2.getClass();
                    observableInt.f(dVar2.c(str2, GiftingItemType.FOOD));
                    return;
                }
                return;
            }
            return;
        }
        if (fVar instanceof in.swiggy.android.giftingCartKit.operations.b) {
            if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
                in.swiggy.android.giftingCartKit.operations.b bVar = (in.swiggy.android.giftingCartKit.operations.b) fVar;
                if (Intrinsics.e(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId(), bVar.f51687a)) {
                    int i2 = observableInt.b - bVar.f51689d;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    observableInt.f(i2);
                    return;
                }
                return;
            }
            return;
        }
        if (fVar instanceof in.swiggy.android.giftingCartKit.operations.c) {
            if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
                String str3 = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
                MenuItem menuItem2 = ((in.swiggy.android.giftingCartKit.operations.c) fVar).f51691a;
                if (Intrinsics.e(str3, menuItem2.mId)) {
                    String str4 = menuItem2.mId;
                    str4.getClass();
                    observableInt.f(dVar2.c(str4, GiftingItemType.FOOD));
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.e(fVar, in.swiggy.android.giftingCartKit.operations.e.f51701a)) {
            androidx.work.impl.model.p.j();
            return;
        }
        if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
            String str5 = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
            str5.getClass();
            observableInt.f(dVar2.c(str5, GiftingItemType.FOOD));
        } else if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
            observableInt.f(dVar2.c(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId(), GiftingItemType.INSTAMART));
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.b
    public final String T() {
        Variation variation;
        ProductCardWidgetDataModel productCardWidgetDataModel = this.f59329d;
        if (!(productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) || (variation = (Variation) CollectionsKt.firstOrNull(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getVariations())) == null) {
            return null;
        }
        return variation.getStoreId();
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final void b0(boolean z) {
        this.u = z;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final z b1() {
        return this.v;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g, in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        boolean z = this.u;
        if (i2 >= 70) {
            if (!z || this.z) {
                this.u = true;
                z zVar = this.v;
                if (zVar != null) {
                    zVar.d();
                }
            }
        } else if (z) {
            this.u = false;
            z zVar2 = this.v;
            if (zVar2 != null) {
                zVar2.f();
            }
        }
        this.y = i2;
        this.z = false;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.init();
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null) {
            return;
        }
        WeakReference weakReference = this.s;
        LifecycleOwner lifecycleOwner3 = weakReference != null ? (LifecycleOwner) weakReference.get() : null;
        if (lifecycleOwner3 == lifecycleOwner) {
            return;
        }
        if (lifecycleOwner3 != null && (lifecycle = lifecycleOwner3.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        this.s = new WeakReference(lifecycleOwner);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.android.commonsui.exoplayerpool.c k3() {
        return this.f59337l;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        WeakReference weakReference = this.s;
        if ((weakReference != null ? (LifecycleOwner) weakReference.get() : null) == lifecycleOwner) {
            lifecycleOwner.getLifecycle().removeObserver(this);
            this.s = null;
        }
        this.t = false;
        releasePlayer();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        WeakReference weakReference = this.s;
        if ((weakReference != null ? (LifecycleOwner) weakReference.get() : null) != lifecycleOwner) {
            return;
        }
        if (!this.u) {
            this.t = false;
            return;
        }
        this.t = true;
        z zVar = this.v;
        if (zVar != null) {
            zVar.f();
        }
        this.u = false;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(r rVar) {
        q0 q0Var = this.w;
        if (q0Var != null) {
            q0Var.onPlayerAvailable(rVar);
        }
        if (this.w == null) {
            releasePlayer();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        WeakReference weakReference = this.s;
        if ((weakReference != null ? (LifecycleOwner) weakReference.get() : null) == lifecycleOwner && this.t) {
            this.z = true;
            e(this.y);
            this.t = false;
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        q0 q0Var = this.w;
        if (q0Var != null) {
            q0Var.releasePlayer();
        }
        V1();
        this.t = false;
    }
}
