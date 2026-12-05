package in.swiggy.android.feature.search;

import in.swiggy.android.searchresults.o0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onHalfCardFacetSelected$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        HashMap map = (HashMap) obj2;
        HashMap map2 = (HashMap) obj3;
        map.getClass();
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(((e0) this.receiver).q2);
        if (o0VarY != null) {
            o0VarY.r4(map, str, null, false, false, map2, false);
        }
        return Unit.f87273a;
    }
}
