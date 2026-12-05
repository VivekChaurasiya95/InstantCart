package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonTextBox;", "Ljava/io/Serializable;", "<init>", "()V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "b", "()Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonHeaderStyling;", "headerStyling", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonHeaderStyling;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonHeaderStyling;", "c", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonHeaderStyling;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PriceComparisonTextBox implements Serializable {
    private PriceComparisonHeaderStyling headerStyling;
    private String text;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PriceComparisonHeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final void c(PriceComparisonHeaderStyling priceComparisonHeaderStyling) {
        this.headerStyling = priceComparisonHeaderStyling;
    }

    public final void d(String str) {
        this.text = str;
    }
}
