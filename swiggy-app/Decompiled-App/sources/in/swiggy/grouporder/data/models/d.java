package in.swiggy.grouporder.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lin/swiggy/grouporder/data/models/d;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "b", "getRestaurantName", EntityTileTextContainer.RX_NAME, "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    @NotNull
    private final String restaurantId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("restaurant_name")
    @NotNull
    private final String restaurantName;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.restaurantId, dVar.restaurantId) && Intrinsics.e(this.restaurantName, dVar.restaurantName);
    }

    public final int hashCode() {
        return this.restaurantName.hashCode() + (this.restaurantId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RestaurantDetails(restaurantId=", this.restaurantId, ", restaurantName=", this.restaurantName, ")");
    }
}
