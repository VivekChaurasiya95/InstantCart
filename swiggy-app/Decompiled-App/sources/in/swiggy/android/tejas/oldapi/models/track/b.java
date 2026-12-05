package in.swiggy.android.tejas.oldapi.models.track;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/track/b;", "", "<init>", "()V", "", "shownCount", "I", "b", "()I", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(I)V", "ctaClickCount", "a", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @SerializedName("cta_count")
    private int ctaClickCount;

    @SerializedName("seen_count")
    private int shownCount;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCtaClickCount() {
        return this.ctaClickCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getShownCount() {
        return this.shownCount;
    }

    public final void c(int i2) {
        this.ctaClickCount = i2;
    }

    public final void d(int i2) {
        this.shownCount = i2;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
