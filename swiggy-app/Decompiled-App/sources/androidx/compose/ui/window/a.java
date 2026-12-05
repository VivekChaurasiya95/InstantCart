package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.c f8828a;
    public final long b;

    public a(androidx.compose.ui.c cVar, long j2) {
        this.f8828a = cVar;
        this.b = j2;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        long jA = this.f8828a.a(0L, (((long) (lVar.f8735c - lVar.f8734a)) << 32) | (((long) lVar.a()) & 4294967295L), layoutDirection);
        long jA2 = this.f8828a.a(0L, j3, layoutDirection);
        long j4 = (((long) (-((int) (jA2 >> 32)))) << 32) | (((long) (-((int) (jA2 & 4294967295L)))) & 4294967295L);
        long j5 = this.b;
        return androidx.compose.ui.unit.k.d(androidx.compose.ui.unit.k.d(androidx.compose.ui.unit.k.d(lVar.b(), jA), j4), (((long) ((int) (j5 & 4294967295L))) & 4294967295L) | (((long) (((int) (j5 >> 32)) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1))) << 32));
    }
}
