package in.swiggy.android.tejas.feature.relevance.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/b;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", "restaurantParentId", "getRestaurantParentId", "itemId", "getItemId", "itemParentId", "getItemParentId", "", "vegFilterApplied", "Z", "getVegFilterApplied", "()Z", "", "cartItemsToExclude", "Ljava/util/List;", "getCartItemsToExclude", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("cart_items_to_exclude")
    private final List<String> cartItemsToExclude;

    @SerializedName("item_id")
    @NotNull
    private final String itemId;

    @SerializedName("item_parent_id")
    private final String itemParentId;

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    @NotNull
    private final String restaurantId;

    @SerializedName("restaurant_parent_id")
    private final String restaurantParentId;

    @SerializedName("veg_filter_applied")
    private final boolean vegFilterApplied;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.restaurantId, bVar.restaurantId) && Intrinsics.e(this.restaurantParentId, bVar.restaurantParentId) && Intrinsics.e(this.itemId, bVar.itemId) && Intrinsics.e(this.itemParentId, bVar.itemParentId) && this.vegFilterApplied == bVar.vegFilterApplied && Intrinsics.e(this.cartItemsToExclude, bVar.cartItemsToExclude);
    }

    public final int hashCode() {
        int iHashCode = this.restaurantId.hashCode() * 31;
        String str = this.restaurantParentId;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.itemId);
        String str2 = this.itemParentId;
        int iC = w.c((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.vegFilterApplied);
        List<String> list = this.cartItemsToExclude;
        return iC + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.restaurantId;
        String str2 = this.restaurantParentId;
        String str3 = this.itemId;
        String str4 = this.itemParentId;
        boolean z = this.vegFilterApplied;
        List<String> list = this.cartItemsToExclude;
        StringBuilder sbW = w.w("DishCrossSellRequestBody(restaurantId=", str, ", restaurantParentId=", str2, ", itemId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", itemParentId=", str4, ", vegFilterApplied=");
        sbW.append(z);
        sbW.append(", cartItemsToExclude=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }
}
