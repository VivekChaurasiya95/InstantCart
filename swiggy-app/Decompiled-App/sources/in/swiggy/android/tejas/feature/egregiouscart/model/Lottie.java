package in.swiggy.android.tejas.feature.egregiouscart.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/egregiouscart/model/Lottie;", "Landroid/os/Parcelable;", "", "lottieUrl", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "lottieStyle", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Lottie implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Lottie> CREATOR = new a();
    private final LottieStyle lottieStyle;
    private final String lottieUrl;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Lottie(parcel.readString(), parcel.readInt() == 0 ? null : LottieStyle.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Lottie[i2];
        }
    }

    public Lottie(String str, LottieStyle lottieStyle) {
        this.lottieUrl = str;
        this.lottieStyle = lottieStyle;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LottieStyle getLottieStyle() {
        return this.lottieStyle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lottie)) {
            return false;
        }
        Lottie lottie = (Lottie) obj;
        return Intrinsics.e(this.lottieUrl, lottie.lottieUrl) && Intrinsics.e(this.lottieStyle, lottie.lottieStyle);
    }

    public final int hashCode() {
        String str = this.lottieUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LottieStyle lottieStyle = this.lottieStyle;
        return iHashCode + (lottieStyle != null ? lottieStyle.hashCode() : 0);
    }

    public final String toString() {
        return "Lottie(lottieUrl=" + this.lottieUrl + ", lottieStyle=" + this.lottieStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.lottieUrl);
        LottieStyle lottieStyle = this.lottieStyle;
        if (lottieStyle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lottieStyle.writeToParcel(parcel, i2);
        }
    }

    public Lottie() {
        this(null, null);
    }
}
