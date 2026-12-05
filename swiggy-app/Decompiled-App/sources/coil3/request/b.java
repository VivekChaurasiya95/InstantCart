package coil3.request;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.j f13773a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f13774c;

    public b(coil3.j jVar, f fVar, Throwable th) {
        this.f13773a = jVar;
        this.b = fVar;
        this.f13774c = th;
    }

    @Override // coil3.request.i
    public final f a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f13773a, bVar.f13773a) && Intrinsics.e(this.b, bVar.b) && this.f13774c.equals(bVar.f13774c);
    }

    @Override // coil3.request.i
    public final coil3.j getImage() {
        return this.f13773a;
    }

    public final int hashCode() {
        coil3.j jVar = this.f13773a;
        int iHashCode = jVar == null ? 0 : jVar.hashCode();
        return this.f13774c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.f13773a + ", request=" + this.b + ", throwable=" + this.f13774c + ")";
    }
}
