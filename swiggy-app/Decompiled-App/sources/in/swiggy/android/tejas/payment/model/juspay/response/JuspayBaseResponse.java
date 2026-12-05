package in.swiggy.android.tejas.payment.model.juspay.response;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.payment.model.juspay.response.BasePayloadJuspay;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u000eB%\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse;", "T", "Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "", LoggingConstants.THREE_DS_EVENT, "", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse$Payload;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse$Payload;)V", "getEvent", "()Ljava/lang/String;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse$Payload;", "Payload", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class JuspayBaseResponse<T extends BasePayloadJuspay> {

    @SerializedName(LoggingConstants.THREE_DS_EVENT)
    private final String event;

    @SerializedName(PaymentConstants.PAYLOAD)
    private final Payload<T> payload;

    public /* synthetic */ JuspayBaseResponse(String str, Payload payload, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? new Payload(null, null, null, null, null, 31, null) : payload);
    }

    public final String getEvent() {
        return this.event;
    }

    public final Payload<T> getPayload() {
        return this.payload;
    }

    public JuspayBaseResponse(String str, Payload<T> payload) {
        this.event = str;
        this.payload = payload;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JuspayBaseResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003BC\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u0004\u0018\u00018\u00018\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse$Payload;", "T", "Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "", "requestId", "", "errorMessage", CLConstants.FIELD_ERROR_CODE, "data", "error", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;Ljava/lang/Boolean;)V", "getRequestId", "()Ljava/lang/String;", "getErrorMessage", "getErrorCode", "getData", "()Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "getError", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Payload<T extends BasePayloadJuspay> {

        @SerializedName(PaymentConstants.PAYLOAD)
        private final T data;

        @SerializedName("error")
        private final Boolean error;

        @SerializedName(CLConstants.FIELD_ERROR_CODE)
        private final String errorCode;

        @SerializedName("errorMessage")
        private final String errorMessage;

        @SerializedName("requestId")
        private final String requestId;

        public /* synthetic */ Payload(String str, String str2, String str3, BasePayloadJuspay basePayloadJuspay, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : basePayloadJuspay, (i2 & 16) != 0 ? Boolean.FALSE : bool);
        }

        public final T getData() {
            return this.data;
        }

        public final Boolean getError() {
            return this.error;
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public Payload(String str, String str2, String str3, T t, Boolean bool) {
            this.requestId = str;
            this.errorMessage = str2;
            this.errorCode = str3;
            this.data = t;
            this.error = bool;
        }

        public Payload() {
            this(null, null, null, null, null, 31, null);
        }
    }
}
