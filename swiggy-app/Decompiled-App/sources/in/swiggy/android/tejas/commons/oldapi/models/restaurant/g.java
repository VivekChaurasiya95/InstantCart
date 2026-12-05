package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    @SerializedName("categoryId")
    public String mCategoryId;

    @SerializedName("categoryName")
    public String mCategoryName;

    @SerializedName("id")
    public String mId;

    @SerializedName("name")
    public String mName;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    public List<MenuItem> menuItems = new ArrayList();

    public final String toString() {
        return m.t().c(this);
    }
}
