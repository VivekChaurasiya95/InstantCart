package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7597a;

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            return this.f7597a == ((z) obj).f7597a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7597a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f7597a + ')';
    }
}
