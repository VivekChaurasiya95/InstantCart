package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3405a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3406c;

    public o1(long j2, long j3, boolean z) {
        this.f3405a = j2;
        this.b = j3;
        this.f3406c = z;
    }

    public final o1 a(o1 o1Var) {
        return new o1(androidx.compose.ui.geometry.b.g(this.f3405a, o1Var.f3405a), Math.max(this.b, o1Var.b), this.f3406c || o1Var.f3406c);
    }
}
