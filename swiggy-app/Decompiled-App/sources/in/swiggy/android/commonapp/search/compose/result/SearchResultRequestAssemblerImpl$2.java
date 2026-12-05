package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultRequestAssemblerImpl$2 extends FunctionReferenceImpl implements Function1<String, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.searchcommons.emoji.a aVar = (in.swiggy.android.searchcommons.emoji.a) this.receiver;
        aVar.getClass();
        return aVar.a(str, true);
    }
}
