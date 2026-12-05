package in.swiggy.android.tejas.commons.oldapi.models.cart;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.menu.GroupVariation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemCartCategoryType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    @SerializedName("cartCategoryType")
    public ItemCartCategoryType cartCategoryType;

    @SerializedName("cart_context")
    public String cartContext;

    @SerializedName("cloudinaryImageId")
    public String cloudinaryImageId;

    @SerializedName("cost")
    public double cost;

    @SerializedName("itemNudgeType")
    public String itemNudgeType;

    @SerializedName("item_offer_cart_meta")
    public String itemOfferCartMeta;

    @SerializedName("item_price_strike_off")
    public Boolean itemPriceStrikeOff;

    @SerializedName("freebieType")
    public String mFreebieType;

    @SerializedName("maxFreeAddons")
    public int mMaxFreeAddons;

    @SerializedName("menu_item_id")
    public String mMenuItemId;

    @SerializedName("quantity")
    public int mQuantity;

    @SerializedName("rewardType")
    public String mRewardType;

    @SerializedName("name")
    public String name;

    @SerializedName("offer_ids")
    public List<String> offerIds;

    @SerializedName("variants")
    public List<GroupVariation> mGroupVariations = new ArrayList(1);

    @SerializedName("addons")
    public List<in.swiggy.android.tejas.commons.oldapi.models.menu.a> mAddonChoices = new ArrayList(1);

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartItem{mMenuItemId='");
        sb.append(this.mMenuItemId);
        sb.append("', mQuantity=");
        sb.append(this.mQuantity);
        sb.append("', mGroupVariations=");
        sb.append(this.mGroupVariations);
        sb.append("', mAddonChoices=");
        sb.append(this.mAddonChoices);
        sb.append("', mRewardType=");
        return l.t(sb, this.mRewardType, '}');
    }
}
