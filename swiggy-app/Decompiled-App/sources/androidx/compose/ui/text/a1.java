package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {
    public static final long b = com.facebook.appevents.j.e(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8308c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8309a;

    public /* synthetic */ a1(long j2) {
        this.f8309a = j2;
    }

    public static boolean a(long j2, Object obj) {
        return (obj instanceof a1) && j2 == ((a1) obj).f8309a;
    }

    public static final boolean b(long j2, long j3) {
        return j2 == j3;
    }

    public static final boolean c(long j2) {
        return ((int) (j2 >> 32)) == ((int) (j2 & 4294967295L));
    }

    public static final int d(long j2) {
        return e(j2) - f(j2);
    }

    public static final int e(long j2) {
        return Math.max((int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static final int f(long j2) {
        return Math.min((int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static final boolean g(long j2) {
        return ((int) (j2 >> 32)) > ((int) (j2 & 4294967295L));
    }

    public static String h(long j2) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j2 >> 32));
        sb.append(", ");
        return defpackage.w.o(sb, (int) (j2 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return a(this.f8309a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f8309a);
    }

    public final String toString() {
        return h(this.f8309a);
    }
}
