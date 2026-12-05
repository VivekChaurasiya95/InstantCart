package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/models/PayLoadCallback;", "", "onError", "", "errorResponse", "Lcom/bureau/devicefingerprint/models/ErrorResponsePayloadCallback;", "onResult", "eventId", "", "encryptedDeviceData", "Lcom/bureau/devicefingerprint/models/EncryptedDeviceData;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface PayLoadCallback {
    void onError(@NotNull ErrorResponsePayloadCallback errorResponse);

    void onResult(@NotNull String eventId, EncryptedDeviceData encryptedDeviceData);
}
