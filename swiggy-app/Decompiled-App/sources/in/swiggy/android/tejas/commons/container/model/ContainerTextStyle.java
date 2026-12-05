package in.swiggy.android.tejas.commons.container.model;

import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/container/model/ContainerTextStyle;", "", "color", "", "font", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "getColor", "()Ljava/lang/String;", "getFont", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerTextStyle {

    @NotNull
    private final String color;

    @NotNull
    private final LabelFont font;

    public ContainerTextStyle(@NotNull String str, @NotNull LabelFont labelFont) {
        str.getClass();
        labelFont.getClass();
        this.color = str;
        this.font = labelFont;
    }

    public static /* synthetic */ ContainerTextStyle copy$default(ContainerTextStyle containerTextStyle, String str, LabelFont labelFont, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerTextStyle.color;
        }
        if ((i2 & 2) != 0) {
            labelFont = containerTextStyle.font;
        }
        return containerTextStyle.copy(str, labelFont);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LabelFont getFont() {
        return this.font;
    }

    @NotNull
    public final ContainerTextStyle copy(@NotNull String color, @NotNull LabelFont font) {
        color.getClass();
        font.getClass();
        return new ContainerTextStyle(color, font);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerTextStyle)) {
            return false;
        }
        ContainerTextStyle containerTextStyle = (ContainerTextStyle) other;
        return Intrinsics.e(this.color, containerTextStyle.color) && this.font == containerTextStyle.font;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final LabelFont getFont() {
        return this.font;
    }

    public int hashCode() {
        return this.font.hashCode() + (this.color.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ContainerTextStyle(color=" + this.color + ", font=" + this.font + ")";
    }
}
