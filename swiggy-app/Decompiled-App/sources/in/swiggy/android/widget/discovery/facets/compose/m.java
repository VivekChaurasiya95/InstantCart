package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.b f70700a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f70701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.k f70702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f70703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f70704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a f70705g;

    public m(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, androidx.compose.ui.q qVar, Function2 function2, in.swiggy.android.widget.discovery.facets.compose.kit.k kVar, kotlin.jvm.functions.c cVar, float f2, in.swiggy.android.dls.imageloading.a aVar) {
        this.f70700a = bVar;
        this.b = qVar;
        this.f70701c = function2;
        this.f70702d = kVar;
        this.f70703e = cVar;
        this.f70704f = f2;
        this.f70705g = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Number) obj2).intValue();
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = this.f70700a;
            DiscoveryFacetChipType discoveryFacetChipType = bVar.f70649j;
            DiscoveryFacetChipType discoveryFacetChipType2 = DiscoveryFacetChipType.InlineFacet;
            androidx.compose.ui.q qVarJ = androidx.compose.ui.n.b;
            if (discoveryFacetChipType == discoveryFacetChipType2 || discoveryFacetChipType == DiscoveryFacetChipType.SortMenu || discoveryFacetChipType == DiscoveryFacetChipType.SortOption) {
                qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVarJ, "facet_item");
            }
            androidx.compose.ui.q qVarThen = this.b.then(qVarJ);
            Function2 function2 = this.f70701c;
            boolean zG = i0Var.g(function2);
            in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = this.f70702d;
            boolean zG2 = zG | i0Var.g(kVar) | i0Var.g(bVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG2 || objU == w0Var) {
                objU = new l(function2, kVar, bVar, 1);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            kotlin.jvm.functions.c cVar = this.f70703e;
            boolean zG3 = i0Var.g(cVar) | i0Var.g(kVar) | i0Var.g(bVar);
            Object objU2 = i0Var.U();
            if (zG3 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.filter.badge.compose.k(2, cVar, kVar, bVar);
                i0Var.t0(objU2);
            }
            q.b(bVar, qVarThen, function0, (Function1) objU2, this.f70704f, kVar.f70688f, this.f70705g, i0Var, 0);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
