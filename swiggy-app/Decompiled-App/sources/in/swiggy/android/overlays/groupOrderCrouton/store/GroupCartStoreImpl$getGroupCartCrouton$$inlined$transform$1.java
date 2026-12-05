package in.swiggy.android.overlays.groupOrderCrouton.store;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.groupOrderCrouton.store.GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1", f = "GroupCartStoreImpl.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
public final class GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61349a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f61350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f61351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1(g gVar, kotlin.coroutines.d dVar, b bVar) {
        super(2, dVar);
        this.f61350c = gVar;
        this.f61351d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1 groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1 = new GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1(this.f61350c, dVar, this.f61351d);
        groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1.b = obj;
        return groupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61349a;
        if (i2 == 0) {
            l.b(obj);
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(20, (h) this.b, this.f61351d);
            this.b = null;
            this.f61349a = 1;
            if (this.f61350c.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
