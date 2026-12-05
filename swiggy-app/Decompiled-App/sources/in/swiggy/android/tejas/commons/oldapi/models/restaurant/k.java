package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    @SerializedName("displayType")
    public String mDisplayType;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mListTitle;

    @SerializedName("restaurants")
    public List<Restaurant> mRestaurants = new ArrayList();

    @SerializedName("type")
    public String mRestaurantsType;

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantList{mListTitle=");
        sb.append(this.mListTitle);
        sb.append("mDisplayType=");
        sb.append(this.mDisplayType);
        sb.append("mRestaurantsType=");
        sb.append(this.mRestaurantsType);
        sb.append("mRestaurants=");
        return androidx.activity.a.p(sb, this.mRestaurants, '}');
    }
}
