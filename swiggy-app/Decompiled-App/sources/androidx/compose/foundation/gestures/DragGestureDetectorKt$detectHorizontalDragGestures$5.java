package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", f = "DragGestureDetector.kt", l = {727, 730, 738}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
final class DragGestureDetectorKt$detectHorizontalDragGestures$5 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public Ref$FloatRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.m0 f3102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f3103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f3104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.compose.b f3105h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectHorizontalDragGestures$5(androidx.activity.m0 m0Var, Function2 function2, Function0 function0, androidx.activity.compose.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3102e = m0Var;
        this.f3103f = function2;
        this.f3104g = function0;
        this.f3105h = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DragGestureDetectorKt$detectHorizontalDragGestures$5 dragGestureDetectorKt$detectHorizontalDragGestures$5 = new DragGestureDetectorKt$detectHorizontalDragGestures$5(this.f3102e, this.f3103f, this.f3104g, this.f3105h, dVar);
        dragGestureDetectorKt$detectHorizontalDragGestures$5.f3101d = obj;
        return dragGestureDetectorKt$detectHorizontalDragGestures$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectHorizontalDragGestures$5) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r13 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.g0 g0Var;
        Ref$FloatRef ref$FloatRef;
        DragGestureDetectorKt$detectHorizontalDragGestures$5 dragGestureDetectorKt$detectHorizontalDragGestures$5;
        androidx.compose.ui.input.pointer.g0 g0Var2;
        androidx.compose.ui.input.pointer.q qVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3100c;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f3101d;
            this.f3101d = g0Var;
            this.f3100c = 1;
            obj = k1.b(g0Var, this, 2);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f3101d;
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                ref$FloatRef = this.b;
                g0Var2 = (androidx.compose.ui.input.pointer.g0) this.f3101d;
                kotlin.l.b(obj);
                dragGestureDetectorKt$detectHorizontalDragGestures$5 = this;
                qVar = (androidx.compose.ui.input.pointer.q) obj;
                if (qVar != null) {
                    Float f2 = new Float(ref$FloatRef.f87426a);
                    Function2 function2 = dragGestureDetectorKt$detectHorizontalDragGestures$5.f3103f;
                    function2.invoke(qVar, f2);
                    long j2 = qVar.f7554a;
                    androidx.compose.animation.core.e1 e1Var = new androidx.compose.animation.core.e1(1, function2);
                    dragGestureDetectorKt$detectHorizontalDragGestures$5.f3101d = null;
                    dragGestureDetectorKt$detectHorizontalDragGestures$5.b = null;
                    dragGestureDetectorKt$detectHorizontalDragGestures$5.f3100c = 3;
                    obj = w.h(g0Var2, j2, e1Var, dragGestureDetectorKt$detectHorizontalDragGestures$5);
                }
                return Unit.f87273a;
            }
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            dragGestureDetectorKt$detectHorizontalDragGestures$5 = this;
        }
        if (((Boolean) obj).booleanValue()) {
            dragGestureDetectorKt$detectHorizontalDragGestures$5.f3104g.invoke();
        }
        return Unit.f87273a;
        androidx.compose.ui.input.pointer.g0 g0Var3 = g0Var;
        androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) obj;
        ref$FloatRef = new Ref$FloatRef();
        long j3 = qVar2.f7554a;
        int i4 = qVar2.f7561i;
        androidx.compose.animation.core.g0 g0Var4 = new androidx.compose.animation.core.g0(ref$FloatRef, i3);
        this.f3101d = g0Var3;
        this.b = ref$FloatRef;
        this.f3100c = 2;
        dragGestureDetectorKt$detectHorizontalDragGestures$5 = this;
        obj = w.b(g0Var3, j3, i4, g0Var4, dragGestureDetectorKt$detectHorizontalDragGestures$5);
        if (obj != coroutineSingletons) {
            g0Var2 = g0Var3;
            qVar = (androidx.compose.ui.input.pointer.q) obj;
            if (qVar != null) {
                Float f3 = new Float(ref$FloatRef.f87426a);
                Function2 function3 = dragGestureDetectorKt$detectHorizontalDragGestures$5.f3103f;
                function3.invoke(qVar, f3);
                long j4 = qVar.f7554a;
                androidx.compose.animation.core.e1 e1Var2 = new androidx.compose.animation.core.e1(1, function3);
                dragGestureDetectorKt$detectHorizontalDragGestures$5.f3101d = null;
                dragGestureDetectorKt$detectHorizontalDragGestures$5.b = null;
                dragGestureDetectorKt$detectHorizontalDragGestures$5.f3100c = 3;
                obj = w.h(g0Var2, j4, e1Var2, dragGestureDetectorKt$detectHorizontalDragGestures$5);
            }
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}
