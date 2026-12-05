package in.swiggy.android.suggesterpage.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragment$setupAipOverlays$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) this.receiver;
        dVar.getClass();
        if (!StringsKt.T(str)) {
            dVar.a4(str);
        }
        return Unit.f87273a;
    }
}
