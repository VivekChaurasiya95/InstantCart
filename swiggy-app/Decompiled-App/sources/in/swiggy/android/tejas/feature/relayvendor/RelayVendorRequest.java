package in.swiggy.android.tejas.feature.relayvendor;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/relayvendor/RelayVendorRequest;", "Landroid/os/Parcelable;", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "requestContext", "Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "getRequestContext", "()Lin/swiggy/android/tejas/feature/relayvendor/RequestContext;", "", "prescriptionUrls", "Ljava/util/List;", "getPrescriptionUrls", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RelayVendorRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RelayVendorRequest> CREATOR = new a();

    @SerializedName("orderId")
    @NotNull
    private final String orderId;

    @SerializedName("prescription_urls")
    @NotNull
    private final List<String> prescriptionUrls;

    @SerializedName("request_context")
    @NotNull
    private final RequestContext requestContext;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RelayVendorRequest(parcel.readString(), RequestContext.CREATOR.createFromParcel(parcel), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new RelayVendorRequest[i2];
        }
    }

    public RelayVendorRequest(String str, RequestContext requestContext, List list) {
        str.getClass();
        requestContext.getClass();
        list.getClass();
        this.orderId = str;
        this.requestContext = requestContext;
        this.prescriptionUrls = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelayVendorRequest)) {
            return false;
        }
        RelayVendorRequest relayVendorRequest = (RelayVendorRequest) obj;
        return Intrinsics.e(this.orderId, relayVendorRequest.orderId) && Intrinsics.e(this.requestContext, relayVendorRequest.requestContext) && Intrinsics.e(this.prescriptionUrls, relayVendorRequest.prescriptionUrls);
    }

    public final int hashCode() {
        return this.prescriptionUrls.hashCode() + ((this.requestContext.hashCode() + (this.orderId.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.orderId;
        RequestContext requestContext = this.requestContext;
        List<String> list = this.prescriptionUrls;
        StringBuilder sb = new StringBuilder("RelayVendorRequest(orderId=");
        sb.append(str);
        sb.append(", requestContext=");
        sb.append(requestContext);
        sb.append(", prescriptionUrls=");
        return a1.m(sb, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.orderId);
        this.requestContext.writeToParcel(parcel, i2);
        parcel.writeStringList(this.prescriptionUrls);
    }
}
