package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableBoolean;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74310a;
    public final /* synthetic */ in.swiggy.android.widget.commons.d b;

    public /* synthetic */ s(in.swiggy.android.widget.commons.d dVar, int i2) {
        this.f74310a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f74310a;
        in.swiggy.android.widget.commons.d dVar = this.b;
        switch (i2) {
            case 0:
                t tVar = (t) dVar;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((Long) obj2).getClass();
                if (zBooleanValue) {
                    tVar.r = true;
                    if (tVar.q) {
                        tVar.q = false;
                        if (tVar.f74269a.getToggledState() != null) {
                            ObservableBoolean observableBoolean = tVar.f74278k;
                            if (!observableBoolean.b) {
                                if (tVar.r) {
                                    observableBoolean.f(true);
                                } else {
                                    tVar.q = true;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                q1 q1Var = (q1) dVar;
                OfferCallout offerCallout = (OfferCallout) obj;
                String str = (String) obj2;
                offerCallout.getClass();
                str.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar = q1Var.f74185k;
                kVar.getClass();
                q1Var.A1(EventType.CLICK, offerCallout);
                kVar.c(kotlin.collections.p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE)), StringsKt.K(str, Labels.Android.WEBVIEW, false) ? "OPEN_WEB_VIEW_HALF_CARD" : "deeplink", str);
                break;
        }
        return Unit.f87273a;
    }
}
