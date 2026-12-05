package in.swiggy.android.tejas.feature.menu;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/GuidedSearchFilter;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "operator", "getOperator", Constants.ScionAnalytics.PARAM_LABEL, "getLabel", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GuidedSearchFilter implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GuidedSearchFilter> CREATOR = new a();

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    @NotNull
    private final String label;

    @SerializedName("operator")
    private final String operator;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GuidedSearchFilter(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new GuidedSearchFilter[i2];
        }
    }

    public GuidedSearchFilter(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.id = str;
        this.operator = str2;
        this.label = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuidedSearchFilter)) {
            return false;
        }
        GuidedSearchFilter guidedSearchFilter = (GuidedSearchFilter) obj;
        return Intrinsics.e(this.id, guidedSearchFilter.id) && Intrinsics.e(this.operator, guidedSearchFilter.operator) && Intrinsics.e(this.label, guidedSearchFilter.label);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.operator;
        return this.label.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.operator;
        return l.v(w.w("GuidedSearchFilter(id=", str, ", operator=", str2, ", label="), this.label, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.operator);
        parcel.writeString(this.label);
    }
}
