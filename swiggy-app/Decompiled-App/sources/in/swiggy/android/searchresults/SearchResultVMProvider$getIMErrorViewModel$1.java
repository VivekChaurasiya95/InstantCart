package in.swiggy.android.searchresults;

import in.swiggy.android.instamart_base.store.StoreType;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultVMProvider$getIMErrorViewModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        o0 o0Var = (o0) this.receiver;
        Object obj = o0Var.K4().get();
        obj.getClass();
        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("storeId", String.valueOf(((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY))), new Pair("bl", "IM"));
        in.swiggy.android.analytics.interfaces.a aVarK = o0Var.k();
        String strJ = o0Var.j();
        String str = o0Var.F2;
        if (str == null) {
            str = "";
        }
        o0Var.k().a(aVarK.s(strJ, "impression-ai-search-no-result-retry-error", str, 9999, "", linkedHashMapI));
        return Unit.f87273a;
    }
}
