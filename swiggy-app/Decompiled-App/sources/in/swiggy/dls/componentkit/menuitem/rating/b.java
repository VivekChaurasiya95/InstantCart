package in.swiggy.dls.componentkit.menuitem.rating;

import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81133a;
    public final GradientDrawable.Orientation b;

    public b(List list, GradientDrawable.Orientation orientation) {
        list.getClass();
        orientation.getClass();
        this.f81133a = list;
        this.b = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81133a, bVar.f81133a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81133a.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradient(colors=" + this.f81133a + ", gradientOrientation=" + this.b + ")";
    }
}
