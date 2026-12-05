package in.swiggy.android.tejas.commons.oldapi.models.reorder;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.compose.screen.host.o6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/reorder/a;", "", "<init>", "()V", "Lin/swiggy/android/tejas/commons/oldapi/models/reorder/c;", "restaurant", "Lin/swiggy/android/tejas/commons/oldapi/models/reorder/c;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/reorder/c;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/reorder/b;", "restaurantItemList", "Ljava/util/List;", "b", "()Ljava/util/List;", "", "totalPrice", "Ljava/lang/String;", "getTotalPrice", "()Ljava/lang/String;", "", "showPrice", "Z", "getShowPrice", "()Z", "ratingText", "getRatingText", "mealSlotString", "getMealSlotString", "cartType", "getCartType", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @NotNull
    public static final String CAFE_ORDER = "cafe";

    @SerializedName("cartType")
    private final String cartType;

    @SerializedName("mealSlotString")
    private final String mealSlotString;

    @SerializedName("lastCartRatingString")
    private final String ratingText;

    @SerializedName("restaurant")
    private final c restaurant;

    @SerializedName("restaurantItemList")
    private final List<b> restaurantItemList;

    @SerializedName("showPrice")
    private final boolean showPrice;

    @SerializedName("totalPrice")
    private final String totalPrice;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getRestaurant() {
        return this.restaurant;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getRestaurantItemList() {
        return this.restaurantItemList;
    }

    public final boolean c() {
        String strO;
        String str = this.cartType;
        if (str == null || (strO = o6.o(str)) == null) {
            strO = "";
        }
        return CAFE_ORDER.equals(strO);
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
