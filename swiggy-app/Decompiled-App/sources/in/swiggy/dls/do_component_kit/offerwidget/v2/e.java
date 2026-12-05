package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.content.Context;
import android.view.ViewGroup;
import in.swiggy.dls.do_component_kit.offerwidget.model.h;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83109a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ e(int i2, ViewGroup viewGroup) {
        this.f83109a = i2;
        this.b = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        h hVar;
        i iVar;
        Function1 function1;
        int i2 = this.f83109a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                i iVar2 = ((OfferTabLayoutV2) viewGroup).p0;
                if (iVar2 != null && (hVar = (h) CollectionsKt.W(iIntValue, iVar2.f83001a)) != null) {
                    z = hVar.f83000g;
                }
                return Boolean.valueOf(z);
            case 1:
                OfferTabLayoutV2 offerTabLayoutV2 = (OfferTabLayoutV2) viewGroup;
                Integer num = (Integer) obj;
                int iIntValue2 = num.intValue();
                i iVar3 = offerTabLayoutV2.p0;
                if ((iVar3 != null ? (h) CollectionsKt.W(iIntValue2, iVar3.f83001a) : null) != null && (iVar = offerTabLayoutV2.p0) != null && (function1 = iVar.f83007h) != null) {
                    function1.invoke(num);
                }
                return Unit.f87273a;
            default:
                OfferTabbedPageV2 offerTabbedPageV2 = (OfferTabbedPageV2) viewGroup;
                Context context = (Context) obj;
                int i3 = OfferTabbedPageV2.f83099g;
                context.getClass();
                return new OfferItemV2(context, new OfferTabbedPageV2$setupPager$adapter$1$1(1, offerTabbedPageV2, OfferTabbedPageV2.class, "sendItemClick", "sendItemClick(Ljava/lang/String;)V", 0));
        }
    }
}
