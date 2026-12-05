package kotlin.ranges;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final d f87484e = new d(null);

    static {
        new e((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (isEmpty() && ((e) obj).isEmpty()) {
            return true;
        }
        e eVar = (e) obj;
        return this.f87479a == eVar.f87479a && this.b == eVar.b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f87479a * 31) + this.b;
    }

    public final boolean isEmpty() {
        return this.f87479a > this.b;
    }

    public final String toString() {
        return this.f87479a + ".." + this.b;
    }
}
