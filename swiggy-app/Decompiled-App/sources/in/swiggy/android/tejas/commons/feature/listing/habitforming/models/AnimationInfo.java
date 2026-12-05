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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/habitforming/models/AnimationInfo;", "Landroid/os/Parcelable;", "", "lottie", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "unlockedLottie", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AnimationInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AnimationInfo> CREATOR = new a();

    @SerializedName("lottie")
    @NotNull
    private final String lottie;

    @SerializedName("unlockedLottie")
    @NotNull
    private final String unlockedLottie;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AnimationInfo(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new AnimationInfo[i2];
        }
    }

    public AnimationInfo(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.lottie = str;
        this.unlockedLottie = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLottie() {
        return this.lottie;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUnlockedLottie() {
        return this.unlockedLottie;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationInfo)) {
            return false;
        }
        AnimationInfo animationInfo = (AnimationInfo) obj;
        return Intrinsics.e(this.lottie, animationInfo.lottie) && Intrinsics.e(this.unlockedLottie, animationInfo.unlockedLottie);
    }

    public final int hashCode() {
        return this.unlockedLottie.hashCode() + (this.lottie.hashCode() * 31);
    }

    public final String toString() {
        return l.q("AnimationInfo(lottie=", this.lottie, ", unlockedLottie=", this.unlockedLottie, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.lottie);
        parcel.writeString(this.unlockedLottie);
    }
}
