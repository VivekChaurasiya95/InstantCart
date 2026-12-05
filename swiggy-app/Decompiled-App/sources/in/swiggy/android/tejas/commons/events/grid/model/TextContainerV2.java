package in.swiggy.android.tejas.commons.events.grid.model;

import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", "", "textInfoOption", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textWithLimiterV2", "Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "containerStyleV2", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;)V", "getTextInfoOption", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getTextWithLimiterV2", "()Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "getContainerStyleV2", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextContainerV2 {
    private final ContainerStyleV2 containerStyleV2;
    private final TextInfoV2 textInfoOption;
    private final TextLimiterInternal textWithLimiterV2;

    public TextContainerV2(TextInfoV2 textInfoV2, TextLimiterInternal textLimiterInternal, ContainerStyleV2 containerStyleV2) {
        this.textInfoOption = textInfoV2;
        this.textWithLimiterV2 = textLimiterInternal;
        this.containerStyleV2 = containerStyleV2;
    }

    public static /* synthetic */ TextContainerV2 copy$default(TextContainerV2 textContainerV2, TextInfoV2 textInfoV2, TextLimiterInternal textLimiterInternal, ContainerStyleV2 containerStyleV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = textContainerV2.textInfoOption;
        }
        if ((i2 & 2) != 0) {
            textLimiterInternal = textContainerV2.textWithLimiterV2;
        }
        if ((i2 & 4) != 0) {
            containerStyleV2 = textContainerV2.containerStyleV2;
        }
        return textContainerV2.copy(textInfoV2, textLimiterInternal, containerStyleV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getTextInfoOption() {
        return this.textInfoOption;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextLimiterInternal getTextWithLimiterV2() {
        return this.textWithLimiterV2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerStyleV2 getContainerStyleV2() {
        return this.containerStyleV2;
    }

    @NotNull
    public final TextContainerV2 copy(TextInfoV2 textInfoOption, TextLimiterInternal textWithLimiterV2, ContainerStyleV2 containerStyleV2) {
        return new TextContainerV2(textInfoOption, textWithLimiterV2, containerStyleV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextContainerV2)) {
            return false;
        }
        TextContainerV2 textContainerV2 = (TextContainerV2) other;
        return Intrinsics.e(this.textInfoOption, textContainerV2.textInfoOption) && Intrinsics.e(this.textWithLimiterV2, textContainerV2.textWithLimiterV2) && Intrinsics.e(this.containerStyleV2, textContainerV2.containerStyleV2);
    }

    public final ContainerStyleV2 getContainerStyleV2() {
        return this.containerStyleV2;
    }

    public final TextInfoV2 getTextInfoOption() {
        return this.textInfoOption;
    }

    public final TextLimiterInternal getTextWithLimiterV2() {
        return this.textWithLimiterV2;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.textInfoOption;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextLimiterInternal textLimiterInternal = this.textWithLimiterV2;
        int iHashCode2 = (iHashCode + (textLimiterInternal == null ? 0 : textLimiterInternal.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        return iHashCode2 + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextContainerV2(textInfoOption=" + this.textInfoOption + ", textWithLimiterV2=" + this.textWithLimiterV2 + ", containerStyleV2=" + this.containerStyleV2 + ")";
    }
}
