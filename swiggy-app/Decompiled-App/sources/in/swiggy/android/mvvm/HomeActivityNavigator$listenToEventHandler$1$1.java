package in.swiggy.android.mvvm;

import android.content.SharedPreferences;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.utils.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.HomeActivityNavigator$listenToEventHandler$1$1", f = "HomeActivityNavigator.kt", l = {116}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityNavigator$listenToEventHandler$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57499a;
    public final /* synthetic */ androidx.compose.foundation.text.input.internal.n b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityNavigator$listenToEventHandler$1$1(androidx.compose.foundation.text.input.internal.n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityNavigator$listenToEventHandler$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityNavigator$listenToEventHandler$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57499a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            t tVar = (t) ((dagger.a) this.b.b).get();
            this.f57499a = 1;
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
            in.swiggy.android.utils.c cVar = new in.swiggy.android.utils.c();
            SharedPreferences sharedPreferencesS = oVar.s();
            dagger.a aVar = oVar.c0;
            if (aVar == null) {
                Intrinsics.l("launcherIconsUtility");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            Object objA = cVar.a(sharedPreferencesS, (s) obj2, this);
            if (objA != coroutineSingletons) {
                objA = Unit.f87273a;
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
