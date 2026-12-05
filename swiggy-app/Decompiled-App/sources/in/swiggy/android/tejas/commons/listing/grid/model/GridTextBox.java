package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridTextBox;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "headerStyling", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextBoxHeaderStyling;", "subText", "subTextStyling", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/TextBoxHeaderStyling;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/TextBoxHeaderStyling;)V", "getText", "()Ljava/lang/String;", "getHeaderStyling", "()Lin/swiggy/android/tejas/commons/listing/grid/model/TextBoxHeaderStyling;", "getSubText", "getSubTextStyling", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridTextBox {
    private final TextBoxHeaderStyling headerStyling;
    private final String subText;
    private final TextBoxHeaderStyling subTextStyling;
    private final String text;

    public /* synthetic */ GridTextBox(String str, TextBoxHeaderStyling textBoxHeaderStyling, String str2, TextBoxHeaderStyling textBoxHeaderStyling2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : textBoxHeaderStyling, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : textBoxHeaderStyling2);
    }

    public static /* synthetic */ GridTextBox copy$default(GridTextBox gridTextBox, String str, TextBoxHeaderStyling textBoxHeaderStyling, String str2, TextBoxHeaderStyling textBoxHeaderStyling2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gridTextBox.text;
        }
        if ((i2 & 2) != 0) {
            textBoxHeaderStyling = gridTextBox.headerStyling;
        }
        if ((i2 & 4) != 0) {
            str2 = gridTextBox.subText;
        }
        if ((i2 & 8) != 0) {
            textBoxHeaderStyling2 = gridTextBox.subTextStyling;
        }
        return gridTextBox.copy(str, textBoxHeaderStyling, str2, textBoxHeaderStyling2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextBoxHeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextBoxHeaderStyling getSubTextStyling() {
        return this.subTextStyling;
    }

    @NotNull
    public final GridTextBox copy(String text, TextBoxHeaderStyling headerStyling, String subText, TextBoxHeaderStyling subTextStyling) {
        return new GridTextBox(text, headerStyling, subText, subTextStyling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridTextBox)) {
            return false;
        }
        GridTextBox gridTextBox = (GridTextBox) other;
        return Intrinsics.e(this.text, gridTextBox.text) && Intrinsics.e(this.headerStyling, gridTextBox.headerStyling) && Intrinsics.e(this.subText, gridTextBox.subText) && Intrinsics.e(this.subTextStyling, gridTextBox.subTextStyling);
    }

    public final TextBoxHeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final TextBoxHeaderStyling getSubTextStyling() {
        return this.subTextStyling;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextBoxHeaderStyling textBoxHeaderStyling = this.headerStyling;
        int iHashCode2 = (iHashCode + (textBoxHeaderStyling == null ? 0 : textBoxHeaderStyling.hashCode())) * 31;
        String str2 = this.subText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextBoxHeaderStyling textBoxHeaderStyling2 = this.subTextStyling;
        return iHashCode3 + (textBoxHeaderStyling2 != null ? textBoxHeaderStyling2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GridTextBox(text=" + this.text + ", headerStyling=" + this.headerStyling + ", subText=" + this.subText + ", subTextStyling=" + this.subTextStyling + ")";
    }

    public GridTextBox(String str, TextBoxHeaderStyling textBoxHeaderStyling, String str2, TextBoxHeaderStyling textBoxHeaderStyling2) {
        this.text = str;
        this.headerStyling = textBoxHeaderStyling;
        this.subText = str2;
        this.subTextStyling = textBoxHeaderStyling2;
    }

    public GridTextBox() {
        this(null, null, null, null, 15, null);
    }
}
