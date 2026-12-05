package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7028a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7029c;

    public b(int i2, String str, long j2) {
        this.f7028a = str;
        this.b = j2;
        this.f7029c = i2;
        if (str.length() == 0) {
            com.google.gson.internal.c.t("The name of a color space cannot be null and must contain at least 1 character");
            throw null;
        }
        if (i2 < -1 || i2 > 63) {
            com.google.gson.internal.c.t("The id must be between -1 and 63");
            throw null;
        }
    }

    public abstract float a(int i2);

    public abstract float b(int i2);

    public boolean c() {
        return false;
    }

    public abstract long d(float f2, float f3, float f4);

    public abstract float e(float f2, float f3, float f4);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f7029c == bVar.f7029c && this.f7028a.equals(bVar.f7028a)) {
            return i.a(this.b, bVar.b);
        }
        return false;
    }

    public abstract long f(float f2, float f3, float f4, float f5, b bVar);

    public int hashCode() {
        return androidx.camera.camera2.internal.l.c(this.f7028a.hashCode() * 31, 31, this.b) + this.f7029c;
    }

    public final String toString() {
        return this.f7028a + " (id=" + this.f7029c + ", model=" + ((Object) i.b(this.b)) + ')';
    }
}
