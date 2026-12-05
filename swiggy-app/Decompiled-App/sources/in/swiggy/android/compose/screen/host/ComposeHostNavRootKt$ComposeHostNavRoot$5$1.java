package in.swiggy.android.compose.screen.host;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.ComposeHostNavRootKt$ComposeHostNavRoot$5$1", f = "ComposeHostNavRoot.kt", l = {159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposeHostNavRootKt$ComposeHostNavRoot$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33893a;
    public final /* synthetic */ a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.runtime.f f33894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f33895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f33896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeHostNavRootKt$ComposeHostNavRoot$5$1(a2 a2Var, androidx.navigation3.runtime.f fVar, Set set, h3 h3Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = a2Var;
        this.f33894c = fVar;
        this.f33895d = set;
        this.f33896e = h3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposeHostNavRootKt$ComposeHostNavRoot$5$1(this.b, this.f33894c, this.f33895d, this.f33896e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposeHostNavRootKt$ComposeHostNavRoot$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33893a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.b;
            gb gbVar = new gb(1, this.f33894c, this.f33895d, this.f33896e);
            this.f33893a = 1;
            if (d0Var.f87958a.collect(gbVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
