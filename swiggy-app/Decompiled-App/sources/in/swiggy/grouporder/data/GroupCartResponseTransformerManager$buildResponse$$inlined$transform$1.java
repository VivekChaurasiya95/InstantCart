package in.swiggy.grouporder.data;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.grouporder.data.GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1", f = "GroupCartResponseTransformerManager.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
public final class GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84388a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f84389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1(g gVar, d dVar) {
        super(2, dVar);
        this.f84389c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1 groupCartResponseTransformerManager$buildResponse$$inlined$transform$1 = new GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1(this.f84389c, dVar);
        groupCartResponseTransformerManager$buildResponse$$inlined$transform$1.b = obj;
        return groupCartResponseTransformerManager$buildResponse$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84388a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.imCart.crouton.compose.g gVar = new in.swiggy.android.imCart.crouton.compose.g((h) this.b, 22);
            this.b = null;
            this.f84388a = 1;
            if (this.f84389c.collect(gVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
