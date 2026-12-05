package in.swiggy.android.tejas.oldapi.models.feedback;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    @SerializedName("delivery_negative")
    public List<b> mDeliveryNegativeOptions;

    @SerializedName("delivery_positive")
    public List<b> mDeliveryPositiveOptions;

    @SerializedName("food_negative")
    public List<b> mFoodNegativeOptions;

    @SerializedName("food_positive")
    public List<b> mFoodPositiveOptions;

    public final String toString() {
        return m.t().c(this);
    }
}
