package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.layout.c0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.unit.l;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f8211a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f8212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g1 f8213d;

    public e(t tVar, int i2, l lVar, g1 g1Var) {
        this.f8211a = tVar;
        this.b = i2;
        this.f8212c = lVar;
        this.f8213d = g1Var;
    }

    public final c0 a() {
        return this.f8213d;
    }

    public final t b() {
        return this.f8211a;
    }

    public final l c() {
        return this.f8212c;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.f8211a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.f8212c + ", coordinates=" + this.f8213d + ')';
    }
}
