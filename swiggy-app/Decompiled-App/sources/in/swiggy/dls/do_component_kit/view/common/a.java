package in.swiggy.dls.do_component_kit.view.common;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83278a;
    public final int b;

    public a(List list, int i2) {
        list.getClass();
        this.f83278a = list;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f83278a, aVar.f83278a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f83278a.hashCode() * 31);
    }

    public final String toString() {
        return "GradientConfig(colors=" + this.f83278a + ", angle=" + this.b + ")";
    }
}
