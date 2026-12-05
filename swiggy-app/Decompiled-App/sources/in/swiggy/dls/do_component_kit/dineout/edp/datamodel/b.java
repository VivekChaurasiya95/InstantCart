package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82702a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f82702a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82702a, bVar.f82702a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82702a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("IncludedItems(title=", this.f82702a, ", description=", this.b, ")");
    }
}
