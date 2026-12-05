package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f7049a = new q(0.31006f, 0.31616f);
    public static final q b = new q(0.34567f, 0.3585f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f7050c = new q(0.32168f, 0.33767f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f7051d = new q(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f7052e = {0.964212f, 1.0f, 0.825188f};

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        if (a(j2, 12884901888L)) {
            return "Rgb";
        }
        if (a(j2, 12884901889L)) {
            return "Xyz";
        }
        if (a(j2, 12884901890L)) {
            return "Lab";
        }
        return a(j2, 17179869187L) ? "Cmyk" : "Unknown";
    }
}
