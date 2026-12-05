package in.swiggy.dls.do_component_kit.utils;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83262a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f83262a == ((b) obj).f83262a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f83262a);
    }

    public final String toString() {
        return l.j(this.f83262a, "SpanBuildState(length=", ")");
    }
}
