package in.swiggy.android.tejas.feature.menu;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/FlowContext;", "Landroid/os/Parcelable;", "", "type", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "", "startTime", "J", "c", "()J", "endTime", "a", "offsetTime", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FlowContext implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FlowContext> CREATOR = new a();

    @SerializedName("end_time")
    private final long endTime;

    @SerializedName("offset_time")
    private final Long offsetTime;

    @SerializedName("start_time")
    private final long startTime;

    @SerializedName("type")
    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FlowContext(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new FlowContext[i2];
        }
    }

    public FlowContext(String str, long j2, long j3, Long l2) {
        str.getClass();
        this.type = str;
        this.startTime = j2;
        this.endTime = j3;
        this.offsetTime = l2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getOffsetTime() {
        return this.offsetTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowContext)) {
            return false;
        }
        FlowContext flowContext = (FlowContext) obj;
        return Intrinsics.e(this.type, flowContext.type) && this.startTime == flowContext.startTime && this.endTime == flowContext.endTime && Intrinsics.e(this.offsetTime, flowContext.offsetTime);
    }

    public final int hashCode() {
        int iC = l.c(l.c(this.type.hashCode() * 31, 31, this.startTime), 31, this.endTime);
        Long l2 = this.offsetTime;
        return iC + (l2 == null ? 0 : l2.hashCode());
    }

    public final String toString() {
        String str = this.type;
        long j2 = this.startTime;
        long j3 = this.endTime;
        Long l2 = this.offsetTime;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "FlowContext(type=", str, ", startTime=");
        l.C(j3, ", endTime=", ", offsetTime=", sbO);
        sbO.append(l2);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.type);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        Long l2 = this.offsetTime;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
    }
}
