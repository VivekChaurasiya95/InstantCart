package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f82701a;
    public final Integer b;

    public a(Integer num, Integer num2) {
        this.f82701a = num;
        this.b = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82701a, aVar.f82701a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        Integer num = this.f82701a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ImageStyle(width=" + this.f82701a + ", height=" + this.b + ")";
    }
}
