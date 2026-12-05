package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.compose.ui.focus.q;
import androidx.compose.ui.focus.t;
import androidx.compose.ui.focus.z;
import androidx.compose.ui.node.o1;
import androidx.compose.ui.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends p implements q, ViewTreeObserver.OnGlobalFocusChangeListener {
    public View o;
    public ViewTreeObserver p;
    public final Function1 q = new Function1<androidx.compose.ui.focus.a, Unit>() { // from class: androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$onEnter$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            androidx.compose.ui.focus.a aVar = (androidx.compose.ui.focus.a) obj;
            k kVar = this.b;
            View viewI = in.swiggy.android.widget.list.label.di.a.i(kVar);
            if (!viewI.isFocused() && !viewI.hasFocus()) {
                androidx.compose.ui.focus.j focusOwner = androidx.compose.ui.node.k.k(kVar).getFocusOwner();
                View viewK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(kVar);
                Integer numC = androidx.compose.ui.focus.g.c(aVar.f6950a);
                int[] iArr = new int[2];
                viewK.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewI.getLocationOnScreen(iArr2);
                z zVarA = t.a(((androidx.compose.ui.focus.m) focusOwner).f6964c);
                Rect rect = null;
                androidx.compose.ui.geometry.c cVarB = zVarA != null ? t.b(zVarA) : null;
                if (cVarB != null) {
                    int i2 = (int) cVarB.f6993a;
                    int i3 = iArr[0];
                    int i4 = iArr2[0];
                    int i5 = (int) cVarB.b;
                    int i6 = iArr[1];
                    int i7 = iArr2[1];
                    rect = new Rect((i2 + i3) - i4, (i5 + i6) - i7, (((int) cVarB.f6994c) + i3) - i4, (((int) cVarB.f6995d) + i6) - i7);
                }
                if (!androidx.compose.ui.focus.g.b(viewI, numC, rect)) {
                    aVar.b = true;
                }
            }
            return Unit.f87273a;
        }
    };
    public final Function1 r = new Function1<androidx.compose.ui.focus.a, Unit>() { // from class: androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$onExit$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            in.swiggy.android.widget.list.label.di.a.i(this.b);
            return Unit.f87273a;
        }
    };

    @Override // androidx.compose.ui.p
    public final void S0() {
        ViewTreeObserver viewTreeObserver = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(this).getViewTreeObserver();
        this.p = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.p = null;
        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.o = null;
    }

    public final z a1() {
        boolean z;
        if (!this.f7911a.n) {
            androidx.compose.ui.internal.a.c("visitLocalDescendants called on an unattached node");
        }
        p pVar = this.f7911a;
        if ((pVar.f7913d & 1024) != 0) {
            boolean z2 = false;
            for (p pVar2 = pVar.f7915f; pVar2 != null; pVar2 = pVar2.f7915f) {
                if ((pVar2.f7912c & 1024) != 0) {
                    p pVarC = pVar2;
                    androidx.compose.runtime.collection.c cVar = null;
                    while (pVarC != null) {
                        if (pVarC instanceof z) {
                            z zVar = (z) pVarC;
                            if (z2) {
                                return zVar;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                            int i2 = 0;
                            for (p pVar3 = ((androidx.compose.ui.node.j) pVarC).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                if ((pVar3.f7912c & 1024) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        pVarC = pVar3;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new androidx.compose.runtime.collection.c(new p[16]);
                                        }
                                        if (pVarC != null) {
                                            cVar.b(pVarC);
                                            pVarC = null;
                                        }
                                        cVar.b(pVar3);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        pVarC = androidx.compose.ui.node.k.c(cVar);
                    }
                }
            }
        }
        defpackage.e.f("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // androidx.compose.ui.focus.q
    public final void e0(androidx.compose.ui.focus.o oVar) {
        oVar.a(false);
        oVar.b(this.q);
        oVar.d(this.r);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (androidx.compose.ui.node.k.j(this).o == null) {
            return;
        }
        View viewI = in.swiggy.android.widget.list.label.di.a.i(this);
        androidx.compose.ui.focus.j focusOwner = androidx.compose.ui.node.k.k(this).getFocusOwner();
        o1 o1VarK = androidx.compose.ui.node.k.k(this);
        boolean z2 = true;
        if (view != null && !view.equals(o1VarK)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z = false;
                    break;
                } else {
                    if (parent == viewI.getParent()) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
            }
        } else {
            z = false;
            break;
        }
        if (view2 != null && !view2.equals(o1VarK)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z2 = false;
                    break;
                } else if (parent2 == viewI.getParent()) {
                    break;
                } else {
                    parent2 = parent2.getParent();
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (z && z2) {
            this.o = view2;
            return;
        }
        if (z2) {
            this.o = view2;
            z zVarA1 = a1();
            if (zVarA1.f1().getHasFocus()) {
                return;
            }
            androidx.compose.ui.focus.c.f(zVarA1);
            return;
        }
        if (!z) {
            this.o = null;
            return;
        }
        this.o = null;
        if (a1().f1().isFocused()) {
            ((androidx.compose.ui.focus.m) focusOwner).e(8, false, false);
        }
    }
}
