package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.compose.ui.unit.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/GPUInfo;", "", "gpuVendor", "", "gpuRenderer", "gpuVersion", "gpuExtensions", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGpuExtensions", "()Ljava/lang/String;", "getGpuRenderer", "getGpuVendor", "getGpuVersion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GPUInfo {

    @NotNull
    private final String gpuExtensions;

    @NotNull
    private final String gpuRenderer;

    @NotNull
    private final String gpuVendor;

    @NotNull
    private final String gpuVersion;

    public /* synthetic */ GPUInfo(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4);
    }

    @NotNull
    public final String getGpuExtensions() {
        return this.gpuExtensions;
    }

    @NotNull
    public final String getGpuRenderer() {
        return this.gpuRenderer;
    }

    @NotNull
    public final String getGpuVendor() {
        return this.gpuVendor;
    }

    @NotNull
    public final String getGpuVersion() {
        return this.gpuVersion;
    }

    public GPUInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.gpuVendor = str;
        this.gpuRenderer = str2;
        this.gpuVersion = str3;
        this.gpuExtensions = str4;
    }

    public GPUInfo() {
        this(null, null, null, null, 15, null);
    }
}
