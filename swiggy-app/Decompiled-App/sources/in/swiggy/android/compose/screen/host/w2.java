package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h3 f35821a;

    public final ComposeHostRoute a() {
        h3 h3Var = this.f35821a;
        if (h3Var != null) {
            return h3Var.b();
        }
        return null;
    }

    public final ComposeHostRoute b() {
        h3 h3Var = this.f35821a;
        if (h3Var != null) {
            return h3Var.b();
        }
        return null;
    }

    public final NavigationRoutingOutcome c(Object obj, ComposeHostRoute composeHostRoute, String str) {
        NavigationRoutingOutcome navigationRoutingOutcome;
        h3 h3Var = this.f35821a;
        return (h3Var == null || (navigationRoutingOutcome = (NavigationRoutingOutcome) h3Var.f34996e.b(new g3(h3Var, obj, composeHostRoute, str))) == null) ? NavigationRoutingOutcome.Unhandled : navigationRoutingOutcome;
    }

    public final NavigationRoutingOutcome d(ComposeHostRoute composeHostRoute) {
        NavigationRoutingOutcome navigationRoutingOutcome;
        h3 h3Var = this.f35821a;
        return (h3Var == null || (navigationRoutingOutcome = (NavigationRoutingOutcome) h3Var.f34996e.b(new f3(h3Var, composeHostRoute, 0))) == null) ? NavigationRoutingOutcome.Unhandled : navigationRoutingOutcome;
    }

    public final NavigationRoutingOutcome e(ComposeHostRoute composeHostRoute) {
        NavigationRoutingOutcome navigationRoutingOutcome;
        composeHostRoute.getClass();
        h3 h3Var = this.f35821a;
        return (h3Var == null || (navigationRoutingOutcome = (NavigationRoutingOutcome) h3Var.f34996e.b(new f3(h3Var, composeHostRoute, 1))) == null) ? NavigationRoutingOutcome.Unhandled : navigationRoutingOutcome;
    }
}
