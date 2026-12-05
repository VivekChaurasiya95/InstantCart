package in.swiggy.android.compose.instamart.giftcard.customization.data;

import androidx.appcompat.widget.a1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33195a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33197d;

    public /* synthetic */ c(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) == 0) {
            this.f33195a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f33195a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.b = f3;
        }
        if ((i2 & 4) == 0) {
            this.f33196c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f33196c = f4;
        }
        if ((i2 & 8) == 0) {
            this.f33197d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f33197d = f5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f33195a, cVar.f33195a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f33196c, cVar.f33196c) == 0 && Float.compare(this.f33197d, cVar.f33197d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33197d) + a1.c(this.f33196c, a1.c(this.b, Float.hashCode(this.f33195a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("CornerRadiusDto(topLeft=", this.f33195a, ", topRight=", this.b, ", bottomLeft="), this.f33196c, ", bottomRight=", this.f33197d, ")");
    }
}
