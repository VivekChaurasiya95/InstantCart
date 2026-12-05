package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/IntermediateMarkerPoint;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/Location;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/timeline/model/Location;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/Location;", "setLocation", "(Lin/swiggy/android/tejas/feature/timeline/model/Location;)V", "Lin/swiggy/android/tejas/feature/timeline/model/Callout;", "callout", "Lin/swiggy/android/tejas/feature/timeline/model/Callout;", "a", "()Lin/swiggy/android/tejas/feature/timeline/model/Callout;", "setCallout", "(Lin/swiggy/android/tejas/feature/timeline/model/Callout;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IntermediateMarkerPoint implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<IntermediateMarkerPoint> CREATOR = new a();

    @SerializedName("callout")
    private Callout callout;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private Location location;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new IntermediateMarkerPoint(parcel.readInt() == 0 ? null : Location.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Callout.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new IntermediateMarkerPoint[i2];
        }
    }

    public IntermediateMarkerPoint(Location location, Callout callout) {
        this.location = location;
        this.callout = callout;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Callout getCallout() {
        return this.callout;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntermediateMarkerPoint)) {
            return false;
        }
        IntermediateMarkerPoint intermediateMarkerPoint = (IntermediateMarkerPoint) obj;
        return Intrinsics.e(this.location, intermediateMarkerPoint.location) && Intrinsics.e(this.callout, intermediateMarkerPoint.callout);
    }

    public final int hashCode() {
        Location location = this.location;
        int iHashCode = (location == null ? 0 : location.hashCode()) * 31;
        Callout callout = this.callout;
        return iHashCode + (callout != null ? callout.hashCode() : 0);
    }

    public final String toString() {
        return "IntermediateMarkerPoint(location=" + this.location + ", callout=" + this.callout + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Location location = this.location;
        if (location == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            location.writeToParcel(parcel, i2);
        }
        Callout callout = this.callout;
        if (callout == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            callout.writeToParcel(parcel, i2);
        }
    }

    public IntermediateMarkerPoint() {
        this(null, null);
    }
}
