package in.swiggy.dls.do_component_kit.offerwidget.v3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfferTabbedPageV3$setupPager$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        in.swiggy.dls.do_component_kit.offerwidget.model.d dVar;
        String str3;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar;
        int iIntValue = ((Number) obj).intValue();
        OfferTabbedPageV3 offerTabbedPageV3 = (OfferTabbedPageV3) this.receiver;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = offerTabbedPageV3.f83167a;
        if (jVar2 != null && (str = jVar2.f83008a) != null && (str2 = jVar2.b) != null && (dVar = (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.W(iIntValue, jVar2.f83011e)) != null && (str3 = dVar.f82961a) != null && (jVar = offerTabbedPageV3.f83167a) != null) {
            jVar.f83015i.invoke(str, str2, str3);
        }
        return Unit.f87273a;
    }
}
