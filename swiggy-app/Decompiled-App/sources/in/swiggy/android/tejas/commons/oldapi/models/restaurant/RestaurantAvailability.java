package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class RestaurantAvailability implements Serializable {

    @SerializedName("restaurantClosedMeta")
    public InActiveMeta inActiveMeta;

    @SerializedName("inSlot")
    public boolean inSlot;

    @SerializedName("opened")
    public boolean isOpen;

    @SerializedName("nextCloseMessage")
    public String nextCloseMessage;

    @SerializedName("nextCloseTime")
    public String nextCloseTime;

    @SerializedName("nextOpenMessage")
    public String nextOpenMessage;

    @SerializedName("nextOpenTimeMessage")
    public String nextOpenTimeMessage;

    public final String toString() {
        return m.t().c(this);
    }
}
