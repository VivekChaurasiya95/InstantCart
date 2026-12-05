package com.payu.threedsui.constants;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/payu/threedsui/constants/LoggingConstants;", "", "()V", "Companion", "3ds2-ui-sdk-android_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoggingConstants {

    @NotNull
    public static final String DEVICE_DETAILS = "Device Details";

    @NotNull
    public static final String FLOW_COMPLETED_WITHOUT_FALLBACK = "Flow Completed marked because fallback was not passed by merchant";

    @NotNull
    public static final String JS_CALLED_WITH = "JS Called for";

    @NotNull
    public static final String SDK_INITIALISATION = "SDK Initialisation";

    @NotNull
    public static final String THREEDS_WEBVIEW = "ThreeDS Webivew";

    @NotNull
    public static final String USER_PRESSED_BACK = "Back pressed by user";

    @NotNull
    public static final String WEBVIEW_AUTO_READ_OTP = "OTP Auto Read";

    @NotNull
    public static final String WEBVIEW_SUBMIT_BUTTON_FOUND = "Submit button found";

    @NotNull
    public static final String WEBVIEW_USER_PERMISSION_DENIED = "User denied OTP read permission";
}
