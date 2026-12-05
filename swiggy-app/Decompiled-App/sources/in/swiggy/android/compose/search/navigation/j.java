package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.screen.host.SearchRoute;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchRoute f36384a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.y f36385c;

    public j(SearchRoute searchRoute, Function1 function1, in.swiggy.android.compose.search.result.y yVar) {
        searchRoute.getClass();
        function1.getClass();
        this.f36384a = searchRoute;
        this.b = function1;
        this.f36385c = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f36384a, jVar.f36384a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f36385c, jVar.f36385c);
    }

    public final int hashCode() {
        int iB = androidx.activity.a.b(this.f36384a.hashCode() * 31, 31, this.b);
        in.swiggy.android.compose.search.result.y yVar = this.f36385c;
        return iB + (yVar == null ? 0 : yVar.hashCode());
    }

    public final String toString() {
        return "SearchChildHost(route=" + this.f36384a + ", onAction=" + this.b + ", resultLaunch=" + this.f36385c + ")";
    }
}
