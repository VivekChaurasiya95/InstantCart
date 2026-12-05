package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComposeHostRoute f35777a;
    public final ComposeHostRoute b;

    public v4(ComposeHostRoute composeHostRoute, ComposeHostRoute composeHostRoute2) {
        this.f35777a = composeHostRoute;
        this.b = composeHostRoute2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) obj;
        return this.f35777a.equals(v4Var.f35777a) && Intrinsics.e(this.b, v4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f35777a.hashCode() * 31;
        ComposeHostRoute composeHostRoute = this.b;
        return iHashCode + (composeHostRoute == null ? 0 : composeHostRoute.hashCode());
    }

    public final String toString() {
        return "InitialComposeHostRoutes(rootRoute=" + this.f35777a + ", childRoute=" + this.b + ")";
    }
}
