package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements androidx.compose.foundation.lazy.layout.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f4143a;

    public a(w wVar) {
        this.f4143a = wVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final boolean a() {
        return !this.f4143a.g().f4219m.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int b() {
        return this.f4143a.g().f4218l;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int c() {
        int i2;
        w wVar = this.f4143a;
        int size = 0;
        if (wVar.g().f4219m.isEmpty()) {
            return 0;
        }
        q qVarG = wVar.g();
        q qVar = r.f4220a;
        Orientation orientation = qVarG.u;
        Orientation orientation2 = Orientation.Vertical;
        long j2 = qVarG.n;
        int i3 = (int) (orientation == orientation2 ? j2 & 4294967295L : j2 >> 32);
        q qVarG2 = wVar.g();
        List list = qVarG2.f4219m;
        if (!list.isEmpty()) {
            int size2 = list.size();
            int i4 = 0;
            while (size < size2) {
                s sVar = (s) list.get(size);
                i4 += (int) (qVarG2.u == Orientation.Vertical ? sVar.s & 4294967295L : sVar.s >> 32);
                size++;
            }
            size = (i4 / list.size()) + qVarG2.s;
        }
        if (size != 0 && (i2 = i3 / size) >= 1) {
            return i2;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int d() {
        return ((s2) ((g1) this.f4143a.f4245c.f4236e)).i();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int e() {
        return ((s) CollectionsKt.c0(this.f4143a.g().f4219m)).f4221a;
    }
}
