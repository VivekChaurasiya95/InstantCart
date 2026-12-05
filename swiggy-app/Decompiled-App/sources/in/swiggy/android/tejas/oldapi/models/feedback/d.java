package in.swiggy.android.tejas.oldapi.models.feedback;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    @SerializedName("common")
    public List<b> mCommon;

    @SerializedName("delivery")
    public List<b> mDelivery;

    @SerializedName("restaurant")
    public List<b> mRestaurants;

    public final String toString() {
        return m.t().c(this);
    }
}
