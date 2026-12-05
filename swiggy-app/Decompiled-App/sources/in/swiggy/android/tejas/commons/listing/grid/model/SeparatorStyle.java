package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import com.google.android.gms.internal.ads.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;", "", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/Style;", "<init>", "(Ljava/lang/String;FLin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/listing/grid/model/Style;)V", "getColor", "()Ljava/lang/String;", "getHeight", "()F", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Style;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SeparatorStyle {

    @NotNull
    private final String color;
    private final float height;

    @NotNull
    private final Padding padding;

    @NotNull
    private final Style style;

    public SeparatorStyle(@NotNull String str, float f2, @NotNull Padding padding, @NotNull Style style) {
        str.getClass();
        padding.getClass();
        style.getClass();
        this.color = str;
        this.height = f2;
        this.padding = padding;
        this.style = style;
    }

    public static /* synthetic */ SeparatorStyle copy$default(SeparatorStyle separatorStyle, String str, float f2, Padding padding, Style style, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = separatorStyle.color;
        }
        if ((i2 & 2) != 0) {
            f2 = separatorStyle.height;
        }
        if ((i2 & 4) != 0) {
            padding = separatorStyle.padding;
        }
        if ((i2 & 8) != 0) {
            style = separatorStyle.style;
        }
        return separatorStyle.copy(str, f2, padding, style);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final SeparatorStyle copy(@NotNull String color, float height, @NotNull Padding padding, @NotNull Style style) {
        color.getClass();
        padding.getClass();
        style.getClass();
        return new SeparatorStyle(color, height, padding, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeparatorStyle)) {
            return false;
        }
        SeparatorStyle separatorStyle = (SeparatorStyle) other;
        return Intrinsics.e(this.color, separatorStyle.color) && Float.compare(this.height, separatorStyle.height) == 0 && Intrinsics.e(this.padding, separatorStyle.padding) && this.style == separatorStyle.style;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final float getHeight() {
        return this.height;
    }

    @NotNull
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final Style getStyle() {
        return this.style;
    }

    public int hashCode() {
        return this.style.hashCode() + ((this.padding.hashCode() + a1.c(this.height, this.color.hashCode() * 31, 31)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.color;
        float f2 = this.height;
        Padding padding = this.padding;
        Style style = this.style;
        StringBuilder sbJ = a.j("SeparatorStyle(color=", str, ", height=", f2, ", padding=");
        sbJ.append(padding);
        sbJ.append(", style=");
        sbJ.append(style);
        sbJ.append(")");
        return sbJ.toString();
    }

    public /* synthetic */ SeparatorStyle(String str, float f2, Padding padding, Style style, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f2, padding, (i2 & 8) != 0 ? Style.NORMAL : style);
    }
}
