package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class w1 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartPrintPreviewRoute f35820a;

    public w1(InstamartPrintPreviewRoute instamartPrintPreviewRoute) {
        this.f35820a = instamartPrintPreviewRoute;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1) && this.f35820a.equals(((w1) obj).f35820a);
    }

    public final int hashCode() {
        return this.f35820a.hashCode();
    }

    public final String toString() {
        return "ReplaceNavigation(route=" + this.f35820a + ")";
    }
}
