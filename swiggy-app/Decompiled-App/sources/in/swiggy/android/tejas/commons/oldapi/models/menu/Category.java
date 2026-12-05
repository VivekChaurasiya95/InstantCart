package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.cart.Discount;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Category implements Serializable {

    @SerializedName("ruleDiscount")
    public Discount mDiscount;

    @SerializedName("id")
    public int mId;

    @SerializedName("name")
    public String mName;

    @SerializedName("menu")
    public List<MenuItem> mMenuList = new ArrayList();

    @SerializedName("subCategories")
    public List<Category> mSubCategories = new ArrayList();
    public int mAppliedCategoryDiscountId = -1;
    public transient List<MenuItem> mFlattenedList = null;
    private transient LinkedHashMap<Category, List<MenuItem>> mRootCategoryCompleteMenu = new LinkedHashMap<>();

    public final String toString() {
        return "Category{mId=" + this.mId + "mName='" + this.mName + "', mMenuList=" + this.mMenuList + ", mSubCategories=" + this.mSubCategories + ", mTradeDiscount=" + this.mDiscount + '}';
    }
}
