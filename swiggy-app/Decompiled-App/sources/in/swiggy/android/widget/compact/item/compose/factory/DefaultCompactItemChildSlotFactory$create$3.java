package in.swiggy.android.widget.compact.item.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultCompactItemChildSlotFactory$create$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.receiver;
        if (!bVar.f69666j) {
            bVar.f69666j = true;
            io.reactivex.disposables.b bVar2 = bVar.f69665i;
            if (bVar2 != null) {
                bVar2.dispose();
            }
            bVar.f69665i = null;
        }
        return Unit.f87273a;
    }
}
