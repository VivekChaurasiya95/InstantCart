package com.phonepe.intent.sdk.contracts;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/phonepe/intent/sdk/contracts/DeviceIdListener;", "", "onDeviceIdAvailable", "", CLConstants.SALT_FIELD_DEVICE_ID, "", "IntentSDK_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DeviceIdListener {
    void onDeviceIdAvailable(String deviceId);
}
