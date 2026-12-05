package androidx.compose.foundation.lazy.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4024a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f4025c;

    public m(int i2, int i3, a0 a0Var) {
        this.f4024a = i2;
        this.b = i3;
        this.f4025c = a0Var;
        if (i2 < 0) {
            androidx.compose.foundation.internal.a.a("startIndex should be >= 0");
        }
        if (i3 > 0) {
            return;
        }
        androidx.compose.foundation.internal.a.a("size should be > 0");
    }
}
