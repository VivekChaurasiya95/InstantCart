package com.payu.otpparser;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/payu/otpparser/Constants;", "", "()V", "CONSENT_FAILURE", "", "EVENT_KEY", "MERCHANT_KEY", "NATIVE_SMS_READER_PERMISSION_ID", "", "OTP_FETCHED_CONSENT", "OTP_FETCHED_RECEIVER", "OTP_FETCH_FAILED_RECEIVER", "OTP_PARSER_SDK_EVENT", "PACKAGE_NAME", "PERMISSION_DENIED_SMS_RECEIVE", "PERMISSION_GRANTED_ALREADY", "PERMISSION_GRANTED_SMS_RECEIVE", "REQUESTED_CONSENT_PERMISSION", "REQUESTED_SMS_PERMISSION", "TIMESTAMP", "TXNID", "USER_DENIED_CONSENT", "VALUE", "VERSION_CODE", "payu-otp-parser-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Constants {

    @NotNull
    public static final String CONSENT_FAILURE = "consent_failure";

    @NotNull
    public static final String EVENT_KEY = "event_key";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String MERCHANT_KEY = "merchant_key";
    public static final int NATIVE_SMS_READER_PERMISSION_ID = 101;

    @NotNull
    public static final String OTP_FETCHED_CONSENT = "otp_fetched_consent";

    @NotNull
    public static final String OTP_FETCHED_RECEIVER = "otp_fetched_receiver";

    @NotNull
    public static final String OTP_FETCH_FAILED_RECEIVER = "otp_fetch_failed_receiver";

    @NotNull
    public static final String OTP_PARSER_SDK_EVENT = "otp_parser_sdk_event";

    @NotNull
    public static final String PACKAGE_NAME = "package_name";

    @NotNull
    public static final String PERMISSION_DENIED_SMS_RECEIVE = "permission_denied_receiver";

    @NotNull
    public static final String PERMISSION_GRANTED_ALREADY = "permission_granted_already";

    @NotNull
    public static final String PERMISSION_GRANTED_SMS_RECEIVE = "permission_granted_receiver";

    @NotNull
    public static final String REQUESTED_CONSENT_PERMISSION = "requested_consent_permission";

    @NotNull
    public static final String REQUESTED_SMS_PERMISSION = "requested_sms_permission";

    @NotNull
    public static final String TIMESTAMP = "ts";

    @NotNull
    public static final String TXNID = "txnid";

    @NotNull
    public static final String USER_DENIED_CONSENT = "user_denied_consent";

    @NotNull
    public static final String VALUE = "event_value";

    @NotNull
    public static final String VERSION_CODE = "application_version";
}
