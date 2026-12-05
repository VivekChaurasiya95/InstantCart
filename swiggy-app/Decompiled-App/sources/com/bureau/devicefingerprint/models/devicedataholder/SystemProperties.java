package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0002\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;", "", "bootMode_", "", "serialNo_", "kernelQEMUEnabled_", "", "systemProperties", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getBootMode_", "()Ljava/lang/String;", "setBootMode_", "(Ljava/lang/String;)V", "getKernelQEMUEnabled_", "()Ljava/lang/Boolean;", "setKernelQEMUEnabled_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSerialNo_", "setSerialNo_", "getSystemProperties", "()Ljava/util/List;", "setSystemProperties", "(Ljava/util/List;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class SystemProperties {
    private String bootMode_;
    private Boolean kernelQEMUEnabled_;
    private String serialNo_;

    @NotNull
    private List<String> systemProperties;

    public SystemProperties(String str, String str2, Boolean bool, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? EmptyList.f87280a : list);
    }

    public final String getBootMode_() {
        return this.bootMode_;
    }

    public final Boolean getKernelQEMUEnabled_() {
        return this.kernelQEMUEnabled_;
    }

    public final String getSerialNo_() {
        return this.serialNo_;
    }

    @NotNull
    public final List<String> getSystemProperties() {
        return this.systemProperties;
    }

    public final void setBootMode_(String str) {
        this.bootMode_ = str;
    }

    public final void setKernelQEMUEnabled_(Boolean bool) {
        this.kernelQEMUEnabled_ = bool;
    }

    public final void setSerialNo_(String str) {
        this.serialNo_ = str;
    }

    public final void setSystemProperties(@NotNull List<String> list) {
        list.getClass();
        this.systemProperties = list;
    }

    public SystemProperties(String str, String str2, Boolean bool, @NotNull List<String> list) {
        list.getClass();
        this.bootMode_ = str;
        this.serialNo_ = str2;
        this.kernelQEMUEnabled_ = bool;
        this.systemProperties = list;
    }

    public SystemProperties() {
        this(null, null, null, null, 15, null);
    }
}
