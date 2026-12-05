package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6607a;

    public l1(String str) {
        this.f6607a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l1) && this.f6607a.equals(((l1) obj).f6607a);
    }

    public final int hashCode() {
        return this.f6607a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("OpaqueKey(key="), this.f6607a, ')');
    }
}
