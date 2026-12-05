package in.swiggy.android.compose.navigation;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33833a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NavigationInvocationOutcome f33834c;

    /* JADX WARN: Multi-variable type inference failed */
    public final NavigationInvocationOutcome a() {
        com.payu.crashlogger.e.p();
        if (this.f33833a == null) {
            defpackage.e.f("No navigation invocation is active");
            return null;
        }
        try {
            NavigationInvocationOutcome navigationInvocationOutcome = this.f33834c;
            if (navigationInvocationOutcome == null) {
                navigationInvocationOutcome = NavigationInvocationOutcome.Unhandled;
            }
            return navigationInvocationOutcome;
        } finally {
            this.f33833a = null;
            this.b = null;
            this.f33834c = null;
        }
    }

    public final String b() {
        com.payu.crashlogger.e.p();
        return this.f33833a;
    }

    public final Object c() {
        com.payu.crashlogger.e.p();
        return this.b;
    }

    public final void d(NavigationInvocationOutcome navigationInvocationOutcome) {
        navigationInvocationOutcome.getClass();
        com.payu.crashlogger.e.p();
        if (this.f33833a == null) {
            defpackage.e.f("No navigation invocation is active");
            return;
        }
        NavigationInvocationOutcome navigationInvocationOutcome2 = this.f33834c;
        if (navigationInvocationOutcome2 == null || navigationInvocationOutcome2 == navigationInvocationOutcome) {
            this.f33834c = navigationInvocationOutcome;
        } else {
            com.google.gson.internal.c.m("Navigation invocation already produced ", navigationInvocationOutcome2, "; cannot also produce ", navigationInvocationOutcome);
        }
    }
}
