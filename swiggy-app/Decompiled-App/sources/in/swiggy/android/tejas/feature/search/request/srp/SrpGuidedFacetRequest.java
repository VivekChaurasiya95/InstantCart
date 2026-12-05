package in.swiggy.android.tejas.feature.search.request.srp;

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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/SrpGuidedFacetRequest;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", Constants.ScionAnalytics.PARAM_LABEL, "a", "operator", "getOperator", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SrpGuidedFacetRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SrpGuidedFacetRequest> CREATOR = new a();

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
            return new SrpGuidedFacetRequest(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new SrpGuidedFacetRequest[i2];
        }
    }

    public SrpGuidedFacetRequest(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.label = str2;
        this.operator = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SrpGuidedFacetRequest)) {
            return false;
        }
        SrpGuidedFacetRequest srpGuidedFacetRequest = (SrpGuidedFacetRequest) obj;
        return Intrinsics.e(this.id, srpGuidedFacetRequest.id) && Intrinsics.e(this.label, srpGuidedFacetRequest.label) && Intrinsics.e(this.operator, srpGuidedFacetRequest.operator);
    }

    public final int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.label);
        String str = this.operator;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.label;
        return l.v(w.w("SrpGuidedFacetRequest(id=", str, ", label=", str2, ", operator="), this.operator, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.label);
        parcel.writeString(this.operator);
    }
}
