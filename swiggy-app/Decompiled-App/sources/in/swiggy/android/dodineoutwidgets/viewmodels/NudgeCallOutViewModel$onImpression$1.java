package in.swiggy.android.dodineoutwidgets.viewmodels;

import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeFrequency;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.NudgeCallOutViewModel$onImpression$1", f = "NudgeCallOutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NudgeCallOutViewModel$onImpression$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f46674a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NudgeCallOutViewModel$onImpression$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46674a = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NudgeCallOutViewModel$onImpression$1(this.f46674a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NudgeCallOutViewModel$onImpression$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String screenName;
        String impressionObjectName;
        String value;
        String nudgeEntityId;
        String nudgeEntityType;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.f46674a;
        NudgeData nudgeData = fVar.f46752a;
        AnalyticsData analyticsData = nudgeData.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVar = fVar.f46755e;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = fVar.b;
        }
        String str = screenName;
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "cashback-callout";
        }
        String str2 = impressionObjectName;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "cashback-benefit-callout";
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, str, str2, value, analyticsData != null ? analyticsData.getContext() : null);
        in.swiggy.android.cappingsdk.b bVar = fVar.f46762l;
        if (bVar == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        CappingMode cappingMode = CappingMode.VIEW;
        NudgeFrequency nudgeFrequency = nudgeData.getNudgeFrequency();
        String str3 = "";
        if (nudgeFrequency == null || (nudgeEntityId = nudgeFrequency.getNudgeEntityId()) == null) {
            nudgeEntityId = "";
        }
        NudgeFrequency nudgeFrequency2 = nudgeData.getNudgeFrequency();
        if (nudgeFrequency2 != null && (nudgeEntityType = nudgeFrequency2.getNudgeEntityType()) != null) {
            str3 = nudgeEntityType;
        }
        NudgeFrequency nudgeFrequency3 = nudgeData.getNudgeFrequency();
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(nudgeEntityId, str3, nudgeFrequency3 != null ? nudgeFrequency3.getCappingInfo() : null, false));
        in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f46755e;
        if (aVar2 != null) {
            aVar2.a(cVarF);
            return Unit.f87273a;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }
}
