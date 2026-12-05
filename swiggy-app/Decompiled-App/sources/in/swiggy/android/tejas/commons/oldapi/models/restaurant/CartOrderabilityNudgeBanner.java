package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/CartOrderabilityNudgeBanner;", "Ljava/io/Serializable;", "", "icon", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "value", "Ljava/lang/Long;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Long;", "message", "c", "croutonMessage", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartOrderabilityNudgeBanner implements Serializable {

    @SerializedName("croutonMessage")
    private final String croutonMessage;

    @SerializedName("icon")
    private final String icon;

    @SerializedName("message")
    private final String message;

    @SerializedName("value")
    private final Long value;

    public CartOrderabilityNudgeBanner(Long l2, String str, String str2, String str3) {
        this.icon = str;
        this.value = l2;
        this.message = str2;
        this.croutonMessage = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCroutonMessage() {
        return this.croutonMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getValue() {
        return this.value;
    }

    public CartOrderabilityNudgeBanner() {
        this(0L, null, null, null);
    }
}
