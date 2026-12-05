package in.swiggy.android.widget.instamart.grid.factory;

import in.swiggy.android.instamart.repository.k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ValuePerceptionSectionFactory$createSectionViewModel$2 extends FunctionReferenceImpl implements Function1<String, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        String strG = ((k) ((d) this.receiver).f73622e.get()).g(str);
        return strG == null ? "-" : strG;
    }
}
