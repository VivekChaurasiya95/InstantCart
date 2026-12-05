package androidx.compose.ui.geometry;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7003a;

    public /* synthetic */ e(long j2) {
        this.f7003a = j2;
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static final float b(long j2) {
        return Float.intBitsToFloat((int) (j2 & 4294967295L));
    }

    public static final float c(long j2) {
        return Math.min(Float.intBitsToFloat((int) ((j2 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j2 & 2147483647L)));
    }

    public static final float d(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public static final boolean e(long j2) {
        return (j2 == 9205357640488583168L) | (Float.intBitsToFloat((int) (j2 >> 32)) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) | (Float.intBitsToFloat((int) (j2 & 4294967295L)) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public static String f(long j2) {
        if (j2 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat((int) (j2 >> 32))) + ", " + in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat((int) (j2 & 4294967295L))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f7003a == ((e) obj).f7003a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7003a);
    }

    public final String toString() {
        return f(this.f7003a);
    }
}
