package com.payu.payuanalytics.analytics.utils;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/payu/payuanalytics/analytics/utils/PayUAnalyticsConstant;", "", "()V", "PA_ANALYTICS_BUFFER_KEY", "", "PA_CLEVERTAP_URL", "PA_COMMAND_DEVICE_ANALYTICS_PARAM", "PA_COMMAND_EVENT_ANALYTICS_PARAM", "PA_CONTENT_TYPE_FORM_URL_ENCODED", "PA_CONTENT_TYPE_JSON", "PA_CT_ACCOUNT_ID", "PA_CT_DATA_PARAM", "PA_CT_PASSCODE", "PA_DEFAULT_ANALYTICS_FILE_NAME", "PA_PAYU_MERCHANT_TRANSACTION_ID", "PA_PRODUCTION_URL", "PA_STATUS", "PA_TEST_URL", "PA_TIMER_DELAY", "", "PA_TXN_ID", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayUAnalyticsConstant {

    @NotNull
    public static final PayUAnalyticsConstant INSTANCE = new PayUAnalyticsConstant();

    @NotNull
    public static final String PA_ANALYTICS_BUFFER_KEY = "analytics_buffer_key";

    @NotNull
    public static final String PA_CLEVERTAP_URL = "https://in.api.clevertap.com/1/upload";

    @NotNull
    public static final String PA_COMMAND_DEVICE_ANALYTICS_PARAM = "command=DeviceAnalytics&data=";

    @NotNull
    public static final String PA_COMMAND_EVENT_ANALYTICS_PARAM = "command=EventAnalytics&data=";

    @NotNull
    public static final String PA_CONTENT_TYPE_FORM_URL_ENCODED = "application/x-www-form-urlencoded";

    @NotNull
    public static final String PA_CONTENT_TYPE_JSON = "application/json";

    @NotNull
    public static final String PA_CT_ACCOUNT_ID = "X-CleverTap-Account-Id";

    @NotNull
    public static final String PA_CT_DATA_PARAM = "d";

    @NotNull
    public static final String PA_CT_PASSCODE = "X-CleverTap-Passcode";

    @NotNull
    public static final String PA_DEFAULT_ANALYTICS_FILE_NAME = "com.payu.payuanalytics.DefaultAnalyticsFile";

    @NotNull
    public static final String PA_PAYU_MERCHANT_TRANSACTION_ID = "payu_merchant_txnid";

    @NotNull
    public static final String PA_PRODUCTION_URL = "https://info.payu.in/merchant/MobileAnalytics";

    @NotNull
    public static final String PA_STATUS = "status";

    @NotNull
    public static final String PA_TEST_URL = "https://mobiletest.payu.in/merchant/MobileAnalytics";
    public static final long PA_TIMER_DELAY = 5000;

    @NotNull
    public static final String PA_TXN_ID = "txnid";
}
