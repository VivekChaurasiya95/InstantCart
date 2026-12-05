package in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "Landroid/os/Parcelable;", "pixelSeenImpressionUrl", "", "pixelClickUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPixelSeenImpressionUrl", "()Ljava/lang/String;", "getPixelClickUrl", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThirdPartyAdsTracker implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ThirdPartyAdsTracker> CREATOR = new Creator();

    @SerializedName("pixelClickUrl")
    private final String pixelClickUrl;

    @SerializedName("pixelSeenUrl")
    private final String pixelSeenImpressionUrl;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ThirdPartyAdsTracker> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ThirdPartyAdsTracker createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ThirdPartyAdsTracker(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ThirdPartyAdsTracker[] newArray(int i2) {
            return new ThirdPartyAdsTracker[i2];
        }
    }

    public /* synthetic */ ThirdPartyAdsTracker(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ ThirdPartyAdsTracker copy$default(ThirdPartyAdsTracker thirdPartyAdsTracker, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = thirdPartyAdsTracker.pixelSeenImpressionUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = thirdPartyAdsTracker.pixelClickUrl;
        }
        return thirdPartyAdsTracker.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPixelSeenImpressionUrl() {
        return this.pixelSeenImpressionUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPixelClickUrl() {
        return this.pixelClickUrl;
    }

    @NotNull
    public final ThirdPartyAdsTracker copy(String pixelSeenImpressionUrl, String pixelClickUrl) {
        return new ThirdPartyAdsTracker(pixelSeenImpressionUrl, pixelClickUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThirdPartyAdsTracker)) {
            return false;
        }
        ThirdPartyAdsTracker thirdPartyAdsTracker = (ThirdPartyAdsTracker) other;
        return Intrinsics.e(this.pixelSeenImpressionUrl, thirdPartyAdsTracker.pixelSeenImpressionUrl) && Intrinsics.e(this.pixelClickUrl, thirdPartyAdsTracker.pixelClickUrl);
    }

    public final String getPixelClickUrl() {
        return this.pixelClickUrl;
    }

    public final String getPixelSeenImpressionUrl() {
        return this.pixelSeenImpressionUrl;
    }

    public int hashCode() {
        String str = this.pixelSeenImpressionUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pixelClickUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return l.q("ThirdPartyAdsTracker(pixelSeenImpressionUrl=", this.pixelSeenImpressionUrl, ", pixelClickUrl=", this.pixelClickUrl, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.pixelSeenImpressionUrl);
        dest.writeString(this.pixelClickUrl);
    }

    public ThirdPartyAdsTracker(String str, String str2) {
        this.pixelSeenImpressionUrl = str;
        this.pixelClickUrl = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyAdsTracker() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
