package in.juspay.hyper.core;

import androidx.annotation.Keep;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogLevel;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\u000f"}, d2 = {"Lin/juspay/hyper/core/JuspayLogger;", "", "()V", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "tag", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "e", "throwable", "", "i", "log", FirebaseAnalytics.Param.LEVEL, "w", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class JuspayLogger {

    @NotNull
    public static final JuspayLogger INSTANCE = new JuspayLogger();

    private JuspayLogger() {
    }

    public static final void d(@NotNull String tag, @NotNull String description) {
        tag.getClass();
        description.getClass();
        if (JuspayCoreLib.isAppDebuggable()) {
            LogInstrumentation.d(tag, description);
        }
    }

    public static final void e(@NotNull String tag, @NotNull String description, @NotNull Throwable throwable) {
        tag.getClass();
        description.getClass();
        throwable.getClass();
        if (JuspayCoreLib.isAppDebuggable()) {
            LogInstrumentation.e(tag, description, throwable);
        }
    }

    public static final void i(@NotNull String tag, @NotNull String description) {
        tag.getClass();
        description.getClass();
        if (JuspayCoreLib.isAppDebuggable()) {
            LogInstrumentation.i(tag, description);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void log(@NotNull String tag, @NotNull String level, @NotNull String description) {
        tag.getClass();
        level.getClass();
        description.getClass();
        switch (level.hashCode()) {
            case 3237038:
                if (level.equals("info")) {
                    i(tag, description);
                    return;
                }
                return;
            case 95458899:
                if (level.equals("debug")) {
                    d(tag, description);
                    return;
                }
                return;
            case 96784904:
                if (!level.equals("error")) {
                    return;
                }
                break;
            case 1124446108:
                if (level.equals("warning")) {
                    w(tag, description);
                    return;
                }
                return;
            case 1952151455:
                if (!level.equals(LogLevel.CRITICAL)) {
                    return;
                }
                break;
            default:
                return;
        }
        e(tag, description);
    }

    public static final void w(@NotNull String tag, @NotNull String description) {
        tag.getClass();
        description.getClass();
        if (JuspayCoreLib.isAppDebuggable()) {
            LogInstrumentation.w(tag, description);
        }
    }

    public static final void e(@NotNull String tag, @NotNull String description) {
        tag.getClass();
        description.getClass();
        if (JuspayCoreLib.isAppDebuggable()) {
            LogInstrumentation.e(tag, description);
        }
    }
}
