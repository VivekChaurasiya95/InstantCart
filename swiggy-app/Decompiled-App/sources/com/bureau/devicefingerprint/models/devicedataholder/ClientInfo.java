package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.compose.ui.unit.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/ClientInfo;", "", "clientAppPackage", "", "clientAppVersion", "clientAppName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientAppName", "()Ljava/lang/String;", "setClientAppName", "(Ljava/lang/String;)V", "getClientAppPackage", "setClientAppPackage", "getClientAppVersion", "setClientAppVersion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClientInfo {

    @NotNull
    private String clientAppName;

    @NotNull
    private String clientAppPackage;

    @NotNull
    private String clientAppVersion;

    public /* synthetic */ ClientInfo(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    @NotNull
    public final String getClientAppName() {
        return this.clientAppName;
    }

    @NotNull
    public final String getClientAppPackage() {
        return this.clientAppPackage;
    }

    @NotNull
    public final String getClientAppVersion() {
        return this.clientAppVersion;
    }

    public final void setClientAppName(@NotNull String str) {
        str.getClass();
        this.clientAppName = str;
    }

    public final void setClientAppPackage(@NotNull String str) {
        str.getClass();
        this.clientAppPackage = str;
    }

    public final void setClientAppVersion(@NotNull String str) {
        str.getClass();
        this.clientAppVersion = str;
    }

    public ClientInfo(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.clientAppPackage = str;
        this.clientAppVersion = str2;
        this.clientAppName = str3;
    }

    public ClientInfo() {
        this(null, null, null, 7, null);
    }
}
