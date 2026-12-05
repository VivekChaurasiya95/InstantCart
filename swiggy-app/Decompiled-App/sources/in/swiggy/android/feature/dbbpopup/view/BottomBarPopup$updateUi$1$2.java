package in.swiggy.android.feature.dbbpopup.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BottomBarPopup$updateUi$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomBarPopup bottomBarPopup = (BottomBarPopup) this.receiver;
        int i2 = BottomBarPopup.f48373i;
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = bottomBarPopup.f48378f;
        if (aVar != null) {
            aVar.a();
        }
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar2 = bottomBarPopup.f48379g;
        if (aVar2 != null) {
            aVar2.a();
        }
        return Unit.f87273a;
    }
}
