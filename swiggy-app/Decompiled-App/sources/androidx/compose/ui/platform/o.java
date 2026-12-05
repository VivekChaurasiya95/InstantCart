package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class o extends androidx.compose.ui.p implements androidx.compose.ui.relocation.a, androidx.compose.ui.node.x1, androidx.compose.ui.input.key.e, androidx.compose.ui.node.w, androidx.compose.ui.node.b2, androidx.compose.ui.node.i {
    public final Function1 o = new Function1<androidx.compose.ui.node.l0, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$RootModifierNode$rulerLambda$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) obj;
            u uVar = this.b.p;
            if (((androidx.compose.runtime.s2) uVar.getInsetsListener().f7726g).i() > 0) {
                androidx.collection.b0 b0Var = androidx.compose.ui.layout.i2.f7648a;
                l0Var.f7834a = true;
                androidx.compose.ui.node.n0 n0Var = l0Var.f7836d;
                androidx.compose.ui.layout.c0 c0VarM0 = n0Var.M0();
                if (androidx.compose.ui.unit.k.b(l0Var.b, 9223372034707292159L)) {
                    l0Var.b = com.facebook.appevents.c.T(c0VarM0.Q(0L));
                    l0Var.f7835c = c0VarM0.g();
                }
                n0Var.O0().H.b();
                long jG = c0VarM0.g();
                androidx.collection.p0 p0Var = uVar.getInsetsListener().f7725f;
                int i2 = (int) (jG >> 32);
                int i3 = (int) (jG & 4294967295L);
                for (androidx.compose.ui.layout.g2 g2Var : androidx.compose.ui.layout.i2.b) {
                    Object objG = p0Var.g(g2Var);
                    objG.getClass();
                    androidx.compose.ui.layout.j2 j2Var = (androidx.compose.ui.layout.j2) objG;
                    androidx.compose.ui.layout.i2.a(l0Var, ((androidx.compose.ui.layout.h2) g2Var).f7644c, j2Var.f7655h, i2, i3);
                    if (((Boolean) ((androidx.compose.runtime.w2) j2Var.b).getValue()).booleanValue()) {
                        androidx.compose.ui.layout.i2.a(l0Var, j2Var.f7653f, j2Var.f7657j, i2, i3);
                        androidx.compose.ui.layout.i2.a(l0Var, j2Var.f7654g, j2Var.f7658k, i2, i3);
                    }
                    androidx.compose.ui.layout.i2.a(l0Var, ((androidx.compose.ui.layout.h2) g2Var).f7645d, j2Var.f7656i, i2, i3);
                }
                androidx.collection.l0 l0Var2 = uVar.getInsetsListener().f7727h;
                if (l0Var2.i()) {
                    SnapshotStateList snapshotStateList = uVar.getInsetsListener().f7728i;
                    Object[] objArr = l0Var2.f2162a;
                    int i4 = l0Var2.b;
                    for (int i5 = 0; i5 < i4; i5++) {
                        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objArr[i5];
                        androidx.compose.ui.layout.u uVar2 = (androidx.compose.ui.layout.u) snapshotStateList.get(i5);
                        Rect rect = (Rect) h1Var.getValue();
                        l0Var.a(uVar2.b(), rect.left);
                        l0Var.a(uVar2.d(), rect.top);
                        l0Var.a(uVar2.c(), rect.right);
                        l0Var.a(uVar2.a(), rect.bottom);
                    }
                }
            }
            return Unit.f87273a;
        }
    };
    public final /* synthetic */ u p;

    public o(u uVar) {
        this.p = uVar;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
    }

    @Override // androidx.compose.ui.relocation.a
    public final Object N0(androidx.compose.ui.node.g1 g1Var, Function0 function0, ContinuationImpl continuationImpl) {
        long jE0 = g1Var.e0(0L);
        androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) function0.invoke();
        androidx.compose.ui.geometry.c cVarI = cVar != null ? cVar.i(jE0) : null;
        if (cVarI != null) {
            this.p.requestRectangleOnScreen(new Rect((int) cVarI.f6993a, (int) cVarI.b, (int) cVarI.f6994c, (int) cVarI.f6995d), false);
        }
        return Unit.f87273a;
    }

    @Override // androidx.compose.ui.input.key.e
    public final boolean Y(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.ui.input.key.e
    public final boolean g0(KeyEvent keyEvent) {
        final androidx.compose.ui.focus.e eVar;
        int[] iArr = androidx.compose.ui.focus.g.f6956a;
        long jM = in.swiggy.android.feature.fingerprint.e.M(keyEvent);
        int i2 = androidx.compose.ui.input.key.a.O;
        if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.R())) {
            eVar = new androidx.compose.ui.focus.e(2);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.Q())) {
            eVar = new androidx.compose.ui.focus.e(1);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.W())) {
            eVar = new androidx.compose.ui.focus.e(in.swiggy.android.feature.fingerprint.e.Z(keyEvent) ? 2 : 1);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.I())) {
            eVar = new androidx.compose.ui.focus.e(4);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.H())) {
            eVar = new androidx.compose.ui.focus.e(3);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.J()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.U())) {
            eVar = new androidx.compose.ui.focus.e(5);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.G()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.T())) {
            eVar = new androidx.compose.ui.focus.e(6);
        } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.F()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.L()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.S())) {
            eVar = new androidx.compose.ui.focus.e(7);
        } else {
            eVar = (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.B()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.M())) ? new androidx.compose.ui.focus.e(8) : null;
        }
        if (eVar == null) {
            return false;
        }
        int i3 = eVar.f6955a;
        if (!in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(in.swiggy.android.feature.fingerprint.e.Q(keyEvent), 2)) {
            return false;
        }
        u uVar = this.p;
        androidx.compose.ui.focus.z zVarI = ((androidx.compose.ui.focus.m) uVar.getFocusOwner()).i();
        if (zVarI == null || !zVarI.o || !uVar.w(i3)) {
            Boolean boolH = ((androidx.compose.ui.focus.m) uVar.getFocusOwner()).h(i3, uVar.getEmbeddedViewFocusRect(), new Function1<androidx.compose.ui.focus.z, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$RootModifierNode$onKeyEvent$focusWasMovedOrCancelled$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((androidx.compose.ui.focus.z) obj).h1(eVar.f6955a));
                }
            });
            if (!(boolH != null ? boolH.booleanValue() : true)) {
                if (!androidx.compose.ui.focus.h0.g(i3)) {
                    return false;
                }
                Integer numC = androidx.compose.ui.focus.g.c(i3);
                int iIntValue = numC != null ? numC.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = uVar.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, uVar.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(uVar)) {
                    return ((androidx.compose.ui.focus.m) uVar.getFocusOwner()).k(i3);
                }
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        return b1Var.C0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), this.o, new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$RootModifierNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((androidx.compose.ui.layout.s1) obj).f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.node.b2
    public final Object m() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }
}
