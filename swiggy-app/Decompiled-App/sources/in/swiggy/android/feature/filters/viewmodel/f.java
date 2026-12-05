package in.swiggy.android.feature.filters.viewmodel;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.w;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48787a = 0;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar) {
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0207  */
    /* JADX WARN: Code duplicated, block: B:86:0x0231  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2;
        Object failure;
        Long min;
        Long max;
        Long selectedMax;
        Long selectedMin;
        int i3 = this.f48787a;
        h hVar = this.b;
        switch (i3) {
            case 0:
                int i4 = hVar.L;
                ObservableInt observableInt = hVar.Z;
                if (i4 < hVar.M.size()) {
                    observableInt.f(-1);
                    observableInt.f(hVar.L);
                }
                break;
            default:
                int i5 = 1;
                hVar.x1.f(true);
                int i6 = 0;
                hVar.Q.f(false);
                hVar.s4().d(hVar.C0);
                hVar.s4().e(hVar.e1);
                in.swiggy.android.repositories.listing.d dVarS4 = hVar.s4();
                dVarS4.f62804e = true;
                dVarS4.b.onNext(Boolean.TRUE);
                if (hVar.X) {
                    in.swiggy.android.analytics.interfaces.a aVarB4 = hVar.b4();
                    String str = hVar.B;
                    if (str == null) {
                        str = "store-menu-search-instamart";
                    }
                    String str2 = str;
                    String strR4 = hVar.r4();
                    try {
                        k kVar = Result.b;
                        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
                        for (in.swiggy.android.tejas.oldapi.models.listing.b bVar : hVar.C0) {
                            String type = bVar.getType();
                            in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                            if (Intrinsics.e(type, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
                                l range = bVar.getRange();
                                long jLongValue = 0;
                                long jLongValue2 = (range == null || (selectedMin = range.getSelectedMin()) == null) ? 0L : selectedMin.longValue();
                                if (range != null && (selectedMax = range.getSelectedMax()) != null) {
                                    jLongValue = selectedMax.longValue();
                                }
                                int i7 = (range == null || (min = range.getMin()) == null || jLongValue2 != min.longValue() || (max = range.getMax()) == null || jLongValue != max.longValue()) ? i6 : i5;
                                in.swiggy.android.mvvm.services.k kVarY3 = hVar.Y3();
                                int i8 = in.swiggy.android.filters.h.post_min_camel_casing;
                                String title = bVar.getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                i2 = i6;
                                try {
                                    String strD = kVarY3.d(i8, title);
                                    in.swiggy.android.mvvm.services.k kVarY4 = hVar.Y3();
                                    int i9 = in.swiggy.android.filters.h.post_max_camel_casing;
                                    String title2 = bVar.getTitle();
                                    if (title2 == null) {
                                        title2 = "";
                                    }
                                    String strD2 = kVarY4.d(i9, title2);
                                    if (i7 != 0) {
                                        w wVar = w.INSTANCE;
                                        fVar.f(strD, wVar);
                                        fVar.f(strD2, wVar);
                                    } else {
                                        in.swiggy.android.feature.logout.a.S(fVar, strD, String.valueOf(jLongValue2));
                                        in.swiggy.android.feature.logout.a.S(fVar, strD2, String.valueOf(jLongValue));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    k kVar2 = Result.b;
                                    failure = new Result.Failure(th);
                                    k kVar3 = Result.b;
                                    hVar.b4().d(aVarB4.i(str2, "click-filter-halfcard-apply-filter", strR4, "-", (String) (failure instanceof Result.Failure ? "" : failure), hVar.U));
                                    hVar.s.m(hVar.i4());
                                    if (!com.bumptech.glide.d.a0(hVar.B)) {
                                        in.swiggy.android.analytics.newrelic.b bVar2 = hVar.s;
                                        hVar.i4();
                                        String.valueOf(i2);
                                        bVar2.getClass();
                                    }
                                    hVar.s4();
                                    return Unit.f87273a;
                                }
                            } else {
                                i2 = i6;
                                List listA = arrow.core.extensions.list.functorFilter.a.a(bVar.getOptionList(), new in.swiggy.android.dosplitbill.presentation.ui.b(18));
                                ArrayList arrayList = new ArrayList(b0.q(listA, 10));
                                Iterator it = listA.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((in.swiggy.android.tejas.oldapi.models.listing.c) it.next()).getOption());
                                }
                                String title3 = bVar.getTitle();
                                if (title3 == null) {
                                    title3 = "";
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    d0 d0VarC = m.c((String) it2.next());
                                    d0VarC.getClass();
                                    arrayList2.add(d0VarC);
                                }
                                fVar.f(title3, new kotlinx.serialization.json.d(arrayList2));
                            }
                            i6 = i2;
                            i5 = 1;
                            break;
                        }
                        i2 = i6;
                        List listA2 = arrow.core.extensions.list.functorFilter.a.a(hVar.e1, new in.swiggy.android.dosplitbill.presentation.ui.b(19));
                        ArrayList arrayList3 = new ArrayList(b0.q(listA2, 10));
                        Iterator it3 = listA2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(((in.swiggy.android.tejas.oldapi.models.listing.e) it3.next()).getTitle());
                        }
                        String string = hVar.Y3().getString(in.swiggy.android.filters.h.sort);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            d0 d0VarC2 = m.c((String) it4.next());
                            d0VarC2.getClass();
                            arrayList4.add(d0VarC2);
                        }
                        fVar.f(string, new kotlinx.serialization.json.d(arrayList4));
                        Map mapB = o0.b(new Pair("filtersApplied", fVar.b().toString()));
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        aVar.getClass();
                        z1 z1Var = z1.f88597a;
                        failure = aVar.d(new r0(z1Var, z1Var), mapB);
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i6;
                    }
                    k kVar4 = Result.b;
                    hVar.b4().d(aVarB4.i(str2, "click-filter-halfcard-apply-filter", strR4, "-", (String) (failure instanceof Result.Failure ? "" : failure), hVar.U));
                } else {
                    i2 = 0;
                }
                hVar.s.m(hVar.i4());
                if (!com.bumptech.glide.d.a0(hVar.B)) {
                    in.swiggy.android.analytics.newrelic.b bVar3 = hVar.s;
                    hVar.i4();
                    String.valueOf(i2);
                    bVar3.getClass();
                }
                hVar.s4();
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(h hVar, in.swiggy.android.activityservices.impl.d dVar) {
        this.b = hVar;
    }
}
