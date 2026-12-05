package in.swiggy.android.tejas.commons.events.grid.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "maxConciseLines", "", "trailingText", "expandOption", "collapseOption", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;ILin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getMaxConciseLines", "()I", "getTrailingText", "getExpandOption", "getCollapseOption", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextLimiterInternal {
    private final TextInfoV2 collapseOption;
    private final TextInfoV2 expandOption;
    private final int maxConciseLines;
    private final TextInfoV2 text;
    private final TextInfoV2 trailingText;

    public TextLimiterInternal(TextInfoV2 textInfoV2, int i2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5) {
        this.text = textInfoV2;
        this.maxConciseLines = i2;
        this.trailingText = textInfoV3;
        this.expandOption = textInfoV4;
        this.collapseOption = textInfoV5;
    }

    public static /* synthetic */ TextLimiterInternal copy$default(TextLimiterInternal textLimiterInternal, TextInfoV2 textInfoV2, int i2, TextInfoV2 textInfoV3, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            textInfoV2 = textLimiterInternal.text;
        }
        if ((i3 & 2) != 0) {
            i2 = textLimiterInternal.maxConciseLines;
        }
        if ((i3 & 4) != 0) {
            textInfoV3 = textLimiterInternal.trailingText;
        }
        if ((i3 & 8) != 0) {
            textInfoV4 = textLimiterInternal.expandOption;
        }
        if ((i3 & 16) != 0) {
            textInfoV5 = textLimiterInternal.collapseOption;
        }
        TextInfoV2 textInfoV6 = textInfoV5;
        TextInfoV2 textInfoV7 = textInfoV3;
        return textLimiterInternal.copy(textInfoV2, i2, textInfoV7, textInfoV4, textInfoV6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxConciseLines() {
        return this.maxConciseLines;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getTrailingText() {
        return this.trailingText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextInfoV2 getExpandOption() {
        return this.expandOption;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextInfoV2 getCollapseOption() {
        return this.collapseOption;
    }

    @NotNull
    public final TextLimiterInternal copy(TextInfoV2 text, int maxConciseLines, TextInfoV2 trailingText, TextInfoV2 expandOption, TextInfoV2 collapseOption) {
        return new TextLimiterInternal(text, maxConciseLines, trailingText, expandOption, collapseOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextLimiterInternal)) {
            return false;
        }
        TextLimiterInternal textLimiterInternal = (TextLimiterInternal) other;
        return Intrinsics.e(this.text, textLimiterInternal.text) && this.maxConciseLines == textLimiterInternal.maxConciseLines && Intrinsics.e(this.trailingText, textLimiterInternal.trailingText) && Intrinsics.e(this.expandOption, textLimiterInternal.expandOption) && Intrinsics.e(this.collapseOption, textLimiterInternal.collapseOption);
    }

    public final TextInfoV2 getCollapseOption() {
        return this.collapseOption;
    }

    public final TextInfoV2 getExpandOption() {
        return this.expandOption;
    }

    public final int getMaxConciseLines() {
        return this.maxConciseLines;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public final TextInfoV2 getTrailingText() {
        return this.trailingText;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        int iB = l.b(this.maxConciseLines, (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31);
        TextInfoV2 textInfoV3 = this.trailingText;
        int iHashCode = (iB + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        TextInfoV2 textInfoV4 = this.expandOption;
        int iHashCode2 = (iHashCode + (textInfoV4 == null ? 0 : textInfoV4.hashCode())) * 31;
        TextInfoV2 textInfoV5 = this.collapseOption;
        return iHashCode2 + (textInfoV5 != null ? textInfoV5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextLimiterInternal(text=" + this.text + ", maxConciseLines=" + this.maxConciseLines + ", trailingText=" + this.trailingText + ", expandOption=" + this.expandOption + ", collapseOption=" + this.collapseOption + ")";
    }
}
