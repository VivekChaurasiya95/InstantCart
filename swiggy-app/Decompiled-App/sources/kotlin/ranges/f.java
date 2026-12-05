package kotlin.ranges;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f87485a;
    public final float b;

    public f(float f2, float f3) {
        this.f87485a = f2;
        this.b = f3;
    }

    public final Comparable a() {
        return Float.valueOf(this.b);
    }

    public final Comparable b() {
        return Float.valueOf(this.f87485a);
    }

    public final boolean c() {
        return this.f87485a > this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (c() && ((f) obj).c()) {
            return true;
        }
        f fVar = (f) obj;
        return this.f87485a == fVar.f87485a && this.b == fVar.b;
    }

    public final int hashCode() {
        if (c()) {
            return -1;
        }
        return Float.hashCode(this.b) + (Float.hashCode(this.f87485a) * 31);
    }

    public final String toString() {
        return this.f87485a + ".." + this.b;
    }
}
