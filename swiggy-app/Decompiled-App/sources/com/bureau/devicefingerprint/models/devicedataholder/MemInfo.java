package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MemInfo;", "", "totalExternalStorageSpace_", "", "totalInternalStorageSpace_", "totalRAM_", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getTotalExternalStorageSpace_", "()Ljava/lang/Long;", "setTotalExternalStorageSpace_", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTotalInternalStorageSpace_", "setTotalInternalStorageSpace_", "getTotalRAM_", "setTotalRAM_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MemInfo {
    private Long totalExternalStorageSpace_;
    private Long totalInternalStorageSpace_;
    private Long totalRAM_;

    public /* synthetic */ MemInfo(Long l2, Long l3, Long l4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l2, (i2 & 2) != 0 ? null : l3, (i2 & 4) != 0 ? null : l4);
    }

    public final Long getTotalExternalStorageSpace_() {
        return this.totalExternalStorageSpace_;
    }

    public final Long getTotalInternalStorageSpace_() {
        return this.totalInternalStorageSpace_;
    }

    public final Long getTotalRAM_() {
        return this.totalRAM_;
    }

    public final void setTotalExternalStorageSpace_(Long l2) {
        this.totalExternalStorageSpace_ = l2;
    }

    public final void setTotalInternalStorageSpace_(Long l2) {
        this.totalInternalStorageSpace_ = l2;
    }

    public final void setTotalRAM_(Long l2) {
        this.totalRAM_ = l2;
    }

    public MemInfo(Long l2, Long l3, Long l4) {
        this.totalExternalStorageSpace_ = l2;
        this.totalInternalStorageSpace_ = l3;
        this.totalRAM_ = l4;
    }

    public MemInfo() {
        this(null, null, null, 7, null);
    }
}
