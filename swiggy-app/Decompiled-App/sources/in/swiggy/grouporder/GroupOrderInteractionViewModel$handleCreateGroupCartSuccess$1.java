package in.swiggy.grouporder;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1", f = "GroupOrderInteractionViewModel.kt", l = {469}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84354a;
    public final /* synthetic */ in.swiggy.grouporder.data.models.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f84355c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1(k kVar, in.swiggy.grouporder.data.models.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f84355c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1(this.f84355c, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84354a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.f84355c;
            List listO3 = kVar.O3(kVar.f84523l);
            boolean zIsEmpty = listO3.isEmpty();
            in.swiggy.grouporder.data.models.b bVar = this.b;
            if (zIsEmpty) {
                k.J3(kVar, bVar);
            } else {
                kotlinx.coroutines.flow.g gVarB = kVar.f84516e.b(kVar.f84518g.h(listO3));
                GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1$1$1 groupOrderInteractionViewModel$handleCreateGroupCartSuccess$1$1$1 = new GroupOrderInteractionViewModel$handleCreateGroupCartSuccess$1$1$1(kVar, bVar, null);
                this.f84354a = 1;
                if (kotlinx.coroutines.flow.i.h(gVarB, groupOrderInteractionViewModel$handleCreateGroupCartSuccess$1$1$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
