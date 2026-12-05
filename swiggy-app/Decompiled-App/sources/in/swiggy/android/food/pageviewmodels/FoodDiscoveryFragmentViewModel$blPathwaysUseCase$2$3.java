package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$3 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    /* JADX WARN: Code duplicated, block: B:76:0x0252  */
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        HashMap map = (HashMap) obj;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.a aVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.a) obj2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj3;
        in.swiggy.android.tejas.feature.restaurant.model.f fVar = (in.swiggy.android.tejas.feature.restaurant.model.f) obj4;
        map.getClass();
        aVar.getClass();
        eVar.getClass();
        final y yVar = (y) this.receiver;
        ObservableArrayList observableArrayList = yVar.t3;
        Lazy lazy = yVar.g5;
        if (yVar.E4 != null) {
            ((in.swiggy.android.smart_filters.localsearch.c) yVar.C4().get()).R3();
        }
        if (aVar.b() == FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE) {
            yVar.S.setValue(new in.swiggy.android.commons.utils.l(new r0(aVar.a(), null, null)));
        } else {
            yVar.v4 = fVar != null ? fVar.getSelectedPosition() : null;
            yVar.w4 = fVar != null ? fVar.getSelectedMode() : null;
            dagger.a aVar2 = yVar.G4;
            if (aVar2 != null) {
                if (aVar2 == null) {
                    Intrinsics.l("smartFilterUseCase");
                    throw null;
                }
                ((in.swiggy.android.smart_filters.j) aVar2.get()).i();
            }
            if (yVar.I4 != null) {
                ((in.swiggy.android.smart_filters.f) yVar.h5().get()).f64444e = true;
            }
            yVar.w4().n = null;
            yVar.w4().f43201f.clear();
            if (yVar.I4 != null) {
                ((in.swiggy.android.smart_filters.f) yVar.h5().get()).a();
            }
            yVar.w4().f43199d.clear();
            if (map.isEmpty() && !yVar.w4().f43203h.isEmpty()) {
                for (Map.Entry entry : yVar.w4().f43203h.entrySet()) {
                    String str = (String) entry.getKey();
                    List<in.swiggy.android.tejas.feature.restaurant.model.g> list = (List) entry.getValue();
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    for (in.swiggy.android.tejas.feature.restaurant.model.g gVar : list) {
                        arrayList.add(new Facet(str, gVar.getValue(), 2008, gVar.getValue(), false));
                    }
                    yVar.w4().f43199d.put(str, arrayList);
                }
            }
            if (yVar.w4().f43203h.isEmpty()) {
                yVar.w4().f43208m = null;
                yVar.w4().n = null;
                yVar.w4().f43205j = null;
            }
            yVar.w4().f43203h.clear();
            yVar.w4().f43203h.putAll(map);
            Iterator<T> it = observableArrayList.iterator();
            final boolean z = false;
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.widget.primaryfilters.b) {
                    break;
                }
                i2++;
            }
            if (i2 != -1 || !(CollectionsKt.d0(observableArrayList) instanceof in.swiggy.android.feature.search.facets.u)) {
                yVar.v = i2;
            }
            yVar.w4().f43198c.b = yVar.n5().i();
            if (yVar.v != -1) {
                yVar.o5().a();
                yVar.z6();
                boolean zA = ((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).a(observableArrayList, yVar.v, yVar.s5, eVar, new d(yVar, 11), null);
                z.a(yVar, new j(yVar, Intrinsics.e(yVar.U5.b, Boolean.TRUE) ? new in.swiggy.android.feature.search.facets.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, yVar.m5().b, true, true, ((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).f48248a) : new in.swiggy.android.feature.search.facets.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true, ((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).f48248a, null, yVar.m5().b, 16), 0));
                if (zA && yVar.w4().f43199d.isEmpty()) {
                    z = true;
                }
                if (z || yVar.n5().i() || (yVar.n5().i() && !yVar.L5())) {
                    z.a(yVar, new Function0() { // from class: in.swiggy.android.food.pageviewmodels.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int iU4;
                            y yVar2 = yVar;
                            int i3 = yVar2.v;
                            if (z) {
                                in.swiggy.android.food.behaviour.b bVar = yVar2.o;
                                f0 f0Var = yVar2.f50974m;
                                if (yVar2.I.b) {
                                    ObservableInt observableInt = f0Var.o;
                                    in.swiggy.android.commons.utils.contextservice.c cVar = f0Var.f42208c;
                                    in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                                    f0Var.n.f((((Number) f0Var.s.getF87262a()).intValue() + com.google.android.play.core.appupdate.b.Q(f0Var.f42209d.c(), bVar2.f31949a) + observableInt.b) * (-1));
                                    f0Var.m();
                                    iU4 = f0Var.b.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) + bVar2.u().z().intValue();
                                } else {
                                    int i4 = bVar.f50778g;
                                    in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) bVar.f50773a;
                                    bVar.f50777f.f((((Number) bVar.f50780i.getF87262a()).intValue() + com.google.android.play.core.appupdate.b.Q(bVar.f50774c.c(), bVar3.f31949a) + i4) * (-1));
                                    iU4 = bVar3.u().z().intValue() + bVar.b.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                                }
                            } else {
                                iU4 = yVar2.U4();
                            }
                            yVar2.E6(i3, Math.abs(iU4));
                            return Unit.f87273a;
                        }
                    });
                    if (((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).f48248a) {
                        z.b(yVar, 500L, new b(yVar, 19));
                    } else {
                        yVar.n5().l(yVar.v, true);
                        yVar.n5().j();
                    }
                } else {
                    yVar.n5().l(yVar.v, true);
                    yVar.n5().j();
                }
                yVar.k5().e(EmptyList.f87280a);
                in.swiggy.android.mndutils.m mVar = yVar.w4().f43204i;
                mVar.getClass();
                mVar.f57184c = "PRIMARY_FILTER_MODE";
                if (yVar.w4().f43203h.isEmpty()) {
                    yVar.w4().f43208m = null;
                    yVar.w4().n = null;
                    yVar.w4().f43205j = null;
                }
                yVar.D6();
                ApiSource apiSource = ApiSource.PrimaryFilters;
                RequestMode.REQUEST_MODE_INVALID request_mode_invalid = RequestMode.REQUEST_MODE_INVALID.INSTANCE;
                in.swiggy.koordinates.core.e eVar2 = yVar.X3;
                if (eVar2 != null) {
                    yVar.Z5(eVar2, apiSource, fVar, request_mode_invalid);
                }
            }
        }
        return Unit.f87273a;
    }
}
