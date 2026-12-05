package in.swiggy.android.web.tejas.resources;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\n\u0010\bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/web/tejas/resources/k;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setInterceptLink", "(Ljava/lang/String;)V", "interceptLink", "setContentLink", "contentLink", "c", "setInterceptStyle", "interceptStyle", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setXpKey", "xpKey", "web"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("interceptLink")
    private String interceptLink = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("contentLink")
    private String contentLink = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("interceptStyle")
    private String interceptStyle = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("xpKey")
    private String xpKey = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContentLink() {
        return this.contentLink;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getInterceptLink() {
        return this.interceptLink;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getInterceptStyle() {
        return this.interceptStyle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getXpKey() {
        return this.xpKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.interceptLink, kVar.interceptLink) && Intrinsics.e(this.contentLink, kVar.contentLink) && Intrinsics.e(this.interceptStyle, kVar.interceptStyle) && Intrinsics.e(this.xpKey, kVar.xpKey);
    }

    public final int hashCode() {
        String str = this.interceptLink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentLink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.interceptStyle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.xpKey;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.interceptLink;
        String str2 = this.contentLink;
        return androidx.camera.camera2.internal.l.w(w.w("MappedWebResourceAPIResponse(interceptLink=", str, ", contentLink=", str2, ", interceptStyle="), this.interceptStyle, ", xpKey=", this.xpKey, ")");
    }
}
