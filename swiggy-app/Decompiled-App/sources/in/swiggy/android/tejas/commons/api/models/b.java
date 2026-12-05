package in.swiggy.android.tejas.commons.api.models;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0007B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/api/models/b;", "", "<init>", "()V", "", CLConstants.FIELD_ERROR_CODE, "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "statusCode", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "statusTitle", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "statusMessage", "e", "tid", "g", "sid", "c", "requestId", "b", "setRequestId", "(Ljava/lang/String;)V", "serverTimeStamp", "getServerTimeStamp", "setServerTimeStamp", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class b {
    public static final int NOT_OK_STATUS_CODE = 1;
    public static final int OK_STATUS_CODE = 0;
    public static final int SESSION_INVALID_STATUS_CODE = 999;

    @SerializedName(CLConstants.FIELD_ERROR_CODE)
    private final Integer errorCode;

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("timeStamp")
    private String serverTimeStamp;

    @SerializedName("sid")
    private final String sid;

    @SerializedName("statusCode")
    private final Integer statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    @SerializedName("statusTitle")
    private final String statusTitle;

    @SerializedName("tid")
    private final String tid;

    public b(Integer num, String str) {
        this.statusCode = num;
        this.statusMessage = str;
        this.errorCode = null;
        this.statusTitle = null;
        this.tid = null;
        this.sid = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getStatusTitle() {
        return this.statusTitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    public final boolean h() {
        Integer num = this.statusCode;
        return num != null && num.intValue() == 0;
    }

    public final boolean i() {
        Integer num;
        Integer num2 = this.statusCode;
        return (num2 != null && num2.intValue() == 0) || ((num = this.statusCode) != null && num.intValue() == 1);
    }

    public final boolean j() {
        Integer num = this.statusCode;
        return num != null && num.intValue() == 999;
    }

    public b(Integer num, Integer num2, String str, String str2, String str3, String str4) {
        this.errorCode = num;
        this.statusCode = num2;
        this.statusTitle = str;
        this.statusMessage = str2;
        this.tid = str3;
        this.sid = str4;
    }

    public b() {
        this.errorCode = null;
        this.statusCode = null;
        this.statusTitle = null;
        this.statusMessage = null;
        this.tid = null;
        this.sid = null;
    }
}
