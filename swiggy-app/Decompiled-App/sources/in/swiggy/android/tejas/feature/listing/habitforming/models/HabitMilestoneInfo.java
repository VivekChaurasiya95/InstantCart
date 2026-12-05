package in.swiggy.android.tejas.feature.listing.habitforming.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/habitforming/models/HabitMilestoneInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "callout", "Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "a", "()Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/Callout;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HabitMilestoneInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HabitMilestoneInfo> CREATOR = new a();

    @SerializedName("callout")
    private final Callout callout;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new HabitMilestoneInfo(parcel.readInt() == 0 ? null : Callout.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new HabitMilestoneInfo[i2];
        }
    }

    public HabitMilestoneInfo(Callout callout) {
        this.callout = callout;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Callout getCallout() {
        return this.callout;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HabitMilestoneInfo) && Intrinsics.e(this.callout, ((HabitMilestoneInfo) obj).callout);
    }

    public final int hashCode() {
        Callout callout = this.callout;
        if (callout == null) {
            return 0;
        }
        return callout.hashCode();
    }

    public final String toString() {
        return "HabitMilestoneInfo(callout=" + this.callout + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Callout callout = this.callout;
        if (callout == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            callout.writeToParcel(parcel, i2);
        }
    }

    public HabitMilestoneInfo() {
        this(null);
    }
}
