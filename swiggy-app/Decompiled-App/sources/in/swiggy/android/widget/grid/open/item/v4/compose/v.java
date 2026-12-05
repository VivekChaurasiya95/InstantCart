package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.compose.material.s2;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72818a;
    public final /* synthetic */ int b;

    public v(int i2, int i3) {
        this.f72818a = i2;
        this.b = i3;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        b1Var.getClass();
        list.getClass();
        t1 t1VarR = ((y0) CollectionsKt.o0(list)).R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10));
        return b1Var.c0(kotlin.ranges.r.d(t1VarR.f7711a, androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2)), kotlin.ranges.r.d(this.f72818a, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)), kotlin.collections.p0.c(), new s2(this.b, 5, t1VarR));
    }
}
