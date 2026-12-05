package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\n\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/CloningInfo;", "", "isWorkProfile", "", "isAppClonerDetected", "isIslandAppDetected", "(ZZZ)V", "()Z", "setAppClonerDetected", "(Z)V", "setIslandAppDetected", "setWorkProfile", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CloningInfo {
    private boolean isAppClonerDetected;
    private boolean isIslandAppDetected;
    private boolean isWorkProfile;

    public /* synthetic */ CloningInfo(boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3);
    }

    /* JADX INFO: renamed from: isAppClonerDetected, reason: from getter */
    public final boolean getIsAppClonerDetected() {
        return this.isAppClonerDetected;
    }

    /* JADX INFO: renamed from: isIslandAppDetected, reason: from getter */
    public final boolean getIsIslandAppDetected() {
        return this.isIslandAppDetected;
    }

    /* JADX INFO: renamed from: isWorkProfile, reason: from getter */
    public final boolean getIsWorkProfile() {
        return this.isWorkProfile;
    }

    public final void setAppClonerDetected(boolean z) {
        this.isAppClonerDetected = z;
    }

    public final void setIslandAppDetected(boolean z) {
        this.isIslandAppDetected = z;
    }

    public final void setWorkProfile(boolean z) {
        this.isWorkProfile = z;
    }

    public CloningInfo(boolean z, boolean z2, boolean z3) {
        this.isWorkProfile = z;
        this.isAppClonerDetected = z2;
        this.isIslandAppDetected = z3;
    }

    public CloningInfo() {
        this(false, false, false, 7, null);
    }
}
