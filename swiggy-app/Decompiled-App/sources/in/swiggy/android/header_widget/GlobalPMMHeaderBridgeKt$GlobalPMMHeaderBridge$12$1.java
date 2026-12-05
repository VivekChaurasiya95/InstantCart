package in.swiggy.android.header_widget;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$12$1", f = "GlobalPMMHeaderBridge.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$12$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.header_widget.data.c f51730a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51731c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$12$1(in.swiggy.android.header_widget.data.c cVar, Function1 function1, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51730a = cVar;
        this.b = function1;
        this.f51731c = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$12$1(this.f51730a, this.b, this.f51731c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$12$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (this.f51730a != null) {
            this.b.invoke(new Integer(i0.o(this.f51731c)));
        }
        return Unit.f87273a;
    }
}
