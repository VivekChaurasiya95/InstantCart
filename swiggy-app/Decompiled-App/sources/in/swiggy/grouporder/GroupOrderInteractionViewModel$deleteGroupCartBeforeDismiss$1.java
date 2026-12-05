package in.swiggy.grouporder;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$deleteGroupCartBeforeDismiss$1", f = "GroupOrderInteractionViewModel.kt", l = {946}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupOrderInteractionViewModel$deleteGroupCartBeforeDismiss$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84352a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f84353c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOrderInteractionViewModel$deleteGroupCartBeforeDismiss$1(k kVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f84353c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupOrderInteractionViewModel$deleteGroupCartBeforeDismiss$1(this.b, this.f84353c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupOrderInteractionViewModel$deleteGroupCartBeforeDismiss$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        k kVar = this.b;
        q0 q0Var = kVar.D;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84352a;
        in.swiggy.grouporder.states.e eVar = in.swiggy.grouporder.states.e.f84557a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.grouporder.data.usecase.a aVar = kVar.f84515d;
                String str = this.f84353c;
                String strT = ((in.swiggy.android.repositories.saveablecontexts.f) kVar.R3()).t();
                strT.getClass();
                kotlinx.coroutines.flow.g gVarB = aVar.b(new in.swiggy.grouporder.data.models.a(str, strT));
                in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(kVar, 29);
                this.f84352a = 1;
                if (gVarB.collect(dVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (Exception e2) {
            w.l("GroupOrderInteractionViewModel", e2);
        } finally {
            q0Var.getClass();
            q0Var.l(null, eVar);
        }
        return Unit.f87273a;
    }
}
