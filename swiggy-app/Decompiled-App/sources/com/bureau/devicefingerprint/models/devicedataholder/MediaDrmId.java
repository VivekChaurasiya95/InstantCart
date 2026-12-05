package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MediaDrmId;", "", "drmId_", "", "gdId", "dsl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDrmId_", "()Ljava/lang/String;", "getDsl", "getGdId", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaDrmId {
    private final String drmId_;
    private final String dsl;
    private final String gdId;

    public /* synthetic */ MediaDrmId(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public final String getDrmId_() {
        return this.drmId_;
    }

    public final String getDsl() {
        return this.dsl;
    }

    public final String getGdId() {
        return this.gdId;
    }

    public MediaDrmId(String str, String str2, String str3) {
        this.drmId_ = str;
        this.gdId = str2;
        this.dsl = str3;
    }

    public MediaDrmId() {
        this(null, null, null, 7, null);
    }
}
