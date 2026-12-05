package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.compose.search.core.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f37568a;

    public d(a1 a1Var) {
        a1Var.getClass();
        this.f37568a = a1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f37568a, ((d) obj).f37568a);
    }

    public final int hashCode() {
        return this.f37568a.hashCode();
    }

    public final String toString() {
        return "Submit(command=" + this.f37568a + ")";
    }
}
