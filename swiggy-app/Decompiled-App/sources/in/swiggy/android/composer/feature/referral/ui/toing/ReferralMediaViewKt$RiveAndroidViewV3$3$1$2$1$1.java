package in.swiggy.android.composer.feature.referral.ui.toing;

import app.rive.ViewModelInstance;
import in.swiggy.android.referral.k0;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.toing.ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1", f = "ReferralMediaView.kt", l = {477}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38618a;
    public final /* synthetic */ ViewModelInstance b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f38620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ReferralMediaCta f38621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f38622f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1(ViewModelInstance viewModelInstance, String str, k0 k0Var, ReferralMediaCta referralMediaCta, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = viewModelInstance;
        this.f38619c = str;
        this.f38620d = k0Var;
        this.f38621e = referralMediaCta;
        this.f38622f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1(this.b, this.f38619c, this.f38620d, this.f38621e, this.f38622f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f38618a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ViewModelInstance viewModelInstance = this.b;
            String str = this.f38619c;
            kotlinx.coroutines.flow.g<Unit> triggerFlow = viewModelInstance.getTriggerFlow(str);
            j jVar = new j(str, this.f38620d, this.f38621e, this.f38622f);
            this.f38618a = 1;
            if (triggerFlow.collect(jVar, this) == coroutineSingletons) {
                return coroutineSingletons;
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
