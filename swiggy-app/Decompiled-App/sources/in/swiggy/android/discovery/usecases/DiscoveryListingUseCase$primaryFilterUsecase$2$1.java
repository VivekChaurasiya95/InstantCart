package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryListingUseCase$primaryFilterUsecase$2$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        HashMap map = (HashMap) obj;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.a aVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.a) obj2;
        map.getClass();
        aVar.getClass();
        ((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj3).getClass();
        o0 o0Var = (o0) this.receiver;
        ObservableArrayList observableArrayList = o0Var.f42916l;
        HashMap map2 = o0Var.R2;
        if (aVar.b() != FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE) {
            o0Var.o4().K.clear();
            if (map.isEmpty() && !map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    list.getClass();
                    List<in.swiggy.android.tejas.feature.restaurant.model.g> list2 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    for (in.swiggy.android.tejas.feature.restaurant.model.g gVar : list2) {
                        gVar.getClass();
                        arrayList.add(new Facet(str, gVar.getValue(), 2008, gVar.getValue(), false));
                    }
                    o0Var.o4().K.put(str, new arrow.core.d(arrayList));
                }
            }
            if (map2.isEmpty()) {
                o0Var.o4().D = null;
                o0Var.o4().O = null;
            }
        }
        map2.clear();
        map2.putAll(map);
        Iterator<T> it = observableArrayList.iterator();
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
            o0Var.R3 = i2;
        }
        ((u1) o0Var.E.getF87262a()).b = o0Var.H4().i();
        if (o0Var.R3 != -1) {
            o0Var.y2 = true;
            o0Var.p4.g();
            o0Var.Y3(o0Var.R3, observableArrayList.size());
            observableArrayList.subList(o0Var.R3, observableArrayList.size()).clear();
            observableArrayList.add(new in.swiggy.android.feature.search.facets.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 56));
            if (o0Var.H4().i() || o0Var.H4().i()) {
                o0Var.H4.invoke(Integer.valueOf(o0Var.R3), Integer.valueOf(o0Var.y4().m(in.swiggy.android.commonsui.ui.g.dimen_56dp) + o0Var.T3.b));
            }
            o0Var.H4().j();
            in.swiggy.android.mndutils.m mVar = o0Var.J4;
            mVar.getClass();
            mVar.f57184c = "PRIMARY_FILTER_MODE";
            o0Var.x5();
            o0Var.m5(ApiSource.Filters);
        }
        return Unit.f87273a;
    }
}
