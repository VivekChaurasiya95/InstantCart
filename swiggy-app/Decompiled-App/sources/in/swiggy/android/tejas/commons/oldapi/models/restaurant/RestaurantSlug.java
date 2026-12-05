package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class RestaurantSlug implements Serializable {

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    public String mCity;

    @SerializedName("restaurant")
    public String mRestaurant;

    public final String a() {
        return this.mCity;
    }
}
