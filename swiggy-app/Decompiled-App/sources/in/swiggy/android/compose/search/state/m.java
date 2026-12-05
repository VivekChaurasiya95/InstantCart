package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.f1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f37526a;
    public final String b;

    public m(f1 f1Var, String str) {
        f1Var.getClass();
        str.getClass();
        this.f37526a = f1Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f37526a, mVar.f37526a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f37526a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchResultReturnPoint(uiState=" + this.f37526a + ", trackingId=" + this.b + ")";
    }
}
