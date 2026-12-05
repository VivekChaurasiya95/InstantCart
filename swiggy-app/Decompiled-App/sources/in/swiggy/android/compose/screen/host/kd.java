package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.a0 f35163a;
    public final MenuInitialFocusSource b;

    public kd(in.swiggy.android.widget.compose.kit.a0 a0Var, MenuInitialFocusSource menuInitialFocusSource) {
        menuInitialFocusSource.getClass();
        this.f35163a = a0Var;
        this.b = menuInitialFocusSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd)) {
            return false;
        }
        kd kdVar = (kd) obj;
        return this.f35163a.equals(kdVar.f35163a) && this.b == kdVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35163a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuInitialFocusEffect(request=" + this.f35163a + ", source=" + this.b + ")";
    }
}
