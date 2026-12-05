package in.swiggy.android.suggesterpage.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragmentViewModel$onSearchQueryChanged$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        d dVar = (d) this.receiver;
        if (com.google.android.play.core.appupdate.b.v0(str)) {
            dVar.f64693d.a(dVar.V3(), str);
        } else {
            dVar.getClass();
        }
        return Unit.f87273a;
    }
}
