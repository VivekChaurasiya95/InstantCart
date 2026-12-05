package in.juspay.hypersmshandler;

import androidx.annotation.Keep;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0003\n\u0000\bg\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0001H&J8\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lin/juspay/hypersmshandler/Tracker;", "", "trackAction", "", "subCategory", "", FirebaseAnalytics.Param.LEVEL, Constants.ScionAnalytics.PARAM_LABEL, PayU3DS2Constants.KEY, "value", "trackAndLogException", "tag", "category", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "throwable", "", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface Tracker {
    void trackAction(@NotNull String subCategory, @NotNull String level, @NotNull String label, String key, @NotNull Object value);

    void trackAndLogException(@NotNull String tag, @NotNull String category, @NotNull String subCategory, @NotNull String label, @NotNull String description, @NotNull Throwable throwable);
}
