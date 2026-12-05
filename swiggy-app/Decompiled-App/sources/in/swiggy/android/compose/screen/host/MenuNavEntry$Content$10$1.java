package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuNavEntry$Content$10$1", f = "MenuNavEntry.kt", l = {322}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuNavEntry$Content$10$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34470a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fe f34471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f34472d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuNavEntry$Content$10$1(pb pbVar, fe feVar, xd xdVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pbVar;
        this.f34471c = feVar;
        this.f34472d = xdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuNavEntry$Content$10$1(this.b, this.f34471c, this.f34472d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuNavEntry$Content$10$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34470a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            pb pbVar = this.b;
            kotlinx.coroutines.flow.d0 d0Var = pbVar.B2;
            gb gbVar = new gb(4, this.f34471c, this.f34472d, pbVar);
            this.f34470a = 1;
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
        androidx.work.impl.model.p.e();
        return null;
    }
}
