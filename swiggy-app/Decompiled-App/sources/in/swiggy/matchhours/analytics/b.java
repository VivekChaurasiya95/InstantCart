package in.swiggy.matchhours.analytics;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e;
import in.swiggy.matchhours_kit.state.c;
import in.swiggy.matchhours_kit.state.d;
import in.swiggy.matchhours_kit.state.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f85084a;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f85084a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0018 A[SYNTHETIC] */
    public static String a(List list) {
        Pair pair;
        String strValueOf;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) it.next();
            DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
            if (dynamicValue instanceof DynamicValue.Value) {
                strValueOf = ((DynamicValue.Value) dynamicValue).getValue();
            } else if (dynamicValue instanceof DynamicValue.Timer) {
                strValueOf = ((DynamicValue.Timer) dynamicValue).getTimerInfo().getEndTime();
            } else {
                if (dynamicValue instanceof DynamicValue.Progress) {
                    strValueOf = String.valueOf(((DynamicValue.Progress) dynamicValue).getProgressBar().getCurrentCount());
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            pair = new Pair(dynamicInfoV2.getKey(), strValueOf);
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapN = p0.n(arrayList);
        return mapN.isEmpty() ? "" : CollectionsKt.b0(mapN.entrySet(), ",", "{", "}", new in.swiggy.dls.do_component_kit.offerwidget.v1.b(12), 24);
    }

    public static in.swiggy.matchhours_kit.utils.a b(String str, f fVar) {
        String strValueOf;
        List listM;
        List listG;
        List listE;
        List listH;
        boolean z = fVar instanceof d;
        if (z) {
            Long l2 = ((d) fVar).f85359c.f85347e;
            strValueOf = String.valueOf(l2 != null ? new kotlin.time.f(in.swiggy.android.dovoucher.di.a.p(l2.longValue())) : null);
        } else if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
            Long l3 = ((in.swiggy.matchhours_kit.state.a) fVar).f85356c.f85347e;
            strValueOf = String.valueOf(l3 != null ? new kotlin.time.f(in.swiggy.android.dovoucher.di.a.p(l3.longValue())) : null);
        } else {
            strValueOf = null;
        }
        if (z) {
            in.swiggy.matchhours_kit.data.a aVar = ((d) fVar).f85359c;
            String str2 = aVar.f85351i;
            e eVar = aVar.f85344a;
            String strValueOf2 = String.valueOf(str2);
            String str3 = (eVar == null || (listH = eVar.h()) == null) ? null : (String) CollectionsKt.W(0, listH);
            if (strValueOf == null) {
                strValueOf = aVar.f85346d;
            }
            return new in.swiggy.matchhours_kit.utils.a(str, strValueOf2, str3, strValueOf, fVar.f85361a, String.valueOf(aVar.f85352j), a(eVar != null ? eVar.f() : null), aVar.f85353k);
        }
        if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
            in.swiggy.matchhours_kit.data.a aVar2 = ((in.swiggy.matchhours_kit.state.a) fVar).f85356c;
            String str4 = aVar2.f85351i;
            e eVar2 = aVar2.f85344a;
            String strValueOf3 = String.valueOf(str4);
            String str5 = (eVar2 == null || (listE = eVar2.e()) == null) ? null : (String) CollectionsKt.W(0, listE);
            if (strValueOf == null) {
                strValueOf = aVar2.f85346d;
            }
            return new in.swiggy.matchhours_kit.utils.a(str, strValueOf3, str5, strValueOf, fVar.f85361a, String.valueOf(aVar2.f85352j), a(eVar2 != null ? eVar2.f() : null), aVar2.f85353k);
        }
        if (fVar instanceof c) {
            in.swiggy.matchhours_kit.data.a aVar3 = ((c) fVar).f85358c;
            String str6 = aVar3.f85351i;
            e eVar3 = aVar3.f85344a;
            return new in.swiggy.matchhours_kit.utils.a(str, String.valueOf(str6), (eVar3 == null || (listG = eVar3.g()) == null) ? null : (String) CollectionsKt.W(0, listG), aVar3.f85346d, fVar.f85361a, String.valueOf(aVar3.f85352j), a(eVar3 != null ? eVar3.f() : null), aVar3.f85353k);
        }
        if (!(fVar instanceof in.swiggy.matchhours_kit.state.e)) {
            return new in.swiggy.matchhours_kit.utils.a(null, null, null, null, null, null, null, null);
        }
        in.swiggy.matchhours_kit.data.a aVar4 = ((in.swiggy.matchhours_kit.state.e) fVar).f85360c;
        String str7 = aVar4.f85351i;
        e eVar4 = aVar4.f85344a;
        return new in.swiggy.matchhours_kit.utils.a(str, String.valueOf(str7), (eVar4 == null || (listM = eVar4.m()) == null) ? null : (String) CollectionsKt.W(0, listM), aVar4.f85346d, fVar.f85361a, String.valueOf(aVar4.f85352j), a(eVar4 != null ? eVar4.f() : null), aVar4.f85353k);
    }

    public final void c(String str, f fVar) {
        Object failure;
        str.getClass();
        fVar.getClass();
        in.swiggy.android.analytics_sdk.event.senders.kmm.e eVar = ((in.swiggy.android.analytics_sdk.a) this.f85084a.get()).b;
        if (eVar == null) {
            Intrinsics.l("iplFloaty");
            throw null;
        }
        in.swiggy.matchhours_kit.utils.a aVarB = b(str, fVar);
        try {
            k kVar = Result.b;
            eVar.f30159a.a(new in.swiggy.address.formV2.ui.common.d(5, new in.swiggy.android.analytics_sdk.event.senders.kmm.d(aVarB, 0)));
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("KmmIPLFloatyEventSender", thA);
        }
    }

    public final void d(String str, f fVar) {
        Object failure;
        str.getClass();
        fVar.getClass();
        in.swiggy.android.analytics_sdk.event.senders.kmm.e eVar = ((in.swiggy.android.analytics_sdk.a) this.f85084a.get()).b;
        if (eVar == null) {
            Intrinsics.l("iplFloaty");
            throw null;
        }
        in.swiggy.matchhours_kit.utils.a aVarB = b(str, fVar);
        try {
            k kVar = Result.b;
            eVar.f30159a.a(new in.swiggy.address.formV2.ui.common.d(5, new in.swiggy.android.analytics_sdk.event.senders.kmm.d(aVarB, 1)));
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("KmmIPLFloatyEventSender", thA);
        }
    }

    public final void e(String str, f fVar) {
        Object failure;
        str.getClass();
        fVar.getClass();
        in.swiggy.android.analytics_sdk.event.senders.kmm.e eVar = ((in.swiggy.android.analytics_sdk.a) this.f85084a.get()).b;
        if (eVar == null) {
            Intrinsics.l("iplFloaty");
            throw null;
        }
        in.swiggy.matchhours_kit.utils.a aVarB = b(str, fVar);
        try {
            k kVar = Result.b;
            eVar.f30159a.a(new in.swiggy.address.formV2.ui.common.d(5, new in.swiggy.android.analytics_sdk.event.senders.kmm.d(aVarB, 2)));
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("KmmIPLFloatyEventSender", thA);
        }
    }
}
