package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7505a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7508e;

    public b(long j2, long j3, float f2, long j4, long j5) {
        this.f7505a = j2;
        this.b = j3;
        this.f7506c = f2;
        this.f7507d = j4;
        this.f7508e = j5;
    }

    public final long a() {
        return this.f7508e;
    }

    public final long b() {
        return this.f7507d;
    }

    public final long c() {
        return this.b;
    }

    public final float d() {
        return this.f7506c;
    }

    public final long e() {
        return this.f7505a;
    }

    public final String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f7505a + ", position=" + ((Object) androidx.compose.ui.geometry.b.i(this.b)) + ", scaleFactor=" + this.f7506c + ", panOffset=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7507d)) + ')';
    }
}
