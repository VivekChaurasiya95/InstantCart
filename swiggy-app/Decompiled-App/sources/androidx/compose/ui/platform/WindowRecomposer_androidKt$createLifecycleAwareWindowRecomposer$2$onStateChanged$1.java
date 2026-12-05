package androidx.compose.ui.platform;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", l = {379}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7969a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.d2 f7970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f7971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f7972e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref$ObjectRef ref$ObjectRef, androidx.compose.runtime.d2 d2Var, LifecycleOwner lifecycleOwner, a3 a3Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = ref$ObjectRef;
        this.f7970c = d2Var;
        this.f7971d = lifecycleOwner;
        this.f7972e = a3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.b, this.f7970c, this.f7971d, this.f7972e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f7969a;
        a3 a3Var = this.f7972e;
        LifecycleOwner lifecycleOwner = this.f7971d;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                a2 a2Var = (a2) this.b.f87429a;
                androidx.compose.runtime.d2 d2Var = this.f7970c;
                if (a2Var != null) {
                    a2Var.b = kotlinx.coroutines.n.a(d2Var.x);
                }
                this.f7969a = 1;
                if (d2Var.R(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            lifecycleOwner.getLifecycle().removeObserver(a3Var);
            return Unit.f87273a;
        } catch (Throwable th) {
            lifecycleOwner.getLifecycle().removeObserver(a3Var);
            throw th;
        }
    }
}
