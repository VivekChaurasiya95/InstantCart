package in.swiggy.android.commonapp.search.compose.result.overlays;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31665a;
    public final boolean b;

    public q(List list, boolean z) {
        list.getClass();
        this.f31665a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f31665a, qVar.f31665a) && this.b == qVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f31665a.hashCode() * 31);
    }

    public final String toString() {
        return "TejasSearchCategoriesPayload(categories=" + this.f31665a + ", isDineoutTabSelected=" + this.b + ")";
    }
}
