package in.swiggy.android.searchsuggestion.view;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f64215a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Padding f64216c;

    public a(List list, int i2, Padding padding) {
        list.getClass();
        this.f64215a = list;
        this.b = i2;
        this.f64216c = padding;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f64215a, aVar.f64215a) && this.b == aVar.b && this.f64216c.equals(aVar.f64216c);
    }

    public final int hashCode() {
        return this.f64216c.hashCode() + l.b(this.b, this.f64215a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GradientConstraintLayoutDataModel(gradientColors=" + this.f64215a + ", cornerRadius=" + this.b + ", padding=" + this.f64216c + ")";
    }
}
