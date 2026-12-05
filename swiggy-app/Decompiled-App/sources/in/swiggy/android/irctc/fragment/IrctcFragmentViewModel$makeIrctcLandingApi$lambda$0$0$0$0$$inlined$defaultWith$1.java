package in.swiggy.android.irctc.fragment;

import in.swiggy.android.tejas.feature.listing.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1", f = "IrctcFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55285a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f55286c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1(kotlin.coroutines.d dVar, d dVar2, l lVar) {
        super(2, dVar);
        this.b = dVar2;
        this.f55286c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1 irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1 = new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1(dVar, this.b, this.f55286c);
        irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1.f55285a = obj;
        return irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        dagger.a aVar = this.b.H2;
        if (aVar != null) {
            return ((in.swiggy.android.feature.listing.mutator.c) aVar.get()).a(this.f55286c);
        }
        Intrinsics.l("responseMutator");
        throw null;
    }
}
