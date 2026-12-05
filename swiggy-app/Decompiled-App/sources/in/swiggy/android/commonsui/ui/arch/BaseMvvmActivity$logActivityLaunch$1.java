package in.swiggy.android.commonsui.ui.arch;

import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity$logActivityLaunch$1", f = "BaseMvvmActivity.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseMvvmActivity$logActivityLaunch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f32391a;
    public final /* synthetic */ BaseMvvmActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMvvmActivity$logActivityLaunch$1(BaseMvvmActivity baseMvvmActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = baseMvvmActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BaseMvvmActivity$logActivityLaunch$1 baseMvvmActivity$logActivityLaunch$1 = new BaseMvvmActivity$logActivityLaunch$1(this.b, dVar);
        baseMvvmActivity$logActivityLaunch$1.f32391a = obj;
        return baseMvvmActivity$logActivityLaunch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseMvvmActivity$logActivityLaunch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        String str;
        BaseMvvmActivity baseMvvmActivity = this.b;
        d0 d0Var = (d0) this.f32391a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        String simpleName = d0Var.getClass().getSimpleName();
        try {
            i2 = baseMvvmActivity.getPackageManager().getActivityInfo(baseMvvmActivity.getComponentName(), 0).launchMode;
        } catch (Exception unused) {
            i2 = -1;
        }
        dagger.a aVar = baseMvvmActivity.s;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        if (i2 == 0) {
            str = Constants.SessionReplay.PAYLOAD_TYPE_STANDARD;
        } else if (i2 == 1) {
            str = "singleTop";
        } else if (i2 != 2) {
            str = i2 != 3 ? "unknown" : "singleInstance";
        } else {
            str = "singleTask";
        }
        aVar2.getClass();
        aVar2.b(new in.swiggy.android.commons.breadcrumb.model.e(simpleName, str));
        return Unit.f87273a;
    }
}
