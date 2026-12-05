package com.payu.payuanalytics.analytics.model;

import android.content.Context;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsUtil;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBC\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¨\u0006\u001b"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/PayUDeviceAnalytics;", "Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Landroid/content/Context;Ljava/lang/String;Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;Ljava/util/HashMap;)V", "getRequest", "Lokhttp3/Request$Builder;", "builder", "postData", "getTxnIdFromJson", APIConstants.BIN_INFO_ERROR_MESSAGE, "log", "", "data", "onEventsLoggedSuccessful", "response", "Lokhttp3/Response;", "shouldLog", "", "Companion", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayUDeviceAnalytics extends BaseAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static PayUDeviceAnalytics f25232h;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/PayUDeviceAnalytics$Companion;", "", "()V", "INSTANCE", "Lcom/payu/payuanalytics/analytics/model/PayUDeviceAnalytics;", "getInstance", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PayUDeviceAnalytics getInstance(@NotNull Context context, @NotNull String url, @NotNull AnalyticsConfig analyticsConfig, @NotNull HashMap<String, String> headers) {
            context.getClass();
            url.getClass();
            analyticsConfig.getClass();
            headers.getClass();
            if (PayUDeviceAnalytics.f25232h == null) {
                synchronized (PayUDeviceAnalytics.class) {
                    if (PayUDeviceAnalytics.f25232h == null) {
                        PayUDeviceAnalytics.f25232h = new PayUDeviceAnalytics(context, url, analyticsConfig, headers, null);
                    }
                }
            }
            PayUDeviceAnalytics payUDeviceAnalytics = PayUDeviceAnalytics.f25232h;
            payUDeviceAnalytics.getClass();
            return payUDeviceAnalytics;
        }

        public Companion() {
        }
    }

    public PayUDeviceAnalytics(Context context, String str, AnalyticsConfig analyticsConfig, HashMap<String, String> map) {
        super(context, str, analyticsConfig, map);
        setAnalyticsFileName(PayUDeviceAnalytics.class.getCanonicalName());
    }

    public final String a(String str) {
        try {
            str.getClass();
            String string = new JSONObject(str).getString("txnid");
            string.getClass();
            return string;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.payu.payuanalytics.analytics.model.BaseAnalytics
    @NotNull
    public Request.Builder getRequest(@NotNull Request.Builder builder, @NotNull String postData) {
        builder.getClass();
        postData.getClass();
        builder.post(RequestBody.INSTANCE.create(Intrinsics.i(postData, PayUAnalyticsConstant.PA_COMMAND_DEVICE_ANALYTICS_PARAM), MediaType.INSTANCE.parse("application/x-www-form-urlencoded")));
        return builder;
    }

    @Override // com.payu.payuanalytics.analytics.model.BaseAnalytics
    public void log(@NotNull String data) {
        data.getClass();
        Context f25223a = getF25223a();
        try {
            String strA = a(data);
            PayUAnalyticsUtil payUAnalyticsUtil = PayUAnalyticsUtil.f25236a;
            if (Intrinsics.e(payUAnalyticsUtil.b(f25223a, PayUAnalyticsConstant.PA_ANALYTICS_BUFFER_KEY, PayUAnalyticsConstant.PA_PAYU_MERCHANT_TRANSACTION_ID), strA)) {
                return;
            }
            payUAnalyticsUtil.a(getF25223a(), PayUAnalyticsConstant.PA_ANALYTICS_BUFFER_KEY, PayUAnalyticsConstant.PA_PAYU_MERCHANT_TRANSACTION_ID, a(data));
            super.log(data);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.payu.payuanalytics.analytics.model.BaseAnalytics, com.payu.payuanalytics.analytics.listener.OnEventsLogListener
    public void onEventsLoggedSuccessful(@NotNull Response response) {
        response.getClass();
        ResponseBody body = response.getBody();
        if (body != null && new JSONObject(body.string()).has("status")) {
            super.onEventsLoggedSuccessful(response);
        }
    }

    public /* synthetic */ PayUDeviceAnalytics(Context context, String str, AnalyticsConfig analyticsConfig, HashMap map, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, analyticsConfig, map);
    }
}
