package app.rive;

import androidx.compose.runtime.h1;
import app.rive.core.StateMachineHandle;
import defpackage.e;
import defpackage.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
@c(c = "app.rive.RiveKt$Rive$5$1", f = "Rive.kt", l = {}, m = "invokeSuspend")
public final class RiveKt$Rive$5$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
    final /* synthetic */ h1 $isSettled$delegate;
    final /* synthetic */ long $stateMachineHandle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiveKt$Rive$5$1(long j2, h1 h1Var, d<? super RiveKt$Rive$5$1> dVar) {
        super(2, dVar);
        this.$stateMachineHandle = j2;
        this.$isSettled$delegate = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new RiveKt$Rive$5$1(this.$stateMachineHandle, this.$isSettled$delegate, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
        return ((RiveKt$Rive$5$1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        final long j2 = this.$stateMachineHandle;
        RiveLog.INSTANCE.getLogger().d("Rive/UI/SM", new Function0<String>() { // from class: app.rive.RiveKt$Rive$5$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return w.D("State machine ", StateMachineHandle.m222toStringimpl(j2), " unsettled due to parameter change");
            }
        });
        RiveKt.Rive$lambda$2(this.$isSettled$delegate, false);
        return Unit.f87273a;
    }
}
