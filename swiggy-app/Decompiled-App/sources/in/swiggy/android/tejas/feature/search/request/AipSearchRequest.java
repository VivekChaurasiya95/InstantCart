package in.swiggy.android.tejas.feature.search.request;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/AipSearchRequest;", "Landroid/os/Parcelable;", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "", "vegFilter", "Ljava/lang/Boolean;", "getVegFilter", "()Ljava/lang/Boolean;", "trackingId", "getTrackingId", "submitAction", "getSubmitAction", "Lin/swiggy/android/tejas/feature/search/request/MetaMap;", "metaMap", "Lin/swiggy/android/tejas/feature/search/request/MetaMap;", "getMetaMap", "()Lin/swiggy/android/tejas/feature/search/request/MetaMap;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AipSearchRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AipSearchRequest> CREATOR = new a();

    @SerializedName("metaMap")
    @NotNull
    private final MetaMap metaMap;

    @SerializedName("query")
    private final String query;

    @SerializedName("submitAction")
    @NotNull
    private final String submitAction;

    @SerializedName("trackingId")
    private final String trackingId;

    @SerializedName("vegFilter")
    private final Boolean vegFilter;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AipSearchRequest(string, boolValueOf, parcel.readString(), parcel.readString(), MetaMap.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new AipSearchRequest[i2];
        }
    }

    public /* synthetic */ AipSearchRequest(String str, Boolean bool, int i2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, null, "ENTER", new MetaMap(0));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AipSearchRequest)) {
            return false;
        }
        AipSearchRequest aipSearchRequest = (AipSearchRequest) obj;
        return Intrinsics.e(this.query, aipSearchRequest.query) && Intrinsics.e(this.vegFilter, aipSearchRequest.vegFilter) && Intrinsics.e(this.trackingId, aipSearchRequest.trackingId) && Intrinsics.e(this.submitAction, aipSearchRequest.submitAction) && Intrinsics.e(this.metaMap, aipSearchRequest.metaMap);
    }

    public final int hashCode() {
        String str = this.query;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.vegFilter;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.trackingId;
        return this.metaMap.hashCode() + w.b((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.submitAction);
    }

    public final String toString() {
        String str = this.query;
        Boolean bool = this.vegFilter;
        String str2 = this.trackingId;
        String str3 = this.submitAction;
        MetaMap metaMap = this.metaMap;
        StringBuilder sb = new StringBuilder("AipSearchRequest(query=");
        sb.append(str);
        sb.append(", vegFilter=");
        sb.append(bool);
        sb.append(", trackingId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", submitAction=", str3, ", metaMap=");
        sb.append(metaMap);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.query);
        Boolean bool = this.vegFilter;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeString(this.trackingId);
        parcel.writeString(this.submitAction);
        this.metaMap.writeToParcel(parcel, i2);
    }

    public AipSearchRequest(String str, Boolean bool, String str2, String str3, MetaMap metaMap) {
        str3.getClass();
        metaMap.getClass();
        this.query = str;
        this.vegFilter = bool;
        this.trackingId = str2;
        this.submitAction = str3;
        this.metaMap = metaMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AipSearchRequest() {
        this(null, 0 == true ? 1 : 0, 31);
    }
}
