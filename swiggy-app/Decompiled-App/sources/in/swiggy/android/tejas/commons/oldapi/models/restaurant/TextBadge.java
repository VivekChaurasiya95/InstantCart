package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TextBadge;", "Ljava/io/Serializable;", "", "iconId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "shortDesc", "b", "f", "desc", "getDesc", "c", "fontColor", "getFontColor", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextBadge implements Serializable {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String desc;

    @SerializedName("fontColor")
    private String fontColor;

    @SerializedName("iconId")
    private String iconId;

    @SerializedName("shortDescription")
    private String shortDesc;

    public TextBadge(int i2) {
        this.iconId = null;
        this.shortDesc = null;
        this.desc = null;
        this.fontColor = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getShortDesc() {
        return this.shortDesc;
    }

    public final void c(String str) {
        this.desc = str;
    }

    public final void d(String str) {
        this.fontColor = str;
    }

    public final void e(String str) {
        this.iconId = str;
    }

    public final void f(String str) {
        this.shortDesc = str;
    }

    public TextBadge() {
        this(0);
    }
}
