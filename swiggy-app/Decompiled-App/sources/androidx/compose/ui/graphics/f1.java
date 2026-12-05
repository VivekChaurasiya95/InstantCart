package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {
    public static final long b = com.facebook.appevents.cloudbridge.c.e(0.5f, 0.5f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7099c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7100a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        return "TransformOrigin(packedValue=" + j2 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f1) {
            return this.f7100a == ((f1) obj).f7100a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7100a);
    }

    public final String toString() {
        return b(this.f7100a);
    }
}
