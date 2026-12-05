package androidx.compose.runtime.composer.gapbuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6316a;

    public b(int i2) {
        this.f6316a = i2;
    }

    public final boolean a() {
        return this.f6316a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return androidx.camera.camera2.internal.l.r(sb, this.f6316a, " }");
    }
}
