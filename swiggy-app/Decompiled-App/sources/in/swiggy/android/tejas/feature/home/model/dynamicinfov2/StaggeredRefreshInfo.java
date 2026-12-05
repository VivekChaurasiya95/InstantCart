package in.swiggy.android.tejas.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/dynamicinfov2/StaggeredRefreshInfo;", "Landroid/os/Parcelable;", "", PayU3DS2Constants.KEY, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "lottie", "b", "path", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class StaggeredRefreshInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<StaggeredRefreshInfo> CREATOR = new a();
    private final String key;
    private final String lottie;
    private final String path;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StaggeredRefreshInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new StaggeredRefreshInfo[i2];
        }
    }

    public StaggeredRefreshInfo(String str, String str2, String str3) {
        this.key = str;
        this.lottie = str2;
        this.path = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLottie() {
        return this.lottie;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StaggeredRefreshInfo)) {
            return false;
        }
        StaggeredRefreshInfo staggeredRefreshInfo = (StaggeredRefreshInfo) obj;
        return Intrinsics.e(this.key, staggeredRefreshInfo.key) && Intrinsics.e(this.lottie, staggeredRefreshInfo.lottie) && Intrinsics.e(this.path, staggeredRefreshInfo.path);
    }

    public final int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lottie;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.path;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.key;
        String str2 = this.lottie;
        return l.v(w.w("StaggeredRefreshInfo(key=", str, ", lottie=", str2, ", path="), this.path, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.key);
        parcel.writeString(this.lottie);
        parcel.writeString(this.path);
    }

    public StaggeredRefreshInfo() {
        this(null, null, null);
    }
}
