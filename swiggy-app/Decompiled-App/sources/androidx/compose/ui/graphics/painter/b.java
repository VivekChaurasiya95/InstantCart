package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.d;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7207f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b0 f7209h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7208g = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7210i = 9205357640488583168L;

    public b(long j2) {
        this.f7207f = j2;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        this.f7208g = f2;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        this.f7209h = b0Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return a0.d(this.f7207f, ((b) obj).f7207f);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f7207f);
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        return this.f7210i;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(d dVar) {
        d.j(dVar, this.f7207f, 0L, 0L, this.f7208g, null, this.f7209h, 86);
    }

    public final String toString() {
        return "ColorPainter(color=" + ((Object) a0.j(this.f7207f)) + ')';
    }
}
