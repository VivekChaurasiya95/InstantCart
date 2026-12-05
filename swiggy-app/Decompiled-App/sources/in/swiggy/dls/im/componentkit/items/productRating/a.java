package in.swiggy.dls.im.componentkit.items.productRating;

import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83961a;
    public final GradientDrawable.Orientation b;

    public a(List list, GradientDrawable.Orientation orientation) {
        list.getClass();
        orientation.getClass();
        this.f83961a = list;
        this.b = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f83961a, aVar.f83961a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f83961a.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradient(colors=" + this.f83961a + ", gradientOrientation=" + this.b + ")";
    }
}
