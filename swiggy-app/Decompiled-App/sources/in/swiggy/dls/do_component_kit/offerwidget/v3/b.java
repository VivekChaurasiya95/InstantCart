package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83176a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f83176a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f83176a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                int i3 = DigitalMenuOfferItemV3.f83127f;
                context.getClass();
                return new DigitalMenuTitleOfferItemV3(context, new b((in.swiggy.dls.do_component_kit.offerwidget.model.j) obj2, 2));
            case 1:
                in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = (in.swiggy.dls.do_component_kit.offerwidget.model.j) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i4 = DigitalMenuOfferItemV3.f83127f;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.W(iIntValue, jVar.f83011e);
                if (dVar == null) {
                    return Unit.f87273a;
                }
                jVar.f83015i.invoke(jVar.f83008a, jVar.b, dVar.f82961a);
                return Unit.f87273a;
            case 2:
                in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.j) obj2;
                String str = (String) obj;
                int i5 = DigitalMenuOfferItemV3.f83127f;
                str.getClass();
                jVar2.f83016j.invoke(jVar2.f83008a, jVar2.b, str);
                return Unit.f87273a;
            default:
                OfferTabbedPageV3 offerTabbedPageV3 = (OfferTabbedPageV3) obj2;
                Context context2 = (Context) obj;
                int i6 = OfferTabbedPageV3.f83166j;
                context2.getClass();
                return new OfferItemV3(context2, new OfferTabbedPageV3$setupPager$adapter$1$1(1, offerTabbedPageV3, OfferTabbedPageV3.class, "sendItemClick", "sendItemClick(Ljava/lang/String;)V", 0));
        }
    }
}
