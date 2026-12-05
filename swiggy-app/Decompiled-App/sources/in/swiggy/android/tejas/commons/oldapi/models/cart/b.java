package in.swiggy.android.tejas.commons.oldapi.models.cart;

import com.bumptech.glide.d;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    @SerializedName("default_variant_combination_final_price")
    public double defaultVariantCombinationFinalPrice;

    @SerializedName("item_group_tag_id")
    public String discountedItemGroupTagId;

    @SerializedName("free_item_quantity")
    public int freeItemQuantity;

    @SerializedName("inventory")
    private int inventory;

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    public MenuAttributes itemAttributes;

    @SerializedName("strike_off_enabled")
    public boolean itemPriceStrikeOffEnabled;

    @SerializedName("base_price")
    public double mBasePrice;

    @SerializedName("final_price")
    public double mFinalPrice;

    @SerializedName("cloudinaryImageId")
    public String mImagePath;

    @SerializedName("in_stock")
    private boolean mIsInStock;

    @SerializedName("isVeg")
    public int mIsVeg;

    @SerializedName("menu_item_id")
    public String mMenuItemId;

    @SerializedName("name")
    public String mName;

    @SerializedName("packing_charge")
    public double mPackagingCharge;

    @SerializedName("quantity")
    public int mQuantity;

    @SerializedName("rewardType")
    public String mRewardType;
    private HashMap<String, List<Addon>> mSelectedAddonsMap;

    @SerializedName("variants")
    private List<VariationIdentifier> mSelectedVariantsIdentifier;
    private transient Map<String, Variation> mSelectedVariantsMap;

    @SerializedName("subtotal")
    public double mSubtotal;

    @SerializedName("valid_variants")
    public Variants mValidVariants;

    @SerializedName("valid_variants_v2")
    public VariantsV2 mValidVariantsV2;

    @SerializedName("valid_addons")
    public List<AddonGroup> mValidAddons = new ArrayList(1);

    @SerializedName("subtotal_trade_discount")
    public double mSubtotalDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("subtotal_coupon_discount")
    public double mSubtotalCouponDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("item_price_strike_off")
    public boolean isStrikeThrough = false;

    public final HashMap a() {
        ArrayList arrayList;
        if (this.mSelectedAddonsMap == null) {
            List<AddonGroup> list = this.mValidAddons;
            HashMap map = null;
            if (list != null && list.size() != 0) {
                HashMap map2 = new HashMap();
                for (AddonGroup addonGroup : this.mValidAddons) {
                    List<Addon> list2 = addonGroup.mChoices;
                    if (list2 == null || list2.size() == 0) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (Addon addon : addonGroup.mChoices) {
                            if (addon.mSelected) {
                                arrayList.add(addon);
                            }
                        }
                    }
                    if (arrayList != null && arrayList.size() > 0) {
                        map2.put(addonGroup.mId, arrayList);
                    }
                }
                map = map2;
            }
            this.mSelectedAddonsMap = map;
        }
        return this.mSelectedAddonsMap;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    public final Map b() {
        List<VariantGroup> list;
        Variation variationA;
        List<VariantGroup> list2;
        if (this.mSelectedVariantsMap == null) {
            List<VariationIdentifier> list3 = this.mSelectedVariantsIdentifier;
            LinkedHashMap linkedHashMap = null;
            if (list3 != null && list3.size() != 0) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (VariationIdentifier variationIdentifier : this.mSelectedVariantsIdentifier) {
                    String strA = variationIdentifier.a();
                    String strC = variationIdentifier.c();
                    String strA2 = variationIdentifier.a();
                    VariantsV2 variantsV2 = this.mValidVariantsV2;
                    if (variantsV2 != null) {
                        if (!variantsV2.c()) {
                            variationA = null;
                            break;
                        }
                        VariantsV2 variantsV3 = this.mValidVariantsV2;
                        variantsV3.getClass();
                        if (!d.a0(strC) && !d.a0(strA2) && (list2 = variantsV3.mVariantGroups) != null && list2.size() != 0) {
                            Iterator<VariantGroup> it = variantsV3.mVariantGroups.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    variationA = null;
                                    break;
                                    break;
                                }
                                VariantGroup next = it.next();
                                if (next.mId.equals(strA2)) {
                                    variationA = next.a(strC);
                                    break;
                                }
                            }
                        } else {
                            variationA = null;
                            break;
                            break;
                        }
                    } else {
                        Variants variants = this.mValidVariants;
                        if (variants != null && !d.a0(strC) && !d.a0(strA2) && (list = variants.mVariantGroups) != null && list.size() != 0) {
                            Iterator<VariantGroup> it2 = variants.mVariantGroups.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    variationA = null;
                                    break;
                                    break;
                                }
                                VariantGroup next2 = it2.next();
                                if (next2.mId.equals(strA2)) {
                                    variationA = next2.a(strC);
                                    break;
                                }
                            }
                        } else {
                            variationA = null;
                            break;
                            break;
                        }
                    }
                    linkedHashMap2.put(strA, variationA);
                }
                linkedHashMap = linkedHashMap2;
            }
            this.mSelectedVariantsMap = linkedHashMap;
        }
        return this.mSelectedVariantsMap;
    }

    public final boolean c() {
        return this.mIsInStock;
    }

    public final String toString() {
        return m.t().c(this);
    }
}
