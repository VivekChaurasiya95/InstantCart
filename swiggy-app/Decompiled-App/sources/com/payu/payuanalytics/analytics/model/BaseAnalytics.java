package com.payu.payuanalytics.analytics.model;

import android.content.Context;
import com.payu.payuanalytics.analytics.listener.OnEventsLogListener;
import com.payu.payuanalytics.analytics.manager.AnalyticsDataManager;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.Metadata;
import okhttp3.Request;
import okhttp3.Response;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\u0002\u0010\u000bJ\b\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0005H\u0016J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0005H\u0016J\b\u0010(\u001a\u00020!H\u0016J\u0010\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020+H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R-\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012¨\u0006,"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", "Lcom/payu/payuanalytics/analytics/listener/OnEventsLogListener;", LogCategory.CONTEXT, "Landroid/content/Context;", PaymentConstants.URL, "", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Landroid/content/Context;Ljava/lang/String;Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;Ljava/util/HashMap;)V", "getAnalyticsConfig", "()Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "analyticsDataManager", "Lcom/payu/payuanalytics/analytics/manager/AnalyticsDataManager;", "analyticsFileName", "getAnalyticsFileName", "()Ljava/lang/String;", "setAnalyticsFileName", "(Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getHeaders", "()Ljava/util/HashMap;", "timerDelay", "", "getTimerDelay", "()J", "setTimerDelay", "(J)V", "getUrl", "cancelTimer", "", "getRequest", "Lokhttp3/Request$Builder;", "builder", "postData", "log", "eventData", "onEventsLoggedFailed", "onEventsLoggedSuccessful", "response", "Lokhttp3/Response;", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseAnalytics implements OnEventsLogListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f25223a;

    @NotNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AnalyticsConfig f25224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f25225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final AnalyticsDataManager f25228g;

    public BaseAnalytics(@NotNull Context context, @NotNull String str, @NotNull AnalyticsConfig analyticsConfig, @NotNull HashMap<String, String> map) {
        context.getClass();
        str.getClass();
        analyticsConfig.getClass();
        map.getClass();
        this.f25223a = context;
        this.b = str;
        this.f25224c = analyticsConfig;
        this.f25225d = map;
        this.f25226e = BaseAnalytics.class.getCanonicalName();
        this.f25227f = 5000L;
        this.f25228g = new AnalyticsDataManager(context, this);
    }

    public void cancelTimer() {
        this.f25228g.a();
    }

    @NotNull
    /* JADX INFO: renamed from: getAnalyticsConfig, reason: from getter */
    public final AnalyticsConfig getF25224c() {
        return this.f25224c;
    }

    /* JADX INFO: renamed from: getAnalyticsFileName, reason: from getter */
    public final String getF25226e() {
        return this.f25226e;
    }

    @NotNull
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final Context getF25223a() {
        return this.f25223a;
    }

    @NotNull
    public final HashMap<String, String> getHeaders() {
        return this.f25225d;
    }

    @NotNull
    public Request.Builder getRequest(@NotNull Request.Builder builder, @NotNull String postData) {
        builder.getClass();
        postData.getClass();
        return builder;
    }

    /* JADX INFO: renamed from: getTimerDelay, reason: from getter */
    public final long getF25227f() {
        return this.f25227f;
    }

    @NotNull
    /* JADX INFO: renamed from: getUrl, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public void log(@NotNull String eventData) {
        eventData.getClass();
        this.f25228g.a(eventData);
    }

    @Override // com.payu.payuanalytics.analytics.listener.OnEventsLogListener
    public void onEventsLoggedFailed() {
        this.f25228g.b();
    }

    @Override // com.payu.payuanalytics.analytics.listener.OnEventsLogListener
    public void onEventsLoggedSuccessful(@NotNull Response response) {
        response.getClass();
        AnalyticsDataManager analyticsDataManager = this.f25228g;
        analyticsDataManager.getClass();
        response.getClass();
        Context context = analyticsDataManager.f25205c;
        if (context != null) {
            context.deleteFile(analyticsDataManager.f25206d);
        }
        analyticsDataManager.b();
    }

    public final void setAnalyticsFileName(String str) {
        this.f25226e = str;
    }

    public final void setTimerDelay(long j2) {
        this.f25227f = j2;
    }
}
