package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable;

import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.ComposableBottomBarKt$ComposeBottomBar$1$1", f = "ComposableBottomBar.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposableBottomBarKt$ComposeBottomBar$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a f82426a;
    public final /* synthetic */ Set b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableBottomBarKt$ComposeBottomBar$1$1(in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar, Set set, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f82426a = aVar;
        this.b = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposableBottomBarKt$ComposeBottomBar$1$1(this.f82426a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposableBottomBarKt$ComposeBottomBar$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar = this.f82426a;
        int i2 = 0;
        for (Object obj2 : aVar.f82441a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            f fVar = (f) obj2;
            String str = fVar.f82402a;
            if (str != null) {
                Set set = this.b;
                if (!set.contains(str)) {
                    set.add(str);
                    aVar.f82443d.invoke(new Integer(i2), fVar);
                }
            }
            i2 = i3;
        }
        return Unit.f87273a;
    }
}
