package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/SignaturesInfo;", "", "isPlayStoreInstall_", "", "signatureHashcode_", "", "", "(Ljava/lang/Boolean;Ljava/util/List;)V", "()Ljava/lang/Boolean;", "setPlayStoreInstall_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSignatureHashcode_", "()Ljava/util/List;", "setSignatureHashcode_", "(Ljava/util/List;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SignaturesInfo {
    private Boolean isPlayStoreInstall_;
    private List<String> signatureHashcode_;

    public /* synthetic */ SignaturesInfo(Boolean bool, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : list);
    }

    public final List<String> getSignatureHashcode_() {
        return this.signatureHashcode_;
    }

    /* JADX INFO: renamed from: isPlayStoreInstall_, reason: from getter */
    public final Boolean getIsPlayStoreInstall_() {
        return this.isPlayStoreInstall_;
    }

    public final void setPlayStoreInstall_(Boolean bool) {
        this.isPlayStoreInstall_ = bool;
    }

    public final void setSignatureHashcode_(List<String> list) {
        this.signatureHashcode_ = list;
    }

    public SignaturesInfo(Boolean bool, List<String> list) {
        this.isPlayStoreInstall_ = bool;
        this.signatureHashcode_ = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SignaturesInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
