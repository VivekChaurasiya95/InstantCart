package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingEvents$1", f = "MouseWheelScrollingLogic.kt", l = {109, 112}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class MouseWheelScrollingLogic$startReceivingEvents$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3182a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0 f3183c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MouseWheelScrollingLogic$startReceivingEvents$1(r0 r0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3183c = r0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MouseWheelScrollingLogic$startReceivingEvents$1 mouseWheelScrollingLogic$startReceivingEvents$1 = new MouseWheelScrollingLogic$startReceivingEvents$1(this.f3183c, dVar);
        mouseWheelScrollingLogic$startReceivingEvents$1.b = obj;
        return mouseWheelScrollingLogic$startReceivingEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MouseWheelScrollingLogic$startReceivingEvents$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0013, B:18:0x0031, B:20:0x003b, B:24:0x004b, B:15:0x0026), top: B:32:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (androidx.compose.foundation.gestures.r0.d(r5, r6, r7, r8, r9, r10) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0069 -> B:9:0x0017). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var;
        kotlinx.coroutines.d0 d0Var2;
        MouseWheelScrollingLogic$startReceivingEvents$1 mouseWheelScrollingLogic$startReceivingEvents$1;
        Object objL;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3182a;
        r0 r0Var = this.f3183c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                d0Var = (kotlinx.coroutines.d0) this.b;
                if (kotlinx.coroutines.n.t(d0Var.getCoroutineContext())) {
                    r0Var.f3420h = null;
                    return Unit.f87273a;
                }
                kotlinx.coroutines.channels.b bVar = r0Var.f3419g;
                this.b = d0Var;
                this.f3182a = 1;
                objL = bVar.l(this);
                if (objL == coroutineSingletons) {
                    d0Var2 = d0Var;
                    obj = objL;
                    q0 q0Var = (q0) obj;
                    float fV0 = r0Var.f3428c.v0(6.0f);
                    float fV1 = r0Var.f3428c.v0(1.0f);
                    j1 j1Var = r0Var.f3427a;
                    this.b = d0Var2;
                    this.f3182a = 2;
                    mouseWheelScrollingLogic$startReceivingEvents$1 = this;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                d0Var2 = (kotlinx.coroutines.d0) this.b;
                kotlin.l.b(obj);
                q0 q0Var2 = (q0) obj;
                float fV2 = r0Var.f3428c.v0(6.0f);
                float fV3 = r0Var.f3428c.v0(1.0f);
                j1 j1Var2 = r0Var.f3427a;
                this.b = d0Var2;
                this.f3182a = 2;
                mouseWheelScrollingLogic$startReceivingEvents$1 = this;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d0Var2 = (kotlinx.coroutines.d0) this.b;
                kotlin.l.b(obj);
                mouseWheelScrollingLogic$startReceivingEvents$1 = this;
            }
            d0Var = d0Var2;
            this = mouseWheelScrollingLogic$startReceivingEvents$1;
            if (kotlinx.coroutines.n.t(d0Var.getCoroutineContext())) {
                r0Var.f3420h = null;
                return Unit.f87273a;
            }
            kotlinx.coroutines.channels.b bVar2 = r0Var.f3419g;
            this.b = d0Var;
            this.f3182a = 1;
            objL = bVar2.l(this);
            if (objL == coroutineSingletons) {
                d0Var2 = d0Var;
                obj = objL;
                q0 q0Var3 = (q0) obj;
                float fV4 = r0Var.f3428c.v0(6.0f);
                float fV5 = r0Var.f3428c.v0(1.0f);
                j1 j1Var3 = r0Var.f3427a;
                this.b = d0Var2;
                this.f3182a = 2;
                mouseWheelScrollingLogic$startReceivingEvents$1 = this;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            r0Var.f3420h = null;
            throw th;
        }
    }
}
