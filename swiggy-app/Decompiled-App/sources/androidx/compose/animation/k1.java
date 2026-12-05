package androidx.compose.animation;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends androidx.compose.ui.p implements androidx.compose.ui.node.w, androidx.compose.ui.node.j1, androidx.compose.ui.node.o, androidx.compose.ui.node.h {
    public g1 o;

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        this.o.g();
        androidx.compose.ui.node.c0.g(this, this.o.f2716e);
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.node.c0.g(this, this.o.f2716e);
        this.o.f2714c = new SharedTransitionScopeRootModifierNode$onAttach$1(this);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.o.f2714c = null;
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        h0Var.a();
        SnapshotStateList snapshotStateList = this.o.f2719h;
        if (snapshotStateList.size() > 1) {
            kotlin.collections.e0.t(snapshotStateList, new f1());
        }
        int size = snapshotStateList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((l0) snapshotStateList.get(i2)).c(h0Var);
        }
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(final androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeRootModifierNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                androidx.compose.ui.layout.c0 c0VarC = s1Var.c();
                if (c0VarC != null) {
                    boolean zM = b1Var.M();
                    g1 g1Var = this.o;
                    if (zM) {
                        g1Var.f2718g = c0VarC;
                    } else {
                        g1Var.f2717f = c0VarC;
                    }
                }
                s1Var.f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            }
        });
    }
}
