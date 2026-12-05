package in.swiggy.android.launchApi.consumers;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.launchApi.consumers.FeedbackViewmodel$resetImRatingCroutonUIData$1", f = "FeedbackViewmodel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FeedbackViewmodel$resetImRatingCroutonUIData$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f55393a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewmodel$resetImRatingCroutonUIData$1(b bVar, d dVar) {
        super(2, dVar);
        this.f55393a = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FeedbackViewmodel$resetImRatingCroutonUIData$1(this.f55393a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackViewmodel$resetImRatingCroutonUIData$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.overlays.imRatingCrouton.ui.a aVarC = this.f55393a.c();
        LinkedHashMap linkedHashMap = aVarC.q;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.overlays.imRatingCrouton.ui.b) it.next()).b();
        }
        linkedHashMap.clear();
        aVarC.f61386d.setValue(EmptyList.f87280a);
        aVarC.f61392j.f(0);
        aVarC.f61388f.f("");
        aVarC.f61389g = "";
        aVarC.o.f(aVarC.a(0));
        return Unit.f87273a;
    }
}
