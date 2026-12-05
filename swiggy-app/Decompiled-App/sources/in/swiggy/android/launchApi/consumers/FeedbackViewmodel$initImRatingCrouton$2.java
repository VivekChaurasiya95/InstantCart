package in.swiggy.android.launchApi.consumers;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.launchApi.consumers.FeedbackViewmodel$initImRatingCrouton$2", f = "FeedbackViewmodel.kt", l = {352}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/consumable/a;", "croutonData", "", "<anonymous>", "(Lin/swiggy/android/tejas/feature/launch/model/consumable/a;)V"}, k = 3, mv = {2, 2, 0})
final class FeedbackViewmodel$initImRatingCrouton$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.feature.launch.model.consumable.a, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55386a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f55387c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewmodel$initImRatingCrouton$2(b bVar, d dVar) {
        super(2, dVar);
        this.f55387c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        FeedbackViewmodel$initImRatingCrouton$2 feedbackViewmodel$initImRatingCrouton$2 = new FeedbackViewmodel$initImRatingCrouton$2(this.f55387c, dVar);
        feedbackViewmodel$initImRatingCrouton$2.b = obj;
        return feedbackViewmodel$initImRatingCrouton$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackViewmodel$initImRatingCrouton$2) create((in.swiggy.android.tejas.feature.launch.model.consumable.a) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = (in.swiggy.android.tejas.feature.launch.model.consumable.a) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55386a;
        if (i2 == 0) {
            l.b(obj);
            if (aVar != null) {
                b bVar = this.f55387c;
                if (bVar.A == null && !Intrinsics.e(bVar.u, aVar.getOrderId()) && k.a.C(aVar)) {
                    bVar.A = aVar;
                    kotlinx.coroutines.android.d dVar = bVar.J;
                    FeedbackViewmodel$initImRatingCrouton$2$1$1 feedbackViewmodel$initImRatingCrouton$2$1$1 = new FeedbackViewmodel$initImRatingCrouton$2$1$1(aVar, bVar, null);
                    this.b = null;
                    this.f55386a = 1;
                    if (n.D(dVar, feedbackViewmodel$initImRatingCrouton$2$1$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (bVar.A == null && !Intrinsics.e(bVar.u, aVar.getOrderId()) && !k.a.C(aVar)) {
                    bVar.f(aVar.getOrderId(), aVar.getTitle(), "overlay_api");
                }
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
