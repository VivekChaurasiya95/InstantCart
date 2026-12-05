package com.payu.threedsbase.constants;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/payu/threedsbase/constants/APIConstants;", "", "()V", "Companion", "3ds2-base-sdk-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class APIConstants {

    @NotNull
    public static final String ACCEPT_CHARSET = "Accept-Charset";

    @NotNull
    public static final String ACCEPT_CHARSET_VALUE = "UTF-8";

    @NotNull
    public static final String ACS_REFERENCE_NUMBER = "acsReferenceNumber";

    @NotNull
    public static final String ACS_RENDERING_TYPE = "acsRenderingType";

    @NotNull
    public static final String ACS_SIGNED_CONTENT = "acsSignedContent";

    @NotNull
    public static final String ACS_TEMPLATE = "acsTemplate";

    @NotNull
    public static final String ACS_TRANS_ID = "acsTransID";

    @NotNull
    public static final String ACS_TXN_ID = "acsTransactionID";

    @NotNull
    public static final String APPLICATION_FORM_URL_ENCODED = "application/x-www-form-urlencoded";

    @NotNull
    public static final String APPLICATION_JSON = "application/json";

    @NotNull
    public static final String AUTHENTICATION_INFO = "authentication_info";

    @NotNull
    public static final String AUTHENTICATION_INFO_VALUE = "[]";

    @NotNull
    public static final String AUTHENTICATION_PAYMENT_URL = "https://secure.payu.in/decoupled/AuthData";

    @NotNull
    public static final String AUTHORIZATION_PAYMENT_URL = "https://secure.payu.in/AuthorizeTransaction.php";

    @NotNull
    public static final String AUTH_ONLY = "auth_only";

    @NotNull
    public static final String AUTH_OUTSIDE_PAYU = "2";

    @NotNull
    public static final String AUTH_WITH_PAYU = "1";

    @NotNull
    public static final String AUTO_READ = "autoRead";

    @NotNull
    public static final String AUTO_SUBMIT = "autoSubmit";

    @NotNull
    public static final String BIN_INFO_API_DATA = "data";

    @NotNull
    public static final String BIN_INFO_BIN = "bin";

    @NotNull
    public static final String BIN_INFO_BINS_DATA = "bins_data";

    @NotNull
    public static final String BIN_INFO_CARD_TYPE = "card_type";

    @NotNull
    public static final String BIN_INFO_CATEGORY = "category";

    @NotNull
    public static final String BIN_INFO_ERROR_MESSAGE = "msg";

    @NotNull
    public static final String BIN_INFO_ISSUING_BANK = "issuing_bank";

    @NotNull
    public static final String BIN_INFO_IS_ATMPIN_CARD = "is_atmpin_card";

    @NotNull
    public static final String BIN_INFO_IS_DOMESTIC = "is_domestic";

    @NotNull
    public static final String BIN_INFO_IS_OTP_ON_THE_FLY = "is_otp_on_the_fly";

    @NotNull
    public static final String BIN_INFO_IS_SI_SUPPORTED = "is_si_supported";

    @NotNull
    public static final String BIN_INFO_MESSAGE_VERSION = "messageVersion";

    @NotNull
    public static final String BIN_INFO_VAR1_VALUE = "1";

    @NotNull
    public static final String BIN_INFO_VAR5_VALUE = "1";

    @NotNull
    public static final String BIN_INFO_VAR7_VALUE = "2.2.0";

    @NotNull
    public static final String CAVV = "cavv";

    @NotNull
    public static final String CB_URL = "https://cbjs.payu.in/js/sdk_js/v3/";

    @NotNull
    public static final String CHALLENGE_SUCCESS_VALUE = "Y";

    @NotNull
    public static final String CHECK_SUBMIT_BUTTON_AVAILABILITY = "checkOTPFieldAndSubmitButtonAvailability";

    @NotNull
    public static final String ECI = "eci";

    @NotNull
    public static final String ERROR = "error";

    @NotNull
    public static final String ERROR_MESSAGE = "errorMessage";

    @NotNull
    public static final String FAILURE = "FAILURE";

    @NotNull
    public static final String FILL_OTP = "fillOTP";

    @NotNull
    public static final String FURL = "furl";

    @NotNull
    public static final String HASH_ERROR_CODE = "EX087";

    @NotNull
    public static final String HAS_SUBMIT_BUTTON = "hasSubmitButton";

    @NotNull
    public static final String HEADER_ACCEPT = "accept";

    @NotNull
    public static final String HTTP_REQUEST_TYPE_GET = "GET";

    @NotNull
    public static final String HTTP_REQUEST_TYPE_POST = "POST";

    @NotNull
    public static final String INFO_URL = "https://info.payu.in/merchant/postservice.php?form=2";

    @NotNull
    public static final String INITIAILIZE = "initialize";

    @NotNull
    public static final String JS_EXTENSION = ".js";

    @NotNull
    public static final String LOCALE = "en_us";

    @NotNull
    public static final String MERCHANT_RESPONSE = "merchantResponse";

    @NotNull
    public static final String MERCHANT_RESPONSE_TIMEOUT = "merchantResponseTimeout";
    public static final long MERCHANT_RESPONSE_TIMEOUT_INTERVAL = 1000;

    @NotNull
    public static final String OTP = "otp";

    @NotNull
    public static final String OTP_CHALLENGE_DATA = "challengeData";

    @NotNull
    public static final String PAYMENT_API_ERROR_MESSAGE = "message";

    @NotNull
    public static final String PAYMENT_API_META_DATA = "metaData";

    @NotNull
    public static final String PAYMENT_API_POST_TO_BANK = "postToBank";

    @NotNull
    public static final String PAYMENT_API_RESULT = "result";

    @NotNull
    public static final String PAYMENT_SUCCESS_CODE = "E000";

    @NotNull
    public static final String PAYU_RESPONSE = "payUResponse";

    @NotNull
    public static final String POST_DATA = "postData";

    @NotNull
    public static final String REFERENCE_ID = "referenceId";

    @NotNull
    public static final String SECURE_URL = "https://secure.payu.in/_payment";

    @NotNull
    public static final String STATUS = "status";

    @NotNull
    public static final String STATUS_CODE = "statusCode";

    @NotNull
    public static final String SUBMIT_OTP = "submitOTP";

    @NotNull
    public static final String SUCCESS = "SUCCESS";
    public static final int SUCCESS_API_CODE = 200;

    @NotNull
    public static final String SURL = "surl";

    @NotNull
    public static final String TERM_URL = "termUrl";

    @NotNull
    public static final String TERM_URL_VALUE = "https://acssimuat.payubiz.in/termUrl/DecoupledResponse";

    @NotNull
    public static final String TEXT_HTML = "text/html; charset=utf-8";

    @NotNull
    public static final String THREE_DS_SERVER_TRANS_ID = "threeDSServerTransID";

    @NotNull
    public static final String THREE_DS_TRANS_ID = "threeDSTransID";

    @NotNull
    public static final String THREE_DS_TRANS_STATUS = "threeDSTransStatus";

    @NotNull
    public static final String THREE_DS_TRANS_STATUS_REASON = "threeDSTransStatusReason";

    @NotNull
    public static final String THREE_DS_VERSION = "threeDSVersion";

    @NotNull
    public static final String THREE_DS_VERSION_VALUE = "2.";

    @NotNull
    public static final String TLS = "TLS";

    @NotNull
    public static final String TLS_V1 = "TLSv1";

    @NotNull
    public static final String TLS_V1_1 = "TLSv1.1";

    @NotNull
    public static final String TLS_V1_2 = "TLSv1.2";

    @NotNull
    public static final String TXN_S2S_FLOW = "txn_s2s_flow";

    @NotNull
    public static final String TXN_S2S_FLOW_VALUE = "4";

    @NotNull
    public static final String UAT_AUTHENTICATION_PAYMENT_URL = "https://test.payu.in/decoupled/AuthData";

    @NotNull
    public static final String UAT_AUTHORIZATION_PAYMENT_URL = "https://test.payu.in/AuthorizeTransaction.php";

    @NotNull
    public static final String UAT_INFO_URL = "https://apitest.payu.in/merchant/postservice.php?form=2";

    @NotNull
    public static final String UAT_SECURE_URL = "https://test.payu.in/_payment";

    @NotNull
    public static final String UAT_TERM_URL_VALUE = "https://acssimuat.payubiz.in/termUrl/DecoupledResponse";

    @NotNull
    public static final String UTF_8 = "UTF-8";

    @NotNull
    public static final String WEBVIEW_INTERFACE = "PayU";

    @NotNull
    public static final String WIBMO_SDK_MAX_TIMEOUT = "05";
}
