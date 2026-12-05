package in.swiggy.android.track.v4.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/track/v4/network/TrackDlmUpdateResponse;", "", "statusCode", "", "statusMessage", "", "data", "Lin/swiggy/android/track/v4/network/TrackDlmUpdateData;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/track/v4/network/TrackDlmUpdateData;)V", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatusMessage", "()Ljava/lang/String;", "getData", "()Lin/swiggy/android/track/v4/network/TrackDlmUpdateData;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/track/v4/network/TrackDlmUpdateData;)Lin/swiggy/android/track/v4/network/TrackDlmUpdateResponse;", "equals", "", "other", "hashCode", "toString", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackDlmUpdateResponse {
    public static final int $stable = 0;

    @SerializedName("data")
    private final TrackDlmUpdateData data;

    @SerializedName("status_code")
    private final Integer statusCode;

    @SerializedName("status_message")
    private final String statusMessage;

    public /* synthetic */ TrackDlmUpdateResponse(Integer num, String str, TrackDlmUpdateData trackDlmUpdateData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : trackDlmUpdateData);
    }

    public static /* synthetic */ TrackDlmUpdateResponse copy$default(TrackDlmUpdateResponse trackDlmUpdateResponse, Integer num, String str, TrackDlmUpdateData trackDlmUpdateData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = trackDlmUpdateResponse.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = trackDlmUpdateResponse.statusMessage;
        }
        if ((i2 & 4) != 0) {
            trackDlmUpdateData = trackDlmUpdateResponse.data;
        }
        return trackDlmUpdateResponse.copy(num, str, trackDlmUpdateData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TrackDlmUpdateData getData() {
        return this.data;
    }

    @NotNull
    public final TrackDlmUpdateResponse copy(Integer statusCode, String statusMessage, TrackDlmUpdateData data) {
        return new TrackDlmUpdateResponse(statusCode, statusMessage, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackDlmUpdateResponse)) {
            return false;
        }
        TrackDlmUpdateResponse trackDlmUpdateResponse = (TrackDlmUpdateResponse) other;
        return Intrinsics.e(this.statusCode, trackDlmUpdateResponse.statusCode) && Intrinsics.e(this.statusMessage, trackDlmUpdateResponse.statusMessage) && Intrinsics.e(this.data, trackDlmUpdateResponse.data);
    }

    public final TrackDlmUpdateData getData() {
        return this.data;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TrackDlmUpdateData trackDlmUpdateData = this.data;
        return iHashCode2 + (trackDlmUpdateData != null ? trackDlmUpdateData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TrackDlmUpdateResponse(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", data=" + this.data + ")";
    }

    public TrackDlmUpdateResponse(Integer num, String str, TrackDlmUpdateData trackDlmUpdateData) {
        this.statusCode = num;
        this.statusMessage = str;
        this.data = trackDlmUpdateData;
    }

    public TrackDlmUpdateResponse() {
        this(null, null, null, 7, null);
    }
}
