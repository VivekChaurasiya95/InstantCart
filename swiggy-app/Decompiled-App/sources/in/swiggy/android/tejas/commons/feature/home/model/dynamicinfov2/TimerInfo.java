package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/TimerInfo;", "Landroid/os/Parcelable;", "endTime", "", "endAction", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;)V", "getEndTime", "()Ljava/lang/String;", "getEndAction", "()Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/EndAction;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TimerInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TimerInfo> CREATOR = new Creator();

    @NotNull
    private final EndAction endAction;

    @NotNull
    private final String endTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<TimerInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TimerInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TimerInfo(parcel.readString(), (EndAction) parcel.readParcelable(TimerInfo.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TimerInfo[] newArray(int i2) {
            return new TimerInfo[i2];
        }
    }

    public TimerInfo(@NotNull String str, @NotNull EndAction endAction) {
        str.getClass();
        endAction.getClass();
        this.endTime = str;
        this.endAction = endAction;
    }

    public static /* synthetic */ TimerInfo copy$default(TimerInfo timerInfo, String str, EndAction endAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = timerInfo.endTime;
        }
        if ((i2 & 2) != 0) {
            endAction = timerInfo.endAction;
        }
        return timerInfo.copy(str, endAction);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EndAction getEndAction() {
        return this.endAction;
    }

    @NotNull
    public final TimerInfo copy(@NotNull String endTime, @NotNull EndAction endAction) {
        endTime.getClass();
        endAction.getClass();
        return new TimerInfo(endTime, endAction);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimerInfo)) {
            return false;
        }
        TimerInfo timerInfo = (TimerInfo) other;
        return Intrinsics.e(this.endTime, timerInfo.endTime) && Intrinsics.e(this.endAction, timerInfo.endAction);
    }

    @NotNull
    public final EndAction getEndAction() {
        return this.endAction;
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    public int hashCode() {
        return this.endAction.hashCode() + (this.endTime.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "TimerInfo(endTime=" + this.endTime + ", endAction=" + this.endAction + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.endTime);
        dest.writeParcelable(this.endAction, flags);
    }
}
