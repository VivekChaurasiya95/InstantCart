package in.swiggy.android.mvvm.viewmodels.settings;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.user.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.internal.r;
import kotlinx.coroutines.flow.t;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$init$$inlined$launch$1", f = "SettingsActivityViewModel.kt", l = {168}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SettingsActivityViewModel$init$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58203a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f58204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f58205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivityViewModel$init$$inlined$launch$1(kotlin.coroutines.d dVar, d dVar2, k kVar) {
        super(2, dVar);
        this.f58204c = dVar2;
        this.f58205d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SettingsActivityViewModel$init$$inlined$launch$1 settingsActivityViewModel$init$$inlined$launch$1 = new SettingsActivityViewModel$init$$inlined$launch$1(dVar, this.f58204c, this.f58205d);
        settingsActivityViewModel$init$$inlined$launch$1.b = obj;
        return settingsActivityViewModel$init$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsActivityViewModel$init$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58203a;
        d dVar = this.f58204c;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.tejas.feature.user.l lVar = dVar.H;
                if (lVar == null) {
                    Intrinsics.l("refreshProfileUseCase");
                    throw null;
                }
                g gVarB = lVar.b(this.f58205d);
                SettingsActivityViewModel$init$1$1 settingsActivityViewModel$init$1$1 = new SettingsActivityViewModel$init$1$1(dVar, null);
                this.b = null;
                this.f58203a = 1;
                Object objCollect = gVarB.collect(new t(r.f88037a, settingsActivityViewModel$init$1$1), this);
                if (objCollect != coroutineSingletons) {
                    objCollect = Unit.f87273a;
                }
                if (objCollect != coroutineSingletons) {
                    objCollect = Unit.f87273a;
                }
                if (objCollect == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        } catch (Throwable th) {
            w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, th);
            dVar.v4(null);
        }
        return Unit.f87273a;
    }
}
