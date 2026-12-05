package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\n\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/VirtualOSDetectionInfo;", "", "isDetectedBasedOnPathCheck", "", "isProcMapsEmpty", "isSensitivePermissionGranted", "(ZZZ)V", "()Z", "setDetectedBasedOnPathCheck", "(Z)V", "setProcMapsEmpty", "setSensitivePermissionGranted", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VirtualOSDetectionInfo {
    private boolean isDetectedBasedOnPathCheck;
    private boolean isProcMapsEmpty;
    private boolean isSensitivePermissionGranted;

    public /* synthetic */ VirtualOSDetectionInfo(boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3);
    }

    /* JADX INFO: renamed from: isDetectedBasedOnPathCheck, reason: from getter */
    public final boolean getIsDetectedBasedOnPathCheck() {
        return this.isDetectedBasedOnPathCheck;
    }

    /* JADX INFO: renamed from: isProcMapsEmpty, reason: from getter */
    public final boolean getIsProcMapsEmpty() {
        return this.isProcMapsEmpty;
    }

    /* JADX INFO: renamed from: isSensitivePermissionGranted, reason: from getter */
    public final boolean getIsSensitivePermissionGranted() {
        return this.isSensitivePermissionGranted;
    }

    public final void setDetectedBasedOnPathCheck(boolean z) {
        this.isDetectedBasedOnPathCheck = z;
    }

    public final void setProcMapsEmpty(boolean z) {
        this.isProcMapsEmpty = z;
    }

    public final void setSensitivePermissionGranted(boolean z) {
        this.isSensitivePermissionGranted = z;
    }

    public VirtualOSDetectionInfo(boolean z, boolean z2, boolean z3) {
        this.isDetectedBasedOnPathCheck = z;
        this.isProcMapsEmpty = z2;
        this.isSensitivePermissionGranted = z3;
    }

    public VirtualOSDetectionInfo() {
        this(false, false, false, 7, null);
    }
}
