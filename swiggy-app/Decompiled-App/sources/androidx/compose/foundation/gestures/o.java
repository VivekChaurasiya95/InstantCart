package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.q f3403a = null;
    public long b = Long.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3404c = false;

    public final androidx.compose.ui.input.pointer.q l() {
        return this.f3403a;
    }

    public final long m() {
        return this.b;
    }

    public final boolean n() {
        return this.f3404c;
    }

    public final void o(androidx.compose.ui.input.pointer.q qVar) {
        this.f3403a = qVar;
    }

    public final void p(long j2) {
        this.b = j2;
    }

    public final void q(boolean z) {
        this.f3404c = z;
    }
}
