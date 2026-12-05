package androidx.compose.foundation.shape;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4514a = a(50);

    public static final f a(int i2) {
        e eVar = new e(i2);
        return new f(eVar, eVar, eVar, eVar);
    }

    public static final f b(float f2) {
        c cVar = new c(f2);
        return new f(cVar, cVar, cVar, cVar);
    }

    public static final f c(float f2, float f3, float f4, float f5) {
        return new f(new c(f2), new c(f3), new c(f4), new c(f5));
    }

    public static f d(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f5 = 0.0f;
        }
        return c(f2, f3, f4, f5);
    }
}
