package androidx.compose.material;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5608a;

    public g2(ModalBottomSheetValue modalBottomSheetValue, androidx.compose.ui.unit.d dVar, Function1 function1, androidx.compose.animation.core.i iVar) {
        this.f5608a = new q(modalBottomSheetValue, new e2(dVar, 0), new androidx.activity.e(dVar, 17), iVar, function1);
    }

    public static Object a(g2 g2Var, ModalBottomSheetValue modalBottomSheetValue, SuspendLambda suspendLambda) {
        Object objL = l.l(g2Var.f5608a, modalBottomSheetValue, g2Var.f5608a.f5865k.i(), suspendLambda);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    public final Object b(SuspendLambda suspendLambda) {
        Object objA = a(this, ModalBottomSheetValue.Hidden, suspendLambda);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }
}
