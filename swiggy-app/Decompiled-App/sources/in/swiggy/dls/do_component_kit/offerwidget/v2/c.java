package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.view.View;
import androidx.compose.runtime.m;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import in.swiggy.dls.do_component_kit.offerwidget.v3.AddonOfferItemV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DigitalMenuOfferItemV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DigitalMenuTitleOfferItemV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferItemV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferTabbedPageV3;
import io.ktor.http.r;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83107a;

    public /* synthetic */ c(int i2) {
        this.f83107a = 10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f83107a) {
            case 0:
                View view = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                int i2 = OfferPanelV2.q;
                view.getClass();
                dVar.getClass();
                AddonOfferItemV2 addonOfferItemV2 = view instanceof AddonOfferItemV2 ? (AddonOfferItemV2) view : null;
                if (addonOfferItemV2 != null) {
                    addonOfferItemV2.setDataModel(dVar);
                }
                return Unit.f87273a;
            case 1:
                View view2 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                int i3 = OfferTabbedPageV2.f83099g;
                view2.getClass();
                dVar2.getClass();
                OfferItemV2 offerItemV2 = view2 instanceof OfferItemV2 ? (OfferItemV2) view2 : null;
                if (offerItemV2 != null) {
                    offerItemV2.setDataModel(dVar2);
                }
                return Unit.f87273a;
            case 2:
                View view3 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar3 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                int i4 = DigitalMenuOfferItemV3.f83127f;
                view3.getClass();
                dVar3.getClass();
                DigitalMenuTitleOfferItemV3 digitalMenuTitleOfferItemV3 = view3 instanceof DigitalMenuTitleOfferItemV3 ? (DigitalMenuTitleOfferItemV3) view3 : null;
                if (digitalMenuTitleOfferItemV3 != null) {
                    digitalMenuTitleOfferItemV3.setDataModel(dVar3);
                }
                return Unit.f87273a;
            case 3:
                View view4 = (View) obj;
                j jVar = (j) obj2;
                int i5 = OfferPanelV3.n;
                view4.getClass();
                jVar.getClass();
                OfferTabbedPageV3 offerTabbedPageV3 = view4 instanceof OfferTabbedPageV3 ? (OfferTabbedPageV3) view4 : null;
                if (offerTabbedPageV3 != null) {
                    offerTabbedPageV3.setDataModel(jVar);
                }
                return Unit.f87273a;
            case 4:
                View view5 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar4 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                view5.getClass();
                dVar4.getClass();
                AddonOfferItemV3 addonOfferItemV3 = view5 instanceof AddonOfferItemV3 ? (AddonOfferItemV3) view5 : null;
                if (addonOfferItemV3 != null) {
                    addonOfferItemV3.setDataModel(dVar4);
                }
                return Unit.f87273a;
            case 5:
                View view6 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar5 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                view6.getClass();
                dVar5.getClass();
                AddonOfferItemV3 addonOfferItemV4 = view6 instanceof AddonOfferItemV3 ? (AddonOfferItemV3) view6 : null;
                if (addonOfferItemV4 != null) {
                    addonOfferItemV4.setDataModel(dVar5);
                }
                return Unit.f87273a;
            case 6:
                View view7 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar6 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                int i6 = OfferTabbedPageV3.f83166j;
                view7.getClass();
                dVar6.getClass();
                OfferItemV3 offerItemV3 = view7 instanceof OfferItemV3 ? (OfferItemV3) view7 : null;
                if (offerItemV3 != null) {
                    offerItemV3.setDataModel(dVar6);
                }
                return Unit.f87273a;
            case 7:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence.getClass();
                return Character.valueOf(charSequence.charAt(iIntValue));
            case 8:
                r rVar = (r) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                rVar.getClass();
                return Character.valueOf(rVar.f86213a.charAt(iIntValue2));
            case 9:
                String str = (String) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                str.getClass();
                element.getClass();
                if (str.length() == 0) {
                    return element.toString();
                }
                return str + ", " + element;
            case 10:
                ((Integer) obj2).getClass();
                org.jetbrains.compose.resources.a.a((m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                obj.getClass();
                obj2.getClass();
                return 1;
        }
    }

    public /* synthetic */ c(byte b, int i2) {
        this.f83107a = i2;
    }
}
