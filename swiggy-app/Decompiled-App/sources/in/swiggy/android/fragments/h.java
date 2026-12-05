package in.swiggy.android.fragments;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.search.SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.imCart.y;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.searchresults.o0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51428a;
    public final /* synthetic */ SearchFragment b;

    public /* synthetic */ h(SearchFragment searchFragment, int i2) {
        this.f51428a = i2;
        this.b = searchFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51428a;
        int i3 = 0;
        SearchFragment searchFragment = this.b;
        switch (i2) {
            case 0:
                int i4 = SearchFragment.y2;
                return new in.swiggy.android.searchlanding.helper.d(((c2) searchFragment.t1()).h2, new in.swiggy.android.searchlanding.helper.b(in.swiggy.android.commonapp.h.lottieView, in.swiggy.android.commonapp.h.search_query_layout, in.swiggy.android.commonapp.h.header_box, in.swiggy.android.commonapp.h.topBarrier, in.swiggy.android.commonapp.h.adjusted_padding_view), new i(searchFragment, 9), new i(searchFragment, i3), false, -1);
            case 1:
                int i5 = SearchFragment.y2;
                dagger.a aVar = searchFragment.e2;
                if (aVar == null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).w()) {
                    dagger.a aVar2 = searchFragment.d2;
                    if (aVar2 == null) {
                        Intrinsics.l("instamartCart");
                        throw null;
                    }
                    ((y) aVar2.get()).o(new in.swiggy.android.imCart.operations.d(false));
                } else {
                    v vVar = (v) searchFragment.u1();
                    in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) vVar.J.get();
                    IInstamartCartOperationsService iInstamartCartOperationsService = vVar.X;
                    if (iInstamartCartOperationsService == null) {
                        Intrinsics.l("instamartCartOperationsService");
                        throw null;
                    }
                    aVar3.d(aVar3.f(9999, "explore", "click-clear-IM-cart", "-", iInstamartCartOperationsService.getInstamartCartStoreId()));
                    IInstamartCartOperationsService iInstamartCartOperationsService2 = vVar.X;
                    if (iInstamartCartOperationsService2 == null) {
                        Intrinsics.l("instamartCartOperationsService");
                        throw null;
                    }
                    iInstamartCartOperationsService2.clearInstamartCart();
                    IInstamartCartOperationsService iInstamartCartOperationsService3 = vVar.X;
                    if (iInstamartCartOperationsService3 == null) {
                        Intrinsics.l("instamartCartOperationsService");
                        throw null;
                    }
                    iInstamartCartOperationsService3.saveInstamartCart();
                    o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(vVar.c5().q2);
                    if (o0VarY != null) {
                        o0VarY.M.b = null;
                    }
                    n.w(ViewModelKt.getViewModelScope(vVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1(vVar, null), 2);
                }
                return Unit.f87273a;
            case 2:
                int i6 = SearchFragment.y2;
                return new in.swiggy.android.searchlanding.helper.d(((c2) searchFragment.t1()).h2, new in.swiggy.android.searchlanding.helper.b(in.swiggy.android.commonapp.h.presearch_overlay, in.swiggy.android.commonapp.h.search_query_layout, in.swiggy.android.commonapp.h.header_box, in.swiggy.android.commonapp.h.topBarrier, in.swiggy.android.commonapp.h.adjusted_padding_view), new i(searchFragment, 4), new j(0), true, ((v) searchFragment.u1()).T4().f63677j);
            case 3:
                int i7 = SearchFragment.y2;
                return new in.swiggy.android.commonsui.lifecycle.a(searchFragment);
            case 4:
                int i8 = SearchFragment.y2;
                in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
                in.swiggy.android.perfkit.jankstats.internal.i iVar = in.swiggy.android.perfkit.jankstats.b.f61866d;
                if (iVar != null) {
                    in.swiggy.android.perfkit.jankstats.b.e(new in.swiggy.android.payment.utility.placeorder.e(1, searchFragment, iVar));
                }
                return Unit.f87273a;
            default:
                int i9 = SearchFragment.y2;
                k0.H(((v) searchFragment.u1()).c5().R2, false);
                return Unit.f87273a;
        }
    }
}
