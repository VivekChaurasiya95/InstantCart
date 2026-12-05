package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B7\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxScreenInfoHolder;", "Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;", "drawableDensity_", "", "layoutSize_", "", "layoutHeight_", "layoutWidth_", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDrawableDensity_", "()Ljava/lang/Integer;", "setDrawableDensity_", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getLayoutHeight_", "setLayoutHeight_", "getLayoutSize_", "()Ljava/lang/String;", "setLayoutSize_", "(Ljava/lang/String;)V", "getLayoutWidth_", "setLayoutWidth_", "Companion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MaxScreenInfoHolder extends ScreenInfoHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private Integer drawableDensity_;
    private Integer layoutHeight_;
    private String layoutSize_;
    private Integer layoutWidth_;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J?\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxScreenInfoHolder$Companion;", "", "()V", "toMaxScreenInfoHolder", "Lcom/bureau/devicefingerprint/models/devicedataholder/MaxScreenInfoHolder;", "Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;", "drawableDensity_", "", "layoutSize_", "", "layoutHeight_", "layoutWidth_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/bureau/devicefingerprint/models/devicedataholder/MaxScreenInfoHolder;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ MaxScreenInfoHolder toMaxScreenInfoHolder$default(Companion companion, ScreenInfoHolder screenInfoHolder, Integer num, String str, Integer num2, Integer num3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = null;
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            if ((i2 & 4) != 0) {
                num2 = null;
            }
            if ((i2 & 8) != 0) {
                num3 = null;
            }
            return companion.toMaxScreenInfoHolder(screenInfoHolder, num, str, num2, num3);
        }

        @NotNull
        public final MaxScreenInfoHolder toMaxScreenInfoHolder(@NotNull ScreenInfoHolder screenInfoHolder, Integer num, String str, Integer num2, Integer num3) {
            screenInfoHolder.getClass();
            MaxScreenInfoHolder maxScreenInfoHolder = new MaxScreenInfoHolder(num, str, num2, num3, null);
            maxScreenInfoHolder.setScreenCount_(screenInfoHolder.getScreenCount_());
            return maxScreenInfoHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MaxScreenInfoHolder(Integer num, String str, Integer num2, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? null : num3);
    }

    public final Integer getDrawableDensity_() {
        return this.drawableDensity_;
    }

    public final Integer getLayoutHeight_() {
        return this.layoutHeight_;
    }

    public final String getLayoutSize_() {
        return this.layoutSize_;
    }

    public final Integer getLayoutWidth_() {
        return this.layoutWidth_;
    }

    public final void setDrawableDensity_(Integer num) {
        this.drawableDensity_ = num;
    }

    public final void setLayoutHeight_(Integer num) {
        this.layoutHeight_ = num;
    }

    public final void setLayoutSize_(String str) {
        this.layoutSize_ = str;
    }

    public final void setLayoutWidth_(Integer num) {
        this.layoutWidth_ = num;
    }

    private MaxScreenInfoHolder(Integer num, String str, Integer num2, Integer num3) {
        super(null, 1, null);
        this.drawableDensity_ = num;
        this.layoutSize_ = str;
        this.layoutHeight_ = num2;
        this.layoutWidth_ = num3;
    }

    public /* synthetic */ MaxScreenInfoHolder(Integer num, String str, Integer num2, Integer num3, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, num2, num3);
    }
}
