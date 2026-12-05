package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b0 {

    @SerializedName("filters")
    public in.swiggy.android.tejas.commons.oldapi.models.restaurant.b filterData;

    @SerializedName("blocking_popup")
    public in.swiggy.android.tejas.oldapi.models.popup.a mBLockingPopUp;

    @SerializedName("show_notify_me_banner")
    public boolean mShowNotifyButton;

    @SerializedName("page_index")
    public int pageIndex;

    @SerializedName("pages")
    public int pages;

    @SerializedName("rest_list")
    public List<in.swiggy.android.tejas.commons.oldapi.models.restaurant.k> mRestaurantCategoryList = new ArrayList();

    @SerializedName("banner_message")
    public String mBannerMessage = null;

    @SerializedName("carousel")
    public List<in.swiggy.android.tejas.oldapi.models.c> mCarouselItems = new ArrayList();
    private transient List<Restaurant> mRestaurantList = null;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
