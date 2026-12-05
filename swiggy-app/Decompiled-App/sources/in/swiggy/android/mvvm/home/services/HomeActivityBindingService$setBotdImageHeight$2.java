package in.swiggy.android.mvvm.home.services;

import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityBindingService$setBotdImageHeight$2", f = "HomeActivityBindingService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityBindingService$setBotdImageHeight$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f57608a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f57609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EdgeFadedRevealLayout f57610d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityBindingService$setBotdImageHeight$2(AppCompatImageView appCompatImageView, EdgeFadedRevealLayout edgeFadedRevealLayout, j jVar, kotlin.coroutines.d dVar, boolean z) {
        super(2, dVar);
        this.f57608a = z;
        this.b = jVar;
        this.f57609c = appCompatImageView;
        this.f57610d = edgeFadedRevealLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityBindingService$setBotdImageHeight$2(this.f57609c, this.f57610d, this.b, dVar, this.f57608a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityBindingService$setBotdImageHeight$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeActivity homeActivity = this.b.f57658a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = this.f57608a;
        EdgeFadedRevealLayout edgeFadedRevealLayout = this.f57610d;
        AppCompatImageView appCompatImageView = this.f57609c;
        if (z) {
            int iQ = com.google.android.play.core.appupdate.b.Q(250.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) homeActivity.K0().get())).f31949a);
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return null;
            }
            layoutParams.height = iQ;
            layoutParams.width = iQ;
            appCompatImageView.setLayoutParams(layoutParams);
            edgeFadedRevealLayout.setBackgroundColor(homeActivity.C1().a(in.swiggy.android.commonsui.ui.f.white));
        } else {
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return null;
            }
            layoutParams2.height = -1;
            layoutParams2.width = -1;
            appCompatImageView.setLayoutParams(layoutParams2);
            edgeFadedRevealLayout.setBackgroundColor(homeActivity.C1().a(in.swiggy.android.commonsui.ui.f.transparent));
        }
        return Unit.f87273a;
    }
}
