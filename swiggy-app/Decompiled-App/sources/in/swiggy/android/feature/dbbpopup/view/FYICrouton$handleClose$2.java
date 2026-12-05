package in.swiggy.android.feature.dbbpopup.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FYICrouton$handleClose$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FYICrouton fYICrouton = (FYICrouton) this.receiver;
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = fYICrouton.f48383c;
        if (aVar != null) {
            aVar.a();
        }
        if (fYICrouton.getVisibility() == 0) {
            fYICrouton.l(false);
        }
        return Unit.f87273a;
    }
}
