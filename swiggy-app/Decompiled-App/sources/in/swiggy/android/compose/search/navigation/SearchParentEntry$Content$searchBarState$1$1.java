package in.swiggy.android.compose.search.navigation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchParentEntry$Content$searchBarState$1$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        in.swiggy.android.compose.search.state.l lVar = (in.swiggy.android.compose.search.state.l) this.receiver;
        if (lVar.J.getValue() == null) {
            z = false;
        } else {
            lVar.f4();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
