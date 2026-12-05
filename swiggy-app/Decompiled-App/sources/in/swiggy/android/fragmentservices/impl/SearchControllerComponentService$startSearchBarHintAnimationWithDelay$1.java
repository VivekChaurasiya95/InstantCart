package in.swiggy.android.fragmentservices.impl;

import in.swiggy.android.dagger.z2;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragmentservices.impl.SearchControllerComponentService$startSearchBarHintAnimationWithDelay$1", f = "SearchControllerComponentService.kt", l = {1147}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchControllerComponentService$startSearchBarHintAnimationWithDelay$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51543a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f51544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchControllerComponentService$startSearchBarHintAnimationWithDelay$1(l lVar, ArrayList arrayList, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f51544c = arrayList;
        this.f51545d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchControllerComponentService$startSearchBarHintAnimationWithDelay$1(this.b, this.f51544c, this.f51545d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchControllerComponentService$startSearchBarHintAnimationWithDelay$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SearchQueryHintLayout searchQueryHintLayout;
        DLSLottieAnimationView dLSLottieAnimationView;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51543a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f51543a = 1;
            if (n.l(1300L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        z2 z2Var = this.b.f51575f;
        if (z2Var != null && (searchQueryHintLayout = (SearchQueryHintLayout) z2Var.f40678f) != null) {
            boolean z = false;
            if (z2Var != null && (dLSLottieAnimationView = (DLSLottieAnimationView) z2Var.f40683k) != null && dLSLottieAnimationView.getVisibility() == 8) {
                z = true;
            }
            searchQueryHintLayout.n(this.f51545d, this.f51544c, !z);
        }
        return Unit.f87273a;
    }
}
