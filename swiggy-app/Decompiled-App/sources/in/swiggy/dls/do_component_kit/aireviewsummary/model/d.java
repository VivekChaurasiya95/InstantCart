package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82343a;
    public final GradientDrawable.Orientation b;

    public d(List list, GradientDrawable.Orientation orientation) {
        list.getClass();
        orientation.getClass();
        this.f82343a = list;
        this.b = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f82343a, dVar.f82343a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82343a.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradient(colors=" + this.f82343a + ", gradientOrientation=" + this.b + ")";
    }
}
