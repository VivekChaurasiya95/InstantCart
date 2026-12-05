package coil.size;

import in.swiggy.android.discovery.viewmodels.l;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f13399c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f13400a;
    public final l b;

    static {
        b bVar = b.f13398c;
        f13399c = new f(bVar, bVar);
    }

    public f(l lVar, l lVar2) {
        this.f13400a = lVar;
        this.b = lVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13400a.equals(fVar.f13400a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13400a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f13400a + ", height=" + this.b + ')';
    }
}
