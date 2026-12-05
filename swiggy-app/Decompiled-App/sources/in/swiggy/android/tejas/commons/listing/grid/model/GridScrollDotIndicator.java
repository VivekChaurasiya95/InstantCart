package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jq\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\nHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "", "activeColor", "", "inactiveColor", "activeHeight", "", "inactiveMediumHeight", "inactiveSmallHeight", "windowSize", "", "dotSpacing", "showCount", "", "textColor", "scrollPadding", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFFIFZLjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;)V", "getActiveColor", "()Ljava/lang/String;", "getInactiveColor", "getActiveHeight", "()F", "getInactiveMediumHeight", "getInactiveSmallHeight", "getWindowSize", "()I", "getDotSpacing", "getShowCount", "()Z", "getTextColor", "getScrollPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridScrollDotIndicator {

    @NotNull
    private final String activeColor;
    private final float activeHeight;
    private final float dotSpacing;

    @NotNull
    private final String inactiveColor;
    private final float inactiveMediumHeight;
    private final float inactiveSmallHeight;
    private final ScrollBarStyling scrollPadding;
    private final boolean showCount;
    private final String textColor;
    private final int windowSize;

    public /* synthetic */ GridScrollDotIndicator(String str, String str2, float f2, float f3, float f4, int i2, float f5, boolean z, String str3, ScrollBarStyling scrollBarStyling, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, f2, f3, f4, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? b.DEFAULT_ASPECT_RATIO : f5, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? null : str3, (i3 & 512) != 0 ? null : scrollBarStyling);
    }

    public static /* synthetic */ GridScrollDotIndicator copy$default(GridScrollDotIndicator gridScrollDotIndicator, String str, String str2, float f2, float f3, float f4, int i2, float f5, boolean z, String str3, ScrollBarStyling scrollBarStyling, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = gridScrollDotIndicator.activeColor;
        }
        if ((i3 & 2) != 0) {
            str2 = gridScrollDotIndicator.inactiveColor;
        }
        if ((i3 & 4) != 0) {
            f2 = gridScrollDotIndicator.activeHeight;
        }
        if ((i3 & 8) != 0) {
            f3 = gridScrollDotIndicator.inactiveMediumHeight;
        }
        if ((i3 & 16) != 0) {
            f4 = gridScrollDotIndicator.inactiveSmallHeight;
        }
        if ((i3 & 32) != 0) {
            i2 = gridScrollDotIndicator.windowSize;
        }
        if ((i3 & 64) != 0) {
            f5 = gridScrollDotIndicator.dotSpacing;
        }
        if ((i3 & 128) != 0) {
            z = gridScrollDotIndicator.showCount;
        }
        if ((i3 & 256) != 0) {
            str3 = gridScrollDotIndicator.textColor;
        }
        if ((i3 & 512) != 0) {
            scrollBarStyling = gridScrollDotIndicator.scrollPadding;
        }
        String str4 = str3;
        ScrollBarStyling scrollBarStyling2 = scrollBarStyling;
        float f6 = f5;
        boolean z2 = z;
        float f7 = f4;
        int i4 = i2;
        return gridScrollDotIndicator.copy(str, str2, f2, f3, f7, i4, f6, z2, str4, scrollBarStyling2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActiveColor() {
        return this.activeColor;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ScrollBarStyling getScrollPadding() {
        return this.scrollPadding;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInactiveColor() {
        return this.inactiveColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getActiveHeight() {
        return this.activeHeight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getInactiveMediumHeight() {
        return this.inactiveMediumHeight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getInactiveSmallHeight() {
        return this.inactiveSmallHeight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWindowSize() {
        return this.windowSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getDotSpacing() {
        return this.dotSpacing;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowCount() {
        return this.showCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final GridScrollDotIndicator copy(@NotNull String activeColor, @NotNull String inactiveColor, float activeHeight, float inactiveMediumHeight, float inactiveSmallHeight, int windowSize, float dotSpacing, boolean showCount, String textColor, ScrollBarStyling scrollPadding) {
        activeColor.getClass();
        inactiveColor.getClass();
        return new GridScrollDotIndicator(activeColor, inactiveColor, activeHeight, inactiveMediumHeight, inactiveSmallHeight, windowSize, dotSpacing, showCount, textColor, scrollPadding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridScrollDotIndicator)) {
            return false;
        }
        GridScrollDotIndicator gridScrollDotIndicator = (GridScrollDotIndicator) other;
        return Intrinsics.e(this.activeColor, gridScrollDotIndicator.activeColor) && Intrinsics.e(this.inactiveColor, gridScrollDotIndicator.inactiveColor) && Float.compare(this.activeHeight, gridScrollDotIndicator.activeHeight) == 0 && Float.compare(this.inactiveMediumHeight, gridScrollDotIndicator.inactiveMediumHeight) == 0 && Float.compare(this.inactiveSmallHeight, gridScrollDotIndicator.inactiveSmallHeight) == 0 && this.windowSize == gridScrollDotIndicator.windowSize && Float.compare(this.dotSpacing, gridScrollDotIndicator.dotSpacing) == 0 && this.showCount == gridScrollDotIndicator.showCount && Intrinsics.e(this.textColor, gridScrollDotIndicator.textColor) && Intrinsics.e(this.scrollPadding, gridScrollDotIndicator.scrollPadding);
    }

    @NotNull
    public final String getActiveColor() {
        return this.activeColor;
    }

    public final float getActiveHeight() {
        return this.activeHeight;
    }

    public final float getDotSpacing() {
        return this.dotSpacing;
    }

    @NotNull
    public final String getInactiveColor() {
        return this.inactiveColor;
    }

    public final float getInactiveMediumHeight() {
        return this.inactiveMediumHeight;
    }

    public final float getInactiveSmallHeight() {
        return this.inactiveSmallHeight;
    }

    public final ScrollBarStyling getScrollPadding() {
        return this.scrollPadding;
    }

    public final boolean getShowCount() {
        return this.showCount;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getWindowSize() {
        return this.windowSize;
    }

    public int hashCode() {
        int iC = w.c(a1.c(this.dotSpacing, l.b(this.windowSize, a1.c(this.inactiveSmallHeight, a1.c(this.inactiveMediumHeight, a1.c(this.activeHeight, w.b(this.activeColor.hashCode() * 31, 31, this.inactiveColor), 31), 31), 31), 31), 31), 31, this.showCount);
        String str = this.textColor;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        ScrollBarStyling scrollBarStyling = this.scrollPadding;
        return iHashCode + (scrollBarStyling != null ? scrollBarStyling.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.activeColor;
        String str2 = this.inactiveColor;
        float f2 = this.activeHeight;
        float f3 = this.inactiveMediumHeight;
        float f4 = this.inactiveSmallHeight;
        int i2 = this.windowSize;
        float f5 = this.dotSpacing;
        boolean z = this.showCount;
        String str3 = this.textColor;
        ScrollBarStyling scrollBarStyling = this.scrollPadding;
        StringBuilder sbW = w.w("GridScrollDotIndicator(activeColor=", str, ", inactiveColor=", str2, ", activeHeight=");
        a.x(sbW, f2, ", inactiveMediumHeight=", f3, ", inactiveSmallHeight=");
        sbW.append(f4);
        sbW.append(", windowSize=");
        sbW.append(i2);
        sbW.append(", dotSpacing=");
        k.z(sbW, f5, ", showCount=", z, ", textColor=");
        sbW.append(str3);
        sbW.append(", scrollPadding=");
        sbW.append(scrollBarStyling);
        sbW.append(")");
        return sbW.toString();
    }

    public GridScrollDotIndicator(@NotNull String str, @NotNull String str2, float f2, float f3, float f4, int i2, float f5, boolean z, String str3, ScrollBarStyling scrollBarStyling) {
        str.getClass();
        str2.getClass();
        this.activeColor = str;
        this.inactiveColor = str2;
        this.activeHeight = f2;
        this.inactiveMediumHeight = f3;
        this.inactiveSmallHeight = f4;
        this.windowSize = i2;
        this.dotSpacing = f5;
        this.showCount = z;
        this.textColor = str3;
        this.scrollPadding = scrollBarStyling;
    }
}
