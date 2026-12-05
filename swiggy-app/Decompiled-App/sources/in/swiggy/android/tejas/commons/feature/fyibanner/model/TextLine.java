package in.swiggy.android.tejas.commons.feature.fyibanner.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextLine;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textStyle", "Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextStyle;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextStyle;)V", "getText", "()Ljava/lang/String;", "getTextStyle", "()Lin/swiggy/android/tejas/commons/feature/fyibanner/model/TextStyle;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextLine {

    @NotNull
    private final String text;
    private final TextStyle textStyle;

    public /* synthetic */ TextLine(String str, TextStyle textStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textStyle);
    }

    public static /* synthetic */ TextLine copy$default(TextLine textLine, String str, TextStyle textStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textLine.text;
        }
        if ((i2 & 2) != 0) {
            textStyle = textLine.textStyle;
        }
        return textLine.copy(str, textStyle);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    public final TextLine copy(@NotNull String text, TextStyle textStyle) {
        text.getClass();
        return new TextLine(text, textStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextLine)) {
            return false;
        }
        TextLine textLine = (TextLine) other;
        return Intrinsics.e(this.text, textLine.text) && Intrinsics.e(this.textStyle, textLine.textStyle);
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        TextStyle textStyle = this.textStyle;
        return iHashCode + (textStyle == null ? 0 : textStyle.hashCode());
    }

    @NotNull
    public String toString() {
        return "TextLine(text=" + this.text + ", textStyle=" + this.textStyle + ")";
    }

    public TextLine(@NotNull String str, TextStyle textStyle) {
        str.getClass();
        this.text = str;
        this.textStyle = textStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextLine() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
