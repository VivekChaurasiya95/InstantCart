package in.swiggy.grouporder;

import in.swiggy.android.commons.utils.w;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderingSessionHandler$endGroupOrderSession$1", f = "GroupOrderingSessionHandler.kt", l = {143}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupOrderingSessionHandler$endGroupOrderSession$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84370a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f84371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f84372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOrderingSessionHandler$endGroupOrderSession$1(m mVar, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
        this.f84371c = str;
        this.f84372d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupOrderingSessionHandler$endGroupOrderSession$1(this.b, this.f84371c, this.f84372d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupOrderingSessionHandler$endGroupOrderSession$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m mVar = this.b;
        q0 q0Var = mVar.r;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84370a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.grouporder.data.repository.a aVar = (in.swiggy.grouporder.data.repository.a) mVar.f84532h.get();
                String str = this.f84371c;
                String str2 = this.f84372d;
                str2.getClass();
                n nVarA = aVar.a(str, str2);
                l lVar = l.f84525a;
                this.f84370a = 1;
                if (nVarA.collect(lVar, this) == coroutineSingletons) {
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
            w.l("m", e2);
        } finally {
            q0Var.k(InteractionType.DELETE);
        }
        return Unit.f87273a;
    }
}
