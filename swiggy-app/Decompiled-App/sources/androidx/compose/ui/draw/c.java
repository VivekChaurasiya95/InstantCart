package androidx.compose.ui.draw;

import androidx.appcompat.app.w;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.node.j1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.compose.ui.p implements j1, b, androidx.compose.ui.node.o {
    public final d o;
    public boolean p;
    public Function1 q;

    public c(d dVar, Function1 function1) {
        this.o = dVar;
        this.q = function1;
        dVar.f6924a = this;
    }

    @Override // androidx.compose.ui.node.i
    public final void H() {
        a1();
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        a1();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        a1();
    }

    public final void a1() {
        this.p = false;
        this.o.b = null;
        androidx.compose.ui.node.k.f(this);
    }

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        boolean z = this.p;
        final d dVar = this.o;
        if (!z) {
            dVar.b = null;
            c0.g(this, new Function0<Unit>() { // from class: androidx.compose.ui.draw.CacheDrawModifierNodeImpl$getOrBuildCachedDrawBlock$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.b.q.invoke(dVar);
                    return Unit.f87273a;
                }
            });
            if (dVar.b == null) {
                throw androidx.camera.camera2.internal.l.A("DrawResult not defined, did you forget to call onDraw?");
            }
            this.p = true;
        }
        w wVar = dVar.b;
        wVar.getClass();
        ((Function1) wVar.f330a).invoke(h0Var);
    }

    @Override // androidx.compose.ui.node.i, androidx.compose.ui.node.t1
    public final void g() {
        a1();
    }

    @Override // androidx.compose.ui.draw.b
    public final androidx.compose.ui.unit.d getDensity() {
        return androidx.compose.ui.node.k.j(this).z;
    }

    @Override // androidx.compose.ui.draw.b
    public final LayoutDirection getLayoutDirection() {
        return androidx.compose.ui.node.k.j(this).A;
    }

    @Override // androidx.compose.ui.draw.b
    public final long h() {
        return com.facebook.appevents.cloudbridge.c.g0(androidx.compose.ui.node.k.g(this, 4).f7712c);
    }

    @Override // androidx.compose.ui.node.o
    public final void m0() {
        a1();
    }
}
