package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements androidx.compose.foundation.lazy.layout.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f3793a;

    public d(y yVar) {
        this.f3793a = yVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final boolean a() {
        return !this.f3793a.h().f3849m.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int b() {
        return this.f3793a.h().p;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int c() {
        int i2;
        y yVar = this.f3793a;
        if (yVar.h().f3849m.isEmpty()) {
            return 0;
        }
        p pVarH = yVar.h();
        int iE = (int) (pVarH.q == Orientation.Vertical ? pVarH.e() & 4294967295L : pVarH.e() >> 32);
        int iS = in.swiggy.android.widget.list.expandable.cta.di.a.S(yVar.h());
        if (iS != 0 && (i2 = iE / iS) >= 1) {
            return i2;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int d() {
        return this.f3793a.f3882d.a();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int e() {
        return ((q) CollectionsKt.c0(this.f3793a.h().f3849m)).f3850a;
    }
}
