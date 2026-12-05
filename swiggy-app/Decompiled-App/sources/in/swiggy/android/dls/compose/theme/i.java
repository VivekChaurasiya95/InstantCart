package in.swiggy.android.dls.compose.theme;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsTextV2RenderingMode f44769a;

    public i(DlsTextV2RenderingMode dlsTextV2RenderingMode) {
        dlsTextV2RenderingMode.getClass();
        this.f44769a = dlsTextV2RenderingMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f44769a == ((i) obj).f44769a;
    }

    public final int hashCode() {
        return this.f44769a.hashCode();
    }

    public final String toString() {
        return "DlsTextV2RenderingConfig(mode=" + this.f44769a + ")";
    }
}
