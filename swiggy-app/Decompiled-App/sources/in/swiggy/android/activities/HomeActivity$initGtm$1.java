package in.swiggy.android.activities;

import androidx.lifecycle.LifecycleOwnerKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$initGtm$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivity$initGtm$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.seo.a f29774a;
    public final /* synthetic */ HomeActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29775c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initGtm$1(HomeActivity homeActivity, in.swiggy.android.seo.a aVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29774a = aVar;
        this.b = homeActivity;
        this.f29775c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivity$initGtm$1(this.b, this.f29774a, this.f29775c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$initGtm$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (com.facebook.appevents.f.f16029a) {
            com.facebook.appevents.f.f16029a = false;
            in.swiggy.android.seo.a aVar = this.f29774a;
            boolean z = aVar.f64248h;
            HomeActivity homeActivity = this.b;
            if (z) {
                HomeActivity.U0(homeActivity, aVar);
            }
            if (aVar.f64249i) {
                in.swiggy.android.seo.a aVarX = com.google.android.play.core.appupdate.b.X(homeActivity, true, true);
                if (aVarX.f64248h) {
                    HomeActivity.U0(homeActivity, aVarX);
                }
            }
            Object obj2 = homeActivity.y1().get();
            obj2.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj2;
            in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity.v1();
            wVarV1.getClass();
            try {
                string = JSONObjectInstrumentation.toString(new JSONObject(wVarV1.f57861g.h()));
                string.getClass();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
                string = "";
            }
            in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(9999, "app-launch", "app-launch", string, this.f29775c);
            cVarF.getClass();
            dagger.a aVar3 = homeActivity.E;
            if (aVar3 == null) {
                Intrinsics.l("deviceDetailsCreator");
                throw null;
            }
            ((in.swiggy.android.services.devicedetails.b) aVar3.get()).a(homeActivity, LifecycleOwnerKt.getLifecycleScope(homeActivity));
            aVar2.p(cVarF);
            if (homeActivity.c2) {
                homeActivity.c2 = false;
                in.swiggy.android.analytics.gtm.c cVarT = aVar2.t("ux4-home-page", "click-shortcut-option", homeActivity.d2, 9999);
                cVarT.getClass();
                aVar2.d(cVarT);
            }
        }
        return Unit.f87273a;
    }
}
