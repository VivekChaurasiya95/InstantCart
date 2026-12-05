package in.swiggy.android.tejas.feature.voiceDirections.model;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/voiceDirections/model/d;", "", "", PaymentConstants.URL, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "", "validTill", "Ljava/lang/Integer;", "getValidTill", "()Ljava/lang/Integer;", "setValidTill", "(Ljava/lang/Integer;)V", "Lin/swiggy/android/tejas/feature/voiceDirections/model/a;", "fields", "Lin/swiggy/android/tejas/feature/voiceDirections/model/a;", "a", "()Lin/swiggy/android/tejas/feature/voiceDirections/model/a;", "setFields", "(Lin/swiggy/android/tejas/feature/voiceDirections/model/a;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("fields")
    private a fields;

    @SerializedName(PaymentConstants.URL)
    private String url;

    @SerializedName("valid_till")
    private Integer validTill;

    public d() {
        a aVar = new a(0);
        this.url = null;
        this.validTill = null;
        this.fields = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getFields() {
        return this.fields;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.url, dVar.url) && Intrinsics.e(this.validTill, dVar.validTill) && Intrinsics.e(this.fields, dVar.fields);
    }

    public final int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.validTill;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        a aVar = this.fields;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.url;
        Integer num = this.validTill;
        a aVar = this.fields;
        StringBuilder sbM = k.m("GetS3FileUploadResponseData(url=", str, ", validTill=", ", fields=", num);
        sbM.append(aVar);
        sbM.append(")");
        return sbM.toString();
    }
}
