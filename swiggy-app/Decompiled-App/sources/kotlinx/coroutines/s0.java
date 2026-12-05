package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f88205a;

    public s0(boolean z) {
        this.f88205a = z;
    }

    @Override // kotlinx.coroutines.d1
    public final boolean a() {
        return this.f88205a;
    }

    @Override // kotlinx.coroutines.d1
    public final p1 c() {
        return null;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("Empty{"), this.f88205a ? "Active" : "New", '}');
    }
}
