package in.swiggy.dls.do_component_kit.pagesection.ui;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83199a = 0;
    public final /* synthetic */ in.swiggy.dls.do_component_kit.pagesection.model.b b;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.dls.do_component_kit.pagesection.model.a aVar;
        in.swiggy.dls.do_component_kit.pagesection.model.a aVar2;
        int i2 = this.f83199a;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVar = this.b;
        Integer num = (Integer) obj;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                if (iIntValue != -1 && (aVar = (in.swiggy.dls.do_component_kit.pagesection.model.a) CollectionsKt.W(iIntValue, bVar.f83191a)) != null) {
                    aVar.f83190e.invoke(aVar.f83187a, aVar.f83189d, num);
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                int i3 = PageSectionNavigatorWidget.f83194d;
                if (iIntValue2 != -1 && (aVar2 = (in.swiggy.dls.do_component_kit.pagesection.model.a) CollectionsKt.W(iIntValue2, bVar.f83191a)) != null) {
                    aVar2.f83190e.invoke(aVar2.f83187a, aVar2.f83189d, num);
                }
                break;
        }
        return Unit.f87273a;
    }
}
