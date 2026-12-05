package in.swiggy.android.mxn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f58368a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f58369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f58370d;

    public c(d dVar, d dVar2, d dVar3, d dVar4) {
        this.f58368a = dVar;
        this.b = dVar2;
        this.f58369c = dVar3;
        this.f58370d = dVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f58368a, cVar.f58368a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f58369c, cVar.f58369c) && Intrinsics.e(this.f58370d, cVar.f58370d);
    }

    public final int hashCode() {
        d dVar = this.f58368a;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        d dVar2 = this.b;
        int iHashCode2 = (iHashCode + (dVar2 == null ? 0 : dVar2.hashCode())) * 31;
        d dVar3 = this.f58369c;
        int iHashCode3 = (iHashCode2 + (dVar3 == null ? 0 : dVar3.hashCode())) * 31;
        d dVar4 = this.f58370d;
        return iHashCode3 + (dVar4 != null ? dVar4.hashCode() : 0);
    }

    public final String toString() {
        return "Border(top=" + this.f58368a + ", left=" + this.b + ", right=" + this.f58369c + ", bottom=" + this.f58370d + ")";
    }
}
