package in.swiggy.android.dls.imageloading;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f45172a;
    public final g b;

    public d(h hVar, g gVar) {
        hVar.getClass();
        gVar.getClass();
        this.f45172a = hVar;
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f45172a, dVar.f45172a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45172a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageBuilder(imageUrlBuilder=" + this.f45172a + ", imageLoader=" + this.b + ")";
    }
}
