package in.swiggy.android.tejas.feature.voiceDirections.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/feature/voiceDirections/model/a;", "", "", "ContentType", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setContentType", "(Ljava/lang/String;)V", "bucket", "a", "setBucket", PayU3DS2Constants.KEY, "c", "setKey", "policy", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setPolicy", "xAmzAlgorithm", "e", "setXAmzAlgorithm", "xAmzCredential", "f", "setXAmzCredential", "xAmzDate", "g", "setXAmzDate", "xAmzSignature", "h", "setXAmzSignature", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(Constants.Network.CONTENT_TYPE_HEADER)
    private String ContentType;

    @SerializedName("bucket")
    private String bucket;

    @SerializedName(PayU3DS2Constants.KEY)
    private String key;

    @SerializedName("policy")
    private String policy;

    @SerializedName("x-amz-algorithm")
    private String xAmzAlgorithm;

    @SerializedName("x-amz-credential")
    private String xAmzCredential;

    @SerializedName("x-amz-date")
    private String xAmzDate;

    @SerializedName("x-amz-signature")
    private String xAmzSignature;

    public a(int i2) {
        this.ContentType = null;
        this.bucket = null;
        this.key = null;
        this.policy = null;
        this.xAmzAlgorithm = null;
        this.xAmzCredential = null;
        this.xAmzDate = null;
        this.xAmzSignature = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBucket() {
        return this.bucket;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContentType() {
        return this.ContentType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPolicy() {
        return this.policy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getXAmzAlgorithm() {
        return this.xAmzAlgorithm;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.ContentType, aVar.ContentType) && Intrinsics.e(this.bucket, aVar.bucket) && Intrinsics.e(this.key, aVar.key) && Intrinsics.e(this.policy, aVar.policy) && Intrinsics.e(this.xAmzAlgorithm, aVar.xAmzAlgorithm) && Intrinsics.e(this.xAmzCredential, aVar.xAmzCredential) && Intrinsics.e(this.xAmzDate, aVar.xAmzDate) && Intrinsics.e(this.xAmzSignature, aVar.xAmzSignature);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getXAmzCredential() {
        return this.xAmzCredential;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getXAmzDate() {
        return this.xAmzDate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getXAmzSignature() {
        return this.xAmzSignature;
    }

    public final int hashCode() {
        String str = this.ContentType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bucket;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.key;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.policy;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.xAmzAlgorithm;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.xAmzCredential;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.xAmzDate;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.xAmzSignature;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        String str = this.ContentType;
        String str2 = this.bucket;
        String str3 = this.key;
        String str4 = this.policy;
        String str5 = this.xAmzAlgorithm;
        String str6 = this.xAmzCredential;
        String str7 = this.xAmzDate;
        String str8 = this.xAmzSignature;
        StringBuilder sbW = w.w("Fields(ContentType=", str, ", bucket=", str2, ", key=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", policy=", str4, ", xAmzAlgorithm=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", xAmzCredential=", str6, ", xAmzDate=");
        return l.w(sbW, str7, ", xAmzSignature=", str8, ")");
    }

    public a() {
        this(0);
    }
}
