package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/OtpInfo;", "Landroid/os/Parcelable;", "", "message", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "otp", "b", "Lin/swiggy/android/tejas/feature/timeline/model/OtpInstruction;", "instruction", "Lin/swiggy/android/tejas/feature/timeline/model/OtpInstruction;", "getInstruction", "()Lin/swiggy/android/tejas/feature/timeline/model/OtpInstruction;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OtpInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OtpInfo> CREATOR = new a();

    @SerializedName("instruction")
    private final OtpInstruction instruction;

    @SerializedName("message")
    @NotNull
    private final String message;

    @SerializedName("otp")
    @NotNull
    private final String otp;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OtpInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : OtpInstruction.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new OtpInfo[i2];
        }
    }

    public OtpInfo(String str, String str2, OtpInstruction otpInstruction) {
        str.getClass();
        str2.getClass();
        this.message = str;
        this.otp = str2;
        this.instruction = otpInstruction;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOtp() {
        return this.otp;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OtpInfo)) {
            return false;
        }
        OtpInfo otpInfo = (OtpInfo) obj;
        return Intrinsics.e(this.message, otpInfo.message) && Intrinsics.e(this.otp, otpInfo.otp) && Intrinsics.e(this.instruction, otpInfo.instruction);
    }

    public final int hashCode() {
        int iB = w.b(this.message.hashCode() * 31, 31, this.otp);
        OtpInstruction otpInstruction = this.instruction;
        return iB + (otpInstruction == null ? 0 : otpInstruction.hashCode());
    }

    public final String toString() {
        String str = this.message;
        String str2 = this.otp;
        OtpInstruction otpInstruction = this.instruction;
        StringBuilder sbW = w.w("OtpInfo(message=", str, ", otp=", str2, ", instruction=");
        sbW.append(otpInstruction);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.message);
        parcel.writeString(this.otp);
        OtpInstruction otpInstruction = this.instruction;
        if (otpInstruction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            otpInstruction.writeToParcel(parcel, i2);
        }
    }
}
