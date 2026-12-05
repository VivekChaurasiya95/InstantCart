package in.swiggy.dls.do_component_kit.guestanddatedropdown.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.PopupWindow;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import in.swiggy.android.mndutils.n;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e;
import in.swiggy.dls.do_component_kit.databinding.b0;
import in.swiggy.dls.do_component_kit.h;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82948a;
    public final /* synthetic */ GuestAndDateDropDownWidget b;

    public /* synthetic */ b(GuestAndDateDropDownWidget guestAndDateDropDownWidget, int i2) {
        this.f82948a = i2;
        this.b = guestAndDateDropDownWidget;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String quantityString;
        View view;
        Resources resources;
        e eVar;
        int i2 = this.f82948a;
        GuestAndDateDropDownWidget guestAndDateDropDownWidget = this.b;
        Integer num = (Integer) obj;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar = guestAndDateDropDownWidget.f82944a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = aVar != null ? aVar.f82942a : null;
                if (aVar2 != null) {
                    aVar2.f82500g = iIntValue;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.i(aVar2);
                    guestAndDateDropDownWidget.n(aVar2);
                }
                n nVar = guestAndDateDropDownWidget.b;
                if (nVar != null) {
                    PopupWindow popupWindow = (PopupWindow) nVar.b;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    nVar.b = null;
                }
                guestAndDateDropDownWidget.b = null;
                break;
            default:
                int iIntValue2 = num.intValue();
                b0 b0Var = guestAndDateDropDownWidget.f82945c;
                in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar4 = guestAndDateDropDownWidget.f82944a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar5 = (aVar4 == null || (eVar = aVar4.b) == null) ? null : (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) CollectionsKt.W(iIntValue2, eVar.f82552d);
                if (aVar5 == null || aVar5.f82514d <= 0) {
                    if (b0Var == null || (view = b0Var.f10142e) == null || (resources = view.getResources()) == null) {
                        quantityString = null;
                    } else {
                        quantityString = resources.getQuantityString(h.dls_ck_buy_deal_slot_group_disabled_msg, 1, aVar5 != null ? Integer.valueOf(aVar5.f82514d) : null);
                    }
                    if (quantityString != null) {
                        new j(b0Var != null ? b0Var.f10142e : null, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(quantityString);
                    }
                } else {
                    if (aVar5.f82518h.isEmpty()) {
                        aVar5.f82519i.invoke(aVar5);
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar6 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.h(aVar5, num);
                    in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar7 = guestAndDateDropDownWidget.f82944a;
                    guestAndDateDropDownWidget.m(aVar7 != null ? aVar7.b : null);
                }
                n nVar2 = guestAndDateDropDownWidget.b;
                if (nVar2 != null) {
                    PopupWindow popupWindow2 = (PopupWindow) nVar2.b;
                    if (popupWindow2 != null) {
                        popupWindow2.dismiss();
                    }
                    nVar2.b = null;
                }
                guestAndDateDropDownWidget.b = null;
                break;
        }
        return Unit.f87273a;
    }
}
