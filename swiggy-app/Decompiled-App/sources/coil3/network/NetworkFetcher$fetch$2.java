package coil3.network;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class NetworkFetcher$fetch$2 extends FunctionReferenceImpl implements Function1<kotlin.coroutines.d<? super coil3.fetch.g>, Object> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return j.b((j) this.receiver, (kotlin.coroutines.d) obj);
    }
}
