package com.payu.payuanalytics.analytics.factory;

import android.content.Context;
import android.webkit.URLUtil;
import androidx.work.impl.model.p;
import com.payu.payuanalytics.R;
import com.payu.payuanalytics.analytics.model.AnalyticsConfig;
import com.payu.payuanalytics.analytics.model.AnalyticsType;
import com.payu.payuanalytics.analytics.model.BaseAnalytics;
import com.payu.payuanalytics.analytics.model.ClevertapAnalytics;
import com.payu.payuanalytics.analytics.model.PayUAnalytics;
import com.payu.payuanalytics.analytics.model.PayUDeviceAnalytics;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.io.a;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J$\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/payu/payuanalytics/analytics/factory/AnalyticsFactory;", "", LogCategory.CONTEXT, "Landroid/content/Context;", "analyticsConfig", "Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "(Landroid/content/Context;Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;)V", "getAnalyticsConfig", "()Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "setAnalyticsConfig", "(Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;)V", "getContext", "()Landroid/content/Context;", "getAnalyticsClass", "Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", "type", "Lcom/payu/payuanalytics/analytics/model/AnalyticsType;", "getHeaders", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getUrl", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnalyticsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f25203a;

    @NotNull
    public AnalyticsConfig b;

    public AnalyticsFactory(@NotNull Context context, @NotNull AnalyticsConfig analyticsConfig) {
        context.getClass();
        analyticsConfig.getClass();
        this.f25203a = context;
        this.b = analyticsConfig;
    }

    public final HashMap<String, String> a() {
        HashMap<String, String> headers = this.b.getHeaders();
        return headers.isEmpty() ? new HashMap<>() : headers;
    }

    public final String b() {
        String f25220e = this.b.getF25220e();
        if (f25220e == null || f25220e.length() == 0 || !URLUtil.isValidUrl(this.b.getF25220e())) {
            return this.b.getF25217a() ? PayUAnalyticsConstant.PA_PRODUCTION_URL : PayUAnalyticsConstant.PA_TEST_URL;
        }
        String f25220e2 = this.b.getF25220e();
        return f25220e2 == null ? "" : f25220e2;
    }

    @NotNull
    public final BaseAnalytics getAnalyticsClass(@NotNull AnalyticsType type) {
        String f25218c;
        type.getClass();
        int iOrdinal = type.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return PayUAnalytics.INSTANCE.getInstance(this.f25203a, b(), this.b, a());
            }
            if (iOrdinal == 2) {
                return PayUDeviceAnalytics.INSTANCE.getInstance(this.f25203a, b(), this.b, a());
            }
            p.j();
            return null;
        }
        String b = this.b.getB();
        if (b != null && b.length() != 0 && (f25218c = this.b.getF25218c()) != null && f25218c.length() != 0) {
            return ClevertapAnalytics.INSTANCE.getInstance(this.f25203a, PayUAnalyticsConstant.PA_CLEVERTAP_URL, this.b, a());
        }
        a.s(this.f25203a.getString(R.string.account_id_and_passcode_is_required_for_clevertap));
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getAnalyticsConfig, reason: from getter */
    public final AnalyticsConfig getB() {
        return this.b;
    }

    @NotNull
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final Context getF25203a() {
        return this.f25203a;
    }

    public final void setAnalyticsConfig(@NotNull AnalyticsConfig analyticsConfig) {
        analyticsConfig.getClass();
        this.b = analyticsConfig;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnalyticsFactory(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ AnalyticsFactory(Context context, AnalyticsConfig analyticsConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? new AnalyticsConfig() : analyticsConfig);
    }
}
