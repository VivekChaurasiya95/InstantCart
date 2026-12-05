package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuComposeScreen$7$8$1", f = "MenuComposeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuComposeScreen$7$8$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f34271a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.q2 f34272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuComposeScreen$7$8$1(float f2, Function1 function1, androidx.compose.runtime.q2 q2Var, androidx.compose.runtime.y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34271a = f2;
        this.b = function1;
        this.f34272c = q2Var;
        this.f34273d = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuComposeScreen$7$8$1(this.f34271a, this.b, this.f34272c, this.f34273d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuComposeScreen$7$8$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        androidx.compose.runtime.q2 q2Var = this.f34272c;
        float fI = q2Var.i();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f3 = this.f34271a;
        q2Var.j(kotlin.ranges.r.c(fI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3));
        if (((d8) this.f34273d.getValue()).b) {
            f2 = f3;
        }
        this.b.invoke(new Float(f2));
        return Unit.f87273a;
    }
}
