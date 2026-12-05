package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bureau/devicefingerprint/models/ErrorResponse;", "", "message", "", CLConstants.FIELD_ERROR_CODE, "eventId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "setErrorCode", "(Ljava/lang/String;)V", "getEventId", "setEventId", "getMessage", "setMessage", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ErrorResponse {

    @NotNull
    private String errorCode;
    private String eventId;

    @NotNull
    private String message;

    public ErrorResponse(@NotNull String str, @NotNull String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.message = str;
        this.errorCode = str2;
        this.eventId = str3;
    }

    @NotNull
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final void setErrorCode(@NotNull String str) {
        str.getClass();
        this.errorCode = str;
    }

    public final void setEventId(String str) {
        this.eventId = str;
    }

    public final void setMessage(@NotNull String str) {
        str.getClass();
        this.message = str;
    }

    public /* synthetic */ ErrorResponse(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3);
    }
}
