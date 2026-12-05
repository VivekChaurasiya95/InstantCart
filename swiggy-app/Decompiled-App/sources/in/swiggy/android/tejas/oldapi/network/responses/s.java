package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class s {

    @SerializedName("orders")
    public List<FeedbackOrder> mFeedbackOrderData;

    @SerializedName(HexAttribute.HEX_ATTR_THREAD_PRI)
    public int mPriority;

    public final ArrayList a() {
        List<FeedbackOrder> list = this.mFeedbackOrderData;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FeedbackOrder feedbackOrder : this.mFeedbackOrderData) {
            if (feedbackOrder.collect) {
                arrayList.add(feedbackOrder);
            }
        }
        return arrayList;
    }

    public final FeedbackOrder b() {
        ArrayList arrayListA = a();
        if (arrayListA == null || arrayListA.isEmpty()) {
            return null;
        }
        return (FeedbackOrder) a().get(0);
    }
}
