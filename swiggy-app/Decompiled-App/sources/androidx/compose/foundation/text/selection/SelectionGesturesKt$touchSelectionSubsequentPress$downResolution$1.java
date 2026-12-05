package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", l = {195}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "Landroidx/compose/foundation/text/selection/DownResolution;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)Landroidx/compose/foundation/text/selection/DownResolution;"}, k = 3, mv = {2, 1, 0})
final class SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super DownResolution>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$LongRef f5089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1(long j2, Ref$LongRef ref$LongRef, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f5088d = j2;
        this.f5089e = ref$LongRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1(this.f5088d, this.f5089e, dVar);
        selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1.f5087c = obj;
        return selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.g0 g0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Ref$LongRef ref$LongRef = this.f5089e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.ui.input.pointer.g0 g0Var2 = (androidx.compose.ui.input.pointer.g0) this.f5087c;
            androidx.compose.animation.core.g0 g0Var3 = new androidx.compose.animation.core.g0(ref$LongRef, 8);
            this.f5087c = g0Var2;
            this.b = 1;
            Object objD = androidx.compose.foundation.gestures.w.d(g0Var2, this.f5088d, g0Var3, this);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objD;
            g0Var = g0Var2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f5087c;
            kotlin.l.b(obj);
        }
        if (((androidx.compose.ui.input.pointer.q) obj) != null && (ref$LongRef.f87428a & 9223372034707292159L) != 9205357640488583168L) {
            return DownResolution.Drag;
        }
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) CollectionsKt.U(g0Var.f7534f.s.f7545a);
        if (!androidx.compose.ui.input.pointer.y.d(qVar)) {
            return DownResolution.Cancel;
        }
        qVar.a();
        return DownResolution.Up;
    }
}
