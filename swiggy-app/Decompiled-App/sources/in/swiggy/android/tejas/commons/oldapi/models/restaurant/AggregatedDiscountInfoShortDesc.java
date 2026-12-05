package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.HttpHeaders;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AggregatedDiscountInfoShortDesc;", "Ljava/io/Serializable;", "<init>", "()V", "", "metaInfo", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "discountType", "getDiscountType", "b", HttpHeaders.OPERATION_TYPE, "getOperationType", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfoShortDesc implements Serializable {

    @SerializedName("meta")
    @NotNull
    private String metaInfo = "";

    @SerializedName("discountType")
    @NotNull
    private String discountType = "";

    @SerializedName(HttpHeaders.OPERATION_TYPE)
    @NotNull
    private String operationType = "";

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMetaInfo() {
        return this.metaInfo;
    }

    public final void b(String str) {
        str.getClass();
        this.discountType = str;
    }

    public final void c(String str) {
        str.getClass();
        this.metaInfo = str;
    }

    public final void d(String str) {
        str.getClass();
        this.operationType = str;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
