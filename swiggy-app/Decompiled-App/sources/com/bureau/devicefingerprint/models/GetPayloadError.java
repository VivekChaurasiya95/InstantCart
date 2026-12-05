package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bureau/devicefingerprint/models/GetPayloadError;", "", "(Ljava/lang/String;I)V", "PAYLOAD_ENCRYPTION_ERROR", "GET_PAYLOAD_IN_PROGRESS", "INIT_REQUIRED", "UNKNOWN", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum GetPayloadError {
    PAYLOAD_ENCRYPTION_ERROR,
    GET_PAYLOAD_IN_PROGRESS,
    INIT_REQUIRED,
    UNKNOWN
}
