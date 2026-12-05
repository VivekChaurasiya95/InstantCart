package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MetaData;", "", "gpsEnabled", "", "networkEnabled", "clientInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/ClientInfo;", "(ZZLcom/bureau/devicefingerprint/models/devicedataholder/ClientInfo;)V", "getClientInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/ClientInfo;", "setClientInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/ClientInfo;)V", "getGpsEnabled", "()Z", "setGpsEnabled", "(Z)V", "getNetworkEnabled", "setNetworkEnabled", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MetaData {

    @NotNull
    private ClientInfo clientInfo;
    private boolean gpsEnabled;
    private boolean networkEnabled;

    public /* synthetic */ MetaData(boolean z, boolean z2, ClientInfo clientInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? new ClientInfo(null, null, null, 7, null) : clientInfo);
    }

    @NotNull
    public final ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    public final boolean getGpsEnabled() {
        return this.gpsEnabled;
    }

    public final boolean getNetworkEnabled() {
        return this.networkEnabled;
    }

    public final void setClientInfo(@NotNull ClientInfo clientInfo) {
        clientInfo.getClass();
        this.clientInfo = clientInfo;
    }

    public final void setGpsEnabled(boolean z) {
        this.gpsEnabled = z;
    }

    public final void setNetworkEnabled(boolean z) {
        this.networkEnabled = z;
    }

    public MetaData(boolean z, boolean z2, @NotNull ClientInfo clientInfo) {
        clientInfo.getClass();
        this.gpsEnabled = z;
        this.networkEnabled = z2;
        this.clientInfo = clientInfo;
    }

    public MetaData() {
        this(false, false, null, 7, null);
    }
}
