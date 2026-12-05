package in.swiggy.dls.componentkit.scenes.datamodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81969a;
    public final int b;

    public g(List list, int i2) {
        list.getClass();
        this.f81969a = list;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f81969a, gVar.f81969a) && this.b == gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f81969a.hashCode() * 31);
    }

    public final String toString() {
        return "GradientStyle(colors=" + this.f81969a + ", angle=" + this.b + ")";
    }
}
