package in.swiggy.android.tejas.feature.timeline.model.header;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/header/TimelineHeaderInfo;", "timelineHeader", "Lin/swiggy/android/tejas/feature/timeline/model/header/TimelineHeaderInfo;", "a", "()Lin/swiggy/android/tejas/feature/timeline/model/header/TimelineHeaderInfo;", "setTimelineHeader", "(Lin/swiggy/android/tejas/feature/timeline/model/header/TimelineHeaderInfo;)V", "Lin/swiggy/android/tejas/feature/timeline/model/header/TrackingHeaderInfo;", "trackingHeader", "Lin/swiggy/android/tejas/feature/timeline/model/header/TrackingHeaderInfo;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/header/TrackingHeaderInfo;", "setTrackingHeader", "(Lin/swiggy/android/tejas/feature/timeline/model/header/TrackingHeaderInfo;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HeaderInfo> CREATOR = new a();

    @SerializedName("timelineHeader")
    private TimelineHeaderInfo timelineHeader;

    @SerializedName("trackingHeader")
    private TrackingHeaderInfo trackingHeader;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new HeaderInfo(parcel.readInt() == 0 ? null : TimelineHeaderInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TrackingHeaderInfo.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new HeaderInfo[i2];
        }
    }

    public HeaderInfo(TimelineHeaderInfo timelineHeaderInfo, TrackingHeaderInfo trackingHeaderInfo) {
        this.timelineHeader = timelineHeaderInfo;
        this.trackingHeader = trackingHeaderInfo;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TimelineHeaderInfo getTimelineHeader() {
        return this.timelineHeader;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TrackingHeaderInfo getTrackingHeader() {
        return this.trackingHeader;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderInfo)) {
            return false;
        }
        HeaderInfo headerInfo = (HeaderInfo) obj;
        return Intrinsics.e(this.timelineHeader, headerInfo.timelineHeader) && Intrinsics.e(this.trackingHeader, headerInfo.trackingHeader);
    }

    public final int hashCode() {
        TimelineHeaderInfo timelineHeaderInfo = this.timelineHeader;
        int iHashCode = (timelineHeaderInfo == null ? 0 : timelineHeaderInfo.hashCode()) * 31;
        TrackingHeaderInfo trackingHeaderInfo = this.trackingHeader;
        return iHashCode + (trackingHeaderInfo != null ? trackingHeaderInfo.hashCode() : 0);
    }

    public final String toString() {
        return "HeaderInfo(timelineHeader=" + this.timelineHeader + ", trackingHeader=" + this.trackingHeader + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        TimelineHeaderInfo timelineHeaderInfo = this.timelineHeader;
        if (timelineHeaderInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            timelineHeaderInfo.writeToParcel(parcel, i2);
        }
        TrackingHeaderInfo trackingHeaderInfo = this.trackingHeader;
        if (trackingHeaderInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            trackingHeaderInfo.writeToParcel(parcel, i2);
        }
    }

    public HeaderInfo() {
        this(null, null);
    }
}
