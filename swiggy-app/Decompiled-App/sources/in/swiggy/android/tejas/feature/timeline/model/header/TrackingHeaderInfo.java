package in.swiggy.android.tejas.feature.timeline.model.header;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/header/TrackingHeaderInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInstruction;", "instruction", "Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInstruction;", "a", "()Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInstruction;", "setInstruction", "(Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInstruction;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackingHeaderInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TrackingHeaderInfo> CREATOR = new a();

    @SerializedName("instruction")
    private HeaderInstruction instruction;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TrackingHeaderInfo(parcel.readInt() == 0 ? null : HeaderInstruction.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TrackingHeaderInfo[i2];
        }
    }

    public TrackingHeaderInfo(HeaderInstruction headerInstruction) {
        this.instruction = headerInstruction;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HeaderInstruction getInstruction() {
        return this.instruction;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TrackingHeaderInfo) && Intrinsics.e(this.instruction, ((TrackingHeaderInfo) obj).instruction);
    }

    public final int hashCode() {
        HeaderInstruction headerInstruction = this.instruction;
        if (headerInstruction == null) {
            return 0;
        }
        return headerInstruction.hashCode();
    }

    public final String toString() {
        return "TrackingHeaderInfo(instruction=" + this.instruction + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        HeaderInstruction headerInstruction = this.instruction;
        if (headerInstruction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            headerInstruction.writeToParcel(parcel, i2);
        }
    }

    public TrackingHeaderInfo() {
        this(null);
    }
}
