package in.swiggy.android.feature.search;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$stackManager$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2;
        in.swiggy.android.searchkit.l lVar;
        e0 e0Var = (e0) this.receiver;
        ObservableBoolean observableBoolean = e0Var.B2;
        Lazy lazy = e0Var.m3;
        r1 r1Var = e0Var.q2;
        observableBoolean.f(r1Var.p() instanceof o0);
        SearchEntryPoint searchEntryPoint = e0Var.f50236d;
        in.swiggy.android.searchcommons.s sVarP = r1Var.p();
        if (sVarP instanceof in.swiggy.android.searchlanding.y) {
            if (searchEntryPoint.getIsPreSearchRemoval()) {
                ((ObservableInt) lazy.getF87262a()).f(e0Var.H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            } else {
                ((ObservableInt) lazy.getF87262a()).f(e0Var.H().n(in.swiggy.android.commonsui.ui.g.dimen_0_2dp));
            }
        } else if (sVarP instanceof in.swiggy.android.searchsuggestion.g0) {
            ((ObservableInt) lazy.getF87262a()).f(e0Var.H().n(in.swiggy.android.commonsui.ui.g.dimen_0_2dp));
        } else if (sVarP instanceof o0) {
            if (e0Var.v().d()) {
                i2 = in.swiggy.android.commonsui.ui.g.dimen_0_2dp;
            } else if (searchEntryPoint != SearchEntryPoint.INSTAMART) {
                i2 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
            } else {
                FilterUiType filterUiType = e0Var.Z;
                if (filterUiType == null) {
                    Intrinsics.l("filtersUiType");
                    throw null;
                }
                if (filterUiType == FilterUiType.New) {
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_6dp;
                } else {
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
                }
            }
            ((ObservableInt) lazy.getF87262a()).f(e0Var.H().n(i2));
        }
        e0Var.w0(r1Var.p());
        e0Var.A0();
        e0Var.q0();
        e0Var.v0();
        if (e0Var.i2 && !(r1Var.p() instanceof o0)) {
            dagger.a aVar = e0Var.x1;
            if (aVar == null) {
                Intrinsics.l("instamartSearchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar.get()).a().f53999a = null;
            dagger.a aVar2 = e0Var.x1;
            if (aVar2 == null) {
                Intrinsics.l("instamartSearchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar2.get()).a().b = false;
        }
        e0Var.Z(StoreType.PRIMARY);
        x xVar = e0Var.p3;
        in.swiggy.android.searchcommons.s sVarP2 = r1Var.p();
        xVar.getClass();
        if (sVarP2 instanceof in.swiggy.android.searchlanding.y) {
            lVar = in.swiggy.android.searchkit.j.f63590c;
        } else if (sVarP2 instanceof in.swiggy.android.searchsuggestion.g0) {
            lVar = in.swiggy.android.searchkit.i.b;
        } else {
            lVar = ((sVarP2 instanceof o0) && xVar.f50509c == SearchEntryPoint.DINEOUT) ? in.swiggy.android.searchkit.j.f63591d : in.swiggy.android.searchkit.k.b;
        }
        xVar.a(lVar);
        io.reactivex.processors.c cVar = xVar.f50514h;
        if (cVar == null) {
            Intrinsics.l("searchStateProcessor");
            throw null;
        }
        cVar.t(lVar);
        if (!(r1Var.p() instanceof o0)) {
            ((in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a).S(true);
        }
        return Unit.f87273a;
    }
}
