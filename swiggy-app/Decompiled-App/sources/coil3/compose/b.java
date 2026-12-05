package coil3.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13472a = new b();

    public final boolean a(Object obj, coil3.request.f fVar) {
        if (this == fVar) {
            return true;
        }
        if (!(obj instanceof coil3.request.f)) {
            return obj.equals(fVar);
        }
        coil3.request.f fVar2 = (coil3.request.f) obj;
        return Intrinsics.e(fVar2.f13807a, fVar.f13807a) && fVar2.b.equals(fVar.b) && fVar2.f13809d.equals(fVar.f13809d) && Intrinsics.e(fVar2.p, fVar.p) && fVar2.q == fVar.q && fVar2.r == fVar.r;
    }

    public final int b(Object obj) {
        if (!(obj instanceof coil3.request.f)) {
            return obj.hashCode();
        }
        coil3.request.f fVar = (coil3.request.f) obj;
        return fVar.r.hashCode() + ((fVar.q.hashCode() + ((fVar.p.hashCode() + androidx.activity.a.d(fVar.f13809d, (fVar.b.hashCode() + (fVar.f13807a.hashCode() * 31)) * 961, 961)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
