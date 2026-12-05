package in.swiggy.android.feature.dbbpopup.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BottomBarPopup$setupViewPager$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomBarPopup bottomBarPopup = (BottomBarPopup) this.receiver;
        bottomBarPopup.f48374a = true;
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = bottomBarPopup.f48379g;
        if (aVar != null) {
            aVar.a();
        }
        return Unit.f87273a;
    }
}
