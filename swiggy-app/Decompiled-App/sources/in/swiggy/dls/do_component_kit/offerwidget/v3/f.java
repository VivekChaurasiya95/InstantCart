package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.widget.LinearLayout;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83179a;
    public final /* synthetic */ LinearLayout b;

    public /* synthetic */ f(LinearLayout linearLayout, int i2) {
        this.f83179a = i2;
        this.b = linearLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83179a;
        LinearLayout linearLayout = this.b;
        switch (i2) {
            case 0:
                DineCashOfferItem dineCashOfferItem = ((OfferPanelV3) linearLayout).b.C;
                dineCashOfferItem.getClass();
                if (dineCashOfferItem.getVisibility() == 0) {
                    return dineCashOfferItem;
                }
                return null;
            case 1:
                return OfferPanelV3.a((OfferPanelV3) linearLayout);
            default:
                DineCashOfferItem dineCashOfferItem2 = ((DigitalMenuOfferPanelV3) linearLayout).b.E;
                dineCashOfferItem2.getClass();
                if (dineCashOfferItem2.getVisibility() == 0) {
                    return dineCashOfferItem2;
                }
                return null;
        }
    }
}
