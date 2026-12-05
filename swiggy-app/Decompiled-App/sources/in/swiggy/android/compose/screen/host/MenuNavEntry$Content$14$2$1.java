package in.swiggy.android.compose.screen.host;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuNavEntry$Content$14$2$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.c, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.compose.kit.c cVar = (in.swiggy.android.widget.compose.kit.c) obj;
        ig igVar = (ig) this.receiver;
        if (cVar == null) {
            igVar.r = null;
            igVar.s = null;
            if (igVar.n) {
                igVar.f();
            }
        } else {
            if (igVar.r == null) {
                igVar.s = Long.valueOf(igVar.p);
            }
            igVar.r = cVar;
            View view = igVar.f35080l;
            if (view != null) {
                view.post(new cg(igVar, 0));
            }
        }
        return Unit.f87273a;
    }
}
