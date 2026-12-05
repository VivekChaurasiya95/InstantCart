package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8160a;

    public /* synthetic */ x0(int i2) {
        this.f8160a = i2;
    }

    public static final /* synthetic */ x0 a(int i2) {
        return new x0(i2);
    }

    public final /* synthetic */ int b() {
        return this.f8160a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0) {
            return this.f8160a == ((x0) obj).f8160a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8160a);
    }

    public final String toString() {
        return "AutoClearFocusBehavior(value=" + this.f8160a + ')';
    }
}
