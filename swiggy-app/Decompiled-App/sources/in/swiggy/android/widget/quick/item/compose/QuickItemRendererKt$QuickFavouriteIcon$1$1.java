package in.swiggy.android.widget.quick.item.compose;

import androidx.compose.runtime.h1;
import com.airbnb.lottie.compose.f;
import com.airbnb.lottie.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.quick.item.compose.QuickItemRendererKt$QuickFavouriteIcon$1$1", f = "QuickItemRenderer.kt", l = {391}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickItemRendererKt$QuickFavouriteIcon$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76477a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f76478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f76480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f76481f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickItemRendererKt$QuickFavouriteIcon$1$1(j jVar, f fVar, boolean z, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f76478c = fVar;
        this.f76479d = z;
        this.f76480e = h1Var;
        this.f76481f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickItemRendererKt$QuickFavouriteIcon$1$1(this.b, this.f76478c, this.f76479d, this.f76480e, this.f76481f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickItemRendererKt$QuickFavouriteIcon$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76477a;
        h1 h1Var = this.f76480e;
        if (i2 == 0) {
            l.b(obj);
            j jVar = this.b;
            if (jVar == null || ((Boolean) h1Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f76477a = 1;
            if (com.airbnb.lottie.compose.c.h(this.f76478c, jVar, 1.0f, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        h1Var.setValue(Boolean.TRUE);
        this.f76481f.setValue(Boolean.valueOf(this.f76479d));
        return Unit.f87273a;
    }
}
