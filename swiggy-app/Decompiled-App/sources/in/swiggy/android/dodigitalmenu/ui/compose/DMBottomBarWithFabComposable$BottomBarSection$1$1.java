package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.compose.DMBottomBarWithFabComposable$BottomBarSection$1$1", f = "DMBottomBarWithFabComposable.kt", l = {209}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DMBottomBarWithFabComposable$BottomBarSection$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46118a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f46119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f46120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f46121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f46122f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DMBottomBarWithFabComposable$BottomBarSection$1$1(boolean z, m mVar, Function0 function0, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f46119c = mVar;
        this.f46120d = function0;
        this.f46121e = h1Var;
        this.f46122f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DMBottomBarWithFabComposable$BottomBarSection$1$1(this.b, this.f46119c, this.f46120d, this.f46121e, this.f46122f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DMBottomBarWithFabComposable$BottomBarSection$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46118a;
        h1 h1Var = this.f46121e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b && this.f46119c.f46186c) {
                g gVar = g.f46166a;
                if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    this.f46118a = 1;
                    if (n.l(500L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        g gVar2 = g.f46166a;
        Boolean bool = Boolean.TRUE;
        h1Var.setValue(bool);
        this.f46122f.setValue(bool);
        this.f46120d.invoke();
        return Unit.f87273a;
    }
}
