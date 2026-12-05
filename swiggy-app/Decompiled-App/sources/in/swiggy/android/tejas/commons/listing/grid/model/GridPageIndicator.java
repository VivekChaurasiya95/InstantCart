package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridPageIndicator;", "", "pageCount", "", "indicatorWidth", "indicatorHeight", "indicatorAnimationEnabled", "", "scrollPadding", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;", "hasScrollStyling", "textColor", "", "<init>", "(IIIZLin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;ZLjava/lang/String;)V", "getPageCount", "()I", "getIndicatorWidth", "getIndicatorHeight", "getIndicatorAnimationEnabled", "()Z", "getScrollPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;", "getHasScrollStyling", "getTextColor", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridPageIndicator {
    private final boolean hasScrollStyling;
    private final boolean indicatorAnimationEnabled;
    private final int indicatorHeight;
    private final int indicatorWidth;
    private final int pageCount;
    private final ScrollBarStyling scrollPadding;
    private final String textColor;

    public GridPageIndicator(int i2, int i3, int i4, boolean z, ScrollBarStyling scrollBarStyling, boolean z2, String str) {
        this.pageCount = i2;
        this.indicatorWidth = i3;
        this.indicatorHeight = i4;
        this.indicatorAnimationEnabled = z;
        this.scrollPadding = scrollBarStyling;
        this.hasScrollStyling = z2;
        this.textColor = str;
    }

    public static /* synthetic */ GridPageIndicator copy$default(GridPageIndicator gridPageIndicator, int i2, int i3, int i4, boolean z, ScrollBarStyling scrollBarStyling, boolean z2, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = gridPageIndicator.pageCount;
        }
        if ((i5 & 2) != 0) {
            i3 = gridPageIndicator.indicatorWidth;
        }
        if ((i5 & 4) != 0) {
            i4 = gridPageIndicator.indicatorHeight;
        }
        if ((i5 & 8) != 0) {
            z = gridPageIndicator.indicatorAnimationEnabled;
        }
        if ((i5 & 16) != 0) {
            scrollBarStyling = gridPageIndicator.scrollPadding;
        }
        if ((i5 & 32) != 0) {
            z2 = gridPageIndicator.hasScrollStyling;
        }
        if ((i5 & 64) != 0) {
            str = gridPageIndicator.textColor;
        }
        boolean z3 = z2;
        String str2 = str;
        ScrollBarStyling scrollBarStyling2 = scrollBarStyling;
        int i6 = i4;
        return gridPageIndicator.copy(i2, i3, i6, z, scrollBarStyling2, z3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndicatorWidth() {
        return this.indicatorWidth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIndicatorAnimationEnabled() {
        return this.indicatorAnimationEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScrollBarStyling getScrollPadding() {
        return this.scrollPadding;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasScrollStyling() {
        return this.hasScrollStyling;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final GridPageIndicator copy(int pageCount, int indicatorWidth, int indicatorHeight, boolean indicatorAnimationEnabled, ScrollBarStyling scrollPadding, boolean hasScrollStyling, String textColor) {
        return new GridPageIndicator(pageCount, indicatorWidth, indicatorHeight, indicatorAnimationEnabled, scrollPadding, hasScrollStyling, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridPageIndicator)) {
            return false;
        }
        GridPageIndicator gridPageIndicator = (GridPageIndicator) other;
        return this.pageCount == gridPageIndicator.pageCount && this.indicatorWidth == gridPageIndicator.indicatorWidth && this.indicatorHeight == gridPageIndicator.indicatorHeight && this.indicatorAnimationEnabled == gridPageIndicator.indicatorAnimationEnabled && Intrinsics.e(this.scrollPadding, gridPageIndicator.scrollPadding) && this.hasScrollStyling == gridPageIndicator.hasScrollStyling && Intrinsics.e(this.textColor, gridPageIndicator.textColor);
    }

    public final boolean getHasScrollStyling() {
        return this.hasScrollStyling;
    }

    public final boolean getIndicatorAnimationEnabled() {
        return this.indicatorAnimationEnabled;
    }

    public final int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public final int getIndicatorWidth() {
        return this.indicatorWidth;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final ScrollBarStyling getScrollPadding() {
        return this.scrollPadding;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int iC = w.c(l.b(this.indicatorHeight, l.b(this.indicatorWidth, Integer.hashCode(this.pageCount) * 31, 31), 31), 31, this.indicatorAnimationEnabled);
        ScrollBarStyling scrollBarStyling = this.scrollPadding;
        int iC2 = w.c((iC + (scrollBarStyling == null ? 0 : scrollBarStyling.hashCode())) * 31, 31, this.hasScrollStyling);
        String str = this.textColor;
        return iC2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.pageCount;
        int i3 = this.indicatorWidth;
        int i4 = this.indicatorHeight;
        boolean z = this.indicatorAnimationEnabled;
        ScrollBarStyling scrollBarStyling = this.scrollPadding;
        boolean z2 = this.hasScrollStyling;
        String str = this.textColor;
        StringBuilder sbU = w.u("GridPageIndicator(pageCount=", ", indicatorWidth=", i2, i3, ", indicatorHeight=");
        h.B(sbU, i4, ", indicatorAnimationEnabled=", z, ", scrollPadding=");
        sbU.append(scrollBarStyling);
        sbU.append(", hasScrollStyling=");
        sbU.append(z2);
        sbU.append(", textColor=");
        return l.v(sbU, str, ")");
    }

    public /* synthetic */ GridPageIndicator(int i2, int i3, int i4, boolean z, ScrollBarStyling scrollBarStyling, boolean z2, String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, i4, z, (i5 & 16) != 0 ? null : scrollBarStyling, z2, (i5 & 64) != 0 ? null : str);
    }
}
