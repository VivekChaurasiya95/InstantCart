package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.dish.dishviewmodels.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class MenuItemInCart implements Serializable {
    public String comboHash;
    public String comboId;

    @SerializedName("discountedItemGroupTagId")
    private String discountedItemGroupTagId;

    @SerializedName("free_item_quantity")
    public int freeItemQuantity;

    @SerializedName("strike_off_enabled")
    public boolean itemPriceStrikeOffEnabled;

    @SerializedName("mMenuItem")
    private MenuItem mMenuItem;

    @SerializedName("mNotes")
    private String mNotes;

    @SerializedName("mQuantity")
    private int mQuantity;

    @SerializedName("mSubtotal")
    private double mSubtotal;

    @SerializedName("mSubtotalDiscount")
    private double mSubtotalDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("mSubtotalCouponDiscount")
    private double mSubtotalCouponDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("mFinalPrice")
    private double mFinalPrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("mVariants")
    public Map<String, Variation> mVariants = new LinkedHashMap();

    @SerializedName("mAddons")
    public HashMap<String, List<Addon>> mAddons = new HashMap<>();
    public List<b> comboInfoContainer = new ArrayList();

    public final void A(double d2) {
        this.mSubtotal = d2;
    }

    public final void B(double d2) {
        this.mSubtotalDiscount = d2;
    }

    public final void C(int i2) {
        this.mQuantity += i2;
        a();
    }

    public final void D(HashMap map) {
        if (this.mAddons == null) {
            this.mAddons = new HashMap<>();
        }
        this.mAddons.clear();
        if (map == null) {
            a();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.mAddons.put((String) entry.getKey(), (List) entry.getValue());
        }
        a();
    }

    public final void E(Map map) {
        if (this.mVariants == null) {
            this.mVariants = new LinkedHashMap();
        }
        this.mVariants.clear();
        if (map == null) {
            a();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.mVariants.put((String) entry.getKey(), (Variation) entry.getValue());
        }
        a();
    }

    public final void a() {
        double dN = this.mMenuItem.n() * ((double) this.mQuantity);
        if (!this.mMenuItem.x()) {
            dN += j() * ((double) this.mQuantity);
        }
        this.mSubtotal = s.a0(dN);
    }

    public final void b(in.swiggy.android.tejas.commons.oldapi.models.cart.b bVar) {
        if (!bVar.mMenuItemId.equalsIgnoreCase(this.mMenuItem.mId)) {
            new Exception("MenuItem id from ReviewCartItem is not equal to that in Cart...Please check");
        }
        MenuItem menuItem = this.mMenuItem;
        menuItem.mImagePath = bVar.mImagePath;
        menuItem.mIsInStock = bVar.c();
        MenuItem menuItem2 = this.mMenuItem;
        menuItem2.mAddonGroups = bVar.mValidAddons;
        menuItem2.mVariants = bVar.mValidVariants;
        menuItem2.mVariantsV2 = bVar.mValidVariantsV2;
        double d2 = bVar.mBasePrice;
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            menuItem2.D(d2);
        }
        this.mVariants = bVar.b();
        this.mAddons = bVar.a();
        MenuItem menuItem3 = this.mMenuItem;
        menuItem3.mPackageCharges = bVar.mPackagingCharge;
        this.mSubtotal = bVar.mSubtotal;
        this.mSubtotalDiscount = bVar.mSubtotalDiscount;
        this.mSubtotalCouponDiscount = bVar.mSubtotalCouponDiscount;
        menuItem3.mName = bVar.mName;
        menuItem3.mIsVeg = bVar.mIsVeg == 1;
        menuItem3.mRewardType = bVar.mRewardType;
        menuItem3.isStrikeThrough = Boolean.valueOf(bVar.isStrikeThrough);
        this.mMenuItem.defaultVariantCombinationFinalPrice = Double.valueOf(bVar.defaultVariantCombinationFinalPrice);
        this.mFinalPrice = bVar.mFinalPrice;
        this.discountedItemGroupTagId = bVar.discountedItemGroupTagId;
        this.itemPriceStrikeOffEnabled = bVar.itemPriceStrikeOffEnabled;
        this.freeItemQuantity = bVar.freeItemQuantity;
    }

    public final double c() {
        HashMap<String, List<Addon>> map = this.mAddons;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (map != null) {
            Iterator<List<Addon>> it = map.values().iterator();
            while (it.hasNext()) {
                Iterator<Addon> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    d2 += it2.next().mPrice / 100.0d;
                }
            }
        }
        return d2;
    }

    public final HashMap d() {
        return this.mAddons;
    }

    public final double e() {
        double dN = this.mMenuItem.n() * ((double) this.mQuantity);
        if (!this.mMenuItem.x()) {
            dN += j() * ((double) this.mQuantity);
        }
        return s.a0(dN);
    }

    public final double f() {
        return s.a0((j() * ((double) this.mQuantity)) + ((this.mMenuItem.mPrice / 100.0d) * ((double) this.mQuantity)));
    }

    public final in.swiggy.android.tejas.commons.oldapi.models.cart.a g() {
        in.swiggy.android.tejas.commons.oldapi.models.cart.a aVar = new in.swiggy.android.tejas.commons.oldapi.models.cart.a();
        aVar.mQuantity = this.mQuantity;
        MenuItem menuItem = this.mMenuItem;
        aVar.mMenuItemId = menuItem.mId;
        aVar.itemOfferCartMeta = menuItem.itemOfferCartMeta;
        aVar.mAddonChoices = new ArrayList();
        aVar.mGroupVariations = new ArrayList();
        MenuItem menuItem2 = this.mMenuItem;
        aVar.offerIds = menuItem2.offerIds;
        aVar.cartContext = menuItem2.cartContext;
        aVar.name = menuItem2.mName;
        aVar.cost = menuItem2.mPrice;
        aVar.itemPriceStrikeOff = menuItem2.isStrikeThrough;
        aVar.cloudinaryImageId = menuItem2.mImagePath;
        aVar.cartCategoryType = menuItem2.itemCartCategoryType;
        aVar.mMaxFreeAddons = menuItem2.mMaxFreeAddons;
        aVar.itemNudgeType = menuItem2.nudgeType;
        HashMap<String, List<Addon>> map = this.mAddons;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, List<Addon>> entry : this.mAddons.entrySet()) {
                for (Addon addon : entry.getValue()) {
                    a aVar2 = new a();
                    aVar2.mChoiceId = addon.mId;
                    aVar2.mGroupId = entry.getKey();
                    aVar2.name = addon.mName;
                    aVar2.price = addon.mPrice;
                    aVar.mAddonChoices.add(aVar2);
                }
            }
        }
        Map<String, Variation> map2 = this.mVariants;
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, Variation> entry2 : this.mVariants.entrySet()) {
                GroupVariation groupVariation = new GroupVariation();
                groupVariation.mGroupId = entry2.getKey();
                groupVariation.mVariationId = entry2.getValue().mId;
                groupVariation.mName = entry2.getValue().mName;
                aVar.mGroupVariations.add(groupVariation);
            }
        }
        String str = this.mMenuItem.mRewardType;
        if (str != null && !str.equalsIgnoreCase("None")) {
            aVar.mRewardType = this.mMenuItem.mRewardType;
        }
        String str2 = this.mMenuItem.mFreebieType;
        if (str2 != null && com.bumptech.glide.d.e0(str2)) {
            aVar.mFreebieType = this.mMenuItem.mFreebieType;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    public final double h() {
        double dDoubleValue;
        double dRound;
        double dJ;
        MenuItem menuItem = this.mMenuItem;
        VariantsV2 variantsV2 = menuItem.mVariantsV2;
        if (variantsV2 != null && variantsV2.c()) {
            Double d2 = menuItem.variantsV2PriceInRupees;
            if (d2 != null) {
                dRound = Math.round(d2.doubleValue());
            } else {
                dDoubleValue = menuItem.mDefaultPrice;
            }
            dJ = dRound * ((double) this.mQuantity);
            if (!this.mMenuItem.x()) {
                dJ += j() * ((double) this.mQuantity);
            }
            return s.a0(dJ);
        }
        dDoubleValue = menuItem.mFinalPrice.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? menuItem.mFinalPrice.doubleValue() : menuItem.mPrice;
        dRound = dDoubleValue / 100.0d;
        dJ = dRound * ((double) this.mQuantity);
        if (!this.mMenuItem.x()) {
            dJ += j() * ((double) this.mQuantity);
        }
        return s.a0(dJ);
    }

    public final String i() {
        return in.swiggy.android.tejas.commons.oldapi.utils.b.a(this.mAddons, this.mMenuItem.mId, this.mVariants);
    }

    public final double j() {
        Map<String, Variation> map = this.mVariants;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (map != null) {
            Iterator<Variation> it = map.values().iterator();
            while (it.hasNext()) {
                d2 += it.next().mPrice / 100.0d;
            }
        }
        return c() + d2;
    }

    public final double k() {
        return this.mFinalPrice / 100.0d;
    }

    public final double l() {
        double dL = this.mMenuItem.l() * ((double) this.mQuantity);
        if (!this.mMenuItem.x()) {
            if (this.mMenuItem.defaultVariantCombinationFinalPrice.doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dL = (this.mMenuItem.defaultVariantCombinationFinalPrice.doubleValue() / 100.0d) * ((double) this.mQuantity);
            }
            dL += j() * ((double) this.mQuantity);
        }
        return s.a0(dL);
    }

    public final MenuItem m() {
        return this.mMenuItem;
    }

    public final String n() {
        return this.mNotes;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    public final double o() {
        Double dValueOf;
        double d2;
        double dRound;
        double dJ;
        if (this.mMenuItem.x()) {
            HashMap mapA = this.mMenuItem.mVariantsV2.a();
            String string = "";
            for (Map.Entry<String, Variation> entry : this.mVariants.entrySet()) {
                if (!string.isEmpty()) {
                    string = string.concat("-");
                }
                StringBuilder sbY = l.y(string);
                sbY.append(entry.getKey());
                sbY.append("&");
                sbY.append(entry.getValue().mId);
                string = sbY.toString();
            }
            CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) mapA.get(string);
            if (combinationalPricingModel != null) {
                dValueOf = Double.valueOf(c() + combinationalPricingModel.d());
            } else {
                dValueOf = null;
            }
        } else {
            dValueOf = null;
        }
        MenuItem menuItem = this.mMenuItem;
        VariantsV2 variantsV2 = menuItem.mVariantsV2;
        if (variantsV2 != null && variantsV2.c()) {
            if (dValueOf != null) {
                dRound = Math.round(dValueOf.doubleValue());
            } else {
                d2 = menuItem.mDefaultPrice;
            }
            dJ = dRound * ((double) this.mQuantity);
            if (!this.mMenuItem.x()) {
                dJ += j() * ((double) this.mQuantity);
            }
            return s.a0(dJ);
        }
        d2 = menuItem.mPrice;
        dRound = d2 / 100.0d;
        dJ = dRound * ((double) this.mQuantity);
        if (!this.mMenuItem.x()) {
            dJ += j() * ((double) this.mQuantity);
        }
        return s.a0(dJ);
    }

    public final int p() {
        return this.mQuantity;
    }

    public final double q() {
        return s.a0(this.mSubtotal / 100.0d);
    }

    public final Map r() {
        return this.mVariants;
    }

    public final boolean s() {
        return this.mSubtotalDiscount > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public final boolean t() {
        String str;
        MenuItem menuItem = this.mMenuItem;
        return (menuItem == null || (str = menuItem.mRewardType) == null || !str.equalsIgnoreCase(in.swiggy.android.tejas.commons.oldapi.utils.a.MAGIC_ITEMS_TAG)) ? false : true;
    }

    public final String toString() {
        return m.t().c(this);
    }

    public final void u(double d2) {
        this.mFinalPrice = d2;
    }

    public final void v(MenuItem menuItem) {
        this.mMenuItem = menuItem;
    }

    public final void w(String str) {
        this.mNotes = str;
    }

    public final void x(int i2) {
        this.mQuantity = i2;
        a();
    }

    public final void y(HashMap map) {
        if (map != null) {
            this.mAddons = map;
            a();
            return;
        }
        HashMap<String, List<Addon>> map2 = this.mAddons;
        if (map2 != null) {
            map2.clear();
            a();
        }
    }

    public final void z(Map map) {
        if (map != null) {
            this.mVariants = map;
            a();
            return;
        }
        Map<String, Variation> map2 = this.mVariants;
        if (map2 != null) {
            map2.clear();
            a();
        }
    }
}
