package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import androidx.compose.ui.unit.a;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/models/EncryptedDeviceData;", "", PaymentConstants.PAYLOAD, "", "eaKey", "eaIV", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEaIV", "()Ljava/lang/String;", "getEaKey", "getPayload", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EncryptedDeviceData {

    @NotNull
    private final String eaIV;

    @NotNull
    private final String eaKey;

    @NotNull
    private final String payload;

    public EncryptedDeviceData(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.payload = str;
        this.eaKey = str2;
        this.eaIV = str3;
    }

    @NotNull
    public final String getEaIV() {
        return this.eaIV;
    }

    @NotNull
    public final String getEaKey() {
        return this.eaKey;
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }
}
