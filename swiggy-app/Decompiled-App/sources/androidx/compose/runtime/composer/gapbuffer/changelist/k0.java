package androidx.compose.runtime.composer.gapbuffer.changelist;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6348a;
    public final int b;

    public /* synthetic */ k0(int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public abstract void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var);

    public androidx.compose.runtime.composer.gapbuffer.b b(m0 m0Var) {
        return null;
    }

    public final String toString() {
        String strF = kotlin.jvm.internal.q.a(getClass()).f();
        return strF == null ? "" : strF;
    }

    public k0(int i2, int i3) {
        this.f6348a = i2;
        this.b = i3;
    }
}
