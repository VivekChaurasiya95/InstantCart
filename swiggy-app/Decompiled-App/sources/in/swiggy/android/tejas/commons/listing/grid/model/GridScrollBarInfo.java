package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollBarInfo;", "", "scrollThumbColor", "", "scrollTrackColor", ComposeSessionReplayConstants.CSS.WIDTH, "", ComposeSessionReplayConstants.CSS.HEIGHT, "scrollPadding", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;)V", "getScrollThumbColor", "()Ljava/lang/String;", "getScrollTrackColor", "getWidth", "()I", "getHeight", "getScrollPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollBarStyling;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridScrollBarInfo {
    private final int height;
    private final ScrollBarStyling scrollPadding;
    private final String scrollThumbColor;
    private final String scrollTrackColor;
    private final int width;

    public /* synthetic */ GridScrollBarInfo(String str, String str2, int i2, int i3, ScrollBarStyling scrollBarStyling, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? null : scrollBarStyling);
    }

    public static /* synthetic */ GridScrollBarInfo copy$default(GridScrollBarInfo gridScrollBarInfo, String str, String str2, int i2, int i3, ScrollBarStyling scrollBarStyling, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = gridScrollBarInfo.scrollThumbColor;
        }
        if ((i4 & 2) != 0) {
            str2 = gridScrollBarInfo.scrollTrackColor;
        }
        if ((i4 & 4) != 0) {
            i2 = gridScrollBarInfo.width;
        }
        if ((i4 & 8) != 0) {
            i3 = gridScrollBarInfo.height;
        }
        if ((i4 & 16) != 0) {
            scrollBarStyling = gridScrollBarInfo.scrollPadding;
        }
        ScrollBarStyling scrollBarStyling2 = scrollBarStyling;
        int i5 = i2;
        return gridScrollBarInfo.copy(str, str2, i5, i3, scrollBarStyling2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScrollThumbColor() {
        return this.scrollThumbColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScrollTrackColor() {
        return this.scrollTrackColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScrollBarStyling getScrollPadding() {
        return this.scrollPadding;
    }

    @NotNull
    public final GridScrollBarInfo copy(String scrollThumbColor, String scrollTrackColor, int width, int height, ScrollBarStyling scrollPadding) {
        return new GridScrollBarInfo(scrollThumbColor, scrollTrackColor, width, height, scrollPadding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridScrollBarInfo)) {
            return false;
        }
        GridScrollBarInfo gridScrollBarInfo = (GridScrollBarInfo) other;
        return Intrinsics.e(this.scrollThumbColor, gridScrollBarInfo.scrollThumbColor) && Intrinsics.e(this.scrollTrackColor, gridScrollBarInfo.scrollTrackColor) && this.width == gridScrollBarInfo.width && this.height == gridScrollBarInfo.height && Intrinsics.e(this.scrollPadding, gridScrollBarInfo.scrollPadding);
    }

    public final int getHeight() {
        return this.height;
    }

    public final ScrollBarStyling getScrollPadding() {
        return this.scrollPadding;
    }

    public final String getScrollThumbColor() {
        return this.scrollThumbColor;
    }

    public final String getScrollTrackColor() {
        return this.scrollTrackColor;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.scrollThumbColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scrollTrackColor;
        int iB = l.b(this.height, l.b(this.width, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        ScrollBarStyling scrollBarStyling = this.scrollPadding;
        return iB + (scrollBarStyling != null ? scrollBarStyling.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.scrollThumbColor;
        String str2 = this.scrollTrackColor;
        int i2 = this.width;
        int i3 = this.height;
        ScrollBarStyling scrollBarStyling = this.scrollPadding;
        StringBuilder sbW = w.w("GridScrollBarInfo(scrollThumbColor=", str, ", scrollTrackColor=", str2, ", width=");
        l.B(i2, i3, ", height=", ", scrollPadding=", sbW);
        sbW.append(scrollBarStyling);
        sbW.append(")");
        return sbW.toString();
    }

    public GridScrollBarInfo(String str, String str2, int i2, int i3, ScrollBarStyling scrollBarStyling) {
        this.scrollThumbColor = str;
        this.scrollTrackColor = str2;
        this.width = i2;
        this.height = i3;
        this.scrollPadding = scrollBarStyling;
    }

    public GridScrollBarInfo() {
        this(null, null, 0, 0, null, 31, null);
    }
}
