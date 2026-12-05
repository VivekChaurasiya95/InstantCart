package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b¢\u0006\u0002\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R:\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/CpuInfo;", "", "abiType_", "", "coreCount_", "", "cpuInfo_", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/HashMap;)V", "getAbiType_", "()Ljava/lang/String;", "setAbiType_", "(Ljava/lang/String;)V", "getCoreCount_", "()Ljava/lang/Integer;", "setCoreCount_", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCpuInfo_", "()Ljava/util/HashMap;", "setCpuInfo_", "(Ljava/util/HashMap;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CpuInfo {
    private String abiType_;
    private Integer coreCount_;
    private HashMap<String, String> cpuInfo_;

    public /* synthetic */ CpuInfo(String str, Integer num, HashMap map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : map);
    }

    public final String getAbiType_() {
        return this.abiType_;
    }

    public final Integer getCoreCount_() {
        return this.coreCount_;
    }

    public final HashMap<String, String> getCpuInfo_() {
        return this.cpuInfo_;
    }

    public final void setAbiType_(String str) {
        this.abiType_ = str;
    }

    public final void setCoreCount_(Integer num) {
        this.coreCount_ = num;
    }

    public final void setCpuInfo_(HashMap<String, String> map) {
        this.cpuInfo_ = map;
    }

    public CpuInfo(String str, Integer num, HashMap<String, String> map) {
        this.abiType_ = str;
        this.coreCount_ = num;
        this.cpuInfo_ = map;
    }

    public CpuInfo() {
        this(null, null, null, 7, null);
    }
}
