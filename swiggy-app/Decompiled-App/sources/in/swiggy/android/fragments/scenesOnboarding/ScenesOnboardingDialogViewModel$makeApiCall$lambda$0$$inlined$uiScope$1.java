package in.swiggy.android.fragments.scenesOnboarding;

import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.address.requestAddress.ui.g;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1", f = "ScenesOnboardingDialogViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ScenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51515a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f51516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ApiSource f51517d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, d dVar2, f fVar, ApiSource apiSource) {
        super(2, dVar);
        this.b = dVar2;
        this.f51516c = fVar;
        this.f51517d = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 scenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 = new ScenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f51516c, this.f51517d);
        scenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1.f51515a = obj;
        return scenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScenesOnboardingDialogViewModel$makeApiCall$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        d dVar = this.b;
        dVar.z = false;
        dVar.u.f(false);
        f fVar = this.f51516c;
        if (fVar instanceof h) {
            dVar.V3((h) fVar, p0.i(new Pair("screen_name", "scenes_onboarding")), new g(dVar, fVar, this.f51517d));
            str = "success";
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            dVar.p.setValue(Boolean.TRUE);
            str = LoggingConstants.FAILURE;
        }
        dVar.R3(str, dVar.f51526e);
        return Unit.f87273a;
    }
}
