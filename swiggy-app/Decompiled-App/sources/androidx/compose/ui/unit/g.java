package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8729a;

    public /* synthetic */ g(float f2) {
        this.f8729a = f2;
    }

    public static final /* synthetic */ g a(float f2) {
        return new g(f2);
    }

    public static int b(float f2, float f3) {
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            return 0;
        }
        return Float.compare(f2, f3);
    }

    public static final boolean c(float f2, float f3) {
        return Float.compare(f2, f3) == 0;
    }

    public static String d(float f2) {
        if (Float.isNaN(f2)) {
            return "Dp.Unspecified";
        }
        return f2 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return b(this.f8729a, ((g) obj).f8729a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return Float.compare(this.f8729a, ((g) obj).f8729a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8729a);
    }

    public final String toString() {
        return d(this.f8729a);
    }
}
