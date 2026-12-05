package in.swiggy.android.suggesterpage.viewmodel;

import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragmentViewModel$searchTabViewModel$1 extends FunctionReferenceImpl implements Function2<Tab, Tab, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        Tab tab = (Tab) obj;
        Tab tab2 = (Tab) obj2;
        tab.getClass();
        tab2.getClass();
        d dVar = (d) this.receiver;
        dVar.getClass();
        g0 g0Var = dVar.M;
        if (g0Var != null) {
            g0Var.w4(tab2.getId(), tab.getId());
        }
        return Unit.f87273a;
    }
}
