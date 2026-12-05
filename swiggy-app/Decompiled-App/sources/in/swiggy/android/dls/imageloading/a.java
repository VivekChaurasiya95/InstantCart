package in.swiggy.android.dls.imageloading;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f45171a;
    public final c b;

    public a(h hVar, c cVar) {
        hVar.getClass();
        this.f45171a = hVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f45171a, aVar.f45171a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45171a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImageBuilder(urlBuilder=" + this.f45171a + ", imageLoader=" + this.b + ")";
    }
}
