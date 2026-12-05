package in.swiggy.android.payment.utility.juspay.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/payment/utility/juspay/model/b;", "", "", "a", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "screenName", "b", "action", "c", "e", "status", "accRefId", "f", "value", APIConstants.BIN_INFO_ERROR_MESSAGE, "payments"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("screen_name")
    private final String screenName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("action")
    private final String action;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("status")
    private final String status;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("acc_ref_id")
    private final String accRefId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("value")
    private final String value;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName(APIConstants.BIN_INFO_ERROR_MESSAGE)
    private final String msg;

    public b(String str, String str2, String str3, String str4, String str5, String str6) {
        this.screenName = str;
        this.action = str2;
        this.status = str3;
        this.accRefId = str4;
        this.value = str5;
        this.msg = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.screenName, bVar.screenName) && Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.status, bVar.status) && Intrinsics.e(this.accRefId, bVar.accRefId) && Intrinsics.e(this.value, bVar.value) && Intrinsics.e(this.msg, bVar.msg);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final b g() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = this.screenName;
        String lowerCase = null;
        if (str6 != null) {
            String lowerCase2 = str6.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            str = lowerCase2;
        } else {
            str = null;
        }
        String str7 = this.action;
        if (str7 != null) {
            String lowerCase3 = str7.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            str2 = lowerCase3;
        } else {
            str2 = null;
        }
        String str8 = this.status;
        if (str8 != null) {
            String lowerCase4 = str8.toLowerCase(Locale.ROOT);
            lowerCase4.getClass();
            str3 = lowerCase4;
        } else {
            str3 = null;
        }
        String str9 = this.accRefId;
        if (str9 != null) {
            String lowerCase5 = str9.toLowerCase(Locale.ROOT);
            lowerCase5.getClass();
            str4 = lowerCase5;
        } else {
            str4 = null;
        }
        String str10 = this.value;
        if (str10 != null) {
            String lowerCase6 = str10.toLowerCase(Locale.ROOT);
            lowerCase6.getClass();
            str5 = lowerCase6;
        } else {
            str5 = null;
        }
        String str11 = this.msg;
        if (str11 != null) {
            lowerCase = str11.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return new b(str, str2, str3, str4, str5, lowerCase);
    }

    public final int hashCode() {
        String str = this.screenName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accRefId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.value;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.msg;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        String str = this.screenName;
        String str2 = this.action;
        String str3 = this.status;
        String str4 = this.accRefId;
        String str5 = this.value;
        String str6 = this.msg;
        StringBuilder sbW = w.w("ValuePayload(screenName=", str, ", action=", str2, ", status=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", accRefId=", str4, ", value=");
        return l.w(sbW, str5, ", msg=", str6, ")");
    }
}
