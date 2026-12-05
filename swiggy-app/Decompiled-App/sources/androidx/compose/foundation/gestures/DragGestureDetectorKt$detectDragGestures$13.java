package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", l = {248, 249}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
final class DragGestureDetectorKt$detectDragGestures$13 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.compose.b f3095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.g0 f3097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text.n1 f3098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.o1 f3099h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGestures$13(androidx.activity.compose.b bVar, v vVar, androidx.compose.animation.core.g0 g0Var, androidx.compose.foundation.text.n1 n1Var, androidx.compose.foundation.o1 o1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3095d = bVar;
        this.f3096e = vVar;
        this.f3097f = g0Var;
        this.f3098g = n1Var;
        this.f3099h = o1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DragGestureDetectorKt$detectDragGestures$13 dragGestureDetectorKt$detectDragGestures$13 = new DragGestureDetectorKt$detectDragGestures$13(this.f3095d, this.f3096e, this.f3097f, this.f3098g, this.f3099h, dVar);
        dragGestureDetectorKt$detectDragGestures$13.f3094c = obj;
        return dragGestureDetectorKt$detectDragGestures$13;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectDragGestures$13) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (androidx.compose.foundation.gestures.w.k(r4, (androidx.compose.ui.input.pointer.q) r13, r12.f3095d, r12.f3096e, r12.f3097f, r12.f3098g, r12.f3099h, r12) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.g0 g0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                g0Var = (androidx.compose.ui.input.pointer.g0) this.f3094c;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        g0Var = (androidx.compose.ui.input.pointer.g0) this.f3094c;
        PointerEventPass pointerEventPass = PointerEventPass.Initial;
        this.f3094c = g0Var;
        this.b = 1;
        obj = k1.a(g0Var, false, pointerEventPass, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        androidx.compose.ui.input.pointer.g0 g0Var2 = g0Var;
        this.f3094c = null;
        this.b = 2;
    }
}
