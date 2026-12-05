package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84050a;
    public final QATagType b;

    public t0(String str, QATagType qATagType) {
        str.getClass();
        qATagType.getClass();
        this.f84050a = str;
        this.b = qATagType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.e(this.f84050a, t0Var.f84050a) && this.b == t0Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84050a.hashCode() * 31);
    }

    public final String toString() {
        return "QATagEntity(text=" + this.f84050a + ", tagType=" + this.b + ")";
    }
}
