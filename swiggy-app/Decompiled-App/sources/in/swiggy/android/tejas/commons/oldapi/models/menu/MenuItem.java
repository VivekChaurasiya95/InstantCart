package in.swiggy.android.tejas.commons.oldapi.models.menu;

import android.text.Spanned;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import in.swiggy.android.tejas.commons.feature.menu.health.model.Info;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.feature.menuitem.MenuItemCategoryTags;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.cart.Discount;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.localsearch.searchable.f;
import in.swiggy.localsearch.searchable.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class MenuItem implements Serializable, h {
    public static final int BESTSELLER_IDENTIFIER = 16;
    public static final int BOLT_IDENTIFIER = 512;
    public static final int BXGY_IDENTIFIER = 1024;
    public static final int DEFAULT_IDENTIFIER = 0;
    public static final String EGG = "EGG";
    public static final int EGG_IDENTIFIER = 4;
    public static final int GUILTFREE_IDENTIFIER = 32;
    public static final int HEALTHY_IDENTIFIER = 8;
    public static final int ITEM_LEVEL_DISCOUNT_B1G1 = 1;
    public static final int ITEM_LEVEL_DISCOUNT_B1G2 = 2;
    public static final int ITEM_LEVEL_DISCOUNT_B2G1 = 3;
    public static final int ITEM_LEVEL_DISCOUNT_B2G2 = 4;
    public static final int ITEM_LEVEL_DISCOUNT_INVALID = 0;
    public static final int ITEM_LEVEL_DISCOUNT_UNRECOGNIZED = -1;
    public static final int KIDS_CATEGORY_IDENTIFIER = 256;
    public static final String NON_VEG = "NONVEG";
    public static final int NON_VEG_IDENTIFIER = 1;
    public static final String NOT_APPLICABLE = "NOT_APPLICABLE";
    public static final int OFFER_IDENTIFIER = 64;
    public static final int RATING_IDENTIFIER = 128;
    public static final String VEG = "VEG";
    public static final int VEG_IDENTIFIER = 2;

    @SerializedName("alt_text_cta")
    public String actionContentDescription;
    private transient HashMap<String, Addon> addonHashMap;

    @SerializedName("bolt_image_id")
    public String boltImageId;

    @SerializedName("cart_context")
    public String cartContext;

    @SerializedName("alt_text")
    public String contentDescription;

    @SerializedName("default_variant_combination_final_price")
    public Double defaultVariantCombinationFinalPrice;
    public transient TextLimiterInternal descriptionV2;

    @SerializedName("size")
    public ImageSize dishImageSize;

    @SerializedName("dish_personalized_marker")
    public DishPersonalisationMarker dishPersonalisationMarker;

    @SerializedName("type")
    public String dishType;

    @SerializedName("enable_widget_badges")
    public boolean enableWidgetBadges;

    @SerializedName("hide_description")
    public Boolean hideDescription;

    @SerializedName("image_badges")
    public List<DishImageBadge> imageBadges;

    @SerializedName("image_overlay_text")
    public String imageOverlayText;

    @SerializedName("image_view")
    public ImageViewState imageViewState;

    @SerializedName("is_bestseller")
    public Boolean isBestSeller;

    @SerializedName("is_bolt")
    public Boolean isBolt;

    @SerializedName("is_from_cross_sell")
    public boolean isFromMenuCrossSellSource;

    @SerializedName("is_guiltfree")
    public Boolean isGuiltFree;

    @SerializedName("is_healthy")
    public Boolean isHealthy;

    @SerializedName("is_kidcategory")
    public Boolean isKidCategory;

    @SerializedName("is_ninetyninestore_item")
    public boolean isNinetyNineStoreItem;
    public boolean isPromoted;

    @SerializedName("item_price_strike_off")
    public Boolean isStrikeThrough;

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    public MenuAttributes itemAttributes;

    @SerializedName("itemBadge")
    public MenuItemCategoryTags itemBadge;

    @SerializedName("item_cart_category_type")
    public ItemCartCategoryType itemCartCategoryType;

    @SerializedName("item_level_discount")
    public int itemLevelDiscount;

    @SerializedName("item_offer_cart_meta")
    public String itemOfferCartMeta;

    @SerializedName("item_overlay_tags")
    public List<DishImageBadge> itemOverlayTags;
    public int mAppliedCategoryDiscountId;

    @SerializedName("category")
    public String mCategory;

    @SerializedName("cropChoices")
    public int mCropChoice;
    private transient List<String> mDefaultCustomizationNames;

    @SerializedName("defaultPrice")
    public double mDefaultPrice;
    private transient Map<String, Variation> mDefaultVariations;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String mDescription;

    @SerializedName("ruleDiscount")
    public Discount mDiscount;

    @SerializedName("final_price")
    public Double mFinalPrice;

    @SerializedName("freebieType")
    public String mFreebieType;

    @SerializedName("hasNotes")
    public boolean mHasNotes;

    @SerializedName("id")
    public String mId;

    @SerializedName("cloudinaryImageId")
    public String mImagePath;

    @SerializedName("enabled")
    public boolean mIsEnabled;

    @SerializedName("inStock")
    public boolean mIsInStock;

    @SerializedName("is_meal_item")
    public boolean mIsMealItem;

    @SerializedName("openedNow")
    public boolean mIsOpenedNow;

    @SerializedName("recommended")
    public boolean mIsRecommended;

    @SerializedName("isSpicy")
    public boolean mIsSpicy;

    @SerializedName("isVeg")
    public boolean mIsVeg;

    @SerializedName("maxAddons")
    public int mMaxAddons;

    @SerializedName("maxFreeAddons")
    public int mMaxFreeAddons;

    @SerializedName("name")
    public String mName;

    @SerializedName("nextAvailableAtMessage")
    public String mNextAvailableAtMessage;

    @SerializedName("outOfStockMessage")
    public String mOutOfStockMessage;

    @SerializedName("packageCharges")
    public double mPackageCharges;

    @SerializedName("price")
    public double mPrice;
    public transient long mRestaurantDeliveryTime;

    @SerializedName("restId")
    public String mRestaurantId;
    public transient String mRestaurantName;
    public transient String mRestaurantRating;

    @SerializedName("rewardType")
    public String mRewardType;

    @SerializedName("variants_new")
    public Variants mVariants;

    @SerializedName("variantsV2")
    public VariantsV2 mVariantsV2;

    @SerializedName("maxQuantity")
    public int maxQuantity;
    public transient FavouriteItemStyle mediaDimensions;

    @SerializedName("menu_filter_ids")
    public List<String> menuFilterIds;

    @SerializedName("menu_scroll_config")
    public MenuScrollConfig menuScrollConfig;
    public transient TextInfoV2 nameV2;
    public transient FooterEntity nextCategory;

    @SerializedName("ninetyninestore_image")
    public String ninetyNineStoreImage;

    @SerializedName("nudgeType")
    public String nudgeType;

    @SerializedName("offer_category")
    public MenuItemOfferCategory offerCategory;

    @SerializedName("offer_header")
    public String offerHeader;

    @SerializedName("offer_ids")
    public List<String> offerIds;

    @SerializedName("offer_sub_header")
    public String offerSubHeader;

    @SerializedName("outOfStockImageId")
    public String outOfStockImageId;

    @SerializedName("parent_id")
    public String parentId;

    @SerializedName("potential_discounted_price")
    public Double potentialDiscountedPrice;
    public int preAddedQuantity;
    public transient PriceComparisonComms priceComparisonComms;

    @SerializedName("rating")
    public String rating;

    @SerializedName("rating_count")
    public String ratingCount;

    @SerializedName("rating_count_v2")
    public String ratingCountV2;

    @SerializedName("ratings_presentation_config")
    public RatingsPresentationConfig ratingsPresentationConfig;

    @SerializedName("ribbon")
    public RibbonData ribbonData;

    @SerializedName("serve_size")
    public ServeSize serveSize;

    @SerializedName("showMC")
    public boolean showMealCompletion;

    @SerializedName("variantsV2Price")
    public Double variantsV2PriceInRupees;
    private transient HashMap<String, Variation> variationHashMap;
    public transient VideoCard videoCardInfo;
    public transient List<d> widgetBadges;

    @SerializedName("addons")
    public List<AddonGroup> mAddonGroups = new ArrayList(1);

    @SerializedName("offerTags")
    public List<ItemLevelOfferTags> itemLevelOfferTag = new ArrayList();

    @SerializedName("customisationCategory")
    public List<CustomisationCategory> customisationCategory = new ArrayList();

    @SerializedName("item_info_tags")
    public List<Info> itemInfoTags = new ArrayList();
    public List<MenuSpecialItemCategoryTags> newSpecialCategoryTags = new ArrayList();
    public List<MenuSpecialItemCategoryTags> specialCategoryTags = new ArrayList();
    public int newVegClassifier = 0;
    public int crossSellFilterClassifier = 0;

    public MenuItem() {
        Boolean bool = Boolean.FALSE;
        this.isStrikeThrough = bool;
        this.defaultVariantCombinationFinalPrice = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.isBolt = bool;
        this.offerIds = null;
        this.preAddedQuantity = 0;
        this.ninetyNineStoreImage = "";
        this.hideDescription = bool;
        this.isFromMenuCrossSellSource = false;
        this.mAppliedCategoryDiscountId = -1;
        this.itemOverlayTags = new ArrayList();
    }

    public static String s(MenuAttributes menuAttributes, boolean z) {
        if (menuAttributes == null || !com.bumptech.glide.d.e0(menuAttributes.vegClassifier)) {
            return z ? VEG : NON_VEG;
        }
        return menuAttributes.vegClassifier;
    }

    public final boolean A() {
        return this.mIsMealItem;
    }

    public final boolean B() {
        ItemCartCategoryType itemCartCategoryType = this.itemCartCategoryType;
        return itemCartCategoryType != null && itemCartCategoryType.equals(ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_AFFORDABLE);
    }

    public final Addon C(String str, String str2) {
        for (AddonGroup addonGroup : this.mAddonGroups) {
            if (addonGroup.mId.equals(str)) {
                for (Addon addon : addonGroup.mChoices) {
                    if (addon.mId.equals(str2)) {
                        return addon;
                    }
                }
            }
        }
        return null;
    }

    public final void D(double d2) {
        VariantsV2 variantsV2 = this.mVariantsV2;
        if (variantsV2 == null || !variantsV2.c()) {
            this.mPrice = d2;
        }
    }

    public final String a() {
        MenuAttributes menuAttributes = this.itemAttributes;
        return (menuAttributes == null || !com.bumptech.glide.d.e0(menuAttributes.allergenInfo)) ? "" : menuAttributes.allergenInfo;
    }

    public final String b() {
        return in.swiggy.android.tejas.commons.oldapi.utils.b.a(null, this.mId, null);
    }

    public final List c() {
        if (this.mDefaultCustomizationNames == null) {
            this.mDefaultCustomizationNames = new ArrayList();
            Map mapD = d();
            if (!t() && mapD != null && !mapD.isEmpty()) {
                Iterator it = mapD.values().iterator();
                while (it.hasNext()) {
                    this.mDefaultCustomizationNames.add(((Variation) it.next()).mName);
                }
            }
        }
        return this.mDefaultCustomizationNames;
    }

    public final Map d() {
        VariantGroup variantGroup;
        Variation variationA;
        Variation next;
        if (this.mDefaultVariations == null) {
            this.mDefaultVariations = new HashMap();
            if (w()) {
                for (VariantGroup variantGroup2 : this.mVariants.mVariantGroups) {
                    Iterator<Variation> it = variantGroup2.mVariations.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!next.mIsDefault);
                    if (next == null) {
                        this.mDefaultVariations = null;
                        break;
                    }
                    this.mDefaultVariations.put(variantGroup2.mId, next);
                }
            } else if (x() && (variantGroup = this.mVariantsV2.mVariantGroups.get(0)) != null) {
                Iterator<Variation> it2 = variantGroup.mVariations.iterator();
                do {
                    if (!it2.hasNext()) {
                        variationA = null;
                        break;
                    }
                    variationA = it2.next();
                } while (!variationA.mIsDefault);
                if (variationA != null) {
                    this.mDefaultVariations.put(variantGroup.mId, variationA);
                    for (int i2 = 1; i2 < this.mVariantsV2.mVariantGroups.size(); i2++) {
                        VariantGroup variantGroup3 = this.mVariantsV2.mVariantGroups.get(i2);
                        variationA = variantGroup3.a(variationA.mDependentVariation.c());
                        if (variationA == null) {
                            this.mDefaultVariations = null;
                            break;
                        }
                        this.mDefaultVariations.put(variantGroup3.mId, variationA);
                    }
                } else {
                    this.mDefaultVariations = null;
                }
            }
        }
        return this.mDefaultVariations;
    }

    public final double e() {
        return this.mFinalPrice.doubleValue() / 100.0d;
    }

    public final String f() {
        return s.y(this.mFinalPrice.doubleValue() / 100.0d);
    }

    public final String g() {
        return s.z(this.mFinalPrice.doubleValue() / 100.0d);
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final String getItemId() {
        return this.mId;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getNestedProperties() {
        return Collections.EMPTY_LIST;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getProperties() {
        f fVar = new f(1.0f, 0.25f, 0.1f);
        String str = this.rating;
        if (str != null && !str.isEmpty()) {
            try {
                Float.parseFloat(this.rating);
            } catch (Exception unused) {
            }
        }
        HashSet hashSet = new HashSet(Arrays.asList(new in.swiggy.localsearch.searchable.a(fVar), new in.swiggy.localsearch.searchable.c(fVar), new in.swiggy.localsearch.searchable.b(fVar)));
        String str2 = this.mName;
        if (str2 == null) {
            str2 = "";
        }
        return Arrays.asList(new in.swiggy.localsearch.text.b(str2, 1.0f, hashSet));
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final float getWeight() {
        return 1.0f;
    }

    public final String h() {
        VariantsV2 variantsV2 = this.mVariantsV2;
        if (variantsV2 == null || !variantsV2.c()) {
            return s.y(this.mPrice / 100.0d);
        }
        Double d2 = this.variantsV2PriceInRupees;
        return d2 != null ? s.y(d2.doubleValue()) : s.y(this.mDefaultPrice / 100.0d);
    }

    public final String i() {
        VariantsV2 variantsV2 = this.mVariantsV2;
        if (variantsV2 == null || !variantsV2.c()) {
            return s.z(this.mPrice / 100.0d);
        }
        Double d2 = this.variantsV2PriceInRupees;
        return d2 != null ? s.z(d2.doubleValue()) : s.z(this.mDefaultPrice / 100.0d);
    }

    public final String j() {
        Double d2 = this.potentialDiscountedPrice;
        return (d2 == null || d2.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? "" : s.y(this.potentialDiscountedPrice.doubleValue() / 100.0d);
    }

    public final String k() {
        Double d2 = this.potentialDiscountedPrice;
        return (d2 == null || d2.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? "" : this.potentialDiscountedPrice.toString();
    }

    public final double l() {
        Double d2;
        VariantsV2 variantsV2 = this.mVariantsV2;
        if (variantsV2 == null || !variantsV2.c() || (d2 = this.variantsV2PriceInRupees) == null) {
            return u() ? e() : n();
        }
        return d2.doubleValue();
    }

    public final String m() {
        if (this.mIsInStock) {
            return "";
        }
        String str = this.mOutOfStockMessage;
        if (str != null && !str.isEmpty()) {
            return this.mOutOfStockMessage;
        }
        String str2 = this.mNextAvailableAtMessage;
        return (str2 == null || str2.isEmpty()) ? "Out of Stock" : this.mNextAvailableAtMessage;
    }

    public final double n() {
        double d2;
        VariantsV2 variantsV2 = this.mVariantsV2;
        if (variantsV2 == null || !variantsV2.c()) {
            d2 = this.mPrice;
        } else {
            Double d3 = this.variantsV2PriceInRupees;
            if (d3 != null) {
                return Math.round(d3.doubleValue());
            }
            d2 = this.mDefaultPrice;
        }
        return d2 / 100.0d;
    }

    public final Spanned o() {
        return m.Q(f());
    }

    public final Spanned p() {
        return m.Q(h());
    }

    public final VariantsV2 q() {
        return this.mVariantsV2;
    }

    public final String r() {
        return s(this.itemAttributes, this.mIsVeg);
    }

    public final boolean t() {
        List<AddonGroup> list = this.mAddonGroups;
        return list != null && list.size() > 0;
    }

    public final String toString() {
        return m.t().c(this);
    }

    public final boolean u() {
        VariantsV2 variantsV2;
        Double d2;
        boolean z = this.mFinalPrice != null && ((variantsV2 = this.mVariantsV2) == null || !variantsV2.c() ? this.mPrice != this.mFinalPrice.doubleValue() : !((d2 = this.variantsV2PriceInRupees) == null ? this.mDefaultPrice == this.mFinalPrice.doubleValue() : Math.round(d2.doubleValue()) == Math.round(this.mFinalPrice.doubleValue() / 100.0d)));
        Double d3 = this.mFinalPrice;
        return d3 != null && d3.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && z;
    }

    public final boolean v() {
        List<ItemLevelOfferTags> list = this.itemLevelOfferTag;
        return list != null && list.size() > 0;
    }

    public final boolean w() {
        List<VariantGroup> list;
        Variants variants = this.mVariants;
        return (variants == null || (list = variants.mVariantGroups) == null || list.size() <= 0) ? false : true;
    }

    public final boolean x() {
        List<VariantGroup> list;
        VariantsV2 variantsV2 = this.mVariantsV2;
        return (variantsV2 == null || (list = variantsV2.mVariantGroups) == null || list.size() <= 0) ? false : true;
    }

    public final boolean y() {
        return t() || w() || this.mHasNotes || x();
    }

    public final boolean z() {
        String str = this.mRewardType;
        return str != null && str.equals(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG);
    }
}
