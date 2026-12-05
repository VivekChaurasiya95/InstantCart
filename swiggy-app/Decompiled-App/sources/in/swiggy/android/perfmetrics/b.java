package in.swiggy.android.perfmetrics;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class b extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppLaunchContext f62112a;

    public b(AppLaunchContext appLaunchContext) {
        appLaunchContext.getClass();
        this.f62112a = appLaunchContext;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f62112a == ((b) obj).f62112a;
    }

    public final int hashCode() {
        return this.f62112a.hashCode();
    }

    public final String toString() {
        return "AppLaunchLog(context=" + this.f62112a + ")";
    }
}
