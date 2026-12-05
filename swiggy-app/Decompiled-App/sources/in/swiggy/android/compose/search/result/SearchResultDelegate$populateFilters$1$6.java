package in.swiggy.android.compose.search.result;

import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultDelegate$populateFilters$1$6 extends FunctionReferenceImpl implements Function1<in.swiggy.android.compose.search.result.filters.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.compose.search.result.filters.h0 h0Var;
        in.swiggy.android.widget.discovery.facets.compose.kit.l lVar;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        String str;
        in.swiggy.android.compose.search.result.filters.b bVar = (in.swiggy.android.compose.search.result.filters.b) obj;
        bVar.getClass();
        String str2 = bVar.f36676a;
        in.swiggy.android.compose.search.result.filters.i0 i0Var = (in.swiggy.android.compose.search.result.filters.i0) this.receiver;
        i0Var.getClass();
        if (i0Var.b != null && (kVar = (lVar = (h0Var = (in.swiggy.android.compose.search.result.filters.h0) i0Var.f36746h.getValue()).f36726a).f70692e) != null) {
            i0Var.f36750l = bVar;
            List<in.swiggy.android.widget.discovery.facets.compose.kit.b> list = kVar.b;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVarA : list) {
                if (Intrinsics.e(bVarA.f70641a, "more_filter")) {
                    str = str2;
                    bVarA = in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar.f36679e, null, null, false, null, null, null, str, 33554430);
                } else {
                    str = str2;
                }
                arrayList.add(bVarA);
                str2 = str;
            }
            i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a(h0Var, in.swiggy.android.widget.discovery.facets.compose.kit.l.n(lVar, null, in.swiggy.android.widget.discovery.facets.compose.kit.k.a(kVar, arrayList, null, 125), BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU), p0.l(h0Var.b, new Pair("more_filter", bVar.f36677c)), null, null, null, str2, null, false, 892));
        }
        return Unit.f87273a;
    }
}
