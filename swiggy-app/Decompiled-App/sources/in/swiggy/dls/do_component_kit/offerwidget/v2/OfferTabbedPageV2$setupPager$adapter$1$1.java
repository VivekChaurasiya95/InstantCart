package in.swiggy.dls.do_component_kit.offerwidget.v2;

import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfferTabbedPageV2$setupPager$adapter$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        String str3 = (String) obj;
        str3.getClass();
        j jVar = ((OfferTabbedPageV2) this.receiver).f83100a;
        if (jVar != null && (str = jVar.f83008a) != null && (str2 = jVar.b) != null) {
            jVar.f83016j.invoke(str, str2, str3);
        }
        return Unit.f87273a;
    }
}
