package in.swiggy.android.discovery.category;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.category.FtueCategoryTabViewModel$handleFTUEForHPRevamp$1", f = "FtueCategoryTabViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FtueCategoryTabViewModel$handleFTUEForHPRevamp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f41660a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtueCategoryTabViewModel$handleFTUEForHPRevamp$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f41660a = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FtueCategoryTabViewModel$handleFTUEForHPRevamp$1(this.f41660a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FtueCategoryTabViewModel$handleFTUEForHPRevamp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        SharedPreferences sharedPreferences = this.f41660a.f41666h;
        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
        sharedPreferences.getClass();
        com.facebook.appevents.internal.e.P(sharedPreferences, "ftue_v2_seen_count", new Integer(sharedPreferences.getInt("ftue_v2_seen_count", 0) + 1));
        return Unit.f87273a;
    }
}
