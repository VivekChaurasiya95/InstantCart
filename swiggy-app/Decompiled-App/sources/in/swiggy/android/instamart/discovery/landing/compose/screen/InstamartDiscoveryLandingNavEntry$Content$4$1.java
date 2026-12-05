package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$4$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingNavEntry$Content$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f53551a;
    public final /* synthetic */ z b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingNavEntry$Content$4$1(x1 x1Var, z zVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53551a = x1Var;
        this.b = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingNavEntry$Content$4$1(this.f53551a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingNavEntry$Content$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z zVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if ((this.f53551a instanceof w1) && (zVar = this.b) != null) {
            AppCompatActivity appCompatActivity = zVar.f53923a;
            FrameLayout frameLayout = zVar.f53924c;
            if (frameLayout != null) {
                if (!kotlin.text.x.q(appCompatActivity.getIntent().getStringExtra("is_botd_flow"), "true", true) || frameLayout.getVisibility() == 8) {
                    View view = zVar.f53926e;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                } else if (!zVar.f53929h) {
                    zVar.f53929h = true;
                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new CollectionBotdController$onListingReady$1(frameLayout, zVar, null), 3);
                }
            }
        }
        return Unit.f87273a;
    }
}
