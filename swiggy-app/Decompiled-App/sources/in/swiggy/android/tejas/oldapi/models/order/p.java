package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/p;", "", "Lin/swiggy/android/tejas/oldapi/models/order/o;", "restaurantRating", "Lin/swiggy/android/tejas/oldapi/models/order/o;", "c", "()Lin/swiggy/android/tejas/oldapi/models/order/o;", "deliveryRating", "b", "", "assetId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class p {

    @SerializedName("asset_id")
    private final String assetId;

    @SerializedName("delivery_rating")
    private final o deliveryRating;

    @SerializedName("restaurant_rating")
    private final o restaurantRating;

    public p(o oVar, o oVar2, String str) {
        this.restaurantRating = oVar;
        this.deliveryRating = oVar2;
        this.assetId = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final o getDeliveryRating() {
        return this.deliveryRating;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final o getRestaurantRating() {
        return this.restaurantRating;
    }
}
