package in.swiggy.android.commonapp.menu.compose.routing;

import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.e3;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f31342a = new a();

    @Override // in.swiggy.android.compose.screen.host.e3
    public final ComposeHostRoute a(ComposeHostRoute composeHostRoute, ComposeHostRoute composeHostRoute2) {
        String str;
        MenuRoute menuRoute = composeHostRoute instanceof MenuRoute ? (MenuRoute) composeHostRoute : null;
        if (menuRoute != null) {
            String str2 = menuRoute.f34504j;
            String str3 = menuRoute.f34496a;
            MenuRoute menuRoute2 = composeHostRoute2 instanceof MenuRoute ? (MenuRoute) composeHostRoute2 : null;
            if (menuRoute2 != null && ((str3 == null || StringsKt.T(str3) || str3.equals(menuRoute2.f34496a)) && ((str2 != null && !StringsKt.T(str2) && ((str = menuRoute.f34500f) == null || str.length() == 0)) || str2 == null || StringsKt.T(str2)))) {
                return menuRoute;
            }
        }
        return null;
    }
}
