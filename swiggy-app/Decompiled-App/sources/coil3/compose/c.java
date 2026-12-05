package coil3.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.o f13473a;
    public final coil3.request.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f13474c;

    public c(coil3.o oVar, b bVar, coil3.request.f fVar) {
        this.f13473a = oVar;
        this.b = fVar;
        this.f13474c = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f13473a.equals(cVar.f13473a)) {
            return false;
        }
        b bVar = cVar.f13474c;
        b bVar2 = this.f13474c;
        return Intrinsics.e(bVar2, bVar) && bVar2.a(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f13473a.hashCode() * 31;
        b bVar = this.f13474c;
        return bVar.b(this.b) + ((bVar.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "Input(imageLoader=" + this.f13473a + ", request=" + this.b + ", modelEqualityDelegate=" + this.f13474c + ")";
    }
}
