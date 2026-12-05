package in.swiggy.android.tejas.feature.order.history.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import in.swiggy.android.tejas.oldapi.models.order.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/order/history/model/b$a;", "Lin/swiggy/android/tejas/feature/order/history/model/b;", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "", "rating", "I", "getRating", "()I", "", "rateAll", "Z", "getRateAll", "()Z", EntityTileTextContainer.TITLE, "getTitle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a extends b {

        @SerializedName("rateAll")
        private final boolean rateAll;

        @SerializedName("rating")
        private final int rating;

        @SerializedName("ratingTitle")
        @NotNull
        private final String title;

        @SerializedName("ratingType")
        @NotNull
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i2, String str, String str2, boolean z) {
            super(0);
            str.getClass();
            str2.getClass();
            this.type = str;
            this.rating = i2;
            this.rateAll = z;
            this.title = str2;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.order.history.model.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/order/history/model/b$b;", "Lin/swiggy/android/tejas/feature/order/history/model/b;", "", "Lin/swiggy/android/tejas/oldapi/models/order/OrderItem;", "orderItems", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lin/swiggy/android/tejas/oldapi/models/order/l;", "mealItems", "a", "", "restaurantCoverImage", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class C0118b extends b {

        @SerializedName("mealItems")
        private final List<l> mealItems;

        @SerializedName("orderItems")
        private final List<OrderItem> orderItems;

        @SerializedName("restaurant_cover_image_id")
        private final String restaurantCoverImage;

        public C0118b(ArrayList arrayList, ArrayList arrayList2, String str) {
            super(0);
            this.orderItems = arrayList;
            this.mealItems = arrayList2;
            this.restaurantCoverImage = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getMealItems() {
            return this.mealItems;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getOrderItems() {
            return this.orderItems;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getRestaurantCoverImage() {
            return this.restaurantCoverImage;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/order/history/model/b$c;", "Lin/swiggy/android/tejas/feature/order/history/model/b;", "", "compositeRefundId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class c extends b {

        @SerializedName("compositeRefundId")
        @NotNull
        private final String compositeRefundId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            str.getClass();
            this.compositeRefundId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCompositeRefundId() {
            return this.compositeRefundId;
        }
    }

    public /* synthetic */ b(int i2) {
        this();
    }

    private b() {
    }
}
