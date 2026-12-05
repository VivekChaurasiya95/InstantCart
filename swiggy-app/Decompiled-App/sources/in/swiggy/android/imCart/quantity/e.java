package in.swiggy.android.imCart.quantity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f52443a;

    public e(a aVar) {
        this.f52443a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f52443a, ((e) obj).f52443a);
    }

    public final int hashCode() {
        a aVar = this.f52443a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "OpenVariantSelection(autoAdd=" + this.f52443a + ")";
    }
}
