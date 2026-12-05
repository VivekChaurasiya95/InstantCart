package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bureau/devicefingerprint/models/ErrorResponsePayloadCallback;", "", "message", "Lcom/bureau/devicefingerprint/models/GetPayloadError;", "eventId", "", "(Lcom/bureau/devicefingerprint/models/GetPayloadError;Ljava/lang/String;)V", "getEventId", "()Ljava/lang/String;", "setEventId", "(Ljava/lang/String;)V", "getMessage", "()Lcom/bureau/devicefingerprint/models/GetPayloadError;", "setMessage", "(Lcom/bureau/devicefingerprint/models/GetPayloadError;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ErrorResponsePayloadCallback {
    private String eventId;

    @NotNull
    private GetPayloadError message;

    public ErrorResponsePayloadCallback(@NotNull GetPayloadError getPayloadError, String str) {
        getPayloadError.getClass();
        this.message = getPayloadError;
        this.eventId = str;
    }

    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final GetPayloadError getMessage() {
        return this.message;
    }

    public final void setEventId(String str) {
        this.eventId = str;
    }

    public final void setMessage(@NotNull GetPayloadError getPayloadError) {
        getPayloadError.getClass();
        this.message = getPayloadError;
    }

    public /* synthetic */ ErrorResponsePayloadCallback(GetPayloadError getPayloadError, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(getPayloadError, (i2 & 2) != 0 ? null : str);
    }
}
