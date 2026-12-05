package in.swiggy.android.overlays.network;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61432a;
    public final i b;

    public g(List list, i iVar) {
        list.getClass();
        iVar.getClass();
        this.f61432a = list;
        this.b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f61432a, gVar.f61432a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61432a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(data=" + this.f61432a + ", overlaySourceMeta=" + this.b + ")";
    }
}
