package in.swiggy.android.tejas.commons.feature.listing.habitforming.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/DiscoverMilestonesWidget;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/DiscoverMilestone;", "discoverMilestones", "Ljava/util/List;", "e", "()Ljava/util/List;", "", "numberOfMilestones", "I", "f", "()I", "currentStateIndex", "c", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "callout", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "b", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/CriteriaUnlockNextMilestone;", "criteriaUnlockNextMilestone", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/CriteriaUnlockNextMilestone;", "getCriteriaUnlockNextMilestone", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/CriteriaUnlockNextMilestone;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationType;", "animationType", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationType;", "a", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationType;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/MilestonesWidgetType;", "viewType", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/MilestonesWidgetType;", "g", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/MilestonesWidgetType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DiscoverMilestonesWidget implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DiscoverMilestonesWidget> CREATOR = new a();

    @SerializedName("animationType")
    @NotNull
    private final AnimationType animationType;

    @SerializedName("callout")
    @NotNull
    private final Callout callout;

    @SerializedName("criteriaUnlockNextMilestone")
    private final CriteriaUnlockNextMilestone criteriaUnlockNextMilestone;

    @SerializedName("currentStateIndex")
    private final int currentStateIndex;

    @SerializedName("milestones")
    @NotNull
    private final List<DiscoverMilestone> discoverMilestones;

    @SerializedName("totalOrdersRequired")
    private final int numberOfMilestones;

    @SerializedName("viewType")
    @NotNull
    private final MilestonesWidgetType viewType;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = h.a(DiscoverMilestone.CREATOR, parcel, arrayList, iA, 1);
            }
            return new DiscoverMilestonesWidget(arrayList, parcel.readInt(), parcel.readInt(), Callout.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : CriteriaUnlockNextMilestone.CREATOR.createFromParcel(parcel), AnimationType.valueOf(parcel.readString()), MilestonesWidgetType.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DiscoverMilestonesWidget[i2];
        }
    }

    public DiscoverMilestonesWidget(ArrayList arrayList, int i2, int i3, Callout callout, CriteriaUnlockNextMilestone criteriaUnlockNextMilestone, AnimationType animationType, MilestonesWidgetType milestonesWidgetType) {
        callout.getClass();
        animationType.getClass();
        milestonesWidgetType.getClass();
        this.discoverMilestones = arrayList;
        this.numberOfMilestones = i2;
        this.currentStateIndex = i3;
        this.callout = callout;
        this.criteriaUnlockNextMilestone = criteriaUnlockNextMilestone;
        this.animationType = animationType;
        this.viewType = milestonesWidgetType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnimationType getAnimationType() {
        return this.animationType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Callout getCallout() {
        return this.callout;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCurrentStateIndex() {
        return this.currentStateIndex;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getDiscoverMilestones() {
        return this.discoverMilestones;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoverMilestonesWidget)) {
            return false;
        }
        DiscoverMilestonesWidget discoverMilestonesWidget = (DiscoverMilestonesWidget) obj;
        return Intrinsics.e(this.discoverMilestones, discoverMilestonesWidget.discoverMilestones) && this.numberOfMilestones == discoverMilestonesWidget.numberOfMilestones && this.currentStateIndex == discoverMilestonesWidget.currentStateIndex && Intrinsics.e(this.callout, discoverMilestonesWidget.callout) && Intrinsics.e(this.criteriaUnlockNextMilestone, discoverMilestonesWidget.criteriaUnlockNextMilestone) && this.animationType == discoverMilestonesWidget.animationType && this.viewType == discoverMilestonesWidget.viewType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getNumberOfMilestones() {
        return this.numberOfMilestones;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final MilestonesWidgetType getViewType() {
        return this.viewType;
    }

    public final int hashCode() {
        int iHashCode = (this.callout.hashCode() + l.b(this.currentStateIndex, l.b(this.numberOfMilestones, this.discoverMilestones.hashCode() * 31, 31), 31)) * 31;
        CriteriaUnlockNextMilestone criteriaUnlockNextMilestone = this.criteriaUnlockNextMilestone;
        return this.viewType.hashCode() + ((this.animationType.hashCode() + ((iHashCode + (criteriaUnlockNextMilestone == null ? 0 : criteriaUnlockNextMilestone.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "DiscoverMilestonesWidget(discoverMilestones=" + this.discoverMilestones + ", numberOfMilestones=" + this.numberOfMilestones + ", currentStateIndex=" + this.currentStateIndex + ", callout=" + this.callout + ", criteriaUnlockNextMilestone=" + this.criteriaUnlockNextMilestone + ", animationType=" + this.animationType + ", viewType=" + this.viewType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Iterator itR = x0.r(this.discoverMilestones, parcel);
        while (itR.hasNext()) {
            ((DiscoverMilestone) itR.next()).writeToParcel(parcel, i2);
        }
        parcel.writeInt(this.numberOfMilestones);
        parcel.writeInt(this.currentStateIndex);
        this.callout.writeToParcel(parcel, i2);
        CriteriaUnlockNextMilestone criteriaUnlockNextMilestone = this.criteriaUnlockNextMilestone;
        if (criteriaUnlockNextMilestone == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            criteriaUnlockNextMilestone.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.animationType.name());
        parcel.writeString(this.viewType.name());
    }
}
