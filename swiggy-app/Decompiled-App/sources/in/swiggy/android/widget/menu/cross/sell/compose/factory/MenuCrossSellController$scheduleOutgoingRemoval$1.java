package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.cross.sell.compose.factory.MenuCrossSellController$scheduleOutgoingRemoval$1", f = "MenuCrossSellController.kt", l = {797}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCrossSellController$scheduleOutgoingRemoval$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75061a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f75062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f75063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCrossSellController$scheduleOutgoingRemoval$1(d dVar, String str, e eVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f75062c = str;
        this.f75063d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCrossSellController$scheduleOutgoingRemoval$1(this.b, this.f75062c, this.f75063d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCrossSellController$scheduleOutgoingRemoval$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d dVar = this.b;
        q0 q0Var = dVar.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75061a;
        if (i2 == 0) {
            l.b(obj);
            this.f75061a = 1;
            if (n.l(200L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        g gVar = (g) q0Var.getValue();
        List list = ((g) q0Var.getValue()).f75085c;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((e) obj2).b != this.f75063d.b) {
                arrayList.add(obj2);
            }
        }
        g gVar2 = new g(gVar.f75084a, gVar.b, arrayList);
        q0Var.getClass();
        q0Var.l(null, gVar2);
        dVar.r.remove(this.f75062c);
        return Unit.f87273a;
    }
}
