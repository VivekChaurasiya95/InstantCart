package in.swiggy.android.mxn.feature.floatingwidget;

import com.google.android.gms.ads.internal.client.r;
import defpackage.e;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.floatingwidget.FloatyWidgetProvider$getDataModel$1$3$widgetImpression$1", f = "FloatyWidgetProvider.kt", l = {55}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatyWidgetProvider$getDataModel$1$3$widgetImpression$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58824a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f58825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f58826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyWidgetProvider$getDataModel$1$3$widgetImpression$1(r rVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = rVar;
        this.f58825c = bVar;
        this.f58826d = bVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatyWidgetProvider$getDataModel$1$3$widgetImpression$1(this.b, this.f58825c, this.f58826d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatyWidgetProvider$getDataModel$1$3$widgetImpression$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FrequencyCappingInfo frequencyCappingInfo;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58824a;
        String entityId = null;
        r rVar = this.b;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar = this.f58825c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.mxn.feature.floatingwidget.capping.a aVar = (in.swiggy.android.mxn.feature.floatingwidget.capping.a) rVar.f20127g;
            String widgetId = bVar.getWidgetId();
            this.f58824a = 1;
            obj = aVar.a(widgetId, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        in.swiggy.android.web.intentChooser.a aVar2 = (in.swiggy.android.web.intentChooser.a) rVar.f20128h;
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar2.b;
        bVar.getClass();
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoJ = bVar.j();
        if (periodicFrequencyCappingInfoJ != null && (frequencyCappingInfo = periodicFrequencyCappingInfoJ.getFrequencyCappingInfo()) != null) {
            entityId = frequencyCappingInfo.getEntityId();
        }
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar2 = this.f58826d;
        aVar3.a(aVar3.s(bVar2.k(), "floaty_half_card_impression", entityId, 9999, in.swiggy.android.mxn.feature.floatingwidget.utils.a.b(bVar2, iIntValue), (Map) aVar2.f68555c));
        return Unit.f87273a;
    }
}
