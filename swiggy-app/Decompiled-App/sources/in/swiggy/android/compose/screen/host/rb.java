package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.k f35519a;

    public rb(in.swiggy.android.widget.compose.kit.k kVar) {
        this.f35519a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rb) && this.f35519a.equals(((rb) obj).f35519a);
    }

    public final int hashCode() {
        return this.f35519a.hashCode();
    }

    public final String toString() {
        return "Show(request=" + this.f35519a + ")";
    }
}
