package in.swiggy.android.tejas.feature.home.model.pageconfig;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;", "Landroid/os/Parcelable;", "", "repeatCount", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieRepeatMode;", "repeatMode", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieRepeatMode;", "getRepeatMode", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieRepeatMode;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LottieStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LottieStyle> CREATOR = new a();
    private final Integer repeatCount;

    @NotNull
    private final LottieRepeatMode repeatMode;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LottieStyle(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), LottieRepeatMode.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new LottieStyle[i2];
        }
    }

    public LottieStyle(Integer num, LottieRepeatMode lottieRepeatMode) {
        lottieRepeatMode.getClass();
        this.repeatCount = num;
        this.repeatMode = lottieRepeatMode;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getRepeatCount() {
        return this.repeatCount;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieStyle)) {
            return false;
        }
        LottieStyle lottieStyle = (LottieStyle) obj;
        return Intrinsics.e(this.repeatCount, lottieStyle.repeatCount) && this.repeatMode == lottieStyle.repeatMode;
    }

    public final int hashCode() {
        Integer num = this.repeatCount;
        return this.repeatMode.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "LottieStyle(repeatCount=" + this.repeatCount + ", repeatMode=" + this.repeatMode + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Integer num = this.repeatCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeString(this.repeatMode.name());
    }

    public LottieStyle() {
        this(null, LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID);
    }
}
