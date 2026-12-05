package in.swiggy.android.tejas.feature.matchhours;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/matchhours/c;", "", "", "isMatchLive", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "", "sixHitEndTime", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE)
    private final String eventType;

    @SerializedName("is_match_live")
    private final Boolean isMatchLive;

    @SerializedName("offer_end_time_seconds")
    private final Long sixHitEndTime;

    public c(Boolean bool, Long l2, String str) {
        this.isMatchLive = bool;
        this.sixHitEndTime = l2;
        this.eventType = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getSixHitEndTime() {
        return this.sixHitEndTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIsMatchLive() {
        return this.isMatchLive;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.isMatchLive, cVar.isMatchLive) && Intrinsics.e(this.sixHitEndTime, cVar.sixHitEndTime) && Intrinsics.e(this.eventType, cVar.eventType);
    }

    public final int hashCode() {
        Boolean bool = this.isMatchLive;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l2 = this.sixHitEndTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.eventType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.isMatchLive;
        Long l2 = this.sixHitEndTime;
        String str = this.eventType;
        StringBuilder sb = new StringBuilder("MatchHourPollData(isMatchLive=");
        sb.append(bool);
        sb.append(", sixHitEndTime=");
        sb.append(l2);
        sb.append(", eventType=");
        return l.v(sb, str, ")");
    }

    public c() {
        this(null, null, null);
    }
}
