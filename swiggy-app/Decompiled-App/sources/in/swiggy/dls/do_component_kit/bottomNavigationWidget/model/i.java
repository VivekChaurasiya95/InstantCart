package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82422a;
    public final GradientDrawable.Orientation b;

    public i(List list, GradientDrawable.Orientation orientation) {
        list.getClass();
        orientation.getClass();
        this.f82422a = list;
        this.b = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f82422a, iVar.f82422a) && this.b == iVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82422a.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradient(colors=" + this.f82422a + ", gradientOrientation=" + this.b + ")";
    }
}
