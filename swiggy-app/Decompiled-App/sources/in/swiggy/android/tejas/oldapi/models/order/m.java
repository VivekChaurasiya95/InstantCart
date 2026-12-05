package in.swiggy.android.tejas.oldapi.models.order;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    public List<OrderItem> mGroupMealItems = new ArrayList(1);

    @SerializedName("groupId")
    public String mMealGroupId;
}
