package in.swiggy.android.menupage.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFragmentViewModel$menuVmProvider$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        s sVar = (s) this.receiver;
        if (((Boolean) sVar.a3.getF87262a()).booleanValue()) {
            in.swiggy.android.discovery.backToTop.c cVarY4 = sVar.y4();
            sVar.y4();
            cVarY4.b(new in.swiggy.android.tejas.feature.home.model.b("Back to top", "back_to_top/ChevronUpStroke.png", null, 0));
            sVar.y4().n.f(true);
        }
        return Unit.f87273a;
    }
}
