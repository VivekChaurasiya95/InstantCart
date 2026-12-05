package in.swiggy.android.tejas.feature.relayvendor;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "Landroid/os/Parcelable;", "", "clientId", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "requestId", "getRequestId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RequestContext implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RequestContext> CREATOR = new a();

    @SerializedName(PaymentConstants.CLIENT_ID)
    @NotNull
    private final String clientId;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)
    @NotNull
    private final String requestId;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RequestContext(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new RequestContext[i2];
        }
    }

    public RequestContext(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.clientId = str;
        this.requestId = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestContext)) {
            return false;
        }
        RequestContext requestContext = (RequestContext) obj;
        return Intrinsics.e(this.clientId, requestContext.clientId) && Intrinsics.e(this.requestId, requestContext.requestId);
    }

    public final int hashCode() {
        return this.requestId.hashCode() + (this.clientId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RequestContext(clientId=", this.clientId, ", requestId=", this.requestId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.clientId);
        parcel.writeString(this.requestId);
    }
}
