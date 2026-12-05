package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.SearchStackBehaviour;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.compose.search.result.filters.h0;
import in.swiggy.android.compose.search.result.filters.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchComposeViewModel$suggestionDelegate$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        String str = (String) obj;
        str.getClass();
        l lVar = (l) this.receiver;
        q0 q0Var = lVar.Z;
        f1 f1Var = (f1) q0Var.getValue();
        if (Intrinsics.e(f1Var.f36096a.b, str)) {
            in.swiggy.android.compose.search.result.m mVar = lVar.p0;
            mVar.g();
            in.swiggy.android.commonapp.search.compose.result.filters.l lVar2 = mVar.f36925k;
            if (!lVar2.f31542g) {
                lVar2.reset();
                lVar2.f31537a.f64444e = true;
            }
            for (i0 i0Var : mVar.j()) {
                i0Var.d(h0.a((h0) i0Var.f36747i.f87960a.getValue(), null, null, null, null, null, null, null, false, 511));
            }
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = mVar.f36927m;
            if (!aVar.f31610c) {
                aVar.f31609a.d();
            }
            boolean z = Intrinsics.e(f1Var.b, c1.f36085a) && lVar.s == SearchStackBehaviour.Requery;
            if (z) {
                lVar.Y = null;
            }
            f0 f0Var = z ? null : f1Var.f36101g;
            d1 d1Var = d1.f36088a;
            q0Var.l(null, f1.a(f1Var, null, d1Var, false, null, null, f0Var, null, null, null, 0L, null, null, false, 32701));
            if (z) {
                in.swiggy.android.compose.search.result.m.d(lVar.p0, false, false, false, false, 31);
            }
            lVar.C1.i(d1Var);
        }
        return Unit.f87273a;
    }
}
