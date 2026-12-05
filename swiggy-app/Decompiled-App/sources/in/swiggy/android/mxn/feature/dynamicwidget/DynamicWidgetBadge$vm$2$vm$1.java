package in.swiggy.android.mxn.feature.dynamicwidget;

import android.content.Context;
import com.swiggy.android.dw.renderer.view.DynamicWidget;
import com.swiggy.android.dw.schema.model.v2.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicWidgetBadge$vm$2$vm$1 extends FunctionReferenceImpl implements Function1<l, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        f fVar = (f) this.receiver;
        i iVarA = fVar.a();
        DynamicWidget dynamicWidget = fVar.b;
        Context context = dynamicWidget.getContext();
        context.getClass();
        dynamicWidget.g(iVarA.W3(context), lVar, fVar.f58780c.getTemplatingConfig());
        return Unit.f87273a;
    }
}
