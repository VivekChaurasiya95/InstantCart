package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/s;", "", "", "collectionId", "Ljava/lang/String;", "getCollectionId", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "cityId", "getCityId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class s {

    @SerializedName("collection_id")
    private final String collectionId = "";

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    private final String restaurantId = "";

    @SerializedName("city_id")
    private final String cityId = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.collectionId, sVar.collectionId) && Intrinsics.e(this.restaurantId, sVar.restaurantId) && Intrinsics.e(this.cityId, sVar.cityId);
    }

    public final int hashCode() {
        String str = this.collectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.restaurantId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cityId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.collectionId;
        String str2 = this.restaurantId;
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("CtaMeta(collectionId=", str, ", restaurantId=", str2, ", cityId="), this.cityId, ")");
    }
}
