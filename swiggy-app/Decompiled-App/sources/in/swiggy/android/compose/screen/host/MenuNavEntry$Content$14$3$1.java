package in.swiggy.android.compose.screen.host;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuNavEntry$Content$14$3$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ig igVar = (ig) this.receiver;
        igVar.x = zBooleanValue;
        if (zBooleanValue && (view = igVar.f35080l) != null) {
            view.post(new cg(igVar, 0));
        }
        return Unit.f87273a;
    }
}
