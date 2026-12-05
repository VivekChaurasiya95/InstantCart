package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB[\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019¨\u0006 "}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSystemProperties;", "Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;", "attributeData_", "", "density_", "deviceProps_", "fakeCamera_", "kernelGlESEnabled_", "", "kernelVMRunning_", "mainKeyEnabled_", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAttributeData_", "()Ljava/lang/String;", "setAttributeData_", "(Ljava/lang/String;)V", "getDensity_", "setDensity_", "getDeviceProps_", "setDeviceProps_", "getFakeCamera_", "setFakeCamera_", "getKernelGlESEnabled_", "()Ljava/lang/Boolean;", "setKernelGlESEnabled_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getKernelVMRunning_", "setKernelVMRunning_", "getMainKeyEnabled_", "setMainKeyEnabled_", "Companion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MaxSystemProperties extends SystemProperties {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private String attributeData_;
    private String density_;
    private String deviceProps_;
    private String fakeCamera_;
    private Boolean kernelGlESEnabled_;
    private Boolean kernelVMRunning_;
    private Boolean mainKeyEnabled_;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jc\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSystemProperties$Companion;", "", "()V", "toMaxSystemProperties", "Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSystemProperties;", "Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;", "attributeData_", "", "density_", "deviceProps_", "fakeCamera_", "kernelGlESEnabled_", "", "kernelVMRunning_", "mainKeyEnabled_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSystemProperties;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ MaxSystemProperties toMaxSystemProperties$default(Companion companion, SystemProperties systemProperties, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            if ((i2 & 4) != 0) {
                str3 = null;
            }
            if ((i2 & 8) != 0) {
                str4 = null;
            }
            if ((i2 & 16) != 0) {
                bool = null;
            }
            if ((i2 & 32) != 0) {
                bool2 = null;
            }
            if ((i2 & 64) != 0) {
                bool3 = null;
            }
            return companion.toMaxSystemProperties(systemProperties, str, str2, str3, str4, bool, bool2, bool3);
        }

        @NotNull
        public final MaxSystemProperties toMaxSystemProperties(@NotNull SystemProperties systemProperties, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3) {
            systemProperties.getClass();
            MaxSystemProperties maxSystemProperties = new MaxSystemProperties(str, str2, str3, str4, bool, bool2, bool3, null);
            maxSystemProperties.setBootMode_(systemProperties.getBootMode_());
            maxSystemProperties.setSerialNo_(systemProperties.getSerialNo_());
            maxSystemProperties.setKernelQEMUEnabled_(systemProperties.getKernelQEMUEnabled_());
            maxSystemProperties.setSystemProperties(systemProperties.getSystemProperties());
            return maxSystemProperties;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MaxSystemProperties(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : bool, (i2 & 32) != 0 ? null : bool2, (i2 & 64) != 0 ? null : bool3);
    }

    public final String getAttributeData_() {
        return this.attributeData_;
    }

    public final String getDensity_() {
        return this.density_;
    }

    public final String getDeviceProps_() {
        return this.deviceProps_;
    }

    public final String getFakeCamera_() {
        return this.fakeCamera_;
    }

    public final Boolean getKernelGlESEnabled_() {
        return this.kernelGlESEnabled_;
    }

    public final Boolean getKernelVMRunning_() {
        return this.kernelVMRunning_;
    }

    public final Boolean getMainKeyEnabled_() {
        return this.mainKeyEnabled_;
    }

    public final void setAttributeData_(String str) {
        this.attributeData_ = str;
    }

    public final void setDensity_(String str) {
        this.density_ = str;
    }

    public final void setDeviceProps_(String str) {
        this.deviceProps_ = str;
    }

    public final void setFakeCamera_(String str) {
        this.fakeCamera_ = str;
    }

    public final void setKernelGlESEnabled_(Boolean bool) {
        this.kernelGlESEnabled_ = bool;
    }

    public final void setKernelVMRunning_(Boolean bool) {
        this.kernelVMRunning_ = bool;
    }

    public final void setMainKeyEnabled_(Boolean bool) {
        this.mainKeyEnabled_ = bool;
    }

    private MaxSystemProperties(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3) {
        super(null, null, null, null, 15, null);
        this.attributeData_ = str;
        this.density_ = str2;
        this.deviceProps_ = str3;
        this.fakeCamera_ = str4;
        this.kernelGlESEnabled_ = bool;
        this.kernelVMRunning_ = bool2;
        this.mainKeyEnabled_ = bool3;
    }

    public /* synthetic */ MaxSystemProperties(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, bool, bool2, bool3);
    }
}
