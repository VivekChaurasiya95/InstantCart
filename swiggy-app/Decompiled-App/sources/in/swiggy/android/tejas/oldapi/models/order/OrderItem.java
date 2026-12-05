package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class OrderItem implements Serializable {

    @SerializedName("base_price")
    public String basePrice;

    @SerializedName("category_details")
    public in.swiggy.android.tejas.feature.order.legacy.model.f categoryDetails;

    @SerializedName("final_price")
    public String finalPrice;

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    public MenuAttributes itemAttributes;

    @SerializedName("addons")
    public List<i> mAddons;

    @SerializedName("item_id")
    public int mId;

    @SerializedName("is_veg")
    public String mIsVeg;

    @SerializedName("item_type")
    public String mItemType;

    @SerializedName("name")
    public String mMenuItemName;
    public String mNotes;

    @SerializedName("packing_charges")
    public double mPackingCharges;

    @SerializedName("quantity")
    public int mQuantity;

    @SerializedName("rewardType")
    public String mRewardType;

    @SerializedName("subtotal")
    public double mSubtotal;

    @SerializedName("total")
    public double mTotal;

    @SerializedName("variants")
    public List<q> mVariants;

    @SerializedName("meta")
    public in.swiggy.android.tejas.feature.order.legacy.model.g meta;

    public final HashMap a() {
        HashMap map = new HashMap();
        if (this.mAddons != null) {
            for (int i2 = 0; i2 < this.mAddons.size(); i2++) {
                i iVar = this.mAddons.get(i2);
                String str = iVar.mGroupId;
                if (map.containsKey(str)) {
                    List list = (List) map.get(str);
                    Addon addon = new Addon();
                    addon.mId = iVar.mChoiceId;
                    addon.mName = iVar.mName;
                    addon.mPrice = iVar.mPrice * 100.0d;
                    list.add(addon);
                    map.put(str, list);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Addon addon2 = new Addon();
                    addon2.mId = iVar.mChoiceId;
                    addon2.mName = iVar.mName;
                    addon2.mPrice = iVar.mPrice * 100.0d;
                    arrayList.add(addon2);
                    map.put(str, arrayList);
                }
            }
        }
        return map;
    }

    public final MenuItem b() {
        MenuItem menuItem = new MenuItem();
        menuItem.mId = String.valueOf(this.mId);
        double d2 = this.mSubtotal;
        try {
            List<i> list = this.mAddons;
            if (list != null) {
                Iterator<i> it = list.iterator();
                while (it.hasNext()) {
                    d2 -= it.next().mPrice;
                }
            }
            List<q> list2 = this.mVariants;
            if (list2 != null) {
                Iterator<q> it2 = list2.iterator();
                while (it2.hasNext()) {
                    d2 -= it2.next().mPrice;
                }
            }
        } catch (Exception unused) {
        }
        menuItem.D(d2 * 100.0d);
        menuItem.mIsVeg = Boolean.TRUE.equals(e());
        menuItem.mPackageCharges = this.mPackingCharges * 100.0d;
        menuItem.mName = this.mMenuItemName;
        menuItem.mRewardType = this.mRewardType;
        return menuItem;
    }

    public final HashMap c() {
        HashMap map = new HashMap();
        if (this.mVariants != null) {
            for (int i2 = 0; i2 < this.mVariants.size(); i2++) {
                q qVar = this.mVariants.get(i2);
                String str = qVar.mGroupId;
                if (!map.containsKey(str)) {
                    Variation variation = new Variation();
                    variation.mId = qVar.mVariationId;
                    variation.mName = qVar.mName;
                    variation.mPrice = qVar.mPrice;
                    map.put(str, variation);
                }
            }
        }
        return map;
    }

    public final String d() {
        String str;
        MenuAttributes menuAttributes = this.itemAttributes;
        if (menuAttributes != null && (str = menuAttributes.vegClassifier) != null && !str.isEmpty()) {
            return this.itemAttributes.vegClassifier;
        }
        if (e() == null) {
            return "";
        }
        return e().booleanValue() ? MenuItem.VEG : MenuItem.NON_VEG;
    }

    public final Boolean e() {
        String str = this.mIsVeg;
        if (str != null && !str.isEmpty()) {
            try {
                boolean z = true;
                if (Integer.parseInt(this.mIsVeg) != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
