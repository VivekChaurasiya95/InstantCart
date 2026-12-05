package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/SocialEngineeringInfo;", "", "isSocialEngineeringAppInstalled", "", "(Z)V", "()Z", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SocialEngineeringInfo {
    private final boolean isSocialEngineeringAppInstalled;

    public /* synthetic */ SocialEngineeringInfo(boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: isSocialEngineeringAppInstalled, reason: from getter */
    public final boolean getIsSocialEngineeringAppInstalled() {
        return this.isSocialEngineeringAppInstalled;
    }

    public SocialEngineeringInfo(boolean z) {
        this.isSocialEngineeringAppInstalled = z;
    }

    public SocialEngineeringInfo() {
        this(false, 1, null);
    }
}
