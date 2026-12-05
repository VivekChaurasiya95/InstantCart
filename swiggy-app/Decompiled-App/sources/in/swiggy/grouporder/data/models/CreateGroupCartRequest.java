package in.swiggy.grouporder.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/grouporder/data/models/CreateGroupCartRequest;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "b", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CreateGroupCartRequest implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    @NotNull
    private final String restaurantId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("user_id")
    @NotNull
    private final String userId;

    public CreateGroupCartRequest(String str, String str2) {
        str2.getClass();
        this.restaurantId = str;
        this.userId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateGroupCartRequest)) {
            return false;
        }
        CreateGroupCartRequest createGroupCartRequest = (CreateGroupCartRequest) obj;
        return Intrinsics.e(this.restaurantId, createGroupCartRequest.restaurantId) && Intrinsics.e(this.userId, createGroupCartRequest.userId);
    }

    public final int hashCode() {
        return this.userId.hashCode() + (this.restaurantId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("CreateGroupCartRequest(restaurantId=", this.restaurantId, ", userId=", this.userId, ")");
    }
}
