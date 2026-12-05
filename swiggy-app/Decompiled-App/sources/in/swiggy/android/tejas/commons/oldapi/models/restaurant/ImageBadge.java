package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "Ljava/io/Serializable;", "", "imageId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;)V", "imageDesc", "a", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageBadge implements Serializable {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String imageDesc;

    @SerializedName("imageId")
    private String imageId;

    public ImageBadge(String str, int i2) {
        this.imageId = (i2 & 1) != 0 ? null : str;
        this.imageDesc = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImageDesc() {
        return this.imageDesc;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    public final void c(String str) {
        this.imageDesc = str;
    }

    public final void d(String str) {
        this.imageId = str;
    }

    public ImageBadge() {
        this(null, 3);
    }
}
