package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;", "", "freeInternalStorageSpace", "", "(J)V", "getFreeInternalStorageSpace", "()J", "setFreeInternalStorageSpace", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class RawParameters {
    private long freeInternalStorageSpace;

    public /* synthetic */ RawParameters(long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1L : j2);
    }

    public final long getFreeInternalStorageSpace() {
        return this.freeInternalStorageSpace;
    }

    public final void setFreeInternalStorageSpace(long j2) {
        this.freeInternalStorageSpace = j2;
    }

    public RawParameters(long j2) {
        this.freeInternalStorageSpace = j2;
    }

    public RawParameters() {
        this(0L, 1, null);
    }
}
