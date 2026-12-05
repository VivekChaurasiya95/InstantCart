package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingViewModel$onCategoryListingPaneNearEnd$1", f = "InstamartDiscoveryLandingViewModel.kt", l = {1015}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingViewModel$onCategoryListingPaneNearEnd$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53612a;
    public final /* synthetic */ g2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f53613c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingViewModel$onCategoryListingPaneNearEnd$1(g2 g2Var, a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = g2Var;
        this.f53613c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingViewModel$onCategoryListingPaneNearEnd$1(this.b, this.f53613c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingViewModel$onCategoryListingPaneNearEnd$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53612a;
        a aVar = this.f53613c;
        g2 g2Var = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.instamart.discovery.landing.compose.screen.api.a aVar2 = g2Var.f53717e;
                String str = aVar.b;
                String str2 = g2Var.f53716d.f33945h;
                List list = aVar.f53620c;
                String str3 = aVar.f53621d;
                this.f53612a = 1;
                obj = aVar2.b(str, str2, list, str3, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            com.payu.crashlogger.e eVarD = g2Var.f53725m.d(aVar, (in.swiggy.android.tejas.f) obj);
            if (eVarD instanceof h) {
                g2.d4(g2Var, ((h) eVarD).f53726a, false, 12);
            }
            g2Var.Y1 = false;
            return Unit.f87273a;
        } catch (Throwable th) {
            g2Var.Y1 = false;
            throw th;
        }
    }
}
