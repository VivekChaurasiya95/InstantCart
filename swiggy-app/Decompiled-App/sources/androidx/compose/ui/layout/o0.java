package androidx.compose.ui.layout;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutDirection f7685a = LayoutDirection.Rtl;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f7687d;

    public o0(t0 t0Var) {
        this.f7687d = t0Var;
    }

    @Override // androidx.compose.ui.layout.b1
    public final a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2) {
        if ((i2 & (-16777216)) != 0 || ((-16777216) & i3) != 0) {
            androidx.compose.ui.internal.a.c("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new n0(i2, i3, map, function1, this, this.f7687d, function2);
    }

    @Override // androidx.compose.ui.layout.w
    public final boolean M() {
        LayoutNode$LayoutState layoutNode$LayoutState = this.f7687d.f7699a.H.f7821d;
        return layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut || layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadMeasuring;
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.f7685a;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.b2
    public final List n(Object obj, Function2 function2) {
        t0 t0Var = this.f7687d;
        t0Var.h();
        androidx.compose.ui.node.f0 f0Var = t0Var.f7699a;
        LayoutNode$LayoutState layoutNode$LayoutState = f0Var.H.f7821d;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Measuring;
        if (layoutNode$LayoutState != layoutNode$LayoutState2 && layoutNode$LayoutState != LayoutNode$LayoutState.LayingOut && layoutNode$LayoutState != LayoutNode$LayoutState.LookaheadMeasuring && layoutNode$LayoutState != LayoutNode$LayoutState.LookaheadLayingOut) {
            androidx.compose.ui.internal.a.c("subcompose can only be used inside the measure or layout blocks");
        }
        androidx.collection.p0 p0Var = t0Var.f7704g;
        Object objG = p0Var.g(obj);
        if (objG == null) {
            objG = (androidx.compose.ui.node.f0) t0Var.f7707j.k(obj);
            if (objG != null) {
                if (t0Var.o <= 0) {
                    androidx.compose.ui.internal.a.c("Check failed.");
                }
                t0Var.o--;
            } else {
                objG = t0Var.n(obj);
                if (objG == null) {
                    int i2 = t0Var.f7701d;
                    androidx.compose.ui.node.f0 f0Var2 = new androidx.compose.ui.node.f0(2);
                    f0Var.r = true;
                    f0Var.B(i2, f0Var2);
                    f0Var.r = false;
                    objG = f0Var2;
                }
            }
            p0Var.m(obj, objG);
        }
        androidx.compose.ui.node.f0 f0Var3 = (androidx.compose.ui.node.f0) objG;
        if (CollectionsKt.W(t0Var.f7701d, f0Var.o()) != f0Var3) {
            int i3 = ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.i(f0Var3);
            if (i3 < t0Var.f7701d) {
                androidx.compose.ui.internal.a.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i4 = t0Var.f7701d;
            if (i4 != i3) {
                t0Var.j(i3, i4);
            }
        }
        t0Var.f7701d++;
        t0Var.m(f0Var3, obj, false, function2);
        return (layoutNode$LayoutState == layoutNode$LayoutState2 || layoutNode$LayoutState == LayoutNode$LayoutState.LayingOut) ? f0Var3.m() : f0Var3.l();
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7686c;
    }
}
