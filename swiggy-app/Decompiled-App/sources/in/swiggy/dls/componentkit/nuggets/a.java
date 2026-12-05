package in.swiggy.dls.componentkit.nuggets;

import in.swiggy.android.dls.imageloading.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f81204a;

    public a(e eVar) {
        eVar.getClass();
        this.f81204a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f81204a, ((a) obj).f81204a);
    }

    public final int hashCode() {
        return this.f81204a.hashCode();
    }

    public final String toString() {
        return "Remote(imageData=" + this.f81204a + ")";
    }
}
