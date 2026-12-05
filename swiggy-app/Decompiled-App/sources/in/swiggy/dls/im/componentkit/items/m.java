package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f83896a;
    public final l b;

    public m(n0 n0Var, l lVar) {
        this.f83896a = n0Var;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f83896a.equals(mVar.f83896a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f83896a.hashCode() * 31;
        l lVar = this.b;
        return iHashCode + (lVar == null ? 0 : lVar.hashCode());
    }

    public final String toString() {
        return "FestiveOpenItemDataModel(baseOpenItemDataModel=" + this.f83896a + ", festiveItemStyle=" + this.b + ")";
    }
}
