package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f69966a;

    public t0(k kVar) {
        this.f69966a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t0) && this.f69966a.equals(((t0) obj).f69966a);
    }

    public final int hashCode() {
        return this.f69966a.hashCode();
    }

    public final String toString() {
        return "ShowDynamicWidgetHostEvent(request=" + this.f69966a + ")";
    }
}
