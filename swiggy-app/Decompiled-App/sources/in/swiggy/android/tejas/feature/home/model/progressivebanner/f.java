package in.swiggy.android.tejas.feature.home.model.progressivebanner;

import com.swiggy.gandalf.widgets.v2.ProgressiveBannerType;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final Banner banner;
    private final ContainerStyle containerStyle;
    private final String widgetId;
    private final Padding widgetPadding;

    @NotNull
    private final ProgressiveBannerType widgetType;

    public f(Banner banner, ContainerStyle containerStyle, String str, Padding padding, ProgressiveBannerType progressiveBannerType) {
        progressiveBannerType.getClass();
        this.banner = banner;
        this.containerStyle = containerStyle;
        this.widgetId = str;
        this.widgetPadding = padding;
        this.widgetType = progressiveBannerType;
    }

    public final Banner a() {
        return this.banner;
    }

    public final ContainerStyle b() {
        return this.containerStyle;
    }

    public final String c() {
        return this.widgetId;
    }

    public final Padding d() {
        return this.widgetPadding;
    }

    public final ProgressiveBannerType e() {
        return this.widgetType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.banner, fVar.banner) && Intrinsics.e(this.containerStyle, fVar.containerStyle) && Intrinsics.e(this.widgetId, fVar.widgetId) && Intrinsics.e(this.widgetPadding, fVar.widgetPadding) && Intrinsics.e(this.widgetType, fVar.widgetType);
    }

    public final int hashCode() {
        int iHashCode = this.banner.hashCode() * 31;
        ContainerStyle containerStyle = this.containerStyle;
        int iHashCode2 = (iHashCode + (containerStyle == null ? 0 : containerStyle.hashCode())) * 31;
        String str = this.widgetId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Padding padding = this.widgetPadding;
        return this.widgetType.hashCode() + ((iHashCode3 + (padding != null ? padding.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ProgressiveBannerItem(banner=" + this.banner + ", containerStyle=" + this.containerStyle + ", widgetId=" + this.widgetId + ", widgetPadding=" + this.widgetPadding + ", widgetType=" + this.widgetType + ")";
    }
}
