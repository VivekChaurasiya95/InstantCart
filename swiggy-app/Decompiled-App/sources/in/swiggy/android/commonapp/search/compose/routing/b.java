package in.swiggy.android.commonapp.search.compose.routing;

import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.e3;
import in.swiggy.android.compose.screen.host.nh;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f31733a = new b();

    @Override // in.swiggy.android.compose.screen.host.e3
    public final ComposeHostRoute a(ComposeHostRoute composeHostRoute, ComposeHostRoute composeHostRoute2) {
        SearchRoute searchRoute = composeHostRoute instanceof SearchRoute ? (SearchRoute) composeHostRoute : null;
        if (searchRoute != null) {
            Set set = nh.f35316a;
            if (nh.a(searchRoute.b)) {
                return searchRoute;
            }
        }
        return null;
    }
}
