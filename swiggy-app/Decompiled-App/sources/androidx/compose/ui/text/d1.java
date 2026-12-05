package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8396a;

    public d1(String str) {
        this.f8396a = str;
    }

    public final String a() {
        return this.f8396a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d1) {
            return this.f8396a.equals(((d1) obj).f8396a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8396a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("UrlAnnotation(url="), this.f8396a, ')');
    }
}
