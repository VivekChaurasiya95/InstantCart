package androidx.compose.foundation.text.selection;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.c f5170a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5171c = 0;

    public k(androidx.compose.ui.c cVar, l lVar) {
        this.f5170a = cVar;
        this.b = lVar;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        long jA = this.b.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.f5171c;
        }
        this.f5171c = jA;
        return androidx.compose.ui.unit.k.d(androidx.compose.ui.unit.k.d(lVar.b(), com.facebook.appevents.c.T(jA)), this.f5170a.a(j3, 0L, layoutDirection));
    }
}
