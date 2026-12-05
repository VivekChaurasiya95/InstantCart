package in.swiggy.android.feature.home;

import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2", f = "HomeActivityViewModelExtensions.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.launchApi.aggregated.d f48945a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.responses.handlers.b f48946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.responses.handlers.d f48947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.nudgeFramework.d f48948e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2(in.swiggy.android.launchApi.aggregated.d dVar, e0 e0Var, in.swiggy.android.tejas.oldapi.network.responses.handlers.b bVar, in.swiggy.android.tejas.oldapi.network.responses.handlers.d dVar2, in.swiggy.android.nudgeFramework.d dVar3, d dVar4) {
        super(2, dVar4);
        this.f48945a = dVar;
        this.b = e0Var;
        this.f48946c = bVar;
        this.f48947d = dVar2;
        this.f48948e = dVar3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2(this.f48945a, this.b, this.f48946c, this.f48947d, this.f48948e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List nudges;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.launchApi.aggregated.d dVar = this.f48945a;
        if (dVar != null) {
            if (dVar.getFoodLaunchData() != null) {
                this.f48946c.a(dVar.a());
            }
            if (dVar.getUserLaunchData() != null) {
                in.swiggy.android.tejas.commons.api.models.a aVarB = dVar.b();
                in.swiggy.android.tejas.oldapi.network.responses.handlers.d dVar2 = this.f48947d;
                dVar2.getClass();
                if (aVarB.h()) {
                    dVar2.b(aVarB);
                }
            }
            in.swiggy.android.nudgeFramework.network.models.c nudgeFrameworkData = dVar.getNudgeFrameworkData();
            if (nudgeFrameworkData != null) {
                in.swiggy.android.nudgeFramework.d dVar3 = this.f48948e;
                dVar3.getClass();
                if (j.O(dVar3.b.getValue("smart_nudges_feature_enabled_v2"), false) && (nudges = nudgeFrameworkData.getNudges()) != null) {
                    ArrayList arrayList = in.swiggy.android.mxn.feature.floatingwidget.view.a.R(nudges).f60507a;
                    dVar3.f60516e.k(dVar3.a(arrayList.isEmpty() ? in.swiggy.android.nudgeFramework.a.f60506a : new in.swiggy.android.nudgeFramework.b(arrayList)));
                }
            }
        }
        this.b.run();
        return Unit.f87273a;
    }
}
