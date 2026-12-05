package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83211a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientType f83212c;

    public c(List list, int i2, GradientType gradientType) {
        list.getClass();
        gradientType.getClass();
        this.f83211a = list;
        this.b = i2;
        this.f83212c = gradientType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f83211a, cVar.f83211a) && this.b == cVar.b && this.f83212c == cVar.f83212c;
    }

    public final int hashCode() {
        return this.f83212c.hashCode() + l.b(this.b, this.f83211a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GradientStyle(colors=" + this.f83211a + ", angle=" + this.b + ", type=" + this.f83212c + ")";
    }
}
