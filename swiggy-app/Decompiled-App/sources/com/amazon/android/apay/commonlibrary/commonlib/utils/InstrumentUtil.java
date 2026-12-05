package com.amazon.android.apay.commonlibrary.commonlib.utils;

import android.content.Context;
import com.amazon.android.apay.commonlibrary.instrumentationlib.logger.CrashEventsLogger;
import com.amazon.android.apay.commonlibrary.instrumentationlib.logger.KuberMetricEventsLogger;
import com.amazon.android.apay.commonlibrary.interfaces.model.ClientSdkData;
import com.newrelic.agent.android.HttpHeaders;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0007J4\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0007J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0007J\u001c\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\nH\u0007J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\nH\u0007J\u001a\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/utils/InstrumentUtil;", "", "()V", "crashLogger", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/CrashEventsLogger;", "eventLogger", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/KuberMetricEventsLogger;", "addMetricEvent", "", LoggingConstants.THREE_DS_EVENT, "", HttpHeaders.OPERATION_NAME, LogCategory.CONTEXT, "Landroid/content/Context;", "reasonCode", "stackTrace", "stitchingId", "getClientSdkData", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", PaymentConstants.MERCHANT_ID_CAMEL, "init", "initWithReset", "logCrashEvents", "throwable", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class InstrumentUtil {

    @NotNull
    public static final InstrumentUtil INSTANCE = new InstrumentUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static KuberMetricEventsLogger f14635a;
    public static CrashEventsLogger b;

    public static final void addMetricEvent(@NotNull String event, @NotNull String operationName, @NotNull Context context, String reasonCode, String stackTrace) {
        event.getClass();
        operationName.getClass();
        context.getClass();
        KuberMetricEventsLogger singletonHolder = KuberMetricEventsLogger.INSTANCE.getInstance(INSTANCE.a(context, null));
        if (reasonCode == null || reasonCode.length() == 0 || stackTrace == null || stackTrace.length() == 0) {
            KuberMetricEventsLogger.addMetricEvent$default(singletonHolder, event, operationName, null, 4, null);
        } else {
            KuberMetricEventsLogger.addMetricEvent$default(singletonHolder, event, operationName, reasonCode, stackTrace, null, 16, null);
        }
    }

    public static /* synthetic */ void addMetricEvent$default(String str, String str2, Context context, String str3, String str4, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        addMetricEvent(str, str2, context, str3, str4);
    }

    public static final void init(@NotNull Context context, @NotNull String merchantId) {
        context.getClass();
        merchantId.getClass();
        InstrumentUtil instrumentUtil = INSTANCE;
        f14635a = KuberMetricEventsLogger.INSTANCE.getInstance(instrumentUtil.a(context, merchantId));
        b = new CrashEventsLogger(instrumentUtil.a(context, merchantId));
    }

    public static final void initWithReset(@NotNull Context context, @NotNull String merchantId) {
        context.getClass();
        merchantId.getClass();
        KuberMetricEventsLogger.INSTANCE.clear();
        CrashEventsLogger.INSTANCE.clear();
        init(context, merchantId);
    }

    public static /* synthetic */ void logCrashEvents$default(InstrumentUtil instrumentUtil, Throwable th, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        instrumentUtil.logCrashEvents(th, str);
    }

    public final ClientSdkData a(Context context, String str) throws JSONException {
        String string;
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("MerchantId", str);
            string = JSONObjectInstrumentation.toString(jSONObject);
        } else {
            string = null;
        }
        return new ClientSdkData("5a19174c-d4dc-436e-867c-866e396b4904", context, "com.amazon.android.apay.commonlibrary", "L.1.3.8", string);
    }

    public final void logCrashEvents(@NotNull Throwable throwable, String stitchingId) {
        throwable.getClass();
        CrashEventsLogger crashEventsLogger = b;
        if (crashEventsLogger != null) {
            crashEventsLogger.logCrashEvent(throwable, stitchingId);
        }
    }

    public static /* synthetic */ void addMetricEvent$default(String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        addMetricEvent(str, str2, str3);
    }

    public static /* synthetic */ void addMetricEvent$default(String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        addMetricEvent(str, str2, str3, str4, str5);
    }

    public static final void addMetricEvent(@NotNull String event, @NotNull String operationName, @NotNull String reasonCode, @NotNull String stackTrace, String stitchingId) {
        androidx.compose.ui.unit.a.D(event, operationName, reasonCode, stackTrace);
        KuberMetricEventsLogger kuberMetricEventsLogger = f14635a;
        if (kuberMetricEventsLogger != null) {
            kuberMetricEventsLogger.addMetricEvent(event, operationName, reasonCode, stackTrace, stitchingId);
        }
    }

    public static final void addMetricEvent(@NotNull String event, @NotNull String operationName, String stitchingId) {
        event.getClass();
        operationName.getClass();
        KuberMetricEventsLogger kuberMetricEventsLogger = f14635a;
        if (kuberMetricEventsLogger != null) {
            kuberMetricEventsLogger.addMetricEvent(event, operationName, stitchingId);
        }
    }
}
