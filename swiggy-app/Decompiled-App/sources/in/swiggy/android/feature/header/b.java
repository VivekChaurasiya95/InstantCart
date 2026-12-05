package in.swiggy.android.feature.header;

import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f48904a;
    public final in.swiggy.android.cappingsdk.periodic.b b;

    public b(in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.cappingsdk.periodic.b bVar2) {
        this.f48904a = bVar;
        this.b = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.android.tejas.feature.header.model.d dVar, ContinuationImpl continuationImpl) {
        HeaderCappingEvaluator$canShowStory$1 headerCappingEvaluator$canShowStory$1;
        PeriodicFrequencyCapping periodicFrequencyCapping;
        if (continuationImpl instanceof HeaderCappingEvaluator$canShowStory$1) {
            headerCappingEvaluator$canShowStory$1 = (HeaderCappingEvaluator$canShowStory$1) continuationImpl;
            int i2 = headerCappingEvaluator$canShowStory$1.f48876c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerCappingEvaluator$canShowStory$1.f48876c = i2 - Integer.MIN_VALUE;
            } else {
                headerCappingEvaluator$canShowStory$1 = new HeaderCappingEvaluator$canShowStory$1(this, continuationImpl);
            }
        } else {
            headerCappingEvaluator$canShowStory$1 = new HeaderCappingEvaluator$canShowStory$1(this, continuationImpl);
        }
        Object objA = headerCappingEvaluator$canShowStory$1.f48875a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerCappingEvaluator$canShowStory$1.f48876c;
        if (i3 == 0) {
            l.b(objA);
            PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoD = dVar.d();
            if (periodicFrequencyCappingInfoD != null && (periodicFrequencyCapping = periodicFrequencyCappingInfoD.getPeriodicFrequencyCapping()) != null) {
                String strF = dVar.f();
                FrequencyCappingInfo frequencyCappingInfo = periodicFrequencyCappingInfoD.getFrequencyCappingInfo();
                String entityId = frequencyCappingInfo != null ? frequencyCappingInfo.getEntityId() : null;
                if (entityId == null) {
                    entityId = "";
                }
                in.swiggy.android.cappingsdk.periodic.a aVar = new in.swiggy.android.cappingsdk.periodic.a(periodicFrequencyCapping.getFrequency(), periodicFrequencyCapping.getDurationDays(), strF, entityId);
                headerCappingEvaluator$canShowStory$1.f48876c = 1;
                objA = this.b.a(aVar, headerCappingEvaluator$canShowStory$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.TRUE;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(objA);
        if (!((Boolean) objA).booleanValue()) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public final void b(in.swiggy.android.tejas.feature.header.model.d dVar) {
        PeriodicFrequencyCapping periodicFrequencyCapping;
        dVar.getClass();
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoD = dVar.d();
        if (periodicFrequencyCappingInfoD == null || (periodicFrequencyCapping = periodicFrequencyCappingInfoD.getPeriodicFrequencyCapping()) == null) {
            return;
        }
        String strF = dVar.f();
        FrequencyCappingInfo frequencyCappingInfo = periodicFrequencyCappingInfoD.getFrequencyCappingInfo();
        String entityId = frequencyCappingInfo != null ? frequencyCappingInfo.getEntityId() : null;
        if (entityId == null) {
            entityId = "";
        }
        in.swiggy.android.cappingsdk.periodic.a aVar = new in.swiggy.android.cappingsdk.periodic.a(periodicFrequencyCapping.getFrequency(), periodicFrequencyCapping.getDurationDays(), strF, entityId);
        in.swiggy.android.cappingsdk.periodic.b bVar = this.b;
        if (v.t(bVar.f30968c, "enable_periodic_frequency_capping", "true")) {
            in.swiggy.android.cappingsdk.periodic.sdk.a aVar2 = bVar.b;
            String strA = ((f) bVar.f30967a).A();
            strA.getClass();
            aVar2.c(in.swiggy.android.widget.instamart.grid.di.a.r(aVar, strA));
        }
    }

    public final void c(in.swiggy.android.tejas.feature.header.model.d dVar, CappingMode cappingMode) {
        FrequencyCappingInfo frequencyCappingInfo;
        FrequencyCapping frequencyCapping;
        dVar.getClass();
        cappingMode.getClass();
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoD = dVar.d();
        if (periodicFrequencyCappingInfoD == null || (frequencyCappingInfo = periodicFrequencyCappingInfoD.getFrequencyCappingInfo()) == null || (frequencyCapping = frequencyCappingInfo.getFrequencyCapping()) == null) {
            return;
        }
        if (frequencyCapping.getMode() != cappingMode || !frequencyCapping.getCappingEnabled()) {
            frequencyCapping = null;
        }
        if (frequencyCapping == null) {
            return;
        }
        this.f48904a.c(cappingMode, new in.swiggy.android.cappingsdk.a(frequencyCappingInfo.getEntityId(), frequencyCappingInfo.getEntityType(), frequencyCapping, false));
    }
}
