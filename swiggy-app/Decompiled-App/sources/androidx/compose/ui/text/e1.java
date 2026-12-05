package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8399a;

    public e1(String str) {
        this.f8399a = str;
    }

    public final String a() {
        return this.f8399a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e1) {
            return this.f8399a.equals(((e1) obj).f8399a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8399a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f8399a, ')');
    }
}
