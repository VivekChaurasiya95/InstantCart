package in.juspay.hyperupi;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lin/juspay/hyperupi/UPIConstants;", "", "()V", "DELIVERY_INTENT_BINDING", "", UPIConstants.MOBILE_DATA, UPIConstants.MOBILE_DATA_AND_WIFI, UPIConstants.NETWORK_PERMISSION_DENIED, UPIConstants.NETWORK_UNAVAILABLE, UPIConstants.SMS_DELIVERY, UPIConstants.SMS_SENT, UPIConstants.WIFI, "hyper-upi_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UPIConstants {

    @NotNull
    public static final String DELIVERY_INTENT_BINDING = "useSmsDeliveryIntentForDeviceBinding";

    @NotNull
    public static final UPIConstants INSTANCE = new UPIConstants();

    @NotNull
    public static final String MOBILE_DATA = "MOBILE_DATA";

    @NotNull
    public static final String MOBILE_DATA_AND_WIFI = "MOBILE_DATA_AND_WIFI";

    @NotNull
    public static final String NETWORK_PERMISSION_DENIED = "NETWORK_PERMISSION_DENIED";

    @NotNull
    public static final String NETWORK_UNAVAILABLE = "NETWORK_UNAVAILABLE";

    @NotNull
    public static final String SMS_DELIVERY = "SMS_DELIVERY";

    @NotNull
    public static final String SMS_SENT = "SMS_SENT";

    @NotNull
    public static final String WIFI = "WIFI";

    private UPIConstants() {
    }
}
