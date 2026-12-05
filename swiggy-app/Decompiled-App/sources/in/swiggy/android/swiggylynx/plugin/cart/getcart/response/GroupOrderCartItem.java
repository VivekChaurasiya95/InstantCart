package in.swiggy.android.swiggylynx.plugin.cart.getcart.response;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010)\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\"\u0010,\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b\r\u0010!\"\u0004\b+\u0010#R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00108\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\b\"\u0004\b7\u0010\nR\"\u0010;\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u001f\u001a\u0004\b\u0016\u0010!\"\u0004\b:\u0010#R\"\u0010>\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001f\u001a\u0004\b\u001e\u0010!\"\u0004\b=\u0010#R\"\u0010@\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b?\u0010#R\"\u0010C\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\bB\u0010#R*\u0010F\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b5\u0010\u0019\"\u0004\bE\u0010\u001bR$\u0010L\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010H\u001a\u0004\b9\u0010I\"\u0004\bJ\u0010KR$\u0010S\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\b<\u0010P\"\u0004\bQ\u0010RR\"\u0010Y\u001a\u00020T8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010U\u001a\u0004\b&\u0010V\"\u0004\bW\u0010XR\"\u0010]\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u001f\u001a\u0004\b[\u0010!\"\u0004\b\\\u0010#R$\u0010`\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010/\u001a\u0004\bA\u00101\"\u0004\b_\u00103¨\u0006a"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/GroupOrderCartItem;", "Ljava/io/Serializable;", "<init>", "()V", "", "a", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "setQuantity", "(Ljava/lang/Integer;)V", "quantity", "", "b", "Ljava/lang/Long;", "k", "()Ljava/lang/Long;", "setMenuItemId", "(Ljava/lang/Long;)V", "menuItemId", "", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/GroupVariation2;", "c", "Ljava/util/List;", "getVariants", "()Ljava/util/List;", "setVariants", "(Ljava/util/List;)V", "variants", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "D", "p", "()D", "setVariantsPrice", "(D)V", "variantsPrice", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartAddon;", "e", "getAddons", "setAddons", "addons", "f", "setAddonsPrice", "addonsPrice", "", "g", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "setRewardType", "(Ljava/lang/String;)V", "rewardType", "h", "getInstock", "setInstock", "instock", "i", "setMBasePrice", "mBasePrice", "j", "setMFinalPrice", "mFinalPrice", "setMSubtotal", "mSubtotal", "l", "setMSubtotalDiscount", "mSubtotalDiscount", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/AddonGroup;", "setMValidAddons", "mValidAddons", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/Variants;", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/Variants;", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/Variants;", "setMValidVariants", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/Variants;)V", "mValidVariants", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/VariantsV2;", "o", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/VariantsV2;", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/VariantsV2;", "setMValidVariantsV2", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/VariantsV2;)V", "mValidVariantsV2", "", "Z", "()Z", "setMIsStrikeThrough", "(Z)V", "mIsStrikeThrough", "q", "getDefaultVariantCombinationFinalPrice", "setDefaultVariantCombinationFinalPrice", "defaultVariantCombinationFinalPrice", "r", "setName", "name", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GroupOrderCartItem implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("quantity")
    private Integer quantity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("variants")
    private List<GroupVariation2> variants;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("variants_price")
    private double variantsPrice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("addons")
    private List<CartAddon> addons;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("addons_price")
    private double addonsPrice;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("rewardType")
    private String rewardType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("base_price")
    private double mBasePrice;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("final_price")
    private double mFinalPrice;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("subtotal")
    private double mSubtotal;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("subtotal_trade_discount")
    private double mSubtotalDiscount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("valid_addons")
    private List<? extends AddonGroup> mValidAddons;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("valid_variants")
    private Variants mValidVariants;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("valid_variants_v2")
    private VariantsV2 mValidVariantsV2;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("is_strike_through")
    private boolean mIsStrikeThrough;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @SerializedName("default_variant_combination_final_price")
    private double defaultVariantCombinationFinalPrice;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @SerializedName("name")
    private String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("menu_item_id")
    private Long menuItemId = 0L;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("in_stock")
    private Integer instock = 0;

    public static void q(List list, Addon addon, String str) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AddonGroup addonGroup = (AddonGroup) it.next();
                if (Intrinsics.e(addonGroup.mId, str)) {
                    List<Addon> list2 = addonGroup.mChoices;
                    list2.getClass();
                    for (Addon addon2 : list2) {
                        if (Intrinsics.e(addon2.mId, addon.mId)) {
                            addon.mIsVeg = addon2.mIsVeg;
                        }
                    }
                }
            }
        }
    }

    public final HashMap a(List list) {
        HashMap map = new HashMap();
        List<CartAddon> list2 = this.addons;
        if (list2 != null) {
            for (CartAddon cartAddon : list2) {
                String mGroupId = cartAddon.getMGroupId();
                if (map.containsKey(mGroupId)) {
                    List list3 = (List) map.get(mGroupId);
                    Addon addonA = cartAddon.a();
                    q(list, addonA, mGroupId);
                    if (list3 != null) {
                        list3.add(addonA);
                    }
                    map.put(mGroupId, list3);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Addon addonA2 = cartAddon.a();
                    q(list, addonA2, mGroupId);
                    arrayList.add(addonA2);
                    map.put(mGroupId, arrayList);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getAddonsPrice() {
        return this.addonsPrice;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getMBasePrice() {
        return this.mBasePrice;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final double getMFinalPrice() {
        return this.mFinalPrice;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getMIsStrikeThrough() {
        return this.mIsStrikeThrough;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final double getMSubtotal() {
        return this.mSubtotal;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final double getMSubtotalDiscount() {
        return this.mSubtotalDiscount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getMValidAddons() {
        return this.mValidAddons;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Variants getMValidVariants() {
        return this.mValidVariants;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final VariantsV2 getMValidVariantsV2() {
        return this.mValidVariantsV2;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Long getMenuItemId() {
        return this.menuItemId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getRewardType() {
        return this.rewardType;
    }

    public final LinkedHashMap o(Variants variants, VariantsV2 variantsV2) {
        List<Variation> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<GroupVariation2> list2 = this.variants;
        if (list2 != null) {
            for (GroupVariation2 groupVariation2 : list2) {
                Long mGroupId = groupVariation2.getMGroupId();
                if (!linkedHashMap.containsKey(String.valueOf(mGroupId))) {
                    Variation variationB = groupVariation2.b();
                    String strValueOf = String.valueOf(mGroupId);
                    List<VariantGroup> list3 = null;
                    List<VariantGroup> list4 = variants != null ? variants.mVariantGroups : null;
                    if (list4 == null || list4.isEmpty()) {
                        if (variantsV2 != null) {
                            list3 = variantsV2.mVariantGroups;
                        }
                    } else if (variants != null) {
                        list3 = variants.mVariantGroups;
                    }
                    if (list3 != null) {
                        for (VariantGroup variantGroup : list3) {
                            if (Intrinsics.e(variantGroup.mId, strValueOf) && (list = variantGroup.mVariations) != null) {
                                for (Variation variation : list) {
                                    if (Intrinsics.e(variation.mId, variationB.mId)) {
                                        variationB.j(variation.getMIsVeg());
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap.put(String.valueOf(mGroupId), variationB);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final double getVariantsPrice() {
        return this.variantsPrice;
    }
}
