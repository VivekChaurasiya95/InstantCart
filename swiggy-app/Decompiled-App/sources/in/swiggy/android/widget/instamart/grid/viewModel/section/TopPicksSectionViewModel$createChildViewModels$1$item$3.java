package in.swiggy.android.widget.instamart.grid.viewModel.section;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TopPicksSectionViewModel$createChildViewModels$1$item$3 extends FunctionReferenceImpl implements Function1<String, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strG;
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.instamart.repository.k kVar = ((m) this.receiver).f73724m.b.f74133k;
        return (kVar == null || (strG = kVar.g(str)) == null) ? "-" : strG;
    }
}
