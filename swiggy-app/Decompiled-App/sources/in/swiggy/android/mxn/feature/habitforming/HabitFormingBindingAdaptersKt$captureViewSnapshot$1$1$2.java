package in.swiggy.android.mxn.feature.habitforming;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.habitforming.HabitFormingBindingAdaptersKt$captureViewSnapshot$1$1$2", f = "HabitFormingBindingAdapters.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HabitFormingBindingAdaptersKt$captureViewSnapshot$1$1$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f58877a;
    public final /* synthetic */ Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f58878c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HabitFormingBindingAdaptersKt$captureViewSnapshot$1$1$2(b bVar, Bitmap bitmap, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58877a = bVar;
        this.b = bitmap;
        this.f58878c = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HabitFormingBindingAdaptersKt$captureViewSnapshot$1$1$2(this.f58877a, this.b, this.f58878c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HabitFormingBindingAdaptersKt$captureViewSnapshot$1$1$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        b bVar = this.f58877a;
        j jVar = bVar.J;
        c cVar = new c(this.b, bVar, new Float(this.f58878c), bVar.J.a().b);
        jVar.getClass();
        q0 q0Var = jVar.f58898c;
        e eVar = new e(cVar);
        q0Var.getClass();
        q0Var.l(null, eVar);
        return Unit.f87273a;
    }
}
