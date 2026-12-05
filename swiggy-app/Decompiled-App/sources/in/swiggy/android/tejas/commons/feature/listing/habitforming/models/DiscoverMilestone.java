package in.swiggy.android.tejas.commons.feature.listing.habitforming.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/DiscoverMilestone;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/MilestoneState;", "status", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/MilestoneState;", "e", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/MilestoneState;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationInfo;", "animationInfo", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationInfo;", "b", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationInfo;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "calloutInfo", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "c", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "additionalCalloutInfo", "a", "", "hashCode", "I", "getHashCode", "()I", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DiscoverMilestone implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DiscoverMilestone> CREATOR = new a();

    @SerializedName("additionalCallout")
    private final Callout additionalCalloutInfo;

    @SerializedName("animationInfo")
    @NotNull
    private final AnimationInfo animationInfo;

    @SerializedName("callout")
    @NotNull
    private final Callout calloutInfo;

    @SerializedName("hashCode")
    private final int hashCode;

    @SerializedName("state")
    @NotNull
    private final MilestoneState status;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            MilestoneState milestoneStateValueOf = MilestoneState.valueOf(parcel.readString());
            AnimationInfo animationInfoCreateFromParcel = AnimationInfo.CREATOR.createFromParcel(parcel);
            Parcelable.Creator<Callout> creator = Callout.CREATOR;
            return new DiscoverMilestone(milestoneStateValueOf, animationInfoCreateFromParcel, creator.createFromParcel(parcel), parcel.readInt() == 0 ? null : creator.createFromParcel(parcel), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DiscoverMilestone[i2];
        }
    }

    public DiscoverMilestone(MilestoneState milestoneState, AnimationInfo animationInfo, Callout callout, Callout callout2, int i2) {
        milestoneState.getClass();
        animationInfo.getClass();
        callout.getClass();
        this.status = milestoneState;
        this.animationInfo = animationInfo;
        this.calloutInfo = callout;
        this.additionalCalloutInfo = callout2;
        this.hashCode = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Callout getAdditionalCalloutInfo() {
        return this.additionalCalloutInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AnimationInfo getAnimationInfo() {
        return this.animationInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Callout getCalloutInfo() {
        return this.calloutInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final MilestoneState getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoverMilestone)) {
            return false;
        }
        DiscoverMilestone discoverMilestone = (DiscoverMilestone) obj;
        return this.status == discoverMilestone.status && Intrinsics.e(this.animationInfo, discoverMilestone.animationInfo) && Intrinsics.e(this.calloutInfo, discoverMilestone.calloutInfo) && Intrinsics.e(this.additionalCalloutInfo, discoverMilestone.additionalCalloutInfo) && this.hashCode == discoverMilestone.hashCode;
    }

    public final int hashCode() {
        int iHashCode = (this.calloutInfo.hashCode() + ((this.animationInfo.hashCode() + (this.status.hashCode() * 31)) * 31)) * 31;
        Callout callout = this.additionalCalloutInfo;
        return Integer.hashCode(this.hashCode) + ((iHashCode + (callout == null ? 0 : callout.hashCode())) * 31);
    }

    public final String toString() {
        MilestoneState milestoneState = this.status;
        AnimationInfo animationInfo = this.animationInfo;
        Callout callout = this.calloutInfo;
        Callout callout2 = this.additionalCalloutInfo;
        int i2 = this.hashCode;
        StringBuilder sb = new StringBuilder("DiscoverMilestone(status=");
        sb.append(milestoneState);
        sb.append(", animationInfo=");
        sb.append(animationInfo);
        sb.append(", calloutInfo=");
        sb.append(callout);
        sb.append(", additionalCalloutInfo=");
        sb.append(callout2);
        sb.append(", hashCode=");
        return l.r(sb, i2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.status.name());
        this.animationInfo.writeToParcel(parcel, i2);
        this.calloutInfo.writeToParcel(parcel, i2);
        Callout callout = this.additionalCalloutInfo;
        if (callout == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            callout.writeToParcel(parcel, i2);
        }
        parcel.writeInt(this.hashCode);
    }
}
