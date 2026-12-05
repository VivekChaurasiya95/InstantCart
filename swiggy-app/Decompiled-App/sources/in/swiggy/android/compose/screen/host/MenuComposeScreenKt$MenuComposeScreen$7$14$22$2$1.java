package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MroCartContext context;
        String scope;
        q8 q8Var = ((pb) this.receiver).v;
        ArrayList arrayListA = q8Var.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            String strG0 = ((MroCartEntry) it.next()).getCart().g0();
            if (strG0 == null || StringsKt.T(strG0)) {
                strG0 = null;
            }
            if (strG0 != null) {
                arrayList.add(strG0);
            }
        }
        List<String> listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
        if (!listE0.isEmpty()) {
            q8.g(q8Var, "click-view-all-cart", arrayListA, 6);
            MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.firstOrNull(arrayListA);
            if (mroCartEntry != null && (context = mroCartEntry.getContext()) != null && (scope = context.getScope()) != null) {
                q8Var.b.retainSelectedRestaurantIds(scope, listE0);
            }
            q8Var.q = true;
            q8Var.f35456f.a();
        }
        return Unit.f87273a;
    }
}
