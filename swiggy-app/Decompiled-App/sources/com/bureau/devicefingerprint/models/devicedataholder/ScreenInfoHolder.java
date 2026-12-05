package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;", "", "screenCount_", "", "(Ljava/lang/Integer;)V", "getScreenCount_", "()Ljava/lang/Integer;", "setScreenCount_", "Ljava/lang/Integer;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ScreenInfoHolder {
    private Integer screenCount_;

    public /* synthetic */ ScreenInfoHolder(Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num);
    }

    public final Integer getScreenCount_() {
        return this.screenCount_;
    }

    public final void setScreenCount_(Integer num) {
        this.screenCount_ = num;
    }

    public ScreenInfoHolder(Integer num) {
        this.screenCount_ = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenInfoHolder() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
