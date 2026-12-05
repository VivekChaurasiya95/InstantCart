package com.payu.payuanalytics.analytics.model;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010BC\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¨\u0006\u0011"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/ClevertapAnalytics;", "Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Landroid/content/Context;Ljava/lang/String;Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;Ljava/util/HashMap;)V", "getRequest", "Lokhttp3/Request$Builder;", "builder", "postData", "Companion", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class ClevertapAnalytics extends BaseAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static ClevertapAnalytics f25229h;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/ClevertapAnalytics$Companion;", "", "()V", "INSTANCE", "Lcom/payu/payuanalytics/analytics/model/ClevertapAnalytics;", "getInstance", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ClevertapAnalytics getInstance(@NotNull Context context, @NotNull String url, @NotNull AnalyticsConfig analyticsConfig, @NotNull HashMap<String, String> headers) {
            context.getClass();
            url.getClass();
            analyticsConfig.getClass();
            headers.getClass();
            if (ClevertapAnalytics.f25229h == null) {
                synchronized (ClevertapAnalytics.class) {
                    if (ClevertapAnalytics.f25229h == null) {
                        ClevertapAnalytics.f25229h = new ClevertapAnalytics(context, url, analyticsConfig, headers, null);
                    }
                }
            }
            ClevertapAnalytics clevertapAnalytics = ClevertapAnalytics.f25229h;
            clevertapAnalytics.getClass();
            return clevertapAnalytics;
        }

        public Companion() {
        }
    }

    public ClevertapAnalytics(Context context, String str, AnalyticsConfig analyticsConfig, HashMap<String, String> map) {
        super(context, str, analyticsConfig, map);
        setAnalyticsFileName(ClevertapAnalytics.class.getCanonicalName());
    }

    @Override // com.payu.payuanalytics.analytics.model.BaseAnalytics
    @NotNull
    public Request.Builder getRequest(@NotNull Request.Builder builder, @NotNull String postData) {
        builder.getClass();
        postData.getClass();
        String b = getF25224c().getB();
        b.getClass();
        builder.addHeader(PayUAnalyticsConstant.PA_CT_ACCOUNT_ID, b);
        String f25218c = getF25224c().getF25218c();
        f25218c.getClass();
        builder.addHeader(PayUAnalyticsConstant.PA_CT_PASSCODE, f25218c);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PayUAnalyticsConstant.PA_CT_DATA_PARAM, new JSONArray(postData));
        } catch (JSONException unused) {
        }
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        builder.post(companion.create(string, MediaType.INSTANCE.parse("application/json")));
        return builder;
    }

    public /* synthetic */ ClevertapAnalytics(Context context, String str, AnalyticsConfig analyticsConfig, HashMap map, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, analyticsConfig, map);
    }
}
