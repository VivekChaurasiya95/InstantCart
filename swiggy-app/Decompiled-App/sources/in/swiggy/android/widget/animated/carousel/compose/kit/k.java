package in.swiggy.android.widget.animated.carousel.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.dynamic.widget.compose.kit.e f68907a;
    public final String b;

    public k(in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar, String str) {
        this.f68907a = eVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f68907a.equals(kVar.f68907a) && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f68907a.hashCode() * 31);
    }

    public final String toString() {
        return "DynamicWidgetPage(dwItem=" + this.f68907a + ", accessibilityLabel=" + this.b + ")";
    }
}
