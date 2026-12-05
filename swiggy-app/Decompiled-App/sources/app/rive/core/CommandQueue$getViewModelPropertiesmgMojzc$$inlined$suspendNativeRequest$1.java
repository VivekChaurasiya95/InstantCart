package app.rive.core;

import app.rive.runtime.kotlin.core.ViewModel;
import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: app.rive.core.CommandQueue$getViewModelProperties-mgMojzc$$inlined$suspendNativeRequest$1, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u008a@¨\u0006\u0002"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "app/rive/core/CommandQueue$suspendNativeRequest$2", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@c(c = "app.rive.core.CommandQueue$getViewModelProperties-mgMojzc$$inlined$suspendNativeRequest$1", f = "CommandQueue.kt", l = {2402}, m = "invokeSuspend")
public final class CommandQueue$getViewModelPropertiesmgMojzc$$inlined$suspendNativeRequest$1 extends SuspendLambda implements Function2<d0, d<? super List<? extends ViewModel.Property>>, Object> {
    final /* synthetic */ long $fileHandle$inlined;
    final /* synthetic */ String $viewModelName$inlined;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CommandQueue this$0;
    final /* synthetic */ CommandQueue this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandQueue$getViewModelPropertiesmgMojzc$$inlined$suspendNativeRequest$1(CommandQueue commandQueue, d dVar, CommandQueue commandQueue2, long j2, String str) {
        super(2, dVar);
        this.this$0$inline_fun = commandQueue;
        this.this$0 = commandQueue2;
        this.$fileHandle$inlined = j2;
        this.$viewModelName$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new CommandQueue$getViewModelPropertiesmgMojzc$$inlined$suspendNativeRequest$1(this.this$0$inline_fun, dVar, this.this$0, this.$fileHandle$inlined, this.$viewModelName$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull d0 d0Var, d<? super List<? extends ViewModel.Property>> dVar) {
        return ((CommandQueue$getViewModelPropertiesmgMojzc$$inlined$suspendNativeRequest$1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            return obj;
        }
        l.b(obj);
        final CommandQueue commandQueue = this.this$0$inline_fun;
        this.L$0 = commandQueue;
        this.label = 1;
        m mVar = new m(1, a.c(this));
        mVar.t();
        final long andIncrement = commandQueue.nextRequestID.getAndIncrement();
        commandQueue.pendingContinuations.put(new Long(andIncrement), mVar);
        mVar.v(new Function1<Throwable, Unit>() { // from class: app.rive.core.CommandQueue$getViewModelProperties-mgMojzc$$inlined$suspendNativeRequest$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(Throwable th) {
                commandQueue.pendingContinuations.remove(Long.valueOf(andIncrement));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return Unit.f87273a;
            }
        });
        this.this$0.bridge.cppGetViewModelProperties(this.this$0.cppPointer.getPointer(), andIncrement, this.$fileHandle$inlined, this.$viewModelName$inlined);
        Object objS = mVar.s();
        return objS == coroutineSingletons ? coroutineSingletons : objS;
    }
}
