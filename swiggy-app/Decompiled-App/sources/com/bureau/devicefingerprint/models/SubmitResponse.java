package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import com.bureau.devicefingerprint.models.devicedataholder.Insights;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/bureau/devicefingerprint/models/SubmitResponse;", "", "message", "", "eventId", "insights", "Lcom/bureau/devicefingerprint/models/devicedataholder/Insights;", "action", "iv", "(Ljava/lang/String;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/Insights;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "getEventId", "setEventId", "getInsights", "()Lcom/bureau/devicefingerprint/models/devicedataholder/Insights;", "setInsights", "(Lcom/bureau/devicefingerprint/models/devicedataholder/Insights;)V", "getIv", "setIv", "getMessage", "setMessage", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SubmitResponse {
    private String action;

    @NotNull
    private String eventId;
    private Insights insights;
    private String iv;

    @NotNull
    private String message;

    public SubmitResponse(@NotNull String str, @NotNull String str2, Insights insights, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.message = str;
        this.eventId = str2;
        this.insights = insights;
        this.action = str3;
        this.iv = str4;
    }

    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    public final Insights getInsights() {
        return this.insights;
    }

    public final String getIv() {
        return this.iv;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setEventId(@NotNull String str) {
        str.getClass();
        this.eventId = str;
    }

    public final void setInsights(Insights insights) {
        this.insights = insights;
    }

    public final void setIv(String str) {
        this.iv = str;
    }

    public final void setMessage(@NotNull String str) {
        str.getClass();
        this.message = str;
    }

    public /* synthetic */ SubmitResponse(String str, String str2, Insights insights, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : insights, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }
}
