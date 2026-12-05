package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class RestaurantSla implements Serializable {
    public static final String NOT_SERVICEABLE = "NON_SERVICEABLE";
    public static final String SERVICEABLE = "SERVICEABLE";
    public static final String SERVICEABLE_WITH_BANNER = "SERVICEABLE_WITH_BANNER";

    @SerializedName("deliveryTime")
    public int deliveryTime;

    @SerializedName("iconType")
    public IconType iconType;

    @SerializedName("lastMileDistanceString")
    public String lastMileDistanceString;

    @SerializedName("lastMileTravel")
    public Float lastMileTravel;

    @SerializedName("longDistance")
    public String longDistance;

    @SerializedName("maxDeliveryTime")
    public int maxDeliveryTime;

    @SerializedName("minDeliveryTime")
    public int minDeliveryTime;

    @SerializedName("rainMode")
    public String rainMode;

    @SerializedName("serviceability")
    public String serviceability;

    @SerializedName("slaString")
    public String slaString;

    @SerializedName("zoneId")
    public int zoneId;

    public final boolean a() {
        IconType iconType = this.iconType;
        return iconType == IconType.ICON_TYPE_BOLT || iconType == IconType.BOLT;
    }

    public final String toString() {
        return m.t().c(this);
    }
}
