package in.swiggy.android.tejas.feature.search.request;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/CollectionSearchRequest;", "Landroid/os/Parcelable;", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "", "vegFilter", "Ljava/lang/Boolean;", "getVegFilter", "()Ljava/lang/Boolean;", "trackingId", "getTrackingId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CollectionSearchRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CollectionSearchRequest> CREATOR = new a();

    @SerializedName("query")
    private final String query;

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
            return new CollectionSearchRequest(boolValueOf, string, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CollectionSearchRequest[i2];
        }
    }

    public CollectionSearchRequest(Boolean bool, String str, String str2) {
        this.query = str;
        this.vegFilter = bool;
        this.trackingId = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionSearchRequest)) {
            return false;
        }
        CollectionSearchRequest collectionSearchRequest = (CollectionSearchRequest) obj;
        return Intrinsics.e(this.query, collectionSearchRequest.query) && Intrinsics.e(this.vegFilter, collectionSearchRequest.vegFilter) && Intrinsics.e(this.trackingId, collectionSearchRequest.trackingId);
    }

    public final int hashCode() {
        String str = this.query;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.vegFilter;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.trackingId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.query;
        Boolean bool = this.vegFilter;
        String str2 = this.trackingId;
        StringBuilder sb = new StringBuilder("CollectionSearchRequest(query=");
        sb.append(str);
        sb.append(", vegFilter=");
        sb.append(bool);
        sb.append(", trackingId=");
        return l.v(sb, str2, ")");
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
    }

    public CollectionSearchRequest() {
        this(null, null, null);
    }
}
