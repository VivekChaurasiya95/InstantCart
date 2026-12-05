package in.swiggy.android.activities;

import android.view.View;
import android.view.ViewStub;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonapp.databinding.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$showFullScreenAnimation$1", f = "HomeActivity.kt", l = {1381}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivity$showFullScreenAnimation$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29790a;
    public final /* synthetic */ HomeActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mndutils.model.e f29791c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$showFullScreenAnimation$1(HomeActivity homeActivity, in.swiggy.android.mndutils.model.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = homeActivity;
        this.f29791c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivity$showFullScreenAnimation$1(this.b, this.f29791c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$showFullScreenAnimation$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        ViewStub viewStub;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29790a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f29790a = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        HomeActivity homeActivity = this.b;
        androidx.compose.runtime.internal.b bVar = homeActivity.w1().w;
        bVar.getClass();
        in.swiggy.android.discovery.viewmodels.w wVar = (in.swiggy.android.discovery.viewmodels.w) homeActivity.v1().B4.getF87262a();
        if (((View) bVar.f6553c) == null && (viewStub = (ViewStub) bVar.f6552a) != null) {
            viewStub.inflate();
            androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
            if (zVar instanceof t2) {
                ((t2) zVar).Z(wVar);
            }
        }
        ObservableField observableField = wVar.f43316d;
        observableField.f(null);
        wVar.f43317e.f(null);
        ObservableBoolean observableBoolean = wVar.f43319g;
        observableBoolean.f(false);
        ObservableBoolean observableBoolean2 = wVar.f43320h;
        observableBoolean2.f(false);
        in.swiggy.android.mndutils.model.e eVar = this.f29791c;
        if (eVar != null && (str = eVar.f57196c) != null) {
            observableField.f(str);
            observableBoolean.f(true);
            observableBoolean2.f(false);
        }
        return Unit.f87273a;
    }
}
