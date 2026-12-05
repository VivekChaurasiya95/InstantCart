package in.swiggy.android.feature.search;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$4 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Boolean bool = (Boolean) obj3;
        bool.getClass();
        str.getClass();
        e0 e0Var = (e0) this.receiver;
        if (e0Var.k2) {
            HashMap mapE = p0.e(new Pair("Search Keyword", str), new Pair("Results Count", Integer.valueOf(iIntValue)), new Pair("Null Search Results", bool));
            dagger.a aVar = e0Var.I;
            if (aVar == null) {
                Intrinsics.l("swiggyEventLogger");
                throw null;
            }
            ((in.swiggy.android.analytics.impl.a) aVar.get()).k("giftables_search", mapE);
        }
        return Unit.f87273a;
    }
}
