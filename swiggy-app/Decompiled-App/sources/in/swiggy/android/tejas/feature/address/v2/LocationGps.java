package in.swiggy.android.tejas.feature.address.v2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.facebook.appevents.j;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\rJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\rHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/feature/address/v2/LocationGps;", "Landroid/os/Parcelable;", "attempts", "", "interval", "accuracy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttempts", "()Ljava/lang/String;", "getInterval", "getAccuracy", "getLocAttempts", "", "getLocInterval", "", "getLocAccuracy", "", "toString", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocationGps implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LocationGps> CREATOR = new a();

    @NotNull
    private final String accuracy;

    @NotNull
    private final String attempts;

    @NotNull
    private final String interval;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LocationGps(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new LocationGps[i2];
        }
    }

    public /* synthetic */ LocationGps(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "1" : str, (i2 & 2) != 0 ? "0" : str2, (i2 & 4) != 0 ? "-1" : str3);
    }

    public static /* synthetic */ LocationGps copy$default(LocationGps locationGps, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = locationGps.attempts;
        }
        if ((i2 & 2) != 0) {
            str2 = locationGps.interval;
        }
        if ((i2 & 4) != 0) {
            str3 = locationGps.accuracy;
        }
        return locationGps.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttempts() {
        return this.attempts;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInterval() {
        return this.interval;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccuracy() {
        return this.accuracy;
    }

    @NotNull
    public final LocationGps copy(@NotNull String attempts, @NotNull String interval, @NotNull String accuracy) {
        attempts.getClass();
        interval.getClass();
        accuracy.getClass();
        return new LocationGps(attempts, interval, accuracy);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationGps)) {
            return false;
        }
        LocationGps locationGps = (LocationGps) other;
        return Intrinsics.e(this.attempts, locationGps.attempts) && Intrinsics.e(this.interval, locationGps.interval) && Intrinsics.e(this.accuracy, locationGps.accuracy);
    }

    @NotNull
    public final String getAccuracy() {
        return this.accuracy;
    }

    @NotNull
    public final String getAttempts() {
        return this.attempts;
    }

    @NotNull
    public final String getInterval() {
        return this.interval;
    }

    public final float getLocAccuracy() {
        return j.R(-1.0f, this.accuracy);
    }

    public final int getLocAttempts() {
        Integer numValueOf = Integer.valueOf(j.S(1, this.attempts));
        if (numValueOf.intValue() < 1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1;
    }

    public final long getLocInterval() {
        Long lValueOf = Long.valueOf((long) (j.R(1.0f, this.interval) * 1000.0f));
        if (lValueOf.longValue() < 1000) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 1000L;
    }

    public int hashCode() {
        return this.accuracy.hashCode() + w.b(this.attempts.hashCode() * 31, 31, this.interval);
    }

    @NotNull
    public String toString() {
        return "LocationGps (Attempts=" + getLocAttempts() + " Interval=" + getLocInterval() + " Accuracy=" + getLocAccuracy() + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.attempts);
        dest.writeString(this.interval);
        dest.writeString(this.accuracy);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocationGps(@NotNull String str) {
        this(str, null, null, 6, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocationGps(@NotNull String str, @NotNull String str2) {
        this(str, str2, null, 4, null);
        str.getClass();
        str2.getClass();
    }

    public LocationGps(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.attempts = str;
        this.interval = str2;
        this.accuracy = str3;
    }

    public LocationGps() {
        this(null, null, null, 7, null);
    }
}
