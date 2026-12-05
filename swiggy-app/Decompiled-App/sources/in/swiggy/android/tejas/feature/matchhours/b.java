package in.swiggy.android.tejas.feature.matchhours;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/matchhours/b;", "", "", "live", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "", "offerEndTimeSeconds", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "", EntityTileTextContainer.EVENT_NAME, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("live")
    private final Boolean live = null;

    @SerializedName("offer_end_time_seconds")
    private final Long offerEndTimeSeconds = null;

    @SerializedName("event_name")
    private final String eventName = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getOfferEndTimeSeconds() {
        return this.offerEndTimeSeconds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.live, bVar.live) && Intrinsics.e(this.offerEndTimeSeconds, bVar.offerEndTimeSeconds) && Intrinsics.e(this.eventName, bVar.eventName);
    }

    public final int hashCode() {
        Boolean bool = this.live;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l2 = this.offerEndTimeSeconds;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.eventName;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.live;
        Long l2 = this.offerEndTimeSeconds;
        String str = this.eventName;
        StringBuilder sb = new StringBuilder("EventStatus(live=");
        sb.append(bool);
        sb.append(", offerEndTimeSeconds=");
        sb.append(l2);
        sb.append(", eventName=");
        return l.v(sb, str, ")");
    }
}
