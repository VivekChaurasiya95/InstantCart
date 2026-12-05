package androidx.compose.foundation;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 extends androidx.compose.ui.p implements androidx.compose.ui.node.t1 {
    public androidx.compose.foundation.interaction.l o;
    public androidx.compose.foundation.interaction.i p;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a1(b1 b1Var, ContinuationImpl continuationImpl) {
        HoverableNode$emitEnter$1 hoverableNode$emitEnter$1;
        androidx.compose.foundation.interaction.i iVar;
        if (continuationImpl instanceof HoverableNode$emitEnter$1) {
            hoverableNode$emitEnter$1 = (HoverableNode$emitEnter$1) continuationImpl;
            int i2 = hoverableNode$emitEnter$1.f2937d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitEnter$1.f2937d = i2 - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(b1Var, continuationImpl);
            }
        } else {
            hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(b1Var, continuationImpl);
        }
        Object obj = hoverableNode$emitEnter$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = hoverableNode$emitEnter$1.f2937d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (b1Var.p == null) {
                androidx.compose.foundation.interaction.i iVar2 = new androidx.compose.foundation.interaction.i();
                androidx.compose.foundation.interaction.l lVar = b1Var.o;
                hoverableNode$emitEnter$1.f2935a = iVar2;
                hoverableNode$emitEnter$1.f2937d = 1;
                if (lVar.a(iVar2, hoverableNode$emitEnter$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                iVar = iVar2;
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        iVar = hoverableNode$emitEnter$1.f2935a;
        kotlin.l.b(obj);
        b1Var.p = iVar;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b1(b1 b1Var, ContinuationImpl continuationImpl) {
        HoverableNode$emitExit$1 hoverableNode$emitExit$1;
        if (continuationImpl instanceof HoverableNode$emitExit$1) {
            hoverableNode$emitExit$1 = (HoverableNode$emitExit$1) continuationImpl;
            int i2 = hoverableNode$emitExit$1.f2939c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitExit$1.f2939c = i2 - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(b1Var, continuationImpl);
            }
        } else {
            hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(b1Var, continuationImpl);
        }
        Object obj = hoverableNode$emitExit$1.f2938a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = hoverableNode$emitExit$1.f2939c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            androidx.compose.foundation.interaction.i iVar = b1Var.p;
            if (iVar != null) {
                androidx.compose.foundation.interaction.j jVar = new androidx.compose.foundation.interaction.j(iVar);
                androidx.compose.foundation.interaction.l lVar = b1Var.o;
                hoverableNode$emitExit$1.f2939c = 1;
                if (lVar.a(jVar, hoverableNode$emitExit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        b1Var.p = null;
        return Unit.f87273a;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        c1();
    }

    public final void c1() {
        androidx.compose.foundation.interaction.i iVar = this.p;
        if (iVar != null) {
            this.o.b(new androidx.compose.foundation.interaction.j(iVar));
            this.p = null;
        }
    }

    @Override // androidx.compose.ui.node.t1
    public final void k0() {
        c1();
    }

    @Override // androidx.compose.ui.node.t1
    public final void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        if (pointerEventPass == PointerEventPass.Main) {
            int i2 = jVar.f7549f;
            if (i2 == 4) {
                kotlinx.coroutines.n.w(O0(), null, null, new HoverableNode$onPointerEvent$1(this, null), 3);
            } else if (i2 == 5) {
                kotlinx.coroutines.n.w(O0(), null, null, new HoverableNode$onPointerEvent$2(this, null), 3);
            }
        }
    }
}
