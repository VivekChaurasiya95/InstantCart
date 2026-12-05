package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/Buffer;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TimeRemaining;", "timeRemaining", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TimeRemaining;", "getTimeRemaining", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/TimeRemaining;", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "initialCounterValue", "getInitialCounterValue", "", "showText", "Ljava/lang/Boolean;", "getShowText", "()Ljava/lang/Boolean;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Buffer implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Buffer> CREATOR = new a();

    @SerializedName("initial_counter_value")
    private final TimeRemaining initialCounterValue;

    @SerializedName("show_text")
    private final Boolean showText;

    @SerializedName("time_remaining")
    @NotNull
    private final TimeRemaining timeRemaining;

    @SerializedName("type")
    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            Parcelable.Creator<TimeRemaining> creator = TimeRemaining.CREATOR;
            TimeRemaining timeRemainingCreateFromParcel = creator.createFromParcel(parcel);
            String string = parcel.readString();
            Boolean boolValueOf = null;
            TimeRemaining timeRemainingCreateFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Buffer(timeRemainingCreateFromParcel, string, timeRemainingCreateFromParcel2, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Buffer[i2];
        }
    }

    public Buffer(TimeRemaining timeRemaining, String str, TimeRemaining timeRemaining2, Boolean bool) {
        timeRemaining.getClass();
        str.getClass();
        this.timeRemaining = timeRemaining;
        this.type = str;
        this.initialCounterValue = timeRemaining2;
        this.showText = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        return Intrinsics.e(this.timeRemaining, buffer.timeRemaining) && Intrinsics.e(this.type, buffer.type) && Intrinsics.e(this.initialCounterValue, buffer.initialCounterValue) && Intrinsics.e(this.showText, buffer.showText);
    }

    public final int hashCode() {
        int iB = w.b(this.timeRemaining.hashCode() * 31, 31, this.type);
        TimeRemaining timeRemaining = this.initialCounterValue;
        int iHashCode = (iB + (timeRemaining == null ? 0 : timeRemaining.hashCode())) * 31;
        Boolean bool = this.showText;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Buffer(timeRemaining=" + this.timeRemaining + ", type=" + this.type + ", initialCounterValue=" + this.initialCounterValue + ", showText=" + this.showText + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        this.timeRemaining.writeToParcel(parcel, i2);
        parcel.writeString(this.type);
        TimeRemaining timeRemaining = this.initialCounterValue;
        if (timeRemaining == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            timeRemaining.writeToParcel(parcel, i2);
        }
        Boolean bool = this.showText;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
    }
}
