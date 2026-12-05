package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7504a;

    public /* synthetic */ a0(int i2) {
        this.f7504a = i2;
    }

    public static final /* synthetic */ a0 a(int i2) {
        return new a0(i2);
    }

    public static final boolean b(int i2, int i3) {
        return i2 == i3;
    }

    public static String c(int i2) {
        if (i2 == 1) {
            return "Touch";
        }
        if (i2 == 2) {
            return "Mouse";
        }
        if (i2 != 3) {
            return i2 != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }

    public final /* synthetic */ int d() {
        return this.f7504a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            return this.f7504a == ((a0) obj).f7504a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7504a);
    }

    public final String toString() {
        return c(this.f7504a);
    }
}
