package in.swiggy.android.instamartcommons.imReels.fragment;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsViewModel$onCleared$1", f = "ImReelsViewModel.kt", l = {516}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImReelsViewModel$onCleared$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55151a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f55152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f55153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsViewModel$onCleared$1(k kVar, List list, in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f55152c = list;
        this.f55153d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImReelsViewModel$onCleared$1(this.b, this.f55152c, this.f55153d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImReelsViewModel$onCleared$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55151a;
        if (i2 == 0) {
            l.b(obj);
            dagger.a aVar = this.b.f55169g;
            if (aVar == null) {
                Intrinsics.l("imReelsUseCase");
                throw null;
            }
            in.swiggy.android.instamartcommons.imReels.usecase.a aVar2 = (in.swiggy.android.instamartcommons.imReels.usecase.a) aVar.get();
            in.swiggy.koordinates.core.e eVar = this.f55153d;
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            this.f55151a = 1;
            if (aVar2.b(this.f55152c, d2, d3, this) == coroutineSingletons) {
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
