package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.q0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchComposeViewModel$preSearchDelegate$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        l lVar = (l) this.receiver;
        kotlinx.coroutines.channels.b bVar = lVar.x1;
        long j2 = lVar.w + 1;
        lVar.w = j2;
        bVar.g(new q0(j2));
        return Unit.f87273a;
    }
}
