package in.swiggy.dls.common_component_kit.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79674a;
    public final String b;

    public m(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f79674a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f79674a, mVar.f79674a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f79674a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RadialFilterItem(id=", this.f79674a, ", title=", this.b, ")");
    }
}
