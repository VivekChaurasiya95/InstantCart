package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "Landroid/os/Parcelable;", "", "repeatCount", "I", "a", "()I", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieRepeatMode;", "repeatMode", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieRepeatMode;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieRepeatMode;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LottieStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LottieStyle> CREATOR = new a();
    private final int repeatCount;

    @NotNull
    private final LottieRepeatMode repeatMode;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LottieStyle(parcel.readInt(), LottieRepeatMode.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new LottieStyle[i2];
        }
    }

    public LottieStyle(int i2, LottieRepeatMode lottieRepeatMode) {
        lottieRepeatMode.getClass();
        this.repeatCount = i2;
        this.repeatMode = lottieRepeatMode;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getRepeatCount() {
        return this.repeatCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LottieRepeatMode getRepeatMode() {
        return this.repeatMode;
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
        return this.repeatCount == lottieStyle.repeatCount && this.repeatMode == lottieStyle.repeatMode;
    }

    public final int hashCode() {
        return this.repeatMode.hashCode() + (Integer.hashCode(this.repeatCount) * 31);
    }

    public final String toString() {
        return "LottieStyle(repeatCount=" + this.repeatCount + ", repeatMode=" + this.repeatMode + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.repeatCount);
        parcel.writeString(this.repeatMode.name());
    }

    public LottieStyle() {
        this(0);
    }

    public /* synthetic */ LottieStyle(int i2) {
        this(0, LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID);
    }
}
