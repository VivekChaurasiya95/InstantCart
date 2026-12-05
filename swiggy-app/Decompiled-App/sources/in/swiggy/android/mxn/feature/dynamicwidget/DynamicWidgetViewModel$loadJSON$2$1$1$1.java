package in.swiggy.android.mxn.feature.dynamicwidget;

import com.swiggy.android.dw.schema.model.v2.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicWidgetViewModel$loadJSON$2$1$1$1 extends FunctionReferenceImpl implements Function1<l, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        i iVar = (i) this.receiver;
        iVar.B.f(lVar);
        Function1 function1 = iVar.t;
        if (function1 != null) {
            function1.invoke(lVar);
        }
        return Unit.f87273a;
    }
}
