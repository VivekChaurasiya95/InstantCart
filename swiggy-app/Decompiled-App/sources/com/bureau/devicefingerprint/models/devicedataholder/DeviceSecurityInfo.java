package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b¢\u0006\u0002\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R:\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceSecurityInfo;", "", "encryptionStatus_", "", "isPinEnabled_", "", "securityProviders_", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/HashMap;)V", "getEncryptionStatus_", "()Ljava/lang/String;", "setEncryptionStatus_", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setPinEnabled_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSecurityProviders_", "()Ljava/util/HashMap;", "setSecurityProviders_", "(Ljava/util/HashMap;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeviceSecurityInfo {
    private String encryptionStatus_;
    private Boolean isPinEnabled_;
    private HashMap<String, String> securityProviders_;

    public /* synthetic */ DeviceSecurityInfo(String str, Boolean bool, HashMap map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : map);
    }

    public final String getEncryptionStatus_() {
        return this.encryptionStatus_;
    }

    public final HashMap<String, String> getSecurityProviders_() {
        return this.securityProviders_;
    }

    /* JADX INFO: renamed from: isPinEnabled_, reason: from getter */
    public final Boolean getIsPinEnabled_() {
        return this.isPinEnabled_;
    }

    public final void setEncryptionStatus_(String str) {
        this.encryptionStatus_ = str;
    }

    public final void setPinEnabled_(Boolean bool) {
        this.isPinEnabled_ = bool;
    }

    public final void setSecurityProviders_(HashMap<String, String> map) {
        this.securityProviders_ = map;
    }

    public DeviceSecurityInfo(String str, Boolean bool, HashMap<String, String> map) {
        this.encryptionStatus_ = str;
        this.isPinEnabled_ = bool;
        this.securityProviders_ = map;
    }

    public DeviceSecurityInfo() {
        this(null, null, null, 7, null);
    }
}
