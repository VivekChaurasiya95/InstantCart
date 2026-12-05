package in.swiggy.android.feature.search;

import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.searchresults.o0;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50438a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i2) {
        this.f50438a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Map mapH;
        String strG;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2;
        int i2 = this.f50438a;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ((Integer) obj3).getClass();
                recyclerView.getClass();
                int scrollState = recyclerView.getScrollState();
                in.swiggy.android.searchcommons.s sVarP = ((m) obj4).b.q2.p();
                if (sVarP != null) {
                    sVarP.a4(iIntValue, scrollState);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj2;
                in.swiggy.android.widget.primaryfilters.b bVar3 = (in.swiggy.android.widget.primaryfilters.b) obj3;
                eVar.getClass();
                bVar3.getClass();
                o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(((e0) obj4).q2);
                if (o0VarY != null) {
                    in.swiggy.android.feature.search.facets.f fVar = o0VarY.o;
                    in.swiggy.android.feature.search.facets.f fVar2 = o0VarY.n;
                    if (o0VarY.V2) {
                        in.swiggy.android.searchresults.guidedsearch.d dVar = o0VarY.K3;
                        dVar.getClass();
                        in.swiggy.android.searchresults.guidedsearch.b bVar4 = (in.swiggy.android.searchresults.guidedsearch.b) dVar.b;
                        if (bVar4 != null) {
                            mapH = bVar4.f64025c;
                        } else {
                            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarG = in.swiggy.android.searchresults.guidedsearch.d.g(bVar3);
                            mapH = eVarG != null ? in.swiggy.android.searchresults.guidedsearch.d.h(eVarG) : null;
                            if (mapH == null) {
                                mapH = p0.c();
                            }
                        }
                        if (bVar4 != null) {
                            strG = bVar4.b;
                        } else {
                            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarG2 = in.swiggy.android.searchresults.guidedsearch.d.g(bVar3);
                            strG = eVarG2 != null ? eVarG2.g() : null;
                        }
                        in.swiggy.android.searchresults.guidedsearch.b bVar5 = new in.swiggy.android.searchresults.guidedsearch.b(bVar3, strG, mapH, zBooleanValue ? eVar : null);
                        ObservableInt observableInt = bVar3.r;
                        dVar.b = bVar5;
                        bVar3.Q0(eVar);
                        if (zBooleanValue) {
                            Iterator it = bVar3.F.iterator();
                            int i3 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    in.swiggy.android.widget.primaryfilters.internal.a aVar = (in.swiggy.android.widget.primaryfilters.internal.a) it.next();
                                    if (!(aVar instanceof in.swiggy.android.widget.primaryfilters.internal.e) || !Intrinsics.e(((in.swiggy.android.widget.primaryfilters.internal.e) aVar).f76427a.g(), eVar.g())) {
                                        i3++;
                                    }
                                } else {
                                    i3 = -1;
                                }
                            }
                            observableInt.f(i3);
                            observableInt.b();
                        }
                        Map mapH2 = in.swiggy.android.searchresults.guidedsearch.d.h(eVar);
                        if (!zBooleanValue) {
                            mapH2 = null;
                        }
                        if (mapH2 == null) {
                            mapH2 = p0.c();
                        }
                        if (!zBooleanValue) {
                            eVar = null;
                        }
                        o0VarY.o5(eVar);
                        in.swiggy.android.searchcommons.r rVarY4 = o0VarY.Y4(o0VarY.C4());
                        if (!fVar2.c0.isEmpty()) {
                            fVar2.c0.clear();
                            fVar2.Z.clear();
                            fVar2.p0 = null;
                            fVar2.g1 = null;
                            fVar2.e1 = null;
                            o0VarY.t3 = null;
                            if (rVarY4 != null && (bVar2 = rVarY4.b) != null) {
                                fVar2.y1(bVar2, Integer.valueOf(fVar2.P0().b));
                            }
                        }
                        if (!fVar.c0.isEmpty()) {
                            fVar.c0.clear();
                            fVar.Z.clear();
                            fVar.p0 = null;
                            fVar.g1 = null;
                            fVar.e1 = null;
                            o0VarY.u3 = null;
                            if (rVarY4 != null && (bVar = rVarY4.f63513d) != null) {
                                fVar.y1(bVar, Integer.valueOf(fVar.P0().b));
                            }
                        }
                        o0VarY.R3();
                        o0VarY.E3 = true;
                        o0VarY.N4().g();
                        o0.j5(o0VarY, o0VarY.F2, o0VarY.C4(), o0VarY.N2, o0VarY.M4(), p0.c(), null, false, null, null, null, null, false, null, null, true, null, p0.c(), null, !mapH2.isEmpty() ? mapH2 : null, false, null, 53411528);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
