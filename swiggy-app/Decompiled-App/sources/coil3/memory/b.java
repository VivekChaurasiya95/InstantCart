package coil3.memory;

import coil3.j;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f13683a;
    public final Map b;

    public b(j jVar, Map map) {
        this.f13683a = jVar;
        this.b = in.swiggy.android.orderdetails.utils.b.k0(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f13683a, bVar.f13683a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13683a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(image=" + this.f13683a + ", extras=" + this.b + ")";
    }
}
