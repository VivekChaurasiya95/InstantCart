package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/AppSetId;", "", "appSetId", "", "appSetScope", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getAppSetId", "()Ljava/lang/String;", "setAppSetId", "(Ljava/lang/String;)V", "getAppSetScope", "()Ljava/lang/Integer;", "setAppSetScope", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppSetId {
    private String appSetId;
    private Integer appSetScope;

    public /* synthetic */ AppSetId(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num);
    }

    public final String getAppSetId() {
        return this.appSetId;
    }

    public final Integer getAppSetScope() {
        return this.appSetScope;
    }

    public final void setAppSetId(String str) {
        this.appSetId = str;
    }

    public final void setAppSetScope(Integer num) {
        this.appSetScope = num;
    }

    public AppSetId(String str, Integer num) {
        this.appSetId = str;
        this.appSetScope = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppSetId() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
