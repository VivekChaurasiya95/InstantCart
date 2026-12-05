package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class w0 {
    public String hashKey;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    public List<in.swiggy.android.tejas.commons.oldapi.models.cart.b> mGroupMealItems = new ArrayList(1);

    @SerializedName("groupName")
    public String mGroupName;

    @SerializedName("groupId")
    public String mMealGroupId;
}
