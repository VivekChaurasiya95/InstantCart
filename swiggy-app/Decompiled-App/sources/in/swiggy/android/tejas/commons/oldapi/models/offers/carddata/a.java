package in.swiggy.android.tejas.commons.oldapi.models.offers.carddata;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/a;", "", "<init>", "()V", "", "logo", "Ljava/lang/String;", "b", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "c", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "a", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/e;", "tnc", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/e;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/e;", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/b;", "couponPreValidationStatus", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/b;", "getCouponPreValidationStatus", "()Lin/swiggy/android/tejas/commons/oldapi/models/offers/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class a {

    @SerializedName("couponPreValidationStatus")
    private final in.swiggy.android.tejas.commons.oldapi.models.offers.b couponPreValidationStatus;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("logo")
    private final String logo;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("tnc")
    private final e tnc;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final e getTnc() {
        return this.tnc;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
