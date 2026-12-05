package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {77, 81}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
final class LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public androidx.compose.ui.input.pointer.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f4542e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2(q1 q1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f4542e = q1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 = new LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2(this.f4542e, dVar);
        longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2.f4541d = obj;
        return longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004d -> B:17:0x0050). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.g0 g0Var;
        androidx.compose.ui.input.pointer.g0 g0Var2;
        androidx.compose.ui.input.pointer.q qVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4540c;
        q1 q1Var = this.f4542e;
        if (i2 != 0) {
            if (i2 == 1) {
                g0Var = (androidx.compose.ui.input.pointer.g0) this.f4541d;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar = this.b;
                g0Var2 = (androidx.compose.ui.input.pointer.g0) this.f4541d;
                kotlin.l.b(obj);
            }
            List list = ((androidx.compose.ui.input.pointer.j) obj).f7545a;
            int size = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    q1Var.e();
                    return Unit.f87273a;
                }
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) list.get(i3);
                if (in.swiggy.android.listingkit.e.x(qVar2.f7554a, qVar.f7554a) && qVar2.f7556d) {
                    break;
                }
                i3++;
            }
            this.f4541d = g0Var2;
            this.b = qVar;
            this.f4540c = 2;
            obj = g0Var2.a(PointerEventPass.Main, this);
        } else {
            kotlin.l.b(obj);
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f4541d;
            this.f4541d = g0Var;
            this.f4540c = 1;
            obj = androidx.compose.foundation.gestures.k1.b(g0Var, this, 2);
        }
        androidx.compose.ui.input.pointer.q qVar3 = (androidx.compose.ui.input.pointer.q) obj;
        long j2 = qVar3.f7555c;
        q1Var.c();
        g0Var2 = g0Var;
        qVar = qVar3;
        this.f4541d = g0Var2;
        this.b = qVar;
        this.f4540c = 2;
        obj = g0Var2.a(PointerEventPass.Main, this);
    }
}
