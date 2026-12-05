package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HeaderBanner;", "Ljava/io/Serializable;", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", PaymentConstants.URL, "getUrl", "c", "", "aspectRatio", "F", "getAspectRatio", "()F", "a", "(F)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderBanner implements Serializable {

    @SerializedName("aspectRatio")
    private float aspectRatio;

    @SerializedName("imageId")
    private String imageId;

    @SerializedName(PaymentConstants.URL)
    private String url;

    public HeaderBanner(int i2) {
        this.imageId = null;
        this.url = null;
        this.aspectRatio = 1.0f;
    }

    public final void a(float f2) {
        this.aspectRatio = f2;
    }

    public final void b(String str) {
        this.imageId = str;
    }

    public final void c(String str) {
        this.url = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderBanner)) {
            return false;
        }
        HeaderBanner headerBanner = (HeaderBanner) obj;
        return Intrinsics.e(this.imageId, headerBanner.imageId) && Intrinsics.e(this.url, headerBanner.url) && Float.compare(this.aspectRatio, headerBanner.aspectRatio) == 0;
    }

    public final int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        return Float.hashCode(this.aspectRatio) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.aspectRatio, ")", w.w("HeaderBanner(imageId=", this.imageId, ", url=", this.url, ", aspectRatio="));
    }

    public HeaderBanner() {
        this(0);
    }
}
