package com.payu.payuanalytics.analytics.model;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BC\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/PayUAnalytics;", "Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Landroid/content/Context;Ljava/lang/String;Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;Ljava/util/HashMap;)V", "TAG", "getRequest", "Lokhttp3/Request$Builder;", "builder", "postData", "onEventsLoggedSuccessful", "", "response", "Lokhttp3/Response;", "Companion", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PayUAnalytics extends BaseAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PayUAnalytics f25230i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25231h;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/PayUAnalytics$Companion;", "", "()V", "INSTANCE", "Lcom/payu/payuanalytics/analytics/model/PayUAnalytics;", "getInstance", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PayUAnalytics getInstance(@NotNull Context context, @NotNull String url, @NotNull AnalyticsConfig analyticsConfig, @NotNull HashMap<String, String> headers) {
            context.getClass();
            url.getClass();
            analyticsConfig.getClass();
            headers.getClass();
            if (PayUAnalytics.f25230i == null) {
                synchronized (PayUAnalytics.class) {
                    if (PayUAnalytics.f25230i == null) {
                        PayUAnalytics.f25230i = new PayUAnalytics(context, url, analyticsConfig, headers, null);
                    }
                }
            }
            PayUAnalytics payUAnalytics = PayUAnalytics.f25230i;
            payUAnalytics.getClass();
            return payUAnalytics;
        }

        public Companion() {
        }
    }

    public PayUAnalytics(Context context, String str, AnalyticsConfig analyticsConfig, HashMap<String, String> map) {
        super(context, str, analyticsConfig, map);
        this.f25231h = q.a(PayUAnalytics.class).f();
        setAnalyticsFileName(PayUAnalytics.class.getCanonicalName());
    }

    @Override // com.payu.payuanalytics.analytics.model.BaseAnalytics
    @NotNull
    public Request.Builder getRequest(@NotNull Request.Builder builder, @NotNull String postData) {
        builder.getClass();
        postData.getClass();
        builder.post(RequestBody.INSTANCE.create(Intrinsics.i(postData, PayUAnalyticsConstant.PA_COMMAND_EVENT_ANALYTICS_PARAM), MediaType.INSTANCE.parse("application/x-www-form-urlencoded")));
        return builder;
    }

    @Override // com.payu.payuanalytics.analytics.model.BaseAnalytics, com.payu.payuanalytics.analytics.listener.OnEventsLogListener
    public void onEventsLoggedSuccessful(@NotNull Response response) {
        response.getClass();
        if (response.getCode() == 200) {
            super.onEventsLoggedSuccessful(response);
        } else {
            LogInstrumentation.d(this.f25231h, "json Object doesn't have status");
            super.onEventsLoggedFailed();
        }
    }

    public /* synthetic */ PayUAnalytics(Context context, String str, AnalyticsConfig analyticsConfig, HashMap map, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, analyticsConfig, map);
    }
}
