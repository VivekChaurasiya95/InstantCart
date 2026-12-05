package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b1 f2377c = new b1(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b1 f2378d = new b1(1);
    public final /* synthetic */ int b;

    public /* synthetic */ b1(int i2) {
        this.b = i2;
    }

    @Override // androidx.compose.animation.d1
    public final long a(long j2, long j3) {
        switch (this.b) {
            case 0:
                return j3;
            default:
                return j2;
        }
    }
}
