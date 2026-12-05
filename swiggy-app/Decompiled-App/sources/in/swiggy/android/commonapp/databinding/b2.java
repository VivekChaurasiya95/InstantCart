package in.swiggy.android.commonapp.databinding;

import androidx.databinding.ObservableInt;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.view.SearchRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31314a;
    public in.swiggy.android.feature.search.v b;

    public /* synthetic */ b2(int i2) {
        this.f31314a = i2;
    }

    public b2 a(in.swiggy.android.feature.search.v vVar) {
        this.b = vVar;
        if (vVar == null) {
            return null;
        }
        return this;
    }

    public b2 b(in.swiggy.android.feature.search.v vVar) {
        this.b = vVar;
        if (vVar == null) {
            return null;
        }
        return this;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31314a) {
            case 0:
                in.swiggy.android.feature.search.v vVar = this.b;
                if (Intrinsics.e(vVar.f5().f50488a, in.swiggy.android.searchkit.j.f63590c) && vVar.E4().getIsPreSearchRemoval() && vVar.c5().y1 == null) {
                    in.swiggy.android.searchpagecommons.o oVarD5 = vVar.d5();
                    BackSource backSource = BackSource.Overlay;
                    in.swiggy.android.feature.search.instamart.e eVar = vVar.d5().r0;
                    oVarD5.v("click-back-button", backSource, Intrinsics.e(eVar != null ? (Boolean) eVar.invoke() : null, Boolean.TRUE));
                    in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) vVar.D;
                    lVar.B();
                    ((in.swiggy.android.mvvm.services.m) lVar.f12629a).getActivity().finish();
                }
                break;
            default:
                in.swiggy.android.feature.search.v vVar2 = this.b;
                ObservableInt observableInt = vVar2.L2;
                in.swiggy.android.dagger.z2 z2Var = ((in.swiggy.android.fragmentservices.impl.l) vVar2.D).f51575f;
                SearchRecyclerView searchRecyclerView = z2Var != null ? (SearchRecyclerView) z2Var.f40674a : null;
                if (searchRecyclerView == null) {
                    searchRecyclerView = null;
                }
                if (searchRecyclerView != null) {
                    searchRecyclerView.C0();
                }
                in.swiggy.android.searchresults.n nVar = (in.swiggy.android.searchresults.n) vVar2.v4().get();
                in.swiggy.android.analytics.interfaces.a aVar = nVar.f64072c;
                aVar.d(aVar.v(nVar.n, Intrinsics.e(nVar.f64082m, VoucherItemKt.DINEOUT) ? "DO-srp" : "explore", "click-back-to-top-crouton", "", androidx.compose.ui.unit.a.q("tab", nVar.f64082m)));
                observableInt.f(0);
                observableInt.b();
                ((in.swiggy.android.searchresults.n) vVar2.v4().get()).c(0);
                vVar2.g3.f(0);
                in.swiggy.android.feature.search.m mVar = vVar2.i3;
                if (mVar != null) {
                    mVar.n = 0;
                    mVar.o = 0;
                    mVar.p.f(0);
                }
                in.swiggy.android.feature.search.j jVar = vVar2.h3;
                if (jVar != null) {
                    jVar.i(true);
                }
                ((in.swiggy.android.smart_filters.j) vVar2.c5().X().get()).f64476m.a();
                break;
        }
        return null;
    }
}
