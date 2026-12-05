package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.commons.utils.CropType;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final a borderStyle;

    @NotNull
    private final CropType cropType;

    @NotNull
    private final Object gridWidgetItem;
    private final float height;
    private final boolean isHapticEnabled;
    private final float left;
    private final CornerRadius mediaItemCornerRadius;
    private final b overlay;
    private final float top;
    private final g transitionLottieDetails;
    private final float width;

    public e(Object obj, float f2, float f3, float f4, float f5, g gVar, b bVar, CornerRadius cornerRadius, boolean z, CropType cropType, a aVar) {
        cropType.getClass();
        this.gridWidgetItem = obj;
        this.width = f2;
        this.height = f3;
        this.top = f4;
        this.left = f5;
        this.transitionLottieDetails = gVar;
        this.overlay = bVar;
        this.mediaItemCornerRadius = cornerRadius;
        this.isHapticEnabled = z;
        this.cropType = cropType;
        this.borderStyle = aVar;
    }

    public final a a() {
        return this.borderStyle;
    }

    public final CropType b() {
        return this.cropType;
    }

    public final Object c() {
        return this.gridWidgetItem;
    }

    public final float d() {
        return this.height;
    }

    public final float e() {
        return this.left;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.gridWidgetItem, eVar.gridWidgetItem) && Float.compare(this.width, eVar.width) == 0 && Float.compare(this.height, eVar.height) == 0 && Float.compare(this.top, eVar.top) == 0 && Float.compare(this.left, eVar.left) == 0 && Intrinsics.e(this.transitionLottieDetails, eVar.transitionLottieDetails) && Intrinsics.e(this.overlay, eVar.overlay) && Intrinsics.e(this.mediaItemCornerRadius, eVar.mediaItemCornerRadius) && this.isHapticEnabled == eVar.isHapticEnabled && this.cropType == eVar.cropType && Intrinsics.e(this.borderStyle, eVar.borderStyle);
    }

    public final CornerRadius f() {
        return this.mediaItemCornerRadius;
    }

    public final b g() {
        return this.overlay;
    }

    public final float h() {
        return this.top;
    }

    public final int hashCode() {
        int iC = a1.c(this.left, a1.c(this.top, a1.c(this.height, a1.c(this.width, this.gridWidgetItem.hashCode() * 31, 31), 31), 31), 31);
        g gVar = this.transitionLottieDetails;
        int iHashCode = (iC + (gVar == null ? 0 : gVar.hashCode())) * 31;
        b bVar = this.overlay;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        CornerRadius cornerRadius = this.mediaItemCornerRadius;
        int iHashCode3 = (this.cropType.hashCode() + w.c((iHashCode2 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31, 31, this.isHapticEnabled)) * 31;
        a aVar = this.borderStyle;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final g i() {
        return this.transitionLottieDetails;
    }

    public final float j() {
        return this.width;
    }

    public final boolean k() {
        return this.isHapticEnabled;
    }

    public final String toString() {
        Object obj = this.gridWidgetItem;
        float f2 = this.width;
        float f3 = this.height;
        float f4 = this.top;
        float f5 = this.left;
        g gVar = this.transitionLottieDetails;
        b bVar = this.overlay;
        CornerRadius cornerRadius = this.mediaItemCornerRadius;
        boolean z = this.isHapticEnabled;
        CropType cropType = this.cropType;
        a aVar = this.borderStyle;
        StringBuilder sb = new StringBuilder("StaggeredMediaItemEntity(gridWidgetItem=");
        sb.append(obj);
        sb.append(", width=");
        sb.append(f2);
        sb.append(", height=");
        com.google.android.gms.internal.ads.a.x(sb, f3, ", top=", f4, ", left=");
        sb.append(f5);
        sb.append(", transitionLottieDetails=");
        sb.append(gVar);
        sb.append(", overlay=");
        sb.append(bVar);
        sb.append(", mediaItemCornerRadius=");
        sb.append(cornerRadius);
        sb.append(", isHapticEnabled=");
        sb.append(z);
        sb.append(", cropType=");
        sb.append(cropType);
        sb.append(", borderStyle=");
        sb.append(aVar);
        sb.append(")");
        return sb.toString();
    }
}
