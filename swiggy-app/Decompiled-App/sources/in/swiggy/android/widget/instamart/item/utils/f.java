package in.swiggy.android.widget.instamart.item.utils;

import androidx.camera.camera2.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f74449a;
    public final float b;

    public /* synthetic */ f(int i2, float f2, float f3) {
        this.f74449a = (i2 & 1) == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        if ((i2 & 2) == 0) {
            this.b = 999.0f;
        } else {
            this.b = f3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f74449a, fVar.f74449a) == 0 && Float.compare(this.b, fVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f74449a) * 31);
    }

    public final String toString() {
        return l.n("PriceFirstItemConfig(minItemWidthDp=", this.f74449a, ", largerAddButtonWidthThresholdDp=", this.b, ")");
    }

    public f() {
        this.f74449a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = 999.0f;
    }
}
