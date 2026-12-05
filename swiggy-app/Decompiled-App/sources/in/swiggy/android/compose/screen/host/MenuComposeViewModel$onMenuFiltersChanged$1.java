package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$onMenuFiltersChanged$1", f = "MenuComposeViewModel.kt", l = {1003}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$onMenuFiltersChanged$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34376a;
    public final /* synthetic */ pb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$onMenuFiltersChanged$1(pb pbVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$onMenuFiltersChanged$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$onMenuFiltersChanged$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34376a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f34376a = 1;
            if (kotlinx.coroutines.n.l(80L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        pb pbVar = this.b;
        int i3 = 0;
        pbVar.M2 = 0;
        ((androidx.compose.runtime.w2) pbVar.e2).setValue(0);
        ((androidx.compose.runtime.w2) pbVar.c2).setValue(null);
        pbVar.o4();
        in.swiggy.android.widget.list.paging.c0 c0Var = pbVar.y1;
        kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) c0Var.A.f87960a.getValue();
        Iterator it = bVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.k) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            c0Var.n();
        } else {
            in.swiggy.android.widget.list.paging.c0.k(pbVar.y1, bVar, CollectionsKt.w0(bVar, i3), kotlin.collections.z.c((in.swiggy.android.widget.compose.kit.h0) bVar.get(i3)), null, false, false, 64);
        }
        return Unit.f87273a;
    }
}
