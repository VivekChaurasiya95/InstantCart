package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f71638a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f71639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f71640d;

    public k(j jVar, j jVar2, j jVar3, j jVar4) {
        this.f71638a = jVar;
        this.b = jVar2;
        this.f71639c = jVar3;
        this.f71640d = jVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f71638a, kVar.f71638a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f71639c, kVar.f71639c) && Intrinsics.e(this.f71640d, kVar.f71640d);
    }

    public final int hashCode() {
        j jVar = this.f71638a;
        int iHashCode = (jVar == null ? 0 : jVar.hashCode()) * 31;
        j jVar2 = this.b;
        int iHashCode2 = (iHashCode + (jVar2 == null ? 0 : jVar2.hashCode())) * 31;
        j jVar3 = this.f71639c;
        int iHashCode3 = (iHashCode2 + (jVar3 == null ? 0 : jVar3.hashCode())) * 31;
        j jVar4 = this.f71640d;
        return iHashCode3 + (jVar4 != null ? jVar4.hashCode() : 0);
    }

    public final String toString() {
        return "GridBordersUiModel(top=" + this.f71638a + ", bottom=" + this.b + ", start=" + this.f71639c + ", end=" + this.f71640d + ")";
    }
}
