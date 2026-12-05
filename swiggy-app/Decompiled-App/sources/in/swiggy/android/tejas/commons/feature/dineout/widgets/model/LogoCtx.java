package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "logo", "textColor", "textFont", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "timer", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;)V", "getText", "()Ljava/lang/String;", "getLogo", "getTextColor", "getTextFont", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getTimer", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LogoCtx {
    private final String logo;
    private final String text;
    private final String textColor;
    private final LabelFont textFont;
    private final Timer timer;

    public /* synthetic */ LogoCtx(String str, String str2, String str3, LabelFont labelFont, Timer timer, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : labelFont, (i2 & 16) != 0 ? null : timer);
    }

    public static /* synthetic */ LogoCtx copy$default(LogoCtx logoCtx, String str, String str2, String str3, LabelFont labelFont, Timer timer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = logoCtx.text;
        }
        if ((i2 & 2) != 0) {
            str2 = logoCtx.logo;
        }
        if ((i2 & 4) != 0) {
            str3 = logoCtx.textColor;
        }
        if ((i2 & 8) != 0) {
            labelFont = logoCtx.textFont;
        }
        if ((i2 & 16) != 0) {
            timer = logoCtx.timer;
        }
        Timer timer2 = timer;
        String str4 = str3;
        return logoCtx.copy(str, str2, str4, labelFont, timer2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LabelFont getTextFont() {
        return this.textFont;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Timer getTimer() {
        return this.timer;
    }

    @NotNull
    public final LogoCtx copy(String text, String logo, String textColor, LabelFont textFont, Timer timer) {
        return new LogoCtx(text, logo, textColor, textFont, timer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogoCtx)) {
            return false;
        }
        LogoCtx logoCtx = (LogoCtx) other;
        return Intrinsics.e(this.text, logoCtx.text) && Intrinsics.e(this.logo, logoCtx.logo) && Intrinsics.e(this.textColor, logoCtx.textColor) && this.textFont == logoCtx.textFont && Intrinsics.e(this.timer, logoCtx.timer);
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final LabelFont getTextFont() {
        return this.textFont;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.logo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LabelFont labelFont = this.textFont;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        Timer timer = this.timer;
        return iHashCode4 + (timer != null ? timer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.logo;
        String str3 = this.textColor;
        LabelFont labelFont = this.textFont;
        Timer timer = this.timer;
        StringBuilder sbW = w.w("LogoCtx(text=", str, ", logo=", str2, ", textColor=");
        sbW.append(str3);
        sbW.append(", textFont=");
        sbW.append(labelFont);
        sbW.append(", timer=");
        sbW.append(timer);
        sbW.append(")");
        return sbW.toString();
    }

    public LogoCtx(String str, String str2, String str3, LabelFont labelFont, Timer timer) {
        this.text = str;
        this.logo = str2;
        this.textColor = str3;
        this.textFont = labelFont;
        this.timer = timer;
    }

    public LogoCtx() {
        this(null, null, null, null, null, 31, null);
    }
}
