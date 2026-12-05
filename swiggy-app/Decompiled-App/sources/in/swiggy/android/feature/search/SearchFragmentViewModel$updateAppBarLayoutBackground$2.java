package in.swiggy.android.feature.search;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$updateAppBarLayoutBackground$2", f = "SearchFragmentViewModel.kt", l = {1644}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFragmentViewModel$updateAppBarLayoutBackground$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50157a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f50158c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentViewModel$updateAppBarLayoutBackground$2(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f50158c = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchFragmentViewModel$updateAppBarLayoutBackground$2 searchFragmentViewModel$updateAppBarLayoutBackground$2 = new SearchFragmentViewModel$updateAppBarLayoutBackground$2(this.f50158c, dVar);
        searchFragmentViewModel$updateAppBarLayoutBackground$2.b = obj;
        return searchFragmentViewModel$updateAppBarLayoutBackground$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFragmentViewModel$updateAppBarLayoutBackground$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer intOrNull;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50157a;
        v vVar = this.f50158c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Object obj2 = vVar.G4().get();
            obj2.getClass();
            String value = ((IFeatureFlags) obj2).getValue("im_search_bar_animation_duration");
            int i3 = (value == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) ? Integer.parseInt("2000") : intOrNull.intValue();
            this.b = d0Var;
            this.f50157a = 1;
            if (kotlinx.coroutines.n.l(i3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (!kotlinx.coroutines.n.u(d0Var)) {
            return Unit.f87273a;
        }
        Object objE = vVar.t4().e();
        in.swiggy.android.commonsui.ui.view.e eVar = objE instanceof in.swiggy.android.commonsui.ui.view.e ? (in.swiggy.android.commonsui.ui.view.e) objE : null;
        if (eVar != null) {
            ValueAnimator valueAnimator = eVar.b;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 150);
            valueAnimatorOfInt.setDuration(500L);
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.addUpdateListener(new androidx.camera.view.l(eVar, 4));
            eVar.b = valueAnimatorOfInt;
            valueAnimatorOfInt.start();
        }
        return Unit.f87273a;
    }
}
