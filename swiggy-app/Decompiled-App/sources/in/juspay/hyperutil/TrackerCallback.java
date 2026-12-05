package in.juspay.hyperutil;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J8\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H&J0\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0012"}, d2 = {"Lin/juspay/hyperutil/TrackerCallback;", "", "track", "", "category", "", "subCategory", FirebaseAnalytics.Param.LEVEL, Constants.ScionAnalytics.PARAM_LABEL, PayU3DS2Constants.KEY, "value", "Lorg/json/JSONObject;", "trackAndLogException", "tag", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "e", "", "trackException", "hyper-util_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface TrackerCallback {
    void track(@NotNull String category, @NotNull String subCategory, @NotNull String level, @NotNull String label, @NotNull String key, @NotNull JSONObject value);

    void trackAndLogException(@NotNull String tag, @NotNull String category, @NotNull String subCategory, @NotNull String label, @NotNull String description, @NotNull Throwable e2);

    void trackException(@NotNull String category, @NotNull String subCategory, @NotNull String label, @NotNull String description, @NotNull Throwable e2);
}
