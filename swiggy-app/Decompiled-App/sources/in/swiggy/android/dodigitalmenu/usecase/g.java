package in.swiggy.android.dodigitalmenu.usecase;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f46254a;
    public final Object b;

    public g(Object obj, Object obj2) {
        this.f46254a = obj;
        this.b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        Object obj2 = gVar.f46254a;
        kotlin.k kVar = Result.b;
        return Intrinsics.e(this.f46254a, obj2) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        kotlin.k kVar = Result.b;
        Object obj = this.f46254a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.b;
        return (obj2 != null ? obj2.hashCode() : 0) + iHashCode;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CombinedMenuResult(curtainRaiserResult=", Result.b(this.f46254a), ", digitalMenuResult=", Result.b(this.b), ")");
    }
}
