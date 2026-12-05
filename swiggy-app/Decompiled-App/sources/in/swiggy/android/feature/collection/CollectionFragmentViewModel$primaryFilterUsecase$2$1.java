package in.swiggy.android.feature.collection;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragmentViewModel$primaryFilterUsecase$2$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        HashMap map = (HashMap) obj;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.a aVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.a) obj2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj3;
        map.getClass();
        aVar.getClass();
        eVar.getClass();
        k0 k0Var = (k0) this.receiver;
        ObservableArrayList observableArrayList = k0Var.Z;
        Lazy lazy = k0Var.i7;
        HashMap map2 = k0Var.g7;
        if (aVar.b() == FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE) {
            k0Var.c4.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.r0(aVar.a(), null, null)));
        } else {
            if (map2.isEmpty()) {
                in.swiggy.android.commons.utils.a aVar2 = k0Var.w;
                if (aVar2 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a())) {
                    k0Var.X5 = null;
                    k0Var.W5 = null;
                }
            }
            k0Var.Z5 = false;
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
                k0Var.G5 = i2;
            }
            k0Var.R6().b = k0Var.c7().i();
            if (k0Var.G5 != -1) {
                k0Var.K7();
                boolean zA = ((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).a(observableArrayList, k0Var.G5, k0Var.j7, eVar, new c0(k0Var, 0), new CollectionFragmentViewModel$onPrimaryFiltersChanged$shouldAnimateScrollToTop$2(2, k0Var, k0.class, "clearViewModels", "clearViewModels(II)V", 0));
                observableArrayList.add(new in.swiggy.android.feature.search.facets.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true, ((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).f48248a, k0Var.s7() ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32));
                if ((zA && k0Var.Y5.isEmpty()) || k0Var.c7().i() || (k0Var.c7().i() && !k0Var.p7())) {
                    k0Var.O5(k0Var.G5, k0Var.f7() * (-1));
                    if (((in.swiggy.android.feature.collection.usecase.e) lazy.getF87262a()).f48248a) {
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(k0Var), null, null, new CollectionFragmentViewModel$onPrimaryFiltersChanged$1(k0Var, null), 3);
                    } else {
                        k0Var.c7().l(k0Var.G5, true);
                        k0Var.c7().l(k0Var.P5, true);
                        k0Var.c7().j();
                    }
                } else {
                    k0Var.c7().l(k0Var.G5, true);
                    k0Var.c7().l(k0Var.P5, true);
                    k0Var.c7().j();
                }
                if (k0Var.g6.b) {
                    k0Var.t6 = true;
                    k0Var.F7.f(true);
                    k0Var.L7();
                }
                in.swiggy.android.mndutils.m mVar = k0Var.i5;
                mVar.getClass();
                mVar.f57184c = "PRIMARY_FILTER_MODE";
                if (map2.isEmpty()) {
                    k0Var.X5 = null;
                    k0Var.W5 = null;
                }
                in.swiggy.koordinates.core.e eVar2 = k0Var.U;
                Double dValueOf = eVar2 != null ? Double.valueOf(eVar2.f85061a) : null;
                in.swiggy.koordinates.core.e eVar3 = k0Var.U;
                Double dValueOf2 = eVar3 != null ? Double.valueOf(eVar3.b) : null;
                if (eVar2 != null && dValueOf != null && dValueOf2 != null) {
                    k0Var.B4();
                    in.swiggy.android.feature.landing.viewmodel.f.w4(k0Var, eVar2, null, 6);
                }
            }
        }
        return Unit.f87273a;
    }
}
