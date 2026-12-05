package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class xh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f35918a;
    public final WarmLaunchStrategy b;

    public xh(MenuRoute menuRoute, WarmLaunchStrategy warmLaunchStrategy) {
        this.f35918a = menuRoute;
        this.b = warmLaunchStrategy;
    }

    public final ComposeHostRoute a() {
        return this.f35918a;
    }

    public final WarmLaunchStrategy b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xh)) {
            return false;
        }
        xh xhVar = (xh) obj;
        return this.f35918a.equals(xhVar.f35918a) && this.b == xhVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35918a.hashCode() * 31);
    }

    public final String toString() {
        return "WarmLaunchDelivery(route=" + this.f35918a + ", strategy=" + this.b + ")";
    }
}
