package in.swiggy.android.feature.search;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchFragmentViewModel$init$8 extends FunctionReferenceImpl implements Function2<List<? extends HomeConfig>, Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        v vVar = (v) this.receiver;
        if (zBooleanValue) {
            in.swiggy.android.feature.landing.croutonbanner.b bVar = vVar.Y;
            if (bVar == null) {
                Intrinsics.l("cartCroutonBannerUseCase");
                throw null;
            }
            o oVar = new o(vVar, 4);
            String str = vVar.B;
            str.getClass();
            vVar.c0 = bVar.a(list, oVar, in.swiggy.android.widget.list.label.di.a.n(str, new SearchFragmentViewModel$onHomeConfigForMatchHour$2(0, vVar, v.class, "isMroCartSession", "isMroCartSession()Z", 0)));
            if (vVar.p0) {
                k0 k0Var = vVar.c5().R2;
                in.swiggy.android.feature.landing.croutonbanner.c cVar = vVar.c0;
                k0Var.a0(cVar.f49260a, cVar.b);
            }
            in.swiggy.android.feature.landing.croutonbanner.b bVar2 = vVar.Y;
            if (bVar2 == null) {
                Intrinsics.l("cartCroutonBannerUseCase");
                throw null;
            }
            bVar2.e(CartCroutonPage.SEARCH, vVar.c0, null, vVar);
        } else {
            vVar.getClass();
        }
        if (!in.swiggy.matchhours.utils.a.a(list).isEmpty()) {
            if (vVar.O4().q(list)) {
                vVar.O4().n();
            }
            if (vVar.s5()) {
                vVar.O4().f(list, false);
                if (vVar.v2 == null) {
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(vVar);
                    dagger.a aVar = vVar.Y1;
                    if (aVar == null) {
                        Intrinsics.l("contextualTriggerMarginManager");
                        throw null;
                    }
                    dagger.a aVar2 = vVar.d2;
                    if (aVar2 == null) {
                        Intrinsics.l("imCart");
                        throw null;
                    }
                    Object obj3 = aVar2.get();
                    obj3.getClass();
                    in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj3;
                    Object obj4 = vVar.I.get();
                    obj4.getClass();
                    vVar.v2 = new in.swiggy.android.discovery.contextualtrigger.triggers.k(viewModelScope, aVar, yVar, (in.swiggy.android.mvvm.services.k) obj4, null, 240);
                }
                in.swiggy.android.discovery.contextualtrigger.triggers.k kVar = vVar.v2;
                if (kVar != null) {
                    kVar.b();
                }
            }
        }
        return Unit.f87273a;
    }
}
