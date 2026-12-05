package androidx.compose.ui.input.indirect;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7455a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f7455a == ((a) obj).f7455a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7455a);
    }

    public final String toString() {
        return "IndirectPointerEventPrimaryDirectionalMotionAxis(value=" + this.f7455a + ')';
    }
}
