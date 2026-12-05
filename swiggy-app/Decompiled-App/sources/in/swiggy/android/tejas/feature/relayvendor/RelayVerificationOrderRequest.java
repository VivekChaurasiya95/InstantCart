package in.swiggy.android.tejas.feature.relayvendor;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/relayvendor/RelayVerificationOrderRequest;", "Landroid/os/Parcelable;", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "requestContext", "Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "getRequestContext", "()Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "", "documentUrls", "Ljava/util/List;", "getDocumentUrls", "()Ljava/util/List;", "documentType", "getDocumentType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RelayVerificationOrderRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RelayVerificationOrderRequest> CREATOR = new a();

    @SerializedName("document_type")
    @NotNull
    private final String documentType;

    @SerializedName("document_urls")
    @NotNull
    private final List<String> documentUrls;

    @SerializedName("order_id")
    @NotNull
    private final String orderId;

    @SerializedName("request_context")
    @NotNull
    private final RequestContext requestContext;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RelayVerificationOrderRequest(parcel.readString(), RequestContext.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new RelayVerificationOrderRequest[i2];
        }
    }

    public RelayVerificationOrderRequest(String str, RequestContext requestContext, List list, String str2) {
        str.getClass();
        requestContext.getClass();
        list.getClass();
        str2.getClass();
        this.orderId = str;
        this.requestContext = requestContext;
        this.documentUrls = list;
        this.documentType = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelayVerificationOrderRequest)) {
            return false;
        }
        RelayVerificationOrderRequest relayVerificationOrderRequest = (RelayVerificationOrderRequest) obj;
        return Intrinsics.e(this.orderId, relayVerificationOrderRequest.orderId) && Intrinsics.e(this.requestContext, relayVerificationOrderRequest.requestContext) && Intrinsics.e(this.documentUrls, relayVerificationOrderRequest.documentUrls) && Intrinsics.e(this.documentType, relayVerificationOrderRequest.documentType);
    }

    public final int hashCode() {
        return this.documentType.hashCode() + l.d((this.requestContext.hashCode() + (this.orderId.hashCode() * 31)) * 31, 31, this.documentUrls);
    }

    public final String toString() {
        return "RelayVerificationOrderRequest(orderId=" + this.orderId + ", requestContext=" + this.requestContext + ", documentUrls=" + this.documentUrls + ", documentType=" + this.documentType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.orderId);
        this.requestContext.writeToParcel(parcel, i2);
        parcel.writeStringList(this.documentUrls);
        parcel.writeString(this.documentType);
    }
}
