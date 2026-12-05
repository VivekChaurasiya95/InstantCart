package com.amazon.android.apay.commonlibrary.interfaces.external;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/external/MerchantConstants;", "", "()V", MerchantConstants.AUTH_ERROR, "", MerchantConstants.BROWSING_EXPERIENCE_ERROR, MerchantConstants.CUSTOM_TAB_TOOLBAR_COLOR, "ERROR", MerchantConstants.ERROR_TYPE, MerchantConstants.MERCHANT_ID, MerchantConstants.MESSAGE, MerchantConstants.PAYMENT_ERROR, "SUCCESS", MerchantConstants.VIEW_TYPE, "VIEW_TYPE_APP", "VIEW_TYPE_BROWSER", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MerchantConstants {

    @NotNull
    public static final String AUTH_ERROR = "AUTH_ERROR";

    @NotNull
    public static final String BROWSING_EXPERIENCE_ERROR = "BROWSING_EXPERIENCE_ERROR";

    @NotNull
    public static final String CUSTOM_TAB_TOOLBAR_COLOR = "CUSTOM_TAB_TOOLBAR_COLOR";

    @NotNull
    public static final String ERROR = "ERROR";

    @NotNull
    public static final String ERROR_TYPE = "ERROR_TYPE";

    @NotNull
    public static final MerchantConstants INSTANCE = new MerchantConstants();

    @NotNull
    public static final String MERCHANT_ID = "MERCHANT_ID";

    @NotNull
    public static final String MESSAGE = "MESSAGE";

    @NotNull
    public static final String PAYMENT_ERROR = "PAYMENT_ERROR";

    @NotNull
    public static final String SUCCESS = "SUCCESS";

    @NotNull
    public static final String VIEW_TYPE = "VIEW_TYPE";

    @NotNull
    public static final String VIEW_TYPE_APP = "AMAZON_APP";

    @NotNull
    public static final String VIEW_TYPE_BROWSER = "WEB_BROWSER";
}
