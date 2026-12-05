package in.swiggy.android.dish.toppicks;

import androidx.databinding.ObservableInt;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dish.toppicks.MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1", f = "MenuHorizontalCarousalViewModel.kt", l = {157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43834a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f43835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f43836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1(d dVar, a aVar, int i2) {
        super(2, dVar);
        this.f43835c = aVar;
        this.f43836d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1 menuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1 = new MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1(dVar, this.f43835c, this.f43836d);
        menuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1.b = obj;
        return menuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ObservableInt observableInt = this.f43835c.f43844k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43834a;
        if (i2 == 0) {
            l.b(obj);
            observableInt.f(this.f43836d);
            this.b = null;
            this.f43834a = 1;
            if (n.l(200L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        observableInt.f(-1);
        return Unit.f87273a;
    }
}
