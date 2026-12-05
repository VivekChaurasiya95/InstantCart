package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$7$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {180}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingNavEntry$Content$7$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53575a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2 f53576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f53577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f53578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f53579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.navigation.e f53580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingNavEntry$Content$7$1(in.swiggy.android.widget.compose.kit.b2 b2Var, g2 g2Var, View view, AppCompatActivity appCompatActivity, e1 e1Var, in.swiggy.android.compose.navigation.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b2Var;
        this.f53576c = g2Var;
        this.f53577d = view;
        this.f53578e = appCompatActivity;
        this.f53579f = e1Var;
        this.f53580g = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingNavEntry$Content$7$1(this.b, this.f53576c, this.f53577d, this.f53578e, this.f53579f, this.f53580g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingNavEntry$Content$7$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53575a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.b;
            com.swiggy.android.dw.state.c cVar = new com.swiggy.android.dw.state.c(this.f53576c, this.f53577d, this.f53578e, this.f53579f, this.f53580g, 4);
            this.f53575a = 1;
            if (d0Var.f87958a.collect(cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
