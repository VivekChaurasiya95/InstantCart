package in.swiggy.android.dls.textview;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45221a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f45223d;

    public /* synthetic */ q(List list, int i2) {
        this(list, (i2 & 2) != 0 ? 1.0f : 1.3f, (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 0.2f, (i2 & 8) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f45221a, qVar.f45221a) && Float.compare(this.b, qVar.b) == 0 && Float.compare(this.f45222c, qVar.f45222c) == 0 && this.f45223d == qVar.f45223d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45223d) + a1.c(this.f45222c, a1.c(this.b, this.f45221a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "SpannableTVDataModel(spans=" + this.f45221a + ", imageScaleFactor=" + this.b + ", translateYPercentage=" + this.f45222c + ", isCentered=" + this.f45223d + ")";
    }

    public q(List list, float f2, float f3, boolean z) {
        list.getClass();
        this.f45221a = list;
        this.b = f2;
        this.f45222c = f3;
        this.f45223d = z;
    }
}
