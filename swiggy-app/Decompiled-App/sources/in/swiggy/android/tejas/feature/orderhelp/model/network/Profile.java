package in.swiggy.android.tejas.feature.orderhelp.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u0000 \f2\u00020\u0001:\u0001\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/network/Profile;", "Landroid/os/Parcelable;", "", "layerUserId", "Ljava/lang/String;", "getLayerUserId", "()Ljava/lang/String;", "setLayerUserId", "(Ljava/lang/String;)V", "layerSessionToken", "getLayerSessionToken", "setLayerSessionToken", "CREATOR", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Profile implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("layerSessionToken")
    private String layerSessionToken;

    @SerializedName("layerUserId")
    private String layerUserId;

    public Profile(String str, String str2) {
        this.layerUserId = str;
        this.layerSessionToken = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) obj;
        return Intrinsics.e(this.layerUserId, profile.layerUserId) && Intrinsics.e(this.layerSessionToken, profile.layerSessionToken);
    }

    public final int hashCode() {
        String str = this.layerUserId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.layerSessionToken;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Profile(layerUserId=", this.layerUserId, ", layerSessionToken=", this.layerSessionToken, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.layerUserId);
        parcel.writeString(this.layerSessionToken);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.orderhelp.model.network.Profile$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Profile(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Profile[i2];
        }

        private Companion() {
        }
    }

    public Profile() {
        this(null, null);
    }
}
